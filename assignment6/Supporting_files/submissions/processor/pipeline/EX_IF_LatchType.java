package processor.pipeline;

public class EX_IF_LatchType {
	
	boolean IF_enable;
	int branchPC;
	int isbranchtaken;
	public EX_IF_LatchType() {
		IF_enable = false;
	}

	public EX_IF_LatchType(boolean ex_if_enable) {
		IF_enable = ex_if_enable;
	}

	public boolean isEX_IF_enable() {
		return IF_enable;
	}

	public void setEX_IF_enable(boolean ex_if_enable, int pc) {
		IF_enable = ex_if_enable;
		branchPC = pc;
	}
	public void set_isbranchtaken(int isBranchtaken){
		isbranchtaken = isBranchtaken;
	}
	public int get_isBranchtaken(){
		return isbranchtaken;
	}
	public int get_PC() {
		return branchPC;
	}

}
