package processor.pipeline;

public class OF_EX_LatchType {
	
	boolean EX_enable;
	int instruction;
	int op1;
	int op2;
	int isBranch,isImm,isJmp,isLd,isSt;
	String opcode;
	
	public OF_EX_LatchType()
	{
		EX_enable = false;
	}

	public boolean isEX_enable() {
		return EX_enable;
	}

	public void setEX_enable(boolean eX_enable) {
		EX_enable = eX_enable;
	}
	public int getInstruction() {
		return instruction;
	}

	public void setInstruction(int instruction) {
		this.instruction = instruction;
	}
	public void setsource1(int op1){
		this.op1 = op1;
	}
	public void setsource2(int op2){
		this.op2 = op2;
	}
	public int getsource1(){
		return op1;
	}
	public int getsource2(){
		return op2;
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
	
}
