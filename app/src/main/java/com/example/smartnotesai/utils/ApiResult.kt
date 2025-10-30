package com.example.smartnotesai.utils

import retrofit2.HttpException
import java.io.IOException

sealed class ApiResult<out T> {
    data class Success<out T>(val data: T) : ApiResult<T>()
    data class HttpError(val code: Int, val message: String?) : ApiResult<Nothing>()
    data class NetworkError(val message: String?) : ApiResult<Nothing>()
    data class UnknownError(val message: String?) : ApiResult<Nothing>()
    data class Error(val mError: String): ApiResult<Nothing>()
}

suspend fun <T> safeApiCall(apiCall: suspend () -> T): ApiResult<T> {
    return try {
        val response = apiCall()
        ApiResult.Success(response)
    } catch (e: HttpException) {
        ApiResult.HttpError(e.code(), e.message())
    } catch (e: IOException) {
        ApiResult.NetworkError(e.localizedMessage)
    } catch (e: Exception) {
        ApiResult.UnknownError(e.localizedMessage)
    }
}

suspend fun <T> safeApiCalls(apiCall: suspend () -> T): ApiResult<T> {
    return try {
        val response = apiCall()
        ApiResult.Success(response)
    } catch (e: HttpException) {
        ApiResult.Error(loadGenericError(e))
    }
}

fun loadGenericError(e: HttpException): String {
    return when(e)
    {
        is HttpException ->"The error is - ${e.localizedMessage}"
        is IOException ->"The error is - ${e.localizedMessage}"
        is Exception ->"The error is - ${e.localizedMessage}"
    }
}
