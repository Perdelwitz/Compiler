package AST;
import Utilities.Visitor;

public class Catch extends AST {
  private boolean isFinally;

  public Catch(ParamDecl param, Block block, Boolean isFinally) {
    super(param);
    nchildren = 2;
    children = new AST[] { param, block };
    this.isFinally = isFinally;
  }

  public ParamDecl param() {
    return (ParamDecl)children[0];
  }
  public Block block() {
    return (Block)children[1];
  }

  public Boolean isFinally() {
    return isFinally;
  }

  /* *********************************************************** */
  /* **                                                       ** */
  /* ** Generic Visitor Stuff                                 ** */
  /* **                                                       ** */
  /* *********************************************************** */

  public Object visit(Visitor v) {
    return v.visitCatch(this);
  }

}
