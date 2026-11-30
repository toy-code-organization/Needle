import { Routes, Route } from 'react-router-dom'
import Home from './pages/Home.jsx'
import Login from './pages/Login.jsx'

// App은 앱의 최상위 컴포넌트입니다.
// 라우터(react-router)를 붙이면 여기서 페이지에 맞는 주소(path)를 보여주게 됨.
function App() {
  return (
    <Routes>
      <Route path="/" element={<Home />} />
      <Route path="/login" element={<Login />} />
    </Routes>
  )
}

export default App
