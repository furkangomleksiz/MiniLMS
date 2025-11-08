import { useParams, useNavigate } from 'react-router-dom'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { courseApi, lessonApi, studentApi } from '@/api'
import { useAuthStore } from '@/store/authStore'
import { Button } from '@/components/ui/button'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Badge } from '@/components/ui/badge'
import { formatPrice } from '@/lib/utils'
import { BookOpen, Clock, Users } from 'lucide-react'

export default function CourseDetail() {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const queryClient = useQueryClient()
  const user = useAuthStore((state) => state.user)
  const isAuthenticated = useAuthStore((state) => state.isAuthenticated())

  const { data: course } = useQuery({
    queryKey: ['course', id],
    queryFn: () => courseApi.getCourseDetail(id!),
    enabled: !!id,
  })

  const { data: lessons } = useQuery({
    queryKey: ['lessons', id],
    queryFn: () => lessonApi.getCourseLessons(id!),
    enabled: !!id,
  })

  const { data: enrollments } = useQuery({
    queryKey: ['enrollments'],
    queryFn: studentApi.getEnrollments,
    enabled: isAuthenticated && user?.role === 'STUDENT',
  })

  const enrollMutation = useMutation({
    mutationFn: studentApi.enrollInCourse,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['enrollments'] })
    },
  })

  const isEnrolled = enrollments?.some((e) => e.courseId === id)

  const handleEnroll = () => {
    if (!isAuthenticated) {
      navigate('/login')
      return
    }
    if (id) {
      enrollMutation.mutate(id)
    }
  }

  if (!course) return <div>Loading...</div>

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="grid md:grid-cols-3 gap-8">
        <div className="md:col-span-2">
          <div className="mb-6">
            <div className="flex items-center gap-2 mb-2">
              <h1 className="text-4xl font-bold">{course.title}</h1>
              {course.isPublished && <Badge>Published</Badge>}
            </div>
            <p className="text-lg text-muted-foreground mb-4">
              by {course.instructor.name}
            </p>
            {course.description && (
              <p className="text-muted-foreground">{course.description}</p>
            )}
          </div>

          <div className="flex gap-6 mb-8">
            <div className="flex items-center gap-2">
              <BookOpen className="h-5 w-5 text-muted-foreground" />
              <span>{course.lessonsCount} lessons</span>
            </div>
            <div className="flex items-center gap-2">
              <Users className="h-5 w-5 text-muted-foreground" />
              <span>{course.enrolledCount} students</span>
            </div>
          </div>

          <div>
            <h2 className="text-2xl font-bold mb-4">Course Content</h2>
            <div className="space-y-2">
              {lessons?.map((lesson, index) => (
                <Card
                  key={lesson.id}
                  className="cursor-pointer hover:shadow-md transition-shadow"
                  onClick={() => navigate(`/lesson/${lesson.id}`)}
                >
                  <CardHeader className="p-4">
                    <div className="flex items-center justify-between">
                      <div className="flex items-center gap-3">
                        <span className="text-muted-foreground">{index + 1}.</span>
                        <CardTitle className="text-base">{lesson.title}</CardTitle>
                      </div>
                      {lesson.durationSeconds && (
                        <div className="flex items-center gap-1 text-sm text-muted-foreground">
                          <Clock className="h-4 w-4" />
                          {Math.floor(lesson.durationSeconds / 60)}m
                        </div>
                      )}
                    </div>
                  </CardHeader>
                </Card>
              ))}
            </div>
          </div>
        </div>

        <div>
          <Card className="sticky top-4">
            <CardContent className="p-6">
              <div className="text-center mb-6">
                <div className="text-4xl font-bold mb-2">
                  {formatPrice(course.priceCents)}
                </div>
                {course.category && (
                  <Badge variant="outline">{course.category}</Badge>
                )}
              </div>

              {user?.role === 'STUDENT' && (
                <>
                  {isEnrolled ? (
                    <Button className="w-full" onClick={() => navigate(`/lesson/${lessons?.[0]?.id}`)}>
                      Continue Learning
                    </Button>
                  ) : (
                    <Button
                      className="w-full"
                      onClick={handleEnroll}
                      disabled={enrollMutation.isPending}
                    >
                      {enrollMutation.isPending ? 'Enrolling...' : 'Enroll Now'}
                    </Button>
                  )}
                </>
              )}

              {!isAuthenticated && (
                <Button className="w-full" onClick={() => navigate('/login')}>
                  Login to Enroll
                </Button>
              )}
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  )
}


