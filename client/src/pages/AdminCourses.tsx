import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { courseApi, adminApi } from '@/api'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Badge } from '@/components/ui/badge'
import { formatPrice } from '@/lib/utils'
import { Trash2 } from 'lucide-react'

export default function AdminCourses() {
  const queryClient = useQueryClient()

  const { data, isLoading } = useQuery({
    queryKey: ['adminCourses'],
    queryFn: () => courseApi.searchCourses({ publishedOnly: false, size: 100 }),
  })

  const togglePublishMutation = useMutation({
    mutationFn: adminApi.toggleCoursePublish,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['adminCourses'] })
    },
  })

  const deleteMutation = useMutation({
    mutationFn: adminApi.deleteCourse,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['adminCourses'] })
    },
  })

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-8">Course Management</h1>

      {isLoading ? (
        <div>Loading...</div>
      ) : (
        <Card>
          <CardHeader>
            <CardTitle>All Courses</CardTitle>
          </CardHeader>
          <CardContent>
            <div className="overflow-x-auto">
              <table className="w-full">
                <thead>
                  <tr className="border-b">
                    <th className="text-left p-4">Title</th>
                    <th className="text-left p-4">Instructor</th>
                    <th className="text-left p-4">Category</th>
                    <th className="text-left p-4">Price</th>
                    <th className="text-left p-4">Status</th>
                    <th className="text-left p-4">Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {data?.items.map((course) => (
                    <tr key={course.id} className="border-b last:border-0">
                      <td className="p-4">{course.title}</td>
                      <td className="p-4">{course.instructor.name}</td>
                      <td className="p-4">
                        {course.category && (
                          <Badge variant="outline">{course.category}</Badge>
                        )}
                      </td>
                      <td className="p-4">{formatPrice(course.priceCents)}</td>
                      <td className="p-4">
                        <Badge variant={course.isPublished ? 'default' : 'secondary'}>
                          {course.isPublished ? 'Published' : 'Draft'}
                        </Badge>
                      </td>
                      <td className="p-4">
                        <div className="flex gap-2">
                          <Button
                            variant="outline"
                            size="sm"
                            onClick={() => togglePublishMutation.mutate(course.id)}
                            disabled={togglePublishMutation.isPending}
                          >
                            {course.isPublished ? 'Unpublish' : 'Publish'}
                          </Button>
                          <Button
                            variant="destructive"
                            size="sm"
                            onClick={() => {
                              if (confirm('Delete this course? This cannot be undone.')) {
                                deleteMutation.mutate(course.id)
                              }
                            }}
                          >
                            <Trash2 className="h-4 w-4" />
                          </Button>
                        </div>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </CardContent>
        </Card>
      )}
    </div>
  )
}


