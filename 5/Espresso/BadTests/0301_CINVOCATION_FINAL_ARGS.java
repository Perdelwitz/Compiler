/*
 * Do not handle this error in visitUnary* or in visitCInvocation
 */
class CINVOCATION_FINAL_ARGS {
	static final int i = 0;

	CINVOCATION_FINAL_ARGS(int i) {}
	
	CINVOCATION_FINAL_ARGS() {
		this(CINVOCATION_FINAL_ARGS.i++);
	}
}
