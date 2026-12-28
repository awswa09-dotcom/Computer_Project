
package computerproject;

import computerproject.Exceptions.InvalidInstructionException;
import java.util.ArrayList;

public class Program {
    private String ProgramName;
    private long RequiredMemory;
    private ArrayList<Instruction> Instructions;

   public Program(String ProgramName, long RequiredMemory){
       
        if (ProgramName==null||ProgramName.trim().isEmpty()) {
        throw new IllegalArgumentException("Program name cannot be null or empty.");
    }

        
    if (RequiredMemory<= 0) {
        throw new IllegalArgumentException("Required memory must be greater than zero.");
    }
     
    this.ProgramName = ProgramName;
    this.RequiredMemory = RequiredMemory;
    this.Instructions = new ArrayList<>();
    
  }

    public String getProgramName() {
        return ProgramName;
    }

    public long getRequiredMemory() {
        return RequiredMemory;
    }
    
   public void AddInstruction(Instruction NewInstruction)
        throws InvalidInstructionException {

    if (NewInstruction == null) {
        throw new InvalidInstructionException(
                "Instruction cannot be null.");
    }

    if (!Instructions.isEmpty()) { 
        Instruction LastInstruction =Instructions.get(Instructions.size() - 1);
        if (LastInstruction.getOperation()==Instruction.Opcode.HALT) {
            throw new InvalidInstructionException(
                    "Cannot add instructions after HALT.");
        }
    }

    Instructions.add(NewInstruction);
}
    
    public Instruction GetInstruction(int index)
    { 
        if(index<0||index>=Instructions.size())
            return null;
       return Instructions.get(index);
    }
    public int InstructionsCount()
    {
     return Instructions.size();
    }
    
    
     public boolean IsValidProgram(){
       
           if(Instructions.isEmpty())
               return false;
           
           Instruction LastInstruction = Instructions.get(Instructions.size()- 1);
           
           return LastInstruction.getOperation()== Instruction.Opcode.HALT;
       
       }
}

 
