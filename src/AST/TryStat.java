
package AST;

import Utilities.Visitor;
import Utilities.ExceptionSet;

public class TryStat extends Statement {

  public ExceptionSet exceptionsThrown = new ExceptionSet();
  public ExceptionSet exceptionsCaught = new ExceptionSet();
  public String endLabel; // this is the label that the end of the try and the end of all the catches jump
  // to.
  public String topLabel;
  public String bottomLabel;

  public TryStat(Block block, Sequence catches, Catch _finally) {
    super(block);
    nchildren = 3;
    children = new AST[] { block, catches, _finally };
  }

  public Block block() {
    return (Block) children[0];
  }

  public Sequence catches() {
    return (Sequence) children[1];
  }

  public Catch finally_() {
    return (Catch) children[2];
  }

  /* *********************************************************** */
  /* ** ** */
  /* ** Generic Visitor Stuff ** */
  /* ** ** */
  /* *********************************************************** */

  public Object visit(Visitor v) {
    return v.visitTryStat(this);
  }

}
