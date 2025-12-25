import React, { useState } from 'react'
import { getItem } from '../api'

export default function Product({ asin, setAsin }:{asin:string,setAsin:(s:string)=>void}) {
  const [loading, setLoading] = useState(false)
  const [data, setData] = useState<any | null>(null)
  const [error, setError] = useState<string | null>(null)

  async function fetchProduct() {
    setLoading(true)
    setError(null)
    try {
      const resp = await getItem(asin)
      setData(resp)
    } catch (err: any) {
      setError(err.message || 'Request failed')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div>
      <h2>Product</h2>
      <div className="searchBar">
        <input value={asin} onChange={(e) => setAsin(e.target.value)} placeholder="ASIN" />
        <button onClick={fetchProduct} disabled={loading || !asin}>Fetch</button>
      </div>

      {error && <div className="error">{error}</div>}

      {data && (
        <div className="product">
          <h3>{data.title}</h3>
          <img src={data.image} alt={data.title} />
          <p>Price: {data.price}</p>
          <a href={data.detailUrl} target="_blank" rel="noreferrer">View on Amazon</a>
          <pre className="raw">{JSON.stringify(data, null, 2)}</pre>
        </div>
      )}
    </div>
  )
}
