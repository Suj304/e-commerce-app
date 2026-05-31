import React from 'react'
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'
import Products from './pages/Products'
import ProductDetail from './pages/ProductDetail'
import AdminProducts from './pages/AdminProducts'

export default function App() {
  return (
    <BrowserRouter>
      <div className="app">
          <header style={{display: 'flex', justifyContent: 'space-between', alignItems: 'center'}}>
          <h1><Link to="/">e-commerce-app</Link></h1>
          <nav>
            <Link to="/">Products</Link>
            <span style={{marginLeft: '1rem'}} /><Link to="/admin/products">Admin</Link>
          </nav>
        </header>
        <main>
          <Routes>
            <Route path="/" element={<Products/>} />
            <Route path="/products/:id" element={<ProductDetail/>} />
            <Route path="/admin/products" element={<AdminProducts/>} />
          </Routes>
        </main>
      </div>
    </BrowserRouter>
  )
}
