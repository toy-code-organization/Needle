import { mockLogin } from '../test/mockAuth.js'

export async function login(email, password) {
    return mockLogin(email, password)
}