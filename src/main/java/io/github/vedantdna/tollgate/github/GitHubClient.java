package io.github.vedantdna.tollgate.github;

import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;

public class GitHubClient {

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://api.github.com")
            .requestFactory(timeouts())
            .build();

    private final RestClient rawClient = RestClient.builder()
            .baseUrl("https://raw.githubusercontent.com")
            .requestFactory(timeouts())
            .build();

    public List<String> listJavaFiles(String owner, String repo, String branch) {
        GitTree gitTree = restClient.get()
                .uri("/repos/{owner}/{repo}/git/trees/{branch}?recursive=1", owner,repo,branch)
                .retrieve()
                .body(GitTree.class);
        if(gitTree == null){
            throw new IllegalStateException("GitHub returned an empty response for: " + owner + "/" + repo);
        }
        return gitTree.tree().stream()
                .filter(entry -> entry.type() == EntryType.BLOB)
                .map(TreeEntry::path)
                .filter(path -> path.endsWith(".java"))
                .toList();
    }

    public String readFile(String owner, String repo, String branch, String path) {
        String content = rawClient.get()
                .uri("/{owner}/{repo}/{branch}/{path}", owner, repo, branch, path)
                .retrieve()
                .body(String.class);

        if(content == null) {
            throw new IllegalStateException("GitHub returned an empty file: " + path);
        }
        return content;
    }

    private SimpleClientHttpRequestFactory timeouts() {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(5));
        factory.setReadTimeout(Duration.ofSeconds(10));
        return factory;
    }
}
