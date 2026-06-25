class A {

	private final int public_key = 0x1234;
	private int private_key;
	
	A() {
		secret_compuation();
	}

	public int get_public_key() {
		return public_key;
	}

	private int secret_compuation() {
		private_key = 42;
		return private_key;
	}

}

class B {
	private A x;	// Intentionally private

	B() {
		x = new A();
	}

	public A getX() {
		return x;	// Poor programming
	}
}

class INVOCATION_COMPLEX_PRIVATE_TARGET {
	static {
		B b = new B();

		b.getX().get_public_key();
		b.getX().secret_compuation();
	}
}
