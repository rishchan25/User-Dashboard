import { call, put, takeLatest, select } from 'redux-saga/effects'
import * as api from '../../api/users'
import {
  FETCH_USERS_REQUEST,
  CREATE_USER_REQUEST,
  UPDATE_USER_REQUEST,
  DELETE_USER_REQUEST,
  fetchUsersRequest,
  fetchUsersSuccess,
  fetchUsersFailure,
  createUserSuccess,
  createUserFailure,
  updateUserSuccess,
  updateUserFailure,
  deleteUserSuccess,
  deleteUserFailure,
} from '../actions/userActions'

const getLimit = (state) => state.users.limit
const getSkip = (state) => state.users.skip

function* fetchUsersSaga(action) {
  try {
    const { limit, skip } = action.payload
    const data = yield call(api.fetchUsers, limit, skip)
    yield put(fetchUsersSuccess(data.users, data.total))
  } catch (err) {
    yield put(fetchUsersFailure(err.message || 'Failed to load users'))
  }
}

function* createUserSaga(action) {
  try {
    yield call(api.createUser, action.payload)
    yield put(createUserSuccess())
    const limit = yield select(getLimit)
    const skip = yield select(getSkip)
    yield put(fetchUsersRequest(limit, skip))
  } catch (err) {
    yield put(createUserFailure(err.message || 'Failed to create user'))
  }
}

function* updateUserSaga(action) {
  try {
    const { id, user } = action.payload
    yield call(api.updateUser, id, user)
    yield put(updateUserSuccess())
    const limit = yield select(getLimit)
    const skip = yield select(getSkip)
    yield put(fetchUsersRequest(limit, skip))
  } catch (err) {
    yield put(updateUserFailure(err.message || 'Failed to update user'))
  }
}

function* deleteUserSaga(action) {
  try {
    const { id } = action.payload
    yield call(api.deleteUser, id)
    yield put(deleteUserSuccess())
    const limit = yield select(getLimit)
    const skip = yield select(getSkip)
    yield put(fetchUsersRequest(limit, skip))
  } catch (err) {
    yield put(deleteUserFailure(err.message || 'Failed to delete user'))
  }
}

export default function* userSaga() {
  yield takeLatest(FETCH_USERS_REQUEST, fetchUsersSaga)
  yield takeLatest(CREATE_USER_REQUEST, createUserSaga)
  yield takeLatest(UPDATE_USER_REQUEST, updateUserSaga)
  yield takeLatest(DELETE_USER_REQUEST, deleteUserSaga)
}
