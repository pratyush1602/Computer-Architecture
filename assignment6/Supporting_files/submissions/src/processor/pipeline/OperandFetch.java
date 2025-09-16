package processor.pipeline;

import processor.Processor;
import generic.Instruction;
import generic.Operand;
import generic.Instruction.OperationType;
import generic.Simulator;

public class OperandFetch {
	Processor containingProcessor;
	IF_OF_LatchType IF_OF_Latch;
	OF_EX_LatchType OF_EX_Latch;

	public OperandFetch(Processor containingProcessor, IF_OF_LatchType iF_OF_Latch, OF_EX_LatchType oF_EX_Latch) {
		this.containingProcessor = containingProcessor;
		this.IF_OF_Latch = iF_OF_Latch;
		this.OF_EX_Latch = oF_EX_Latch;
	}

	public void performOF() {
		if (IF_OF_Latch.isOF_enable()) {
			// TODO
			int inst = IF_OF_Latch.getInstruction();
			int PC = containingProcessor.getRegisterFile().getProgramCounter();
			String bin = Integer.toBinaryString(inst);
			while (bin.length() != 32) {
				bin = "0" + bin;
			}
			String opcode = bin.substring(0, 5);
			
			if(opcode.equals("11101")){
				Simulator.setSimulationComplete(true);
			}
			System.out.println("encode " + bin);
			int isImm = 0;
			int isBranch = 0;
			int isSt = 0;
			int isLd = 0;
			int isJmp = 0;
			String branchtarget1;
			String branchtarget2;
			String Immx;
			if (opcode.equals("00001") || opcode.equals("00011") || opcode.equals("00101") ||
					opcode.equals("00111") || opcode.equals("01001") || opcode.equals("01011") ||
					opcode.equals("01101") || opcode.equals("01111") || opcode.equals("10001") ||
					opcode.equals("10011") || opcode.equals("10101")) {
				isImm = 1;
			}
			if (opcode.equals("11000") || opcode.equals("11001") || opcode.equals("11010") || opcode.equals("11011")
					|| opcode.equals("11100")) {
				isBranch = 1;
			}

			if (opcode.equals("10110")) {
				isLd = 1;
			}

			if (opcode.equals("10111")) {
				isSt = 1;
			}

			if (opcode.equals("11000")) {
				isJmp = 1;
			}

			branchtarget1 = bin.substring(15, 32);
			branchtarget2 = bin.substring(10, 32);
			Immx = bin.substring(15, 32);
			// System.out.println(branchtarget1);
			// System.out.println(branchtarget2);
			int b1 = Integer.parseInt(branchtarget1, 2);
			int b2 = Integer.parseInt(branchtarget2, 2);
			int newb1 = b1 + PC - 1;
			int newb2 = b2 + PC - 1;
			// System.out.println(b1);
			// System.out.println(newb1);
			// System.out.println("immediate" + Immx);
			branchtarget1 = Integer.toBinaryString(newb1);
			branchtarget2 = Integer.toBinaryString(newb2);
			// System.out.println(branchtarget1);
			// System.out.println(branchtarget2);
			while (branchtarget1.length() != 32) {
				branchtarget1 = "0" + branchtarget1;
			}
			while (branchtarget2.length() != 32) {
				// branchtarget1 = "0" + branchtarget1;
				branchtarget2 = "0" + branchtarget2;
			}
			// System.out.println(branchtarget1);
			// System.out.println(branchtarget2);
			int op1;
			int op2;
			if (isBranch == 1) {
				op1 = Integer.parseInt(bin.substring(5, 10), 2);
				op2 = Integer.parseInt(bin.substring(10, 15), 2);
				System.out.println("h1");
			} else if (isImm == 1 || isLd == 1) {
				op1 = Integer.parseInt(bin.substring(5, 10), 2);
				op2 = Integer.parseInt(Immx, 2);
				System.out.println("h2");
			} else if (isSt == 1) {
				op1 = Integer.parseInt(bin.substring(10, 15), 2);
				op2 = Integer.parseInt(bin.substring(15, 32), 2);
				System.out.println("h3");
			} else {
				op1 = Integer.parseInt(bin.substring(5, 10), 2);
				op2 = Integer.parseInt(bin.substring(10, 15), 2);
				System.out.println("h4");
				System.out.println("this is pc "+PC);
			}
			OF_EX_Latch.setsource1(op1);
			OF_EX_Latch.setsource2(op2);
			OF_EX_Latch.set_opcode(opcode);
			OF_EX_Latch.setControlUnit(isBranch, isImm, isJmp, isLd, isSt);
			OF_EX_Latch.setInstruction(inst);

			System.out.println("op1 "+op1);
			System.out.println("op2 "+op2);
			System.out.println("isImm "+isImm);
			System.out.println("opcode "+opcode);
			IF_OF_Latch.setOF_enable(false);
			OF_EX_Latch.setEX_enable(true);
		}
	}

}
