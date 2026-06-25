public class FIELD_REF_ACCESSING_FINAL_FIELD {
	final int i = 0;

	FIELD_REF_ACCESSING_FINAL_FIELD() {
		int j = this.i;
	}
}
