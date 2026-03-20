package dev.arthurdamous.testerapp.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserRepository {

    suspend fun login(hasToBeSuccess: Boolean, email: String, password: String): Flow<Boolean?>
}