import { useEffect, useState } from 'react'
import Login from './pages/Login.jsx'
import Home from './pages/Home.jsx'
import { getMe, logout } from './api/auth.js'

// App은 앱의 최상위 컴포넌트입니다.
// [공부 메모] 로그인한 사용자 정보(user)를 여기서 들고 있어야
// Login, Home 둘 다 그 정보를 쓸 수 있음 → "상태 끌어올리기"라고 부른대
function App() {
  // user: 로그인한 사람 정보. null이면 로그인 안 한 상태
  const [user, setUser] = useState(null)
  // 처음 켰을 때 "세션 살아있나?" 확인하는 동안은 true
  // 이거 없으면 새로고침할 때 로그인 화면이 잠깐 번쩍 보였다가 홈으로 바뀜
  const [isChecking, setIsChecking] = useState(true)

  // [공부 메모] useEffect(함수, [])
  // 두 번째 칸이 빈 배열 [] 이면 화면이 처음 나타날 때 딱 한 번만 실행됨.
  // 새로고침하면 React 상태(user)는 다 날아가지만 쿠키(세션)는 남아있어서
  // 서버한테 "나 누구야?" 물어보면 로그인 상태를 되살릴 수 있음!
  // useEffect 안에 바로 async를 못 붙여서 안에 함수를 하나 만들고 바로 실행함
  useEffect(() => {
    const checkLogin = async () => {
      try {
        const me = await getMe()
        setUser(me)
      } finally {
        setIsChecking(false)
      }
    }
    checkLogin()
  }, [])

  // 로그인 성공하면 Login 화면에서 받은 사용자 정보를 저장
  const handleLogin = (loginUser) => {
    setUser(loginUser)
  }

  // 로그아웃: 서버 세션 지우고 → 화면의 user도 비움 → 로그인 화면으로 돌아감
  const handleLogout = async () => {
    await logout()
    setUser(null)
  }

  if (isChecking) {
    return <p style={{ padding: '32px' }}>로그인 상태 확인 중...</p>
  }

  // [공부 메모] 조건부 렌더링: user가 있으면 Home, 없으면 Login을 보여줌
  if (user) {
    return <Home user={user} onLogout={handleLogout} />
  }

  return <Login onLogin={handleLogin} />

}

export default App
