package Utilities;

import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import AST.ClassType;
import AST.Sequence;

/*
 * Stuff for handeling sets of exceptions ;-)
 */
public class ExceptionSet {
  private int limit = 10;
  public ClassType set[] = new ClassType[10];
  public int count = 0;

  public ExceptionSet() {
  }

  /*
   * Copy Constructor
   */
  public ExceptionSet(ExceptionSet s) {
    for (int i=0; i<s.count; i++) {
      add(s.set[i]);
    }
  }

  /* Add a class type (exception) to the set. */
  public void add(ClassType ct) {
    String className = ct.name().getname();
    if (!contains(className)) {
      if (count == limit) {
        // double the size.
        ClassType[] cts = new ClassType[limit*2];
        limit = limit*2;
        for (int i=0; i<count; i++)
          cts[i] = set[i];
        set = cts;
      }
      set[count++] = ct;
    }
  }

  /* Add a sequence of exception to the set */
  public void add(Sequence seq) {
    for (int i = 0; i < seq.nchildren; i++)
      this.add((ClassType) seq.children[i]);
  }

  /* Check if an exception by the name 'name' is in the test */
  public boolean contains(String name) {
    ClassType ct = get(name);
    return ct != null;
  }

  /* Get the ClassType (exception) associated with 'name' */
  public ClassType get(String name) {
    for (int i=0; i<count; i++) {
      if (name.equals(set[i].name().getname()))
        return set[i];
    }
    return null;
  }

  /* Get an array of excpetion names in the set */
  public String[] keySet() {
    String strs[] = new String[count];
    for (int i=0; i<count; i++)
      strs[i] = set[i].name().getname();
    return strs;
  }

  /* Get an array of all the exceptions (ClassTypes) in the set */
  public ClassType[] valueSet() {
    ClassType cts[] = new ClassType[count];
    for (int i=0; i<count; i++)
      cts[i] = set[i];
    return cts;
  }

  /* For debugging - make a { , , , } string. */
  public String toString() {
    String s = "{";
    String comma = "";
    for (int i=0; i<count; i++) {
      s += (comma + set[i].name().getname());
      comma = ", ";
    }
    s += "}";
    return s;
  }
}
