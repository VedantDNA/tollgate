package io.github.vedantdna.tollgate.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "repo")
public class Repo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String owner;

    @Column(name = "repo_name")
    private String name;

    @Column(name = "indexed_at")
    private Instant indexedAt;

    protected Repo() {
    }

    public Repo(String owner, String repoName) {
        this.owner = owner;
        this.name = repoName;
    }

    public Long getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public String getName() {
        return name;
    }

    public Instant getIndexedAt() {
        return indexedAt;
    }

    public void setIndexedAt(Instant indexedAt) {
        this.indexedAt = indexedAt;
    }

    @Override
    public String toString() {
        return "Repo{" +
                "id=" + id +
                ", owner='" + owner + '\'' +
                ", name='" + name + '\'' +
                ", indexedAt=" + indexedAt +
                '}';
    }
}
