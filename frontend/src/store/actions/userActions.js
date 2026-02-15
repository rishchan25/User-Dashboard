// Fetch users
export const FETCH_USERS_REQUEST = 'FETCH_USERS_REQUEST'
export const FETCH_USERS_SUCCESS = 'FETCH_USERS_SUCCESS'
export const FETCH_USERS_FAILURE = 'FETCH_USERS_FAILURE'

export const fetchUsersRequest = (limit = 10, skip = 0) => ({
  type: FETCH_USERS_REQUEST,
  payload: { limit, skip },
})

export const fetchUsersSuccess = (users, total) => ({
  type: FETCH_USERS_SUCCESS,
  payload: { users, total },
})

export const fetchUsersFailure = (error) => ({
  type: FETCH_USERS_FAILURE,
  payload: { error },
})

// Create user
export const CREATE_USER_REQUEST = 'CREATE_USER_REQUEST'
export const CREATE_USER_SUCCESS = 'CREATE_USER_SUCCESS'
export const CREATE_USER_FAILURE = 'CREATE_USER_FAILURE'

export const createUserRequest = (user) => ({
  type: CREATE_USER_REQUEST,
  payload: user,
})

export const createUserSuccess = () => ({ type: CREATE_USER_SUCCESS })
export const createUserFailure = (error) => ({
  type: CREATE_USER_FAILURE,
  payload: { error },
})

// Update user
export const UPDATE_USER_REQUEST = 'UPDATE_USER_REQUEST'
export const UPDATE_USER_SUCCESS = 'UPDATE_USER_SUCCESS'
export const UPDATE_USER_FAILURE = 'UPDATE_USER_FAILURE'

export const updateUserRequest = (id, user) => ({
  type: UPDATE_USER_REQUEST,
  payload: { id, user },
})

export const updateUserSuccess = () => ({ type: UPDATE_USER_SUCCESS })
export const updateUserFailure = (error) => ({
  type: UPDATE_USER_FAILURE,
  payload: { error },
})

// Delete user
export const DELETE_USER_REQUEST = 'DELETE_USER_REQUEST'
export const DELETE_USER_SUCCESS = 'DELETE_USER_SUCCESS'
export const DELETE_USER_FAILURE = 'DELETE_USER_FAILURE'

export const deleteUserRequest = (id) => ({
  type: DELETE_USER_REQUEST,
  payload: { id },
})

export const deleteUserSuccess = () => ({ type: DELETE_USER_SUCCESS })
export const deleteUserFailure = (error) => ({
  type: DELETE_USER_FAILURE,
  payload: { error },
})

// UI state
export const SET_PAGINATION = 'SET_PAGINATION'
export const OPEN_FORM = 'OPEN_FORM'
export const CLOSE_FORM = 'CLOSE_FORM'
export const SET_EDITING_USER = 'SET_EDITING_USER'
export const OPEN_DELETE_CONFIRM = 'OPEN_DELETE_CONFIRM'
export const CLOSE_DELETE_CONFIRM = 'CLOSE_DELETE_CONFIRM'
export const CLEAR_ERROR = 'CLEAR_ERROR'

export const setPagination = (limit, skip) => ({
  type: SET_PAGINATION,
  payload: { limit, skip },
})

export const openForm = (user = null) => ({
  type: OPEN_FORM,
  payload: user,
})

export const closeForm = () => ({ type: CLOSE_FORM })

export const setEditingUser = (user) => ({
  type: SET_EDITING_USER,
  payload: user,
})

export const openDeleteConfirm = (user) => ({
  type: OPEN_DELETE_CONFIRM,
  payload: user,
})

export const closeDeleteConfirm = () => ({ type: CLOSE_DELETE_CONFIRM })

export const clearError = () => ({ type: CLEAR_ERROR })
