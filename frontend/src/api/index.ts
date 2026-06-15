import request from './request'

export interface ApiResult {
  success: boolean
  message?: string
}

export const adminLogin = (adminAccount: number, adminPassword: string) =>
  request.post('/adminLogin', null, { params: { adminAccount, adminPassword } })

export const memberLogin = (memberAccount: number, memberPassword: string) =>
  request.post('/memberLogin', null, { params: { memberAccount, memberPassword } })

export const logout = () => request.post('/logout')

export const getAdminMain = () => request.get('/toAdminMain')

export const getMemberMain = () => request.get('/toMemberMain')

export const getEmployees = () => request.get('/employee/selEmployee')

export const addEmployee = (data: Record<string, unknown>) =>
  request.post('/employee/addEmployee', null, { params: data })

export const deleteEmployee = (employeeAccount: number) =>
  request.delete('/employee/delEmployee', { params: { employeeAccount } })

export const updateEmployee = (data: Record<string, unknown>) =>
  request.put('/employee/updateEmployee', null, { params: data })

export const getMembers = () => request.get('/member/selMember')

export const addMember = (data: Record<string, unknown>) =>
  request.post('/member/addMember', null, { params: data })

export const deleteMember = (memberAccount: number) =>
  request.delete('/member/delMember', { params: { memberAccount } })

export const updateMember = (data: Record<string, unknown>) =>
  request.put('/member/updateMember', null, { params: data })

export const updateProfile = (data: Record<string, unknown>) =>
  request.put('/member/updateProfile', null, { params: data })

export const getEquipments = () => request.get('/equipment/selEquipment')

export const addEquipment = (data: Record<string, unknown>) =>
  request.post('/equipment/addEquipment', null, { params: data })

export const deleteEquipment = (equipmentId: number) =>
  request.delete('/equipment/delEquipment', { params: { equipmentId } })

export const updateEquipment = (data: Record<string, unknown>) =>
  request.put('/equipment/updateEquipment', null, { params: data })

export const getCourses = () => request.get('/course/selCourse')

export const addCourse = (data: Record<string, unknown>) =>
  request.post('/course/addCourse', null, { params: data })

export const deleteCourse = (courseId: number) =>
  request.delete('/course/delCourse', { params: { courseId } })

export const updateCourse = (data: Record<string, unknown>) =>
  request.put('/course/updateCourse', null, { params: data })

export const getEnrollments = () => request.get('/enrollment/selEnrollment')

export const getMyEnrollments = () => request.get('/enrollment/myEnrollment')

export const enrollCourse = (courseId: number) =>
  request.post('/enrollment/enroll', null, { params: { courseId } })

export const cancelEnrollment = (orderId: number) =>
  request.put('/enrollment/cancelEnrollment', null, { params: { orderId } })

export const chatQuery = (content: string) =>
  request.post('/chat/query', null, { params: { content } })
