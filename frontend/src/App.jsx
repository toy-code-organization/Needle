import { Routes, Route, Navigate } from 'react-router-dom'
import Home from './pages/Home.jsx'
import Signup from './pages/Signup.jsx'
import Login from './pages/Login.jsx'
import Documents from './pages/Documents.jsx'
import DocumentUpload from './pages/DocumentUpload.jsx'
import ProtectedRoute from './components/ProtectedRoute.jsx'
import Layout from './components/Layout.jsx'

function App() {
  return (
    <Routes>
      {/* 로그인 없이 접근 가능 */}
      <Route path="/login" element={<Login />} />
      <Route path="/signup" element={<Signup />} />

      {/* 로그인해야 접근 가능: Layout(헤더) 안에 표시됨 */}
      <Route
        element={
          <ProtectedRoute>
            <Layout />
          </ProtectedRoute>
        }
      >
        <Route path="/" element={<Home />} />
        <Route path="/documents" element={<Documents />} />
        {/* TODO: 다음 작업(역할 가드)에서 매니저·관리자만 들어오게 막기 */}
        <Route path="/documents/new" element={<DocumentUpload />} />
      </Route>

      {/* 없는 주소는 홈 */}
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  )
}

export default App
