import { defineStore } from 'pinia'
import { ref } from 'vue'

export type UserRole = 'admin' | 'member' | ''

export const useUserStore = defineStore('user', () => {
  const role = ref<UserRole>((localStorage.getItem('role') as UserRole) || '')
  const displayName = ref(localStorage.getItem('displayName') || '')

  function setUser(userRole: UserRole, name: string) {
    role.value = userRole
    displayName.value = name
    localStorage.setItem('role', userRole)
    localStorage.setItem('displayName', name)
  }

  function clearUser() {
    role.value = ''
    displayName.value = ''
    localStorage.removeItem('role')
    localStorage.removeItem('displayName')
  }

  return { role, displayName, setUser, clearUser }
})
