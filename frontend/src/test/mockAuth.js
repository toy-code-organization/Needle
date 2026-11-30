const TEST_USER = {
    email: 'test@needle.com',
    password: '1234',
}

const wait = (ms) => new Promise((resolve) => setTimeout(resolve, ms))

export async function mockLogin(email, password) {
    await wait(200)

    if (email !== TEST_USER.email || password !== TEST_USER.password) {
        throw new Error('이메일 또는 비밀번호가 올바르지 않습니다.')
    }
    return { name: '테스트 사용자', email, role: 'EMPLOYEE'}
}
