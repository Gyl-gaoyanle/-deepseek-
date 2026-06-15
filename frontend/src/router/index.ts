import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/login' },
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/Login.vue'),
    },
    {
      path: '/admin',
      component: () => import('@/layouts/AdminLayout.vue'),
      meta: { role: 'admin' },
      children: [
        { path: '', redirect: '/admin/dashboard' },
        { path: 'dashboard', component: () => import('@/views/admin/Dashboard.vue') },
        { path: 'member', component: () => import('@/views/admin/MemberManage.vue') },
        { path: 'employee', component: () => import('@/views/admin/EmployeeManage.vue') },
        { path: 'equipment', component: () => import('@/views/admin/EquipmentManage.vue') },
        { path: 'course', component: () => import('@/views/admin/CourseManage.vue') },
        { path: 'enrollment', component: () => import('@/views/admin/EnrollmentManage.vue') },
      ],
    },
    {
      path: '/member',
      component: () => import('@/layouts/MemberLayout.vue'),
      meta: { role: 'member' },
      children: [
        { path: '', redirect: '/member/home' },
        { path: 'home', component: () => import('@/views/member/Home.vue') },
        { path: 'profile', component: () => import('@/views/member/Profile.vue') },
        { path: 'course', component: () => import('@/views/member/CourseEnroll.vue') },
        { path: 'chat', component: () => import('@/views/member/Chat.vue') },
      ],
    },
  ],
})

router.beforeEach((to) => {
  const userStore = useUserStore()
  if (to.path === '/login') return true
  const requiredRole = to.matched.find((r) => r.meta.role)?.meta.role as string | undefined
  if (requiredRole && userStore.role !== requiredRole) {
    return '/login'
  }
  return true
})

export default router
