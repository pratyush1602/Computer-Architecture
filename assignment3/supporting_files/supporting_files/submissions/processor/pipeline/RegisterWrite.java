package processor.pipeline;

import generic.Simulator;
import processor.Processor;

public class RegisterWrite {
	Processor containingProcessor;
	MA_RW_LatchType MA_RW_Latch;
	IF_EnableLatchType IF_EnableLatch;
	
	public RegisterWrite(Processor containingProcessor, MA_RW_LatchType mA_RW_Latch, IF_EnableLatchType iF_EnableLatch)
	{
		this.containingProcessor = containingProcessor;
		this.MA_RW_Latch = mA_RW_Latch;
		this.IF_EnableLatch = iF_EnableLatch;
	}
	
	public void performRW()
	{
		if(MA_RW_Latch.isRW_enable())
		{	
			String opcode = MA_RW_Latch.get_opcode();
			int isImm = MA_RW_Latch.get_isImm();
			int isBranch = MA_RW_Latch.get_isBranch();
			int isJmp = MA_RW_Latch.get_isJmp();
			int isLd = MA_RW_Latch.get_isLd();
			int isSt = MA_RW_Latch.get_isSt();
			int aluResult = MA_RW_Latch.getAluResult();
			int ldResult = MA_RW_Latch.getLdResult();
			int inst = MA_RW_Latch.getInstruction();
			int PC = containingProcessor.getRegisterFile().getProgramCounter();
			String bin = Integer.toBinaryString(inst);
			int remainder=MA_RW_Latch.get_remainder();
			// String bin = Integer.toBinaryString(inst);
			if(opcode.equals("00110") || opcode.equals("00111")){
				containingProcessor.getRegisterFile().setValue(31, remainder);
			}
			while (bin.length() != 32) {
				bin = "0" + bin;
			}
			int a=0;
			if(isImm==1){
				 a=Integer.parseInt(bin.substring(10, 15),2);
				containingProcessor.getRegisterFile().setValue(a, aluResult);
			}else if(isLd==1){
				 a=Integer.parseInt(bin.substring(10, 15),2);
				containingProcessor.getRegisterFile().setValue(a, ldResult);
			}else if(isBranch==1){
				
			}else if(isSt==1){
				
			}else{
				a=Integer.parseInt(bin.substring(15, 20),2);
				containingProcessor.getRegisterFile().setValue(a, aluResult);
			}


			System.out.println("a is "+a);
			MA_RW_Latch.setRW_enable(false);
			IF_EnableLatch.setIF_enable(true);
		}
	}

}
