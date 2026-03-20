package dev.arthurdamous.testerapp.data.repository

import dev.arthurdamous.testerapp.domain.repository.UserRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class UserRepositoryImpl : UserRepository {


    override suspend fun login(
        hasToBeSuccess: Boolean,
        email: String,
        password: String
    ): Flow<Boolean?> = flow {
        delay(2000L)

        emit(hasToBeSuccess)

    }
}