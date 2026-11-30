package com.example.data.api

import com.squareup.moshi.JsonClass
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Ready-to-connect REST API contract for Classy backend (classyai.ir).
 * Replace [DEFAULT_BASE_URL] or update it at runtime in Server Settings when backend endpoints are ready.
 */
object ClassyApiConfig {
  const val DEFAULT_BASE_URL = "https://classyai.ir/api/v1/"
}

@JsonClass(generateAdapter = true)
data class SendOtpRequest(val phone: String)

@JsonClass(generateAdapter = true)
data class SendOtpResponse(val success: Boolean, val expiresInSeconds: Int = 60, val message: String? = null)

@JsonClass(generateAdapter = true)
data class VerifyOtpRequest(val phone: String, val code: String)

@JsonClass(generateAdapter = true)
data class AuthTokenResponse(
  val accessToken: String,
  val userId: String,
  val displayName: String,
  val gradeId: Int,
  val fieldOfStudy: String,
  val planTier: String,
)

@JsonClass(generateAdapter = true)
data class ChatPromptRequest(
  val conversationId: String?,
  val prompt: String,
  val thinkingEnabled: Boolean,
  val bookCode: String? = null,
  val imageBase64: String? = null,
)

@JsonClass(generateAdapter = true)
data class ChatPromptResponse(
  val conversationId: String,
  val reply: String,
  val thinkingSummary: String? = null,
  val citedBookTitle: String? = null,
  val citedPages: String? = null,
)

@JsonClass(generateAdapter = true)
data class GenerateExamRequest(
  val bookCode: String,
  val lessonIds: List<String>,
  val customPageStart: Int? = null,
  val customPageEnd: Int? = null,
  val mcqCount: Int,
  val trueFalseCount: Int,
  val fillBlankCount: Int,
  val descriptiveCount: Int,
  val difficulty: String,
)

@JsonClass(generateAdapter = true)
data class ExamQuestionDto(
  val id: String,
  val type: String,
  val prompt: String,
  val options: List<String> = emptyList(),
  val correctAnswer: String,
  val explanation: String,
  val lessonTitle: String,
  val pageRef: String,
)

@JsonClass(generateAdapter = true)
data class GenerateExamResponse(
  val examId: String,
  val questions: List<ExamQuestionDto>,
)

@JsonClass(generateAdapter = true)
data class BookDto(
  val id: String,
  val code: String,
  val title: String,
  val gradeId: Int,
  val totalPages: Int,
)

@JsonClass(generateAdapter = true)
data class NoteDto(
  val id: String,
  val title: String,
  val content: String,
  val bookTitle: String,
  val isPinned: Boolean,
  val updatedAt: String,
)

interface ClassyApiService {
  @POST("auth/otp/send")
  suspend fun sendOtp(@Body request: SendOtpRequest): SendOtpResponse

  @POST("auth/otp/verify")
  suspend fun verifyOtp(@Body request: VerifyOtpRequest): AuthTokenResponse

  @POST("chat/ask")
  suspend fun sendChatPrompt(
    @Header("Authorization") bearerToken: String,
    @Body request: ChatPromptRequest,
  ): ChatPromptResponse

  @GET("library/books")
  suspend fun getTextbooks(
    @Header("Authorization") bearerToken: String,
    @Query("grade") gradeId: Int,
  ): List<BookDto>

  @POST("exams/generate")
  suspend fun generateExam(
    @Header("Authorization") bearerToken: String,
    @Body request: GenerateExamRequest,
  ): GenerateExamResponse

  @GET("notes")
  suspend fun getNotes(@Header("Authorization") bearerToken: String): List<NoteDto>

  @POST("notes")
  suspend fun saveNote(
    @Header("Authorization") bearerToken: String,
    @Body note: NoteDto,
  ): NoteDto

  @DELETE("notes/{id}")
  suspend fun deleteNote(
    @Header("Authorization") bearerToken: String,
    @Path("id") noteId: String,
  )

  companion object {
    fun create(baseUrl: String = ClassyApiConfig.DEFAULT_BASE_URL): ClassyApiService {
      val logger = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
      val client = OkHttpClient.Builder().addInterceptor(logger).build()
      return Retrofit.Builder()
        .baseUrl(if (baseUrl.endsWith("/")) baseUrl else "$baseUrl/")
        .client(client)
        .addConverterFactory(MoshiConverterFactory.create())
        .build()
        .create(ClassyApiService::class.java)
    }
  }
}
