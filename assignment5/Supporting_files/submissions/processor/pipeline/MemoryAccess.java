package processor.pipeline;

import processor.Processor;

public class MemoryAccess {
	Processor containingProcessor;
	EX_MA_LatchType EX_MA_Latch;
	MA_RW_LatchType MA_RW_Latch;
	
	public MemoryAccess(Processor containingProcessor, EX_MA_LatchType eX_MA_Latch, MA_RW_LatchType mA_RW_Latch)
	{
		this.containingProcessor = containingProcessor;
		this.EX_MA_Latch = eX_MA_Latch;
		this.MA_RW_Latch = mA_RW_Latch;
	}
	
	public void performMA()
	{
		//TODO
		if(EX_MA_Latch.isMA_enable()){
			String opcode = EX_MA_Latch.get_opcode();
			int isImm = EX_MA_Latch.get_isImm();
			int isBranch = EX_MA_Latch.get_isBranch();
			int isJmp = EX_MA_Latch.get_isJmp();
			int isLd = EX_MA_Latch.get_isLd();
			int isSt = EX_MA_Latch.get_isSt();
			int aluResult = EX_MA_Latch.getAluResult();
			int inst = EX_MA_Latch.getInstruction();
			String bin = Integer.toBinaryString(inst);
			int remainder=EX_MA_Latch.get_remainder();
			// String bin = Integer.toBinaryString(inst);
			int ldResult=0;
			while (bin.length() != 32) {
				bin = "0" + bin;
			}
			int rs1=Integer.parseInt(bin.substring(5,10),2);
			System.out.println("rs1 "+rs1);
			int a=containingProcessor.getRegisterFile().getValue(rs1);
			if(isSt==1){
				containingProcessor.getMainMemory().setWord(aluResult,a);
				System.out.println("this is store");
			}
			if(isLd==1){
				ldResult = containingProcessor.getMainMemory().getWord(aluResult);
				System.out.println("this is load");
			}


			MA_RW_Latch.set_remainder(remainder);
			MA_RW_Latch.setLdResult(ldResult);
			MA_RW_Latch.setAluResult(aluResult);
			MA_RW_Latch.set_opcode(opcode);
			MA_RW_Latch.setInstruction(inst);
			MA_RW_Latch.setControlUnit(isBranch, isImm, isJmp, isLd, isSt);
			System.out.println("ldResult "+ldResult);
			System.out.println("Alurresult "+aluResult);
			EX_MA_Latch.setMA_enable(false);
			MA_RW_Latch.setRW_enable(true);
		}
	}

}
