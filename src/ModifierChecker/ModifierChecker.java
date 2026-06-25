package ModifierChecker;

import AST.*;
import Utilities.*;
import Utilities.Error;

public class ModifierChecker extends Visitor {

  private SymbolTable classTable;
  private ClassDecl currentClass;
  private ClassBodyDecl currentContext;
  private boolean leftHandSide = false;

  public ModifierChecker(SymbolTable classTable, boolean debug) {
    this.classTable = classTable;
    this.debug = debug;
  }

  // YOUR CODE HERE

  public void mAlgo() {
    
  }

  /**
   * Uses the M algorithm from the Book to check that all abstract classes are
   * implemented correctly in the class hierarchy. If not an error message is
   * produced.
   *
   * @param cd      A {@link ClassDecl ClassDecl} object.
   * @param methods The sequence of all methods of cd.
   */
  public void checkImplementationOfAbstractClasses(ClassDecl cd) {
    // YOUR CODE HERE
  }

  /** Assignment */
  public Object visitAssignment(Assignment as) {
    println(as.line + ":\tVisiting an assignment (Operator: " + as.op() + ").");

    boolean oldLeftHandSide = leftHandSide;

    leftHandSide = true;
    as.left().visit(this);

    // Added 06/28/2012 - no assigning to the 'length' field of an array type
    if (as.left() instanceof FieldRef) {
      FieldRef fr = (FieldRef) as.left();
      if (fr.target().type.isArrayType() && fr.fieldName().getname().equals("length"))
        Error.error(fr, "Cannot assign a value to final variable length.");
    }
    leftHandSide = oldLeftHandSide;
    as.right().visit(this);

    return null;
  }

  /** CInvocation */
  public Object visitCInvocation(CInvocation ci) {
    println(ci.line + ":\tVisiting an explicit constructor invocation ("
            + (ci.superConstructorCall() ? "super" : "this") + ").");

    // YOUR CODE HERE

    return null;
  }

  /** ClassDecl */
  public Object visitClassDecl(ClassDecl cd) {
    println(cd.line + ":\tVisiting a class declaration for class '" + cd.name() + "'.");

    currentClass = cd;

    // If this class has not yet been declared public make it so.
    if (!cd.modifiers.isPublic())
      cd.modifiers.set(true, false, new Modifier(Modifier.Public));

    // If this is an interface declare it abstract!
    if (cd.isInterface() && !cd.modifiers.isAbstract())
      cd.modifiers.set(false, false, new Modifier(Modifier.Abstract));

    // If this class extends another class then make sure it wasn't declared
    // final.
    if (cd.superClass() != null)
      if (cd.superClass().myDecl.modifiers.isFinal())
        Error.error(cd, "Class '" + cd.name()
                    + "' cannot inherit from final class '"
                    + cd.superClass().typeName() + "'.");

    // YOUR CODE HERE
    //Todo
    super.visitClassDecl(cd);

    return null;

  }

  /** FieldDecl */
  public Object visitFieldDecl(FieldDecl fd) {
    println(fd.line + ":\tVisiting a field declaration for field '" + fd.var().name() + "'.");

    // If field is not private and hasn't been declared public make it so.
    if (!fd.modifiers.isPrivate() && !fd.modifiers.isPublic())
      fd.modifiers.set(false, false, new Modifier(Modifier.Public));

    // YOUR CODE HERE
    // CHeck if the field is final
    if (fd.modifiers.isFinal()) {
      // The field is final now make sure that is has been initialized, if not error
      if (fd.var().init() == null) {
        Error.error (fd, "The field " + fd.name() + " is set to final and must be initialized.");
      }
    }
    
    // Check if the field is an interface
    if (fd.interfaceMember) {
      // If it is an interface it myust be final
      if(!fd.modifiers.isFinal()) {
        Error.error (fd, "The field " + fd.name() + " must be final if it is an interface.");
      }
    }
    // Todo


    return null;
  }

  /** FieldRef */
  public Object visitFieldRef(FieldRef fr) {
    println(fr.line + ":\tVisiting a field reference '" + fr.fieldName() + "'.");

    // YOUR CODE HERE

    return null;
  }

  /** MethodDecl */
  public Object visitMethodDecl(MethodDecl md) {
    println(md.line + ":\tVisiting a method declaration for method '" + md.name() + "'.");

    // YOUR CODE HERE
    // need to be sure to update current context when it changes
    currentContext = md;

    return null;
  }

  /** Invocation */
  public Object visitInvocation(Invocation in) {
    println(in.line + ":\tVisiting an invocation of method '" + in.methodName() + "'.");

    // YOUR CODE HERE

    return null;
  }

  public Object visitNameExpr(NameExpr ne) {
    println(ne.line + ":\tVisiting a name expression '" + ne.name() + "'. (Nothing to do!)");
    return null;
  }

  /** CommonConstructor */
  public Object visitCommonConstructorDecl(CommonConstructorDecl cd) {
    println(cd.line + ":\tVisiting a common constructor declaration.");
    // YOUR CODE HERE
    return null;
  }

  /** ConstructorDecl */
  public Object visitConstructorDecl(ConstructorDecl cd) {
    println(cd.line + ":\tVisiting a constructor declaration for class '" + cd.name() + "'.");

    // YOUR CODE HERE
     // need to be sure to update current context when it changes
     currentContext = cd;
     // Check if the constructor has an invocation, if not null visit the body
     if (cd.cinvocation() != null) {
        cd.body().visit(this);
     }
     // Reset the current context
     currentContext = null;

    return null;
  }

  /** New */
  public Object visitNew(New ne) {
    println(ne.line + ":\tVisiting a new '" + ne.type().myDecl.name() + "'.");

    // YOUR CODE HERE
    // Cannot reinitialize a final 

    return null;
  }

  /** StaticInit */
  public Object visitStaticInitDecl(StaticInitDecl si) {
    println(si.line + ":\tVisiting a static initializer.");

    // YOUR CODE HERE
    currentContext = si;
    super.visitStaticInitDecl(si);
    currentContext = null;

    return null;
  }

  /** Super */
  public Object visitSuper(Super su) {
    println(su.line + ":\tVisiting a super.");

    if (currentContext.isStatic())
      Error.error(su, "non-static variable super cannot be referenced from a static context.");

    return null;
  }

  /** This */
  public Object visitThis(This th) {
    println(th.line + ":\tVisiting a this.");

    if (currentContext.isStatic())
      Error.error(th, "non-static variable this cannot be referenced from a static context.");

    return null;
  }

  /** UnaryPostExpression */
  public Object visitUnaryPostExpr(UnaryPostExpr up) {
    println(up.line + ":\tVisiting a unary post expression with operator '" + up.op() + "'.");

    // YOUR CODE HERE
    return null;
  }

  /** UnaryPreExpr */
  public Object visitUnaryPreExpr(UnaryPreExpr up) {
    println(up.line + ":\tVisiting a unary pre expression with operator '" + up.op() + "'.");

    // YOUR CODE HERE
    return null;
  }
}
