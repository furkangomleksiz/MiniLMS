import { useParams } from 'react-router-dom'
import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query'
import { lessonApi, commentApi, studentApi } from '@/api'
import { useAuthStore } from '@/store/authStore'
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card'
import { Button } from '@/components/ui/button'
import { Input } from '@/components/ui/input'
import { Badge } from '@/components/ui/badge'
import ReactMarkdown from 'react-markdown'
import { useState } from 'react'
import { CheckCircle2, Circle } from 'lucide-react'
import { formatDate } from '@/lib/utils'

export default function LessonView() {
  const { id } = useParams<{ id: string }>()
  const queryClient = useQueryClient()
  const user = useAuthStore((state) => state.user)
  const [commentText, setCommentText] = useState('')

  const { data: lesson } = useQuery({
    queryKey: ['lesson', id],
    queryFn: () => lessonApi.getLessonDetail(id!),
    enabled: !!id,
  })

  const { data: comments } = useQuery({
    queryKey: ['comments', id],
    queryFn: () => commentApi.getLessonComments(id!),
    enabled: !!id,
  })

  const { data: progress } = useQuery({
    queryKey: ['progress', lesson?.courseId],
    queryFn: () => studentApi.getCourseProgress(lesson!.courseId),
    enabled: !!lesson?.courseId && user?.role === 'STUDENT',
  })

  const commentMutation = useMutation({
    mutationFn: (content: string) => commentApi.createComment(id!, { content }),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['comments', id] })
      setCommentText('')
    },
  })

  const progressMutation = useMutation({
    mutationFn: (completed: boolean) =>
      studentApi.updateLessonProgress(id!, { completed }),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['progress', lesson?.courseId] })
    },
  })

  const currentProgress = progress?.find((p) => p.lessonId === id)

  const handleSubmitComment = (e: React.FormEvent) => {
    e.preventDefault()
    if (commentText.trim()) {
      commentMutation.mutate(commentText)
    }
  }

  const toggleProgress = () => {
    progressMutation.mutate(!currentProgress?.completed)
  }

  if (!lesson) return <div>Loading...</div>

  return (
    <div className="container mx-auto px-4 py-8">
      <div className="grid md:grid-cols-3 gap-8">
        <div className="md:col-span-2">
          <div className="mb-6">
            <h1 className="text-3xl font-bold mb-4">{lesson.title}</h1>

            {lesson.videoUrl && (
              <div className="aspect-video bg-black rounded-lg mb-6">
                <iframe
                  src={lesson.videoUrl}
                  className="w-full h-full rounded-lg"
                  allowFullScreen
                  title={lesson.title}
                />
              </div>
            )}

            {user?.role === 'STUDENT' && (
              <Button
                variant={currentProgress?.completed ? 'default' : 'outline'}
                onClick={toggleProgress}
                disabled={progressMutation.isPending}
                className="mb-6"
              >
                {currentProgress?.completed ? (
                  <>
                    <CheckCircle2 className="mr-2 h-4 w-4" />
                    Completed
                  </>
                ) : (
                  <>
                    <Circle className="mr-2 h-4 w-4" />
                    Mark as Complete
                  </>
                )}
              </Button>
            )}

            {lesson.content && (
              <Card className="mb-8">
                <CardHeader>
                  <CardTitle>Lesson Notes</CardTitle>
                </CardHeader>
                <CardContent>
                  <div className="prose max-w-none">
                    <ReactMarkdown>{lesson.content}</ReactMarkdown>
                  </div>
                </CardContent>
              </Card>
            )}

            <Card>
              <CardHeader>
                <CardTitle>Comments</CardTitle>
              </CardHeader>
              <CardContent>
                <form onSubmit={handleSubmitComment} className="mb-6">
                  <div className="flex gap-2">
                    <Input
                      placeholder="Add a comment..."
                      value={commentText}
                      onChange={(e) => setCommentText(e.target.value)}
                    />
                    <Button
                      type="submit"
                      disabled={commentMutation.isPending || !commentText.trim()}
                    >
                      Post
                    </Button>
                  </div>
                </form>

                <div className="space-y-4">
                  {comments?.map((comment) => (
                    <div key={comment.id} className="border-b pb-4 last:border-0">
                      <div className="flex items-center gap-2 mb-2">
                        <span className="font-semibold">{comment.user.name}</span>
                        <Badge variant="outline">{comment.user.role}</Badge>
                        <span className="text-sm text-muted-foreground">
                          {formatDate(comment.createdAt)}
                        </span>
                      </div>
                      <p className="text-muted-foreground">{comment.content}</p>
                    </div>
                  ))}
                </div>
              </CardContent>
            </Card>
          </div>
        </div>

        <div>
          {progress && (
            <Card className="sticky top-4">
              <CardHeader>
                <CardTitle>Your Progress</CardTitle>
              </CardHeader>
              <CardContent>
                <div className="space-y-2">
                  {progress.map((item) => (
                    <div
                      key={item.lessonId}
                      className={`flex items-center gap-2 p-2 rounded ${
                        item.lessonId === id ? 'bg-accent' : ''
                      }`}
                    >
                      {item.completed ? (
                        <CheckCircle2 className="h-4 w-4 text-green-500" />
                      ) : (
                        <Circle className="h-4 w-4 text-muted-foreground" />
                      )}
                      <span className="text-sm">{item.lessonTitle}</span>
                    </div>
                  ))}
                </div>
              </CardContent>
            </Card>
          )}
        </div>
      </div>
    </div>
  )
}


