import { useQuery } from '@tanstack/react-query'
import { useNavigate } from 'react-router-dom'
import { studentApi } from '@/api'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { formatDate } from '@/lib/utils'
import { BookOpen } from 'lucide-react'

export default function StudentDashboard() {
  const navigate = useNavigate()

  const { data: enrollments, isLoading } = useQuery({
    queryKey: ['enrollments'],
    queryFn: studentApi.getEnrollments,
  })

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-8">My Learning</h1>

      {isLoading ? (
        <div>Loading...</div>
      ) : enrollments && enrollments.length > 0 ? (
        <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
          {enrollments.map((enrollment) => (
            <Card
              key={enrollment.id}
              className="cursor-pointer hover:shadow-lg transition-shadow"
              onClick={() => navigate(`/courses/${enrollment.courseId}`)}
            >
              <div className="h-48 bg-gradient-to-br from-blue-500 to-purple-600 rounded-t-lg flex items-center justify-center">
                {enrollment.courseThumbnailUrl ? (
                  <img
                    src={enrollment.courseThumbnailUrl}
                    alt={enrollment.courseTitle}
                    className="w-full h-full object-cover rounded-t-lg"
                  />
                ) : (
                  <BookOpen className="h-16 w-16 text-white" />
                )}
              </div>
              <CardHeader>
                <CardTitle className="line-clamp-2">{enrollment.courseTitle}</CardTitle>
                <p className="text-sm text-muted-foreground">
                  Enrolled {formatDate(enrollment.enrolledAt)}
                </p>
              </CardHeader>
              <CardContent>
                <Button
                  className="w-full"
                  onClick={(e) => {
                    e.stopPropagation()
                    navigate(`/courses/${enrollment.courseId}`)
                  }}
                >
                  Continue Learning
                </Button>
              </CardContent>
            </Card>
          ))}
        </div>
      ) : (
        <Card>
          <CardContent className="p-12 text-center">
            <BookOpen className="h-16 w-16 mx-auto mb-4 text-muted-foreground" />
            <h3 className="text-xl font-semibold mb-2">No courses yet</h3>
            <p className="text-muted-foreground mb-4">
              Start learning by enrolling in a course
            </p>
            <Button onClick={() => navigate('/courses')}>Browse Courses</Button>
          </CardContent>
        </Card>
      )}
    </div>
  )
}


