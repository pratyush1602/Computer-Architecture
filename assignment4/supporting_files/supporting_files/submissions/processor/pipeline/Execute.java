package processor.pipeline;

import processor.Processor;
import processor.pipeline.RegisterFile;

public class Execute {
	Processor containingProcessor;
	OF_EX_LatchType OF_EX_Latch;
	EX_MA_LatchType EX_MA_Latch;
	EX_IF_LatchType EX_IF_Latch;
	public static String calculateTwosComplement(String binaryString) {
        // Step 1: Invert the bits
        StringBuilder inverted = new StringBuilder();
        for (char bit : binaryString.toCharArray()) {
            inverted.append((bit == '0') ? '1' : '0');
        }

        // Step 2: Add 1 to the inverted number
        StringBuilder result = new StringBuilder();
        int carry = 1; // Start with 1 to add
        for (int i = inverted.length() - 1; i >= 0; i--) {
            char currentBit = inverted.charAt(i);
            if (currentBit == '1' && carry == 1) {
                result.insert(0, '0'); // Add 0 when 1 is encountered and there's a carry
            } else {
                result.insert(0, (char) ('0' + ((currentBit - '0') ^ carry))); // XOR operation to add carry
                carry &= (currentBit - '0'); // Update carry
            }
        }

        return result.toString();
    }
	public Execute(Processor containingProcessor, OF_EX_LatchType oF_EX_Latch, EX_MA_LatchType eX_MA_Latch,
			EX_IF_LatchType eX_IF_Latch) {
		this.containingProcessor = containingProcessor;
		this.OF_EX_Latch = oF_EX_Latch;
		this.EX_MA_Latch = eX_MA_Latch;
		this.EX_IF_Latch = eX_IF_Latch;
	}

	public void performEX() {
		if (OF_EX_Latch.isEX_enable()) {

			// TODO
			int inst = OF_EX_Latch.getInstruction();
			int PC = containingProcessor.getRegisterFile().getProgramCounter();
			String bin = Integer.toBinaryString(inst);
			// String bin = Integer.toBinaryString(inst);
			while (bin.length() != 32) {
				bin = "0" + bin;
			}
			System.out.println("this is bin " + bin);
			String branchtarget1;
			String branchtarget2;
			String Immx;
			int fla=0;
			branchtarget1 = bin.substring(15, 32);
			// branchtarget2 = bin.substring(10, 32);
			Immx = bin.substring(15, 32);
			System.out.println(branchtarget1);

			// System.out.println(branchtarget2);
			if(branchtarget1.substring(0,1).equals("1")){
				branchtarget1=calculateTwosComplement(branchtarget1);
				fla=1;
			}
			System.out.println(branchtarget1);
			int b1 = Integer.parseInt(branchtarget1, 2);
			if(fla==1){
				b1=-1*b1;
			}
			// int b2 = Integer.parseInt(branchtarget2, 2);
			int newb1 = b1 + PC - 1;
			// int newb2 = b2 + PC - 1;
			// System.out.println(b1);
			// System.out.println(newb1);
			// System.out.println("immediate" + Immx);
			// branchtarget1 = Integer.toBinaryString(newb1);
			// branchtarget2 = Integer.toBinaryString(newb2);
			// // System.out.println(branchtarget1);
			// // System.out.println(branchtarget2);
			// while (branchtarget1.length() != 32) {
			// 	branchtarget1 = "0" + branchtarget1;
			// }
			// while (branchtarget2.length() != 32) {
			// 	// branchtarget1 = "0" + branchtarget1;
			// 	branchtarget2 = "0" + branchtarget2;
			// }
			int A = OF_EX_Latch.getsource1();
			int B = OF_EX_Latch.getsource2();
			String opcode = OF_EX_Latch.get_opcode();
			int isImm = OF_EX_Latch.get_isImm();
			int isBranch = OF_EX_Latch.get_isBranch();
			int isJmp = OF_EX_Latch.get_isJmp();
			int isLd = OF_EX_Latch.get_isLd();
			int isSt = OF_EX_Latch.get_isSt();
			int beqTrue=0;
			int bneTrue=0;
			int bltTrue=0;
			int bgtTrue=0;
			int aluResult=0;
			int branchPC=0;
			int remainder=0;

			System.out.println(A);
			if(isJmp==1){
				branchPC=newb1;
			}else{
				branchPC=newb1;
			}
			if(opcode.equals("00000")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a+b;

			}
			if(opcode.equals("00010")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a-b;

			}
			if(opcode.equals("00100")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a*b;

			}
			if(opcode.equals("00110")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a/b;
				remainder=a%b;

			}
			if(opcode.equals("01000")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a&b;

			}
			if(opcode.equals("01010")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a|b;

			}
			if(opcode.equals("01100")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a^b;

			}
			if(opcode.equals("01110")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				if(a<b){
					aluResult=1;
				}else{
					aluResult=0;
				}

			}
			if(opcode.equals("10000")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a << b;

			}
			if(opcode.equals("10010")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a >> b;

			}
			if(opcode.equals("10100")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				aluResult=a>>>b;

			}
			if(opcode.equals("00001")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a+b;

			}
			if(opcode.equals("00011")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a-b;

			}
			if(opcode.equals("00101")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a*b;

			}
			if(opcode.equals("00111")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a/b;
				remainder=a%b;


			}
			if(opcode.equals("01001")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a&b;

			}
			if(opcode.equals("01011")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a|b;

			}
			if(opcode.equals("01101")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a^b;

			}
			if(opcode.equals("01111")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				if(a<b){
					aluResult=1;
				}else{
					aluResult=0;
				}

			}
			if(opcode.equals("10001")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a << b;

			}
			if(opcode.equals("10011")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a >> b;

			}
			if(opcode.equals("10101")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a>>>b;

			}
			if(opcode.equals("11001")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				if(a==b){
					beqTrue=1;
				}else{
					beqTrue=0;
				}
			}
			if(opcode.equals("11010")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				if(a!=b){
					bneTrue=1;
				}else{
					bneTrue=0;
				}
			}
			if(opcode.equals("11011")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				if(a<b){
					bltTrue=1;
				}else{
					bltTrue=0;
				}
			}
			if(opcode.equals("11100")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=containingProcessor.getRegisterFile().getValue(B);
				if(a>b){
					bgtTrue=1;
				}else{
					bgtTrue=0;
				}
			}
			if(opcode.equals("10110") || opcode.equals("10111")){
				int a=containingProcessor.getRegisterFile().getValue(A);
				int b=B;
				aluResult=a+b;

			}
			int isBranchTaken;
			if(isJmp==1 || beqTrue==1 || bneTrue==1 || bltTrue==1 || bgtTrue==1){
				isBranchTaken=1;
				EX_IF_Latch.setEX_IF_enable(true, branchPC);
			}else{
				isBranchTaken=0;
			}
			EX_IF_Latch.set_isbranchtaken(isBranchTaken);
			EX_MA_Latch.setAluResult(aluResult);
			EX_MA_Latch.set_opcode(opcode);
			EX_MA_Latch.set_remainder(remainder);
			EX_MA_Latch.setInstruction(inst);
			EX_MA_Latch.setControlUnit(isBranch, isImm, isJmp, isLd, isSt);
			// OF_EX_Latch.setInstruction(inst);
			System.out.println("alu "+aluResult);
			System.out.println("branchtake "+isBranchTaken);
			System.out.println("Bpc "+branchPC);
			OF_EX_Latch.setEX_enable(false);
			EX_MA_Latch.setMA_enable(true);
		}
	}

}
