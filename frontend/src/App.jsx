import { Provider } from 'react-redux'
import store from './store'
import UserDashboard from './components/UserDashboard'

function App() {
  return (
    <Provider store={store}>
      <UserDashboard />
    </Provider>
  )
}

export default App
