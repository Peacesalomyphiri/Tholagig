package vcmsa.projects.tholagig.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import vcmsa.projects.tholagig.models.User

interface ApiService {

    // Register new user
    @POST("users/register")
    fun registerUser(@Body user: User): Call<User>

    // Login user
    @GET("users/email/{email}")
    fun getUserByEmail(@Path("email") email: String): Call<User>
}
