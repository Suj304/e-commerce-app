import React, { useEffect, useState } from 'react'

export default function AdminProducts() {
  const [products, setProducts] = useState([])
  const [loading, setLoading] = useState(false)
  const [file, setFile] = useState(null)
  const [username, setUsername] = useState('')
  const [password, setPassword] = useState('')
  const [authToken, setAuthToken] = useState(localStorage.getItem('authToken') || '')

  const authHeaders = (extra) => {
    const headers = { 'Content-Type': 'application/json', ...(extra || {}) }
    if (authToken) headers['Authorization'] = 'Bearer ' + authToken
    return headers
  }

  const load = () => {
    fetch('/api/products', { headers: authToken ? { Authorization: 'Bearer ' + authToken } : {} })
      .then(r => r.json())
      .then(setProducts)
      .catch(console.error)
  }

  useEffect(() => { load() }, [])

  const handleDelete = async (id) => {
    if (!confirm('Delete product?')) return
    await fetch(`/api/products/${id}`, { method: 'DELETE', headers: authHeaders() })
    load()
  }

  const handleSave = async (p) => {
    const body = JSON.stringify(p)
    await fetch(`/api/products/${p.id}`, { method: 'PUT', headers: authHeaders(), body })
    load()
  }

  const handleImport = async () => {
    if (!file) return alert('Choose a JSON file')
    setLoading(true)
    const text = await file.text()
    let data
    try { data = JSON.parse(text) } catch (e) { alert('Invalid JSON'); setLoading(false); return }
    const res = await fetch('/api/products/import', { method: 'POST', headers: authHeaders(), body: JSON.stringify(data) })
    if (!res.ok) {
      const body = await res.json().catch(() => ({}))
      alert(body.error || 'Import failed')
      setLoading(false)
      return
    }
    load()
    setLoading(false)
  }

  const handleLogin = async () => {
    if (!username || !password) return alert('Enter username and password')
    try {
      setLoading(true)
      const res = await fetch('/api/auth/login', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ username, password }) })
      const body = await res.json().catch(() => ({}))
      if (!res.ok) {
        alert(body.error || `Login failed (${res.status})`)
        setLoading(false)
        return
      }
      localStorage.setItem('authToken', body.token)
      setAuthToken(body.token)
      setUsername('')
      setPassword('')
      load()
    } catch (error) {
      console.error('Login request error:', error)
      alert('Login request failed: ' + error.message)
    } finally {
      setLoading(false)
    }
  }

  const handleLogout = () => {
    localStorage.removeItem('authToken')
    setAuthToken('')
  }

  return (
    <div>
      <h2>Admin — Products</h2>

      <section style={{marginBottom: '1rem'}}>
        <h3>Import products (JSON file)</h3>
        {authToken ? (
          <div>
            <input type="file" accept="application/json" onChange={e => setFile(e.target.files && e.target.files[0])} />
            <button onClick={handleImport} disabled={loading} style={{marginLeft: '0.5rem'}}>Import</button>
            <button onClick={handleLogout} style={{marginLeft: '0.5rem'}}>Logout</button>
          </div>
        ) : (
          <div>
            <input placeholder="admin username" value={username} onChange={e => setUsername(e.target.value)} />
            <input placeholder="password" type="password" value={password} onChange={e => setPassword(e.target.value)} style={{marginLeft: '0.5rem'}} />
            <button onClick={handleLogin} style={{marginLeft: '0.5rem'}}>Login</button>
          </div>
        )}
      </section>

      <section style={{marginBottom: '1rem'}}>
        <h3>Import from supplier URL</h3>
        <input placeholder="https://www.aliexpress.com/item/..." style={{width: '60%'}} id="supplierUrl" />
        <button onClick={async () => {
          const url = document.getElementById('supplierUrl').value
          if (!url) return alert('Enter a supplier product URL')
          setLoading(true)
          const res = await fetch('/api/suppliers/import-url', { method: 'POST', headers: authHeaders(), body: JSON.stringify({ url }) })
          const body = await res.json()
          setLoading(false)
          if (!res.ok) return alert(body.error || 'Import failed')
          alert('Imported product: ' + body.title)
          load()
        }} style={{marginLeft: '0.5rem'}}>Import from URL</button>
      </section>

      <section>
        <h3>Existing products</h3>
        <div style={{display: 'grid', gap: '0.5rem'}}>
          {products.map(p => (
            <div key={p.id} className="card">
              <div style={{display: 'flex', gap: '1rem'}}>
                <img src={p.imageUrl || 'https://via.placeholder.com/120'} alt="" style={{width: 120, height: 80, objectFit: 'cover'}} />
                <div style={{flex: 1}}>
                  <input defaultValue={p.title} onBlur={e => p.title = e.target.value} />
                  <div>
                    <input defaultValue={p.price} onBlur={e => p.price = parseFloat(e.target.value)} />
                    <input defaultValue={p.currency} onBlur={e => p.currency = e.target.value} style={{width: '5rem', marginLeft: '0.5rem'}} />
                  </div>
                </div>
                <div style={{display: 'flex', flexDirection: 'column', gap: '0.25rem'}}>
                  <button onClick={() => handleSave(p)}>Save</button>
                  <button onClick={() => handleDelete(p.id)}>Delete</button>
                </div>
              </div>
            </div>
          ))}
        </div>
      </section>
    </div>
  )
}
