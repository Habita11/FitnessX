package com.habita.fitnestx.domain.models

enum class ResponseStatus {
    IDLE,
    LOADING,
    SUCCESS,
    ERROR_CREDENTIALS,
    ERROR_NETWORK,
    ERROR_UNKNOWN
}