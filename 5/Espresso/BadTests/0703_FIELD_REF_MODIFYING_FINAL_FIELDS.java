class A {
	final int i = 0;
}

class FIELD_REF_MODIFYING_FINAL_FIELDS {
	static {
		A a = new A();
		int i = a.i;
		a.i = 1;
	}
}