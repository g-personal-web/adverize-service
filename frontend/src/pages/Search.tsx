import React, { useState } from 'react'
import { search } from '../api'

export default function Search() {
  const [q, setQ] = useState('')
  const [loading, setLoading] = useState(false)
  const [results, setResults] = useState<any[]>([])
  const [error, setError] = useState<string | null>(null)

  async function doSearch() {
    setLoading(true)
    setError(null)
    try {
      const data = await search(q)
      setResults(data.results || [])
    } catch (err: any) {
      setError(err.message || 'Request failed')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div>
      <h2>Search</h2>
      <div className="searchBar">
        <input value={q} onChange={(e) => setQ(e.target.value)} placeholder="Search query" />
        <button onClick={doSearch} disabled={loading || !q}>Search</button>
      </div>

      {error && <div className="error">{error}</div>}

      <ul className="results">
        {results.map((r, i) => (
          <li key={i} className="result">
            <img src={r.image} alt={r.title} />
            <div>
              <div className="title">{r.title}</div>
              <div className="price">{r.price}</div>
              <a href={r.detailUrl} target="_blank" rel="noreferrer">View on Amazon</a>
            </div>
          </li>
        ))}
      </ul>
    </div>
  )
}
