package org.opal;

import org.opal.ast.AstNode;
import org.opal.ast.TranslationUnit;
import org.opal.ast.declaration.ImportDeclaration;
import org.opal.ast.declaration.PackageDeclaration;
import org.opal.ast.declaration.UseDeclaration;
import org.opal.error.SemanticError;

import java.util.List;

// The purpose of this pass is to verify the following:
// - Every translation unit begins with a package declaration.
// - There is one and only one package declaration.
// - Use declarations appear only after import declarations.

// Need to remove the following functionality:
// The parser deliberately treats the package declaration as optional (it is
// only consumed when PACKAGE is the very first token) to keep its error
// recovery simple. A package declaration that appears out of order is therefore
// reported by the parser as a syntax error during recovery. By the time we
// reach this pass, the only remaining case to detect is a package declaration
// that is absent altogether.

public class Pass5 extends BaseVisitor {

  private final List<String> sourceLines;

  private final static int START         = 0;
  private final static int EXPECT_IMPORT = 1;
  private final static int EXPECT_USE    = 2;

  private int state = START;

  public Pass5 (AstNode input, List<String> sourceLines) {
    super(input);
    this.sourceLines = sourceLines;
  }

  public void process () {
    System.out.println("PASS 5");
    visit((TranslationUnit) root);
  }

  public void visit (TranslationUnit node) {

    for (var declaration : node.getDeclarations())
      declaration.accept(this);
  }

  // TODO: Detect duplicate package declaration, not just extraneous.

  public void visit (PackageDeclaration node) {
    if (state == 0)
      state = 1;
    else if (state > 0)
      System.out.println(new SemanticError(sourceLines,
              "extraneous package declaration", node.getToken()));
  }

  public void visit (ImportDeclaration node) {
    if (state == 0) {
      System.out.println(new SemanticError(sourceLines,
        "missing package declaration", node.getToken()));
      state = 1;
    }
    else if (state == 2) {
      System.out.println(new SemanticError(sourceLines,
              "import declaration after use declaration.", node.getToken()));
    }
  }

  public void visit (UseDeclaration node) {
    if (state == 0) {
      System.out.println(new SemanticError(sourceLines,
              "missing package declaration", node.getToken()));
      state = 2;
    }
    else if (state == 1) {
      state = 2;
    }
    else if (state == 3) {
      System.out.println(new SemanticError(sourceLines,
              "use declaration after class or variable declaration.", node.getToken()));
    }
  }

}
