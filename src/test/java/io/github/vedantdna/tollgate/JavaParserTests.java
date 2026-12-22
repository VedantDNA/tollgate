package io.github.vedantdna.tollgate;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import io.github.vedantdna.tollgate.parser.CodeParser;
import io.github.vedantdna.tollgate.parser.ParsedMethod;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class JavaParserTests {

    @Test
    void printsMethod(){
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

        CompilationUnit file = StaticJavaParser.parse(code);
        List<MethodDeclaration> methods = file.findAll(MethodDeclaration.class);

        for(MethodDeclaration method : methods){
            System.out.println(method.getNameAsString()
            + " lines " + method.getBegin().get().line
            + " to " + method.getEnd().get().line);
        }
    }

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
