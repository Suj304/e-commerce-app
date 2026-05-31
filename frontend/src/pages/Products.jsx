import React, { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'

export default function Products() {
  const [products, setProducts] = useState([])

  useEffect(() => {
    fetch('/api/products')
      .then(res => res.json())
      .then(setProducts)
      .catch(console.error)
  }, [])

  return (
    <div>
      <h2>Products</h2>
      <div style={{display: 'grid', gridTemplateColumns: 'repeat(auto-fill,minmax(220px,1fr))', gap: '1rem'}}>
        {products.map(p => (
          <div key={p.id} className="card">
            <Link to={`/products/${p.id}`}>
              <img src={p.imageUrl || 'https://via.placeholder.com/300x200'} alt="" style={{width: '100%', height: '140px', objectFit: 'cover'}} />
            </Link>
            <h3>{p.title}</h3>
            <p>{p.currency} {p.price}</p>
          </div>
        ))}
      </div>
    </div>
  )
}
