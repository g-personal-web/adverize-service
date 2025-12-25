import axios from 'axios'

const client = axios.create({
  baseURL: process.env.REACT_APP_API_BASE || 'http://localhost:8080/api',
  headers: { 'Content-Type': 'application/json' }
})

export async function search(q: string) {
  const res = await client.get('/search', { params: { q } })
  return res.data
}

export async function getItem(asin: string) {
  const res = await client.get(`/product/${encodeURIComponent(asin)}`)
  return res.data
}
