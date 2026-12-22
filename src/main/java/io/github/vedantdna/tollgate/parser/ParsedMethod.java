package io.github.vedantdna.tollgate.parser;

public record ParsedMethod(
        String className,
        String methodName,
        int startLine,
        int endLine
) {}
