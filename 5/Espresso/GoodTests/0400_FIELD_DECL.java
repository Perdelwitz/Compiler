class FIELD_DECL {
	int i;
  // must visit init if it exisits
  private int j = i;
  public int k = j + 1;
}
