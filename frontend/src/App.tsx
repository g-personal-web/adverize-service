import React, { useState } from 'react'
import Search from './pages/Search'
import Product from './pages/Product'

export default function App() {
  const [view, setView] = useState<'search' | 'product'>('search')
  const [asin, setAsin] = useState('')

  return (
    <div className="container">
      <header>
        <h1>Advertize</h1>
        <nav>
          <button onClick={() => setView('search')}>Search</button>
          <button onClick={() => setView('product')}>Product</button>
        </nav>
      </header>

      <main>
        {view === 'search' ? <Search /> : <Product asin={asin} setAsin={setAsin} />}
      </main>

      <footer>
        <small>Backend: http://localhost:8080</small>
      </footer>
    </div>
  )
}
