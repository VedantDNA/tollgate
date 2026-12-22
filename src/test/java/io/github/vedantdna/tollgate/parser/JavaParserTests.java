package io.github.vedantdna.tollgate.parser;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class JavaParserTests {

    @Test
    void findsMethodsWithClassNameAndLines(){
        String code = """
                public class UserService {

                    // void oldMethod() { }

                    public void saveUser(String name) {
                        System.out.println(name);
                    }

                    public void deleteUser(Long id) {
                    }
                }
                """;

        List<ParsedMethod> parsedMethods = new CodeParser().parse(code);
        assertThat(parsedMethods).containsExactly(
                new ParsedMethod("UserService", "saveUser", 5, 7),
                new ParsedMethod("UserService", "deleteUser", 9, 10)
        );
    }
}
