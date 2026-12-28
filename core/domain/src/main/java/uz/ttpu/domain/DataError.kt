package uz.ttpu.domain

sealed interface DataError {
    enum class Network : DataError {
        NO_INTERNET,
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        UNAUTHORIZED,
        SERVER_ERROR
    }
    enum class Local : DataError {
        DISK_FULL
    }
}