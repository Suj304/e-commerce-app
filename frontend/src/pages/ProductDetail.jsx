import React, {useEffect, useState} from 'react'
import {useParams, Link} from 'react-router-dom'

export default function ProductDetail(){
  const { id } = useParams()
  const [product, setProduct] = useState(null)

  useEffect(() => {
    fetch(`/api/products/${id}`)
      .then(res => res.json())
      .then(setProduct)
      .catch(console.error)
  }, [id])

  if (!product) return <div>Loading...</div>

  return (
    <div>
      <Link to="/">← Back</Link>
      <h2>{product.title}</h2>
      <img src={product.imageUrl || 'https://via.placeholder.com/600x400'} alt="" style={{maxWidth: '100%'}} />
      <p>{product.description}</p>
      <p><strong>{product.currency} {product.price}</strong></p>
      <button>Add to cart</button>
    </div>
  )
}
