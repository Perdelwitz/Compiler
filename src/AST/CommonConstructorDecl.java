package AST;

import Utilities.Visitor;
import java.util.*;

/**
 * Node representing a common contructor declaration<br>
 *
 * A common contructor is a piece of shared construtor code,
 * All consturctors will execute all common constructors in the
 * order in which they appear in the file. This happens after initializing
 * fields but before the code block of the constructor itself.
 *
 * Examples:<br>
 * <code>{<br>
 * myField = 10;<br>
 * }<br>
 * <br>
 */
public class CommonConstructorDecl extends ClassBodyDecl {

  public CommonConstructorDecl(Block init) {
    super(init);
    nchildren = 1;
    children = new AST[] { init };
  }

  public Block initializer() {
    return (Block) children[0];
  }

  public String getname() {
    return "common initializer";
  }

  public boolean isStatic() {
    return false;
  }

  /* *********************************************************** */
  /* ** ** */
  /* ** Generic Visitor Stuff ** */
  /* ** ** */
  /* *********************************************************** */

  public Object visit(Visitor v) {
    return v.visitCommonConstructorDecl(this);
  }
}
