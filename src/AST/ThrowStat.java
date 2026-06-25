package AST;
import Utilities.Visitor;

public class ThrowStat extends Statement {

  public ThrowStat(Token r, Expression expr) {
    super(r);
    nchildren = 1;
    children = new AST[] { expr };
  }

  public Expression expr() {
    return (Expression)children[0];
  }

  /* *********************************************************** */
  /* **                                                       ** */
  /* ** Generic Visitor Stuff                                 ** */
  /* **                                                       ** */
  /* *********************************************************** */

  public Object visit(Visitor v) {
    return v.visitThrowStat(this);
  }

}
