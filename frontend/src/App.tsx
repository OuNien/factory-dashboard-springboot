import React, { useState, useEffect } from 'react'
import axios from 'axios'

const API_BASE = import.meta.env.VITE_API_BASE || 'http://localhost:8080'

type Lot = {
  id: number
  lotId: string
  product: string
}

export const App: React.FC = () => {
  const [token, setToken] = useState<string | null>(null)
  const [username, setUsername] = useState('admin')
  const [password, setPassword] = useState('admin')
  const [lots, setLots] = useState<Lot[]>([])
  const [status, setStatus] = useState('')

  const login = async () => {
    try {
      const res = await axios.post(`${API_BASE}/api/auth/login`, { username, password })
      setToken(res.data.token)
      setStatus('Login success')
    } catch (err: any) {
      setStatus('Login failed')
    }
  }

  const loadLots = async () => {
    if (!token) return
    const res = await axios.get<Lot[]>(`${API_BASE}/api/lots`, {
      headers: { Authorization: `Bearer ${token}` },
    })
    setLots(res.data)
  }

  useEffect(() => {
    if (token) {
      loadLots()
    }
  }, [token])

  return (
    <div style={{ fontFamily: 'sans-serif', padding: 24 }}>
      <h1>Factory Yield Dashboard (Spring Boot)</h1>
      {!token ? (
        <div style={{ maxWidth: 320, padding: 16, border: '1px solid #ccc', borderRadius: 8 }}>
          <h2>Login</h2>
          <div>
            <label>Username</label>
            <input
              value={username}
              onChange={e => setUsername(e.target.value)}
              style={{ width: '100%', marginBottom: 8 }}
            />
          </div>
          <div>
            <label>Password</label>
            <input
              type="password"
              value={password}
              onChange={e => setPassword(e.target.value)}
              style={{ width: '100%', marginBottom: 8 }}
            />
          </div>
          <button onClick={login}>Login</button>
          <div>{status}</div>
        </div>
      ) : (
        <div>
          <p>Token acquired. <button onClick={loadLots}>Reload lots</button></p>
          <table border={1} cellPadding={4}>
            <thead>
              <tr>
                <th>ID</th>
                <th>Lot ID</th>
                <th>Product</th>
              </tr>
            </thead>
            <tbody>
              {lots.map(l => (
                <tr key={l.id}>
                  <td>{l.id}</td>
                  <td>{l.lotId}</td>
                  <td>{l.product}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}
