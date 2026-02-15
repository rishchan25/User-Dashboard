export default function UserTable({ users, onEdit, onDelete }) {
  const formatDate = (dateStr) => {
    if (!dateStr) return '-'
    const d = new Date(dateStr)
    return d.toLocaleString()
  }

  return (
    <div style={styles.wrapper}>
      <table style={styles.table}>
        <thead>
          <tr>
            <th style={styles.th}>Name</th>
            <th style={styles.th}>Email</th>
            <th style={styles.th}>Role</th>
            <th style={styles.th}>Status</th>
            <th style={styles.th}>Created</th>
            <th style={styles.th}>Actions</th>
          </tr>
        </thead>
        <tbody>
          {users.length === 0 ? (
            <tr>
              <td colSpan={6} style={styles.empty}>
                No users found
              </td>
            </tr>
          ) : (
            users.map((user) => (
              <tr key={user.id} style={styles.tr}>
                <td style={styles.td}>{user.name}</td>
                <td style={styles.td}>{user.email}</td>
                <td style={styles.td}>
                  <span style={styles.badge}>{user.role}</span>
                </td>
                <td style={styles.td}>
                  <span
                    style={{
                      ...styles.status,
                      ...(user.status === 'Active'
                        ? styles.statusActive
                        : styles.statusInactive),
                    }}
                  >
                    {user.status}
                  </span>
                </td>
                <td style={styles.td}>{formatDate(user.createdAt)}</td>
                <td style={styles.td}>
                  <button
                    style={styles.editBtn}
                    onClick={() => onEdit(user)}
                    aria-label={`Edit ${user.name}`}
                  >
                    Edit
                  </button>
                  <button
                    style={styles.delBtn}
                    onClick={() => onDelete(user)}
                    aria-label={`Delete ${user.name}`}
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  )
}

const styles = {
  wrapper: {
    overflowX: 'auto',
    borderRadius: 12,
    border: '1px solid #334155',
    background: '#1e293b',
  },
  table: {
    width: '100%',
    borderCollapse: 'collapse',
  },
  th: {
    textAlign: 'left',
    padding: '14px 16px',
    background: '#0f172a',
    color: '#94a3b8',
    fontSize: 12,
    fontWeight: 600,
    textTransform: 'uppercase',
    letterSpacing: '0.5px',
  },
  tr: {
    borderTop: '1px solid #334155',
  },
  td: {
    padding: '14px 16px',
    color: '#e2e8f0',
    fontSize: 14,
  },
  empty: {
    textAlign: 'center',
    padding: 48,
    color: '#64748b',
  },
  badge: {
    padding: '4px 8px',
    background: '#334155',
    borderRadius: 6,
    fontSize: 12,
  },
  status: {
    padding: '4px 10px',
    borderRadius: 20,
    fontSize: 12,
    fontWeight: 500,
  },
  statusActive: {
    background: '#065f46',
    color: '#6ee7b7',
  },
  statusInactive: {
    background: '#422006',
    color: '#fcd34d',
  },
  editBtn: {
    padding: '6px 12px',
    marginRight: 8,
    background: '#334155',
    color: '#e2e8f0',
    border: '1px solid #475569',
    borderRadius: 6,
    cursor: 'pointer',
    fontSize: 13,
  },
  delBtn: {
    padding: '6px 12px',
    background: 'transparent',
    color: '#f87171',
    border: '1px solid #dc2626',
    borderRadius: 6,
    cursor: 'pointer',
    fontSize: 13,
  },
}
