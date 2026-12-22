package io.github.vedantdna.tollgate.github;

import java.util.List;

public record GitTree(
        List<TreeEntry> tree,
        boolean truncated)
{}
