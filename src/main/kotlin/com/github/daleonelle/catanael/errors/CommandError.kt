package com.github.daleonelle.catanael.errors

class CommandError(message: String, cause: Throwable) : Error(message, cause)