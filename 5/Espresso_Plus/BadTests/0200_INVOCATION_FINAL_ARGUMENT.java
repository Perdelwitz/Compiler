/**
 * Do not "handle" this error in visitInvocation or in visitUnary*
 */
class INVOCATION__FINAL_ARGUMENT {
	static final int i = 0;
	
	static {
		String s = "hello";

		s.charAt(i++);
	}
}
