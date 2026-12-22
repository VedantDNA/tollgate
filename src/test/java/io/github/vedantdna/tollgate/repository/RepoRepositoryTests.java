package io.github.vedantdna.tollgate.repository;

import io.github.vedantdna.tollgate.TestcontainersConfiguration;
import io.github.vedantdna.tollgate.entity.Repo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@Transactional
public class RepoRepositoryTests {

    @Autowired
    private RepoRepository repoRepository;

    @Test
    void findsSavedRepo() {
        repoRepository.save(new Repo("google","gson"));

        Optional<Repo> result = repoRepository.findByOwnerAndName("google","gson");

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isNotNull();
        assertThat(result.get().getIndexedAt()).isNull();
        assertThat(result.get().getOwner()).isEqualTo("google");
        assertThat(result.get().getName()).isEqualTo("gson");
    }
}
