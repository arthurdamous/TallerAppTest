package dev.arthurdamous.testerapp.domain.use_case

import dev.arthurdamous.testerapp.data.repository.UserRepositoryImpl
import dev.arthurdamous.testerapp.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class Login(
    private val repository: UserRepository = UserRepositoryImpl()
) {

    suspend operator fun invoke(
        hasToBeSuccess: Boolean,
        email: String,
        password: String
    ): Flow<Boolean?> {

        if (email.length < 10 && password.length < 5) {
            throw Exception("Fields must be valids")
        }

        return repository.login(hasToBeSuccess, email, password)
    }
}