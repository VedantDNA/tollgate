package io.github.vedantdna.tollgate.github;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum EntryType {
    @JsonProperty("blob")
    BLOB,
    @JsonProperty("tree")
    TREE,
    @JsonProperty("commit")
    COMMIT
}
