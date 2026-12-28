 
package computerproject;

import computerproject.Exceptions.InvalidInstructionException;

 
public class Instruction {
    
    public enum Opcode{
        LOAD,
        ADD,
        SUB,
        DIV,
        STORE,
        PRINT,
        HALT
    } 
     
    private Opcode Operation;
    private Integer Operand;
     

    public Instruction(Opcode Operation, Integer Operand) throws InvalidInstructionException{
         
    
        if(Operation == null)
        {
            throw  new  InvalidInstructionException("Instruction operation cannot be null.");
        }   
        
        boolean RequiresOperation = 
                Operation==Opcode.ADD||
                Operation==Opcode.DIV||
                Operation==Opcode.LOAD ||
                Operation==Opcode.SUB ||
                Operation==Opcode.STORE;
                 
               
            if(RequiresOperation && Operand == null)
            {
              throw  new InvalidInstructionException("This instruction requires an operand.");
            }
         
            
            if(!RequiresOperation&&Operand!=null)
            {
             throw new InvalidInstructionException("This instruction does not accept an operand.");
            }
            
            
              this.Operation = Operation;
              this.Operand = Operand;
    }

    public Opcode getOperation() {
        return Operation;
    }

    public Integer getOperand() {
        return Operand;
    }
    
   
     
    
}
