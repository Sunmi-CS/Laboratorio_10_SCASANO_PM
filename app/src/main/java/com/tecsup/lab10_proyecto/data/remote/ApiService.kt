package com.tecsup.lab10_proyecto.data.remote

import com.tecsup.lab10_proyecto.data.model.User
import retrofit2.http.GET

interface ApiService {

@GET("users")
suspend fun getUsers():List<User>

}