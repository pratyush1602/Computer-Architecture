package processor.pipeline;

public class MA_RW_LatchType {
	
	boolean RW_enable;
	int ldResult;
	int instruction;
	int aluResult;
	int isBranch,isImm,isJmp,isLd,isSt;
	String opcode;
	int remainder;
	
	public MA_RW_LatchType()
	{
		RW_enable = false;
	}

	public boolean isRW_enable() {
		return RW_enable;
	}

	public void setRW_enable(boolean rW_enable) {
		RW_enable = rW_enable;
	}

	public void setLdResult(int ldresult){
		ldResult = ldresult;
	}

	public int getLdResult(){
		return ldResult;
	}

	public void setInstruction(int instruction){
		this.instruction = instruction;
	}
	public int getInstruction(){
		return instruction;
	}
	public void setAluResult(int AluResult){
		aluResult = AluResult;
	}
	public int getAluResult(){
		return aluResult;
	}
	public void setControlUnit(int isBranch,int isImm,int isJmp,int isLd,int isSt){
		this.isBranch = isBranch;
		this.isImm = isImm;
		this.isLd = isLd;
		this.isSt = isSt;
		this.isJmp = isJmp;
	}
	public int get_isBranch(){
		return isBranch;
	}
	public int get_isJmp(){
		return isJmp;
	}
	public int get_isImm(){
		return isImm;
	}
	public int get_isLd(){
		return isLd;
	}
	public int get_isSt(){
		return isSt;
	}
	public void set_opcode(String opcode){
		this.opcode = opcode;
	}
	public String get_opcode(){
		return opcode;
	}
	public void set_remainder(int remainder){
		this.remainder = remainder;
	}
	public int get_remainder(){
		return remainder;
	}
}
