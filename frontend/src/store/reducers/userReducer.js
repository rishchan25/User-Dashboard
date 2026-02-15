import {
  FETCH_USERS_REQUEST,
  FETCH_USERS_SUCCESS,
  FETCH_USERS_FAILURE,
  CREATE_USER_REQUEST,
  CREATE_USER_SUCCESS,
  CREATE_USER_FAILURE,
  UPDATE_USER_REQUEST,
  UPDATE_USER_SUCCESS,
  UPDATE_USER_FAILURE,
  DELETE_USER_REQUEST,
  DELETE_USER_SUCCESS,
  DELETE_USER_FAILURE,
  SET_PAGINATION,
  OPEN_FORM,
  CLOSE_FORM,
  OPEN_DELETE_CONFIRM,
  CLOSE_DELETE_CONFIRM,
  CLEAR_ERROR,
} from '../actions/userActions'

const initialState = {
  users: [],
  total: 0,
  limit: 10,
  skip: 0,
  loading: false,
  error: null,
  formOpen: false,
  editingUser: null,
  deleteTarget: null,
  submitting: false,
}

function userReducer(state = initialState, action) {
  switch (action.type) {
    case FETCH_USERS_REQUEST:
      return { ...state, loading: true, error: null }
    case FETCH_USERS_SUCCESS:
      return {
        ...state,
        loading: false,
        users: action.payload.users,
        total: action.payload.total,
        error: null,
      }
    case FETCH_USERS_FAILURE:
      return {
        ...state,
        loading: false,
        error: action.payload.error,
      }

    case CREATE_USER_REQUEST:
    case UPDATE_USER_REQUEST:
      return { ...state, submitting: true, error: null }
    case CREATE_USER_SUCCESS:
    case UPDATE_USER_SUCCESS:
      return { ...state, submitting: false, formOpen: false, editingUser: null }
    case CREATE_USER_FAILURE:
    case UPDATE_USER_FAILURE:
      return {
        ...state,
        submitting: false,
        error: action.payload.error,
      }

    case DELETE_USER_REQUEST:
      return { ...state, error: null }
    case DELETE_USER_SUCCESS:
      return { ...state, deleteTarget: null }
    case DELETE_USER_FAILURE:
      return { ...state, error: action.payload.error }

    case SET_PAGINATION:
      return {
        ...state,
        limit: action.payload.limit,
        skip: action.payload.skip,
      }
    case OPEN_FORM:
      return {
        ...state,
        formOpen: true,
        editingUser: action.payload,
      }
    case CLOSE_FORM:
      return {
        ...state,
        formOpen: false,
        editingUser: null,
      }
    case OPEN_DELETE_CONFIRM:
      return {
        ...state,
        deleteTarget: action.payload,
      }
    case CLOSE_DELETE_CONFIRM:
      return { ...state, deleteTarget: null }
    case CLEAR_ERROR:
      return { ...state, error: null }
    default:
      return state
  }
}

export default userReducer
