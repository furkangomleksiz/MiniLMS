import apiClient from './client'
import type {
  AuthResponse,
  RegisterRequest,
  LoginRequest,
  User,
  CourseListItem,
  CourseDetail,
  CreateCourseRequest,
  UpdateCourseRequest,
  LessonItem,
  LessonDetail,
  CreateLessonRequest,
  UpdateLessonRequest,
  Comment,
  CreateCommentRequest,
  EnrollmentSummary,
  ProgressSummary,
  ProgressUpdate,
  PageResponse,
  Role,
} from '@/types'

// Auth API
export const authApi = {
  register: (data: RegisterRequest) =>
    apiClient.post<AuthResponse>('/auth/register', data).then((r) => r.data),
  
  login: (data: LoginRequest) =>
    apiClient.post<AuthResponse>('/auth/login', data).then((r) => r.data),
  
  getMe: () =>
    apiClient.get<User>('/auth/me').then((r) => r.data),
}

// Helper to remove null/undefined values
const cleanParams = <T extends Record<string, any>>(params?: T): Record<string, any> => {
  if (!params) return {}
  return Object.fromEntries(
    Object.entries(params).filter(([_, value]) => value !== null && value !== undefined && value !== '')
  )
}

// Course API
export const courseApi = {
  searchCourses: (params?: {
    search?: string
    category?: string
    instructorId?: string
    publishedOnly?: boolean
    page?: number
    size?: number
    sort?: string
    direction?: string
  }) =>
    apiClient
      .get<PageResponse<CourseListItem>>('/courses', { params: cleanParams(params) })
      .then((r) => r.data),
  
  getCourseDetail: (id: string) =>
    apiClient.get<CourseDetail>(`/courses/${id}`).then((r) => r.data),
  
  getInstructorCourses: () =>
    apiClient.get<CourseListItem[]>('/instructor/courses').then((r) => r.data),
  
  createCourse: (data: CreateCourseRequest) =>
    apiClient.post<CourseDetail>('/instructor/courses', data).then((r) => r.data),
  
  updateCourse: (id: string, data: UpdateCourseRequest) =>
    apiClient.put<CourseDetail>(`/instructor/courses/${id}`, data).then((r) => r.data),
  
  deleteCourse: (id: string) =>
    apiClient.delete(`/instructor/courses/${id}`).then((r) => r.data),
}

// Lesson API
export const lessonApi = {
  getCourseLessons: (courseId: string) =>
    apiClient.get<LessonItem[]>(`/courses/${courseId}/lessons`).then((r) => r.data),
  
  getLessonDetail: (id: string) =>
    apiClient.get<LessonDetail>(`/lessons/${id}`).then((r) => r.data),
  
  createLesson: (courseId: string, data: CreateLessonRequest) =>
    apiClient
      .post<LessonDetail>(`/instructor/courses/${courseId}/lessons`, data)
      .then((r) => r.data),
  
  updateLesson: (lessonId: string, data: UpdateLessonRequest) =>
    apiClient
      .put<LessonDetail>(`/instructor/lessons/${lessonId}`, data)
      .then((r) => r.data),
  
  deleteLesson: (lessonId: string) =>
    apiClient.delete(`/instructor/lessons/${lessonId}`).then((r) => r.data),
}

// Comment API
export const commentApi = {
  getLessonComments: (lessonId: string) =>
    apiClient.get<Comment[]>(`/lessons/${lessonId}/comments`).then((r) => r.data),
  
  createComment: (lessonId: string, data: CreateCommentRequest) =>
    apiClient
      .post<Comment>(`/lessons/${lessonId}/comments`, data)
      .then((r) => r.data),
}

// Student API
export const studentApi = {
  enrollInCourse: (courseId: string) =>
    apiClient
      .post<EnrollmentSummary>(`/student/courses/${courseId}/enroll`)
      .then((r) => r.data),
  
  getEnrollments: () =>
    apiClient.get<EnrollmentSummary[]>('/student/enrollments').then((r) => r.data),
  
  getCourseProgress: (courseId: string) =>
    apiClient
      .get<ProgressSummary[]>(`/student/courses/${courseId}/progress`)
      .then((r) => r.data),
  
  updateLessonProgress: (lessonId: string, data: ProgressUpdate) =>
    apiClient
      .patch<ProgressSummary>(`/student/lessons/${lessonId}/progress`, data)
      .then((r) => r.data),
}

// Admin API
export const adminApi = {
  getAllUsers: () =>
    apiClient.get<User[]>('/admin/users').then((r) => r.data),
  
  changeUserRole: (userId: string, role: Role) =>
    apiClient
      .patch<User>(`/admin/users/${userId}/role`, { role })
      .then((r) => r.data),
  
  toggleCoursePublish: (courseId: string) =>
    apiClient
      .patch<CourseDetail>(`/admin/courses/${courseId}/publish`)
      .then((r) => r.data),
  
  deleteCourse: (courseId: string) =>
    apiClient.delete(`/admin/courses/${courseId}`).then((r) => r.data),
}


