package processor.pipeline;

import generic.Instruction;

public class EX_MA_LatchType {
	
	boolean MA_enable;
	int instruction;
	int aluResult;
	int isBranch,isImm,isJmp,isLd,isSt;
	String opcode;
	int remainder;

	public EX_MA_LatchType()
	{
		MA_enable = false;
	}

	public boolean isMA_enable() {
		return MA_enable;
	}

	public void setMA_enable(boolean mA_enable) {
		MA_enable = mA_enable;
	}
	
	public void setInstruction(int instruction){
		this.instruction = instruction;
	}

	public int getInstruction() {
		return instruction;
	}

	public void setAluResult(int AluResult){
		this.aluResult = AluResult;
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
	public void set_remainder(int remainder){
		this.remainder = remainder;
	}
	public String get_opcode(){
		return opcode;
	}
	public int get_remainder(){
		return remainder;
	}

}
