package utils

fun readResource(path: String): String =
    object {}.javaClass.getResource(path)?.readText()?.trimEnd()
        ?: error("Resource not found: $path")
