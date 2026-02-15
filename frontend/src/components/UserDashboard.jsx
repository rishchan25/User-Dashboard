import { useEffect } from 'react'
import { useDispatch, useSelector } from 'react-redux'
import {
  fetchUsersRequest,
  setPagination,
  openForm,
  closeForm,
  openDeleteConfirm,
  closeDeleteConfirm,
  createUserRequest,
  updateUserRequest,
  deleteUserRequest,
  clearError,
} from '../store/actions/userActions'
import UserTable from './UserTable'
import UserForm from './UserForm'
import DeleteConfirm from './DeleteConfirm'

export default function UserDashboard() {
  const dispatch = useDispatch()
  const {
    users,
    total,
    limit,
    skip,
    loading,
    error,
    formOpen,
    editingUser,
    deleteTarget,
    submitting,
  } = useSelector((state) => state.users)

  useEffect(() => {
    dispatch(fetchUsersRequest(limit, skip))
  }, [dispatch, limit, skip])

  const totalPages = Math.ceil(total / limit)
  const currentPage = skip / limit

  const handleCreate = () => {
    dispatch(openForm(null))
  }

  const handleEdit = (user) => {
    dispatch(openForm(user))
  }

  const handleFormSubmit = (userData) => {
    if (editingUser) {
      dispatch(updateUserRequest(editingUser.id, userData))
    } else {
      dispatch(createUserRequest(userData))
    }
  }

  const handleDeleteConfirm = () => {
    if (deleteTarget) {
      dispatch(deleteUserRequest(deleteTarget.id))
    }
  }

  return (
    <div style={styles.container}>
      <header style={styles.header}>
        <h1 style={styles.title}>User Dashboard</h1>
        <button style={styles.addBtn} onClick={handleCreate}>
          + Add User
        </button>
      </header>

      {error && (
        <div style={styles.error} role="alert">
          {error}
          <button
            style={styles.dismissBtn}
            onClick={() => dispatch(clearError())}
            aria-label="Dismiss error"
          >
            ×
          </button>
        </div>
      )}

      <div style={styles.toolbar}>
        <div style={styles.pagination}>
          <button
            style={styles.pageBtn}
            disabled={currentPage <= 0 || loading}
            onClick={() => dispatch(setPagination(limit, Math.max(0, skip - limit)))}
          >
            ← Prev
          </button>
          <span style={styles.pageInfo}>
            Page {currentPage + 1} of {totalPages || 1} ({total} users)
          </span>
          <button
            style={styles.pageBtn}
            disabled={currentPage >= totalPages - 1 || loading}
            onClick={() => dispatch(setPagination(limit, skip + limit))}
          >
            Next →
          </button>
        </div>
        <label style={styles.limitLabel}>
          Per page:{' '}
          <select
            value={limit}
            onChange={(e) => {
              dispatch(setPagination(Number(e.target.value), 0))
            }}
            style={styles.select}
          >
            {[5, 10, 20, 50].map((n) => (
              <option key={n} value={n}>
                {n}
              </option>
            ))}
          </select>
        </label>
      </div>

      {loading ? (
        <div style={styles.loading}>Loading...</div>
      ) : (
        <UserTable
          users={users}
          onEdit={handleEdit}
          onDelete={(user) => dispatch(openDeleteConfirm(user))}
        />
      )}

      {formOpen && (
        <UserForm
          user={editingUser}
          onSubmit={handleFormSubmit}
          onCancel={() => dispatch(closeForm())}
          submitting={submitting}
          error={error}
        />
      )}

      {deleteTarget && (
        <DeleteConfirm
          user={deleteTarget}
          onConfirm={handleDeleteConfirm}
          onCancel={() => dispatch(closeDeleteConfirm())}
        />
      )}
    </div>
  )
}

const styles = {
  container: {
    maxWidth: 1100,
    margin: '0 auto',
    padding: 24,
  },
  header: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 24,
  },
  title: {
    fontSize: 28,
    fontWeight: 700,
    margin: 0,
    color: '#f8fafc',
  },
  addBtn: {
    padding: '10px 20px',
    background: '#22c55e',
    color: 'white',
    border: 'none',
    borderRadius: 8,
    fontWeight: 600,
    cursor: 'pointer',
  },
  toolbar: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 16,
    flexWrap: 'wrap',
    gap: 12,
  },
  pagination: {
    display: 'flex',
    alignItems: 'center',
    gap: 12,
  },
  pageBtn: {
    padding: '6px 12px',
    background: '#334155',
    color: '#e2e8f0',
    border: '1px solid #475569',
    borderRadius: 6,
    cursor: 'pointer',
  },
  pageInfo: {
    color: '#94a3b8',
    fontSize: 14,
  },
  limitLabel: {
    color: '#94a3b8',
    fontSize: 14,
  },
  select: {
    marginLeft: 6,
    padding: '4px 8px',
    background: '#1e293b',
    color: '#e2e8f0',
    border: '1px solid #475569',
    borderRadius: 6,
    cursor: 'pointer',
  },
  error: {
    padding: 12,
    background: '#7f1d1d',
    color: '#fecaca',
    borderRadius: 8,
    marginBottom: 16,
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
  },
  dismissBtn: {
    background: 'none',
    border: 'none',
    color: '#fecaca',
    fontSize: 20,
    cursor: 'pointer',
  },
  loading: {
    textAlign: 'center',
    padding: 48,
    color: '#94a3b8',
  },
}
