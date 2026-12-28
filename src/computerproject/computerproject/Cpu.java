package computerproject;

import computerproject.Exceptions.DivisionByZeroException;
import computerproject.Exceptions.InvalidInstructionException;
import computerproject.Exceptions.InvalidMemoryAddressException;

public class Cpu {

    private String Model = "";
    private int NumberOfCores = 0;
    private double ClockSpeed = 0;

    private int AccumulatorRegister = 0;
    private int ProgramCount = 0;

    private boolean IsHalted = false;

    public Cpu() {
    }

    public Cpu(String Model, int NumberOfCores, double ClockSpeed) {
        
          setModel(Model);

    if (!setNumberOfCores(NumberOfCores)) {
        throw new IllegalArgumentException("Number of cores must be positive.");
                
    }

    if (!setClockSpeed(ClockSpeed)) {
        throw new IllegalArgumentException( "Clock speed must be positive and finite.");
              
    }
    }

    public void setModel(String Model) {
        
       if (Model == null || Model.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "CPU model cannot be null or empty.");
    }

    this.Model = Model.trim();
    }

    public boolean setNumberOfCores(int NumberOfCores) {

        if (NumberOfCores > 0) {
            this.NumberOfCores = NumberOfCores;
            return true;
        }

        return false;
    }

    public boolean setClockSpeed(double ClockSpeed) {

       
    if (ClockSpeed>0&&Double.isFinite(ClockSpeed)) {
        this.ClockSpeed = ClockSpeed;
        return true;
    }

    return false;
    }

    public String getModel() {
        return Model;
    }

    public int getNumberOfCores() {
        return NumberOfCores;
    }

    public double getClockSpeed() {
        return ClockSpeed;
    }

    public int getAccumulatorRegister() {
        return AccumulatorRegister;
    }

    public int getProgramCount() {
        return ProgramCount;
    }

    public boolean getIsHalted() {
        return IsHalted;
    }

    public void DisplayCPUSpecifications() {

        System.out.println("-----------------------------------------");
        System.out.println("        Display CPU Specifications       ");
        System.out.println("-----------------------------------------");
        System.out.println("Model : " + Model);
        System.out.println("Number Of Cores : " + NumberOfCores);
        System.out.println("Clock Speed : " + ClockSpeed);
        System.out.println("Accumulator Register : " + AccumulatorRegister);
        System.out.println("ProgramCount : " + ProgramCount);
        System.out.println("-----------------------------------------");
    }

    public void ResetCPURegisters() {

        ProgramCount = 0;
        AccumulatorRegister = 0;
        IsHalted = false;
    }

    public void IncrementProgramCount() {
        ProgramCount++;
    }

    

  public Instruction FetchInstruction(RAM MainMemory)
        throws InvalidInstructionException,
               InvalidMemoryAddressException{

    if (MainMemory==null) {
        throw new InvalidInstructionException("RAM cannot be null.");
    } 
    return MainMemory.ReadInstruction(ProgramCount);
}
  

    public Instruction.Opcode DecodeInstruction( Instruction CurrentInstruction)
           
            throws InvalidInstructionException {

        if (CurrentInstruction == null) {
            throw new InvalidInstructionException(
                    "Cannot decode a null instruction.");
        }

        return CurrentInstruction.getOperation();
    }

   

    public void ExecuteInstruction( Instruction CurrentInstruction, RAM MainMemory)
            throws InvalidInstructionException,
                   DivisionByZeroException,
                   InvalidMemoryAddressException {

        if (CurrentInstruction==null){
            throw new InvalidInstructionException(
                    "Cannot execute a null instruction.");
        }
        
        Instruction.Opcode DecodedOperation = DecodeInstruction(CurrentInstruction); 
        
        switch (DecodedOperation) {

            case LOAD:

                AccumulatorRegister =
                        CurrentInstruction.getOperand();

                break;

            case ADD:

                AccumulatorRegister +=
                        CurrentInstruction.getOperand();

                break;

            case SUB:

                AccumulatorRegister -=
                        CurrentInstruction.getOperand();

                break;

            case DIV:

                if (CurrentInstruction.getOperand() == 0) {
                    throw new DivisionByZeroException(
                            "Cannot divide by zero.");
                }

                AccumulatorRegister /=
                        CurrentInstruction.getOperand();

                break;

            case STORE:

                if (MainMemory == null) {
                    throw new InvalidInstructionException(
                            "RAM is not initialized.");
                }

                MainMemory.WriteMemory(
                        CurrentInstruction.getOperand(),
                        AccumulatorRegister);

                break;

            case PRINT:
                System.out.println(
                        "ACC = " + AccumulatorRegister);
                break;
            case HALT:

                IsHalted = true;

                break;

            default:

                throw new InvalidInstructionException(
                        "Unsupported instruction: "
                        + CurrentInstruction.getOperation());
        }

        IncrementProgramCount();
    }

  

   public void ExecuteProgram(RAM MainMemory)
        throws InvalidInstructionException,
               DivisionByZeroException,
               InvalidMemoryAddressException {

    if (MainMemory == null) {
        throw new InvalidInstructionException("RAM cannot be null.");
    }

    ResetCPURegisters();

    while (!IsHalted){
        
        Instruction CurrentInstruction = FetchInstruction(MainMemory);
        ExecuteInstruction(CurrentInstruction, MainMemory);
    }

    }
}