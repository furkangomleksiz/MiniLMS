export type Role = 'ADMIN' | 'INSTRUCTOR' | 'STUDENT'

export interface User {
  id: string
  name: string
  email: string
  role: Role
}

export interface AuthResponse {
  token: string
  user: User
}

export interface RegisterRequest {
  name: string
  email: string
  password: string
  role?: Role
}

export interface LoginRequest {
  email: string
  password: string
}

export interface CourseListItem {
  id: string
  title: string
  slug: string
  category: string
  priceCents: number
  thumbnailUrl: string | null
  instructor: {
    id: string
    name: string
  }
  isPublished: boolean
  createdAt: string
}

export interface CourseDetail extends CourseListItem {
  description: string
  lessonsCount: number
  enrolledCount: number
}

export interface CreateCourseRequest {
  title: string
  description?: string
  category?: string
  priceCents: number
  thumbnailUrl?: string
  isPublished?: boolean
}

export interface UpdateCourseRequest {
  title?: string
  description?: string
  category?: string
  priceCents?: number
  thumbnailUrl?: string
  isPublished?: boolean
}

export interface LessonItem {
  id: string
  title: string
  durationSeconds: number | null
  sortOrder: number
  videoUrl: string | null
}

export interface LessonDetail {
  id: string
  courseId: string
  title: string
  content: string | null
  videoUrl: string | null
  filePath: string | null
  durationSeconds: number | null
  sortOrder: number
}

export interface CreateLessonRequest {
  title: string
  content?: string
  videoUrl?: string
  durationSeconds?: number
  sortOrder?: number
}

export interface UpdateLessonRequest {
  title?: string
  content?: string
  videoUrl?: string
  durationSeconds?: number
  sortOrder?: number
}

export interface Comment {
  id: string
  user: {
    id: string
    name: string
    role: Role
  }
  content: string
  createdAt: string
}

export interface CreateCommentRequest {
  content: string
}

export interface EnrollmentSummary {
  id: string
  courseId: string
  courseTitle: string
  courseSlug: string
  courseThumbnailUrl: string | null
  enrolledAt: string
}

export interface ProgressSummary {
  lessonId: string
  lessonTitle: string
  sortOrder: number
  completed: boolean
  completedAt: string | null
}

export interface ProgressUpdate {
  completed: boolean
}

export interface PageResponse<T> {
  items: T[]
  total: number
  page: number
  size: number
  pages: number
}


