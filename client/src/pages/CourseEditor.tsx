import { useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { courseApi, lessonApi } from '@/api'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Label } from '@/components/ui/label'
import {
  Dialog,
  DialogContent,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from '@/components/ui/dialog'
import { ArrowLeft, Plus, Edit, Trash2 } from 'lucide-react'

export default function CourseEditor() {
  const { id } = useParams<{ id: string }>()
  const navigate = useNavigate()
  const queryClient = useQueryClient()
  const [isLessonDialogOpen, setIsLessonDialogOpen] = useState(false)
  const [lessonTitle, setLessonTitle] = useState('')
  const [lessonContent, setLessonContent] = useState('')
  const [lessonVideoUrl, setLessonVideoUrl] = useState('')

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

  const updateCourseMutation = useMutation({
    mutationFn: (data: { isPublished: boolean }) =>
      courseApi.updateCourse(id!, data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['course', id] })
      queryClient.invalidateQueries({ queryKey: ['instructorCourses'] })
    },
  })

  const createLessonMutation = useMutation({
    mutationFn: (data: any) => lessonApi.createLesson(id!, data),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['lessons', id] })
      setIsLessonDialogOpen(false)
      setLessonTitle('')
      setLessonContent('')
      setLessonVideoUrl('')
    },
  })

  const deleteLessonMutation = useMutation({
    mutationFn: lessonApi.deleteLesson,
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['lessons', id] })
    },
  })

  const handleCreateLesson = (e: React.FormEvent) => {
    e.preventDefault()
    createLessonMutation.mutate({
      title: lessonTitle,
      content: lessonContent,
      videoUrl: lessonVideoUrl,
    })
  }

  const togglePublish = () => {
    if (course) {
      updateCourseMutation.mutate({ isPublished: !course.isPublished })
    }
  }

  if (!course) return <div>Loading...</div>

  return (
    <div className="container mx-auto px-4 py-8">
      <Button
        variant="ghost"
        className="mb-4"
        onClick={() => navigate('/instructor')}
      >
        <ArrowLeft className="mr-2 h-4 w-4" />
        Back to Dashboard
      </Button>

      <div className="flex items-center justify-between mb-8">
        <div>
          <h1 className="text-3xl font-bold">{course.title}</h1>
          <p className="text-muted-foreground">{course.category}</p>
        </div>
        <Button
          onClick={togglePublish}
          variant={course.isPublished ? 'outline' : 'default'}
          disabled={updateCourseMutation.isPending}
        >
          {course.isPublished ? 'Unpublish' : 'Publish'} Course
        </Button>
      </div>

      <div className="mb-8">
        <div className="flex items-center justify-between mb-4">
          <h2 className="text-2xl font-bold">Lessons</h2>
          <Dialog open={isLessonDialogOpen} onOpenChange={setIsLessonDialogOpen}>
            <DialogTrigger asChild>
              <Button>
                <Plus className="mr-2 h-4 w-4" />
                Add Lesson
              </Button>
            </DialogTrigger>
            <DialogContent>
              <DialogHeader>
                <DialogTitle>Create New Lesson</DialogTitle>
              </DialogHeader>
              <form onSubmit={handleCreateLesson} className="space-y-4">
                <div className="space-y-2">
                  <Label htmlFor="lessonTitle">Title</Label>
                  <Input
                    id="lessonTitle"
                    value={lessonTitle}
                    onChange={(e) => setLessonTitle(e.target.value)}
                    required
                  />
                </div>
                <div className="space-y-2">
                  <Label htmlFor="lessonVideoUrl">Video URL (YouTube/Vimeo)</Label>
                  <Input
                    id="lessonVideoUrl"
                    value={lessonVideoUrl}
                    onChange={(e) => setLessonVideoUrl(e.target.value)}
                    placeholder="https://www.youtube.com/embed/..."
                  />
                </div>
                <div className="space-y-2">
                  <Label htmlFor="lessonContent">Content (Markdown)</Label>
                  <textarea
                    id="lessonContent"
                    className="w-full min-h-[150px] rounded-md border border-input bg-background px-3 py-2 text-sm"
                    value={lessonContent}
                    onChange={(e) => setLessonContent(e.target.value)}
                  />
                </div>
                <Button
                  type="submit"
                  className="w-full"
                  disabled={createLessonMutation.isPending}
                >
                  {createLessonMutation.isPending ? 'Creating...' : 'Create Lesson'}
                </Button>
              </form>
            </DialogContent>
          </Dialog>
        </div>

        <div className="space-y-2">
          {lessons?.map((lesson, index) => (
            <Card key={lesson.id}>
              <CardHeader className="p-4">
                <div className="flex items-center justify-between">
                  <div className="flex items-center gap-3">
                    <span className="text-muted-foreground">{index + 1}.</span>
                    <CardTitle className="text-base">{lesson.title}</CardTitle>
                  </div>
                  <div className="flex gap-2">
                    <Button
                      variant="ghost"
                      size="icon"
                      onClick={() => navigate(`/lesson/${lesson.id}`)}
                    >
                      <Edit className="h-4 w-4" />
                    </Button>
                    <Button
                      variant="ghost"
                      size="icon"
                      onClick={() => {
                        if (confirm('Delete this lesson?')) {
                          deleteLessonMutation.mutate(lesson.id)
                        }
                      }}
                    >
                      <Trash2 className="h-4 w-4" />
                    </Button>
                  </div>
                </div>
              </CardHeader>
            </Card>
          ))}
        </div>
      </div>
    </div>
  )
}


