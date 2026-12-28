
package computerproject;

import computerproject.Exceptions.InvalidInstructionException;

public class ProgramBuilder {
    private Program CurrentProgram; 
    
    
    public void CreateProgram(String ProgramName,long RequiredMemory)
    {
     CurrentProgram = new Program(ProgramName, RequiredMemory); 
    } 
    
    public void AddInstruction (Instruction.Opcode Operation,Integer Operand) throws InvalidInstructionException
    {
      if (CurrentProgram == null){
        throw new InvalidInstructionException(
                "Create a program before adding instructions.");
         }
         
      CurrentProgram.AddInstruction(new Instruction(Operation,Operand));
    } 
    
    public Program getCurrentProgram() {
        return CurrentProgram;
    }  
}
