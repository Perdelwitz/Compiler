package Utilities;

import java.util.HashSet;
import java.util.Arrays;

/**
 * This class keeps track of which 'standard libraries' have been referenced but not imported.
 * It will then import them and add them to the parse tree - see src/Phases/Phase2.java
 *
 * This allows all Espresso Programs to compiled with Java without having to fiddle with
 * the imports at the top.
 */
public class ImportUtil {
  private static String[] classes = new String[] { "Throwable", "Exception", "Thread", "Runnable", "System" };
  private static HashSet<String> classSet = new HashSet<>(Arrays.asList(classes));
  private static HashSet<String> implicitImports = new HashSet<String>();

  public static void importCheck(String s) {
    if (classSet.contains(s) && !implicitImports.contains(s))
      implicitImports.add(s);
  }

  public static void removeImport(String s) {
    implicitImports.remove(s);
  }

  public static void computeNetSet() {
    // remove all explicit ones from implicit
    for (String s : Parser.parser.imports)
      implicitImports.remove(s);
  }

  public static HashSet<String> getImportSet() {
    computeNetSet();
    return implicitImports;
  }

  public static String getImports() {
    computeNetSet();
    return "" + implicitImports;
  }
}
