class TestFinalField {
    final int x;        // should ERROR — final but no initializer
    final int y = 5;    // should be fine
    int z;              // should be fine — not final
}