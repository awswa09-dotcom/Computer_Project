
package computerproject;

import computerproject.Exceptions.InvalidInstructionException;
import computerproject.Exceptions.InvalidMemoryAddressException;
import java.util.ArrayList;

public class RAM {
    
    private ArrayList<Object> Memory;
    private long TotalCapacity;
    private long UsedMemory; 

    public RAM(long TotalCapacity ) {
      
        if (TotalCapacity < 0 || TotalCapacity>Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Invalid RAM capacity.");
        }

        this.TotalCapacity = TotalCapacity;
        this.UsedMemory = 0;
        this.Memory = new ArrayList<>(); 
        for (int i = 0; i < (int) TotalCapacity; i++) {
            Memory.add(null);
        }
        
    }
    
    public RAM(){
        this(0);
    }

    public long getTotalCapacity() {
        return TotalCapacity;
    }

    public long getUsedMemory() {
        return UsedMemory;
    }
   
     public long AvailableMemory(){
         return TotalCapacity - UsedMemory;
     }
     
     public boolean AllocateMemory(long Amount){
        if(Amount<=0)
           return false;
        
        if(Amount>(AvailableMemory()))
            return false;
        
        UsedMemory+=Amount;
        return true;
      }
     
     public void DisplayMemoryInformation(){
       System.out.println("-----------------------------------------");
        System.out.println("       Display Memory Information       ");
       System.out.println("-----------------------------------------");
        System.out.println("Total Capacity : " + TotalCapacity);
       System.out.println("Used Memory: " + UsedMemory);
       System.out.println("Available Memory : " + AvailableMemory());
       System.out.println("-----------------------------------------");
     }
    
     public boolean ReleaseMemory(long Amount){  
         if (Amount<=0)
             return false;
         if(Amount>UsedMemory)
             return false; 
        long NewUsedMemory = UsedMemory - Amount;

        for (long i = NewUsedMemory; i < UsedMemory; i++) {
            Memory.set((int)i, null);
        }

        UsedMemory = NewUsedMemory;
        return true;
      }
     
     
     public void ClearMemory() {

        for (int i = 0; i < Memory.size(); i++) {
            Memory.set(i, null);
        } 
        UsedMemory = 0;
    }
    
    public void WriteMemory(long Address, int Value)
            throws InvalidMemoryAddressException {

        if (Address < 0 || Address >= UsedMemory) {
            throw new InvalidMemoryAddressException(
                    "Invalid memory address: " + Address);
        }

        Memory.set((int) Address, Value);
    }
 
      public Integer ReadMemory(long Address)
            throws InvalidMemoryAddressException{
          
        if (Address < 0 || Address >= UsedMemory){
            throw new InvalidMemoryAddressException(
                    "Invalid memory address: " + Address);
        }

        Object Value = Memory.get((int)Address);

        if (!(Value instanceof Integer)){
            throw new InvalidMemoryAddressException(
                    "Memory address does not contain integer data: " + Address);
        }

        return (Integer) Value;
    }
      
       public void WriteInstruction(long Address, Instruction NewInstruction)
            throws InvalidMemoryAddressException,
                   InvalidInstructionException {

        if (Address < 0 || Address >= UsedMemory) {
            throw new InvalidMemoryAddressException(
                    "Invalid memory address: " + Address);
        }

        if (NewInstruction == null) {
            throw new InvalidInstructionException(
                    "Cannot store a null instruction.");
        }

        Memory.set((int) Address, NewInstruction);
    }
     public Instruction ReadInstruction(long Address)
            throws InvalidMemoryAddressException,
                   InvalidInstructionException {

        if (Address < 0 || Address >= UsedMemory) {
            throw new InvalidMemoryAddressException(
                    "Invalid memory address: " + Address);
        }

        Object Value = Memory.get((int) Address);

        if (!(Value instanceof Instruction)) {
            throw new InvalidInstructionException(
                    "No instruction found at memory address: " + Address);
        }

        return (Instruction) Value;
    }

    
}
