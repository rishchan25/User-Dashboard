const API_BASE = '/api'

async function handleResponse(res) {
  if (!res.ok) {
    const err = new Error(res.statusText || 'Request failed')
    err.status = res.status
    throw err
  }
  if (res.status === 204) return null
  return res.json()
}

export async function fetchUsers(limit = 10, skip = 0) {
  const res = await fetch(`${API_BASE}/users?limit=${limit}&skip=${skip}`)
  return handleResponse(res)
}

export async function createUser(user) {
  const res = await fetch(`${API_BASE}/users`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(user),
  })
  return handleResponse(res)
}

export async function updateUser(id, user) {
  const res = await fetch(`${API_BASE}/users/${id}`, {
    method: 'PUT',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(user),
  })
  return handleResponse(res)
}

export async function deleteUser(id) {
  const res = await fetch(`${API_BASE}/users/${id}`, { method: 'DELETE' })
  return handleResponse(res)
}
