package generic;

import processor.Clock;
import processor.Processor;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

public class Simulator {
		
	static Processor processor;
	static boolean simulationComplete;
	
	public static void setupSimulation(String assemblyProgramFile, Processor p)
	{
		Simulator.processor = p;
		loadProgram(assemblyProgramFile);
		
		simulationComplete = false;
	}
	
	static void loadProgram(String assemblyProgramFile)
	{
		/*
		 * TODO
		 * 1. load the program into memory according to the program layout described
		 *    in the ISA specification
		 * 2. set PC to the address of the first instruction in the main
		 * 3. set the following registers:
		 *     x0 = 0
		 *     x1 = 65535
		 *     x2 = 65535
		 */

		 try {
			FileInputStream fis = new FileInputStream(assemblyProgramFile);
			BufferedInputStream bis = new BufferedInputStream(fis);
			int linetracker = 0;
			int datacounter = 0;
			int instcounter = 1;
			int currentPC = 0;
			int tracker;
			byte[] line = new byte[4];

			if((tracker = bis.read(line,0,4)) != -1){
				currentPC = ByteBuffer.wrap(line).getInt();
				processor.getRegisterFile().setProgramCounter(currentPC);
			}
			while(linetracker < currentPC){
				tracker = bis.read(line,0,4);
				int number = ByteBuffer.wrap(line).getInt();
				processor.getMainMemory().setWord(datacounter, number);
				// instcounter = datacounter;
				datacounter++;
				linetracker++;
			}
			instcounter = datacounter;
			while(((tracker = bis.read(line, 0, 4)) != -1)){
				int instruction = ByteBuffer.wrap(line).getInt();
				processor.getMainMemory().setWord(instcounter,instruction);
				instcounter++;
				linetracker++;
			}
			processor.getRegisterFile().setValue(0, 0);
			processor.getRegisterFile().setValue(1, 65535);
			processor.getRegisterFile().setValue(2, 65535);
			bis.close();
		 } catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		 }
	}
	
	public static void simulate()
	{
		while(simulationComplete == false)
		{
			processor.getIFUnit().performIF();
			processor.getOFUnit().performOF();
			processor.getEXUnit().performEX();
			processor.getMAUnit().performMA();
			processor.getRWUnit().performRW();
			Clock.incrementClock();
			// simulationComplete=true;

			Statistics.setNumberOfInstructions(Statistics.getNumberOfInstructions() + 1);
			Statistics.setNumberOfCycles(Statistics.getNumberOfCycles() + 1);
		}
		
		// TODO
		// set statistics
	}
	
	public static void setSimulationComplete(boolean value)
	{
		simulationComplete = value;
	}
}
