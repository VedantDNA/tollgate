package io.github.vedantdna.tollgate.repository;

import io.github.vedantdna.tollgate.entity.Repo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RepoRepository extends JpaRepository<Repo, Long> {
    Optional<Repo> findByOwnerAndName(String owner, String name);
}
