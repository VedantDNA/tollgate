package io.github.vedantdna.tollgate.github;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Disabled("Calls the real GitHub API. Run by hand only.")
public class GitHubClientTests {

    @Test
    void testListJavaFilesOfRealRepo() {
        GitHubClient client = new GitHubClient();
        List<String> javaFiles = client.listJavaFiles("spring-projects", "spring-petclinic", "main");

        assertThat(javaFiles).isNotEmpty();
        assertThat(javaFiles).allMatch(path -> path.endsWith(".java"));
    }

    @Test
    void testReadFileOfRealRepo(){
        GitHubClient client = new GitHubClient();
        List<String> javaFiles = client.listJavaFiles("spring-projects", "spring-petclinic", "main");
        String code = client.readFile("spring-projects", "spring-petclinic", "main", javaFiles.get(0));

        assertThat(code).isNotEmpty();
        assertThat(code).contains("class PetClinicApplication");
    }
}
