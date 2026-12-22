package io.github.vedantdna.tollgate.parser;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.TypeDeclaration;

import java.util.ArrayList;
import java.util.List;

public class CodeParser {

    public List<ParsedMethod> parse(String code){
        CompilationUnit file = StaticJavaParser.parse(code);
        List<ParsedMethod> result = new ArrayList<>();

        for(TypeDeclaration<?> type : file.findAll(TypeDeclaration.class)){
            for(MethodDeclaration method : type.getMethods()){
                result.add(new ParsedMethod(
                        type.getNameAsString(),
                        method.getNameAsString(),
                        method.getBegin().orElseThrow().line,
                        method.getEnd().orElseThrow().line
                ));
            }
        }
        return result;
    }
}
