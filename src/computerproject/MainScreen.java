
package computerproject; 
import java.util.InputMismatchException;
import computerproject.Exceptions.ComputerException;
import computerproject.Exceptions.ComputerPoweredOffException;
import computerproject.Exceptions.DivisionByZeroException;
import computerproject.Exceptions.InsufficientMemoryException;
import computerproject.Exceptions.InvalidInstructionException;
import computerproject.Exceptions.InvalidMemoryAddressException;
import java.util.Scanner;

public class MainScreen {
    
    public static Computer Pc;
    private static ProgramBuilder Builder;
    private static Scanner input  = new Scanner(System.in);

   enum enOptions {
    CreateComputer,                  
    PowerComputer,                   
    ViewComputer,                  
    DisplayAvailableRam,           
    DisplayUsedRam,               
    AllocateRamAndReleaseRam,         
    DisplayAvailableStorageCapacity,  
    ReadDataFromStorage,             
    WriteDataToStorage,               
    ConnectPeripheral,                
    DisConnectPeripheral,             
    DisplayConnectedDevices,          
    ReplaceStorage,                  
    UpgradeRAM,                      
    ReplaceCPU,
    DemonstratePolymorphism,
    BuildProgram,
    ExecuteProgram,
    Exit                             
}
    
    
    private static Cpu ChooseCPU(){
        String Modle;
        int Cores;
        double clkSpeed;
        System.out.println("1-)Enter Model : ");
        Modle = input.next();
        
        System.out.println("2-)Enter Number of cores : ");
        Cores = input.nextInt();
        
        while(Cores<=0){
            System.out.println("Pls Enter Correct number of cores!");
            Cores = input.nextInt();
        } 
        
        System.out.println("3-)Enter clk Speed : ");
        clkSpeed = input.nextDouble();
        
          while(clkSpeed<=0){
            System.out.println("Pls Enter Correct clkSpeed!");
            clkSpeed = input.nextDouble();
        }
          
          
          
        Cpu cpu = new Cpu(Modle, Cores, clkSpeed);
      
        return cpu; 
    }
    
    private static RAM ChooseRAM() {

    System.out.println("Enter Total Capacity : ");
    long TotalCapacityRAM = input.nextLong();

    while(TotalCapacityRAM <= 0) {

        System.out.println("Please Enter a Valid Capacity!");
        TotalCapacityRAM = input.nextLong();

    }

    return new RAM(TotalCapacityRAM);
}
    private static Storage ChooseStorage(){
         String DeviceName;
         long TotalCapacity;
         int Choice;
         
          System.out.println("Choose Storage Type:");
          System.out.println("1-) HDD");
          System.out.println("2-) SSD");
          
          Choice = input.nextInt();
          
          while(Choice<1||Choice>2)
          {
            System.out.println("Invalid choice! Try again:");
            Choice = input.nextInt();
          }
          
          System.out.println("Enter Device Name:");
          DeviceName = input.next();
          
           System.out.println("Enter Total Capacity:");
           
           TotalCapacity = input.nextLong();
           
           while (TotalCapacity <= 0) {
             System.out.println("Please enter a valid capacity:");
             TotalCapacity = input.nextLong();
              }
           
           if(Choice==1)
               return new HDD(DeviceName, TotalCapacity);
           
          return new SSD(DeviceName, TotalCapacity);
          
          
          
    }
      
    
    private static void ReadDataFromStorage(){
    
        if(!Pc.IsPowerOn())
        {
        System.out.println("Please turn on the computer first!");
         return ;
        }
            
        long Amount; 
            System.out.println("Enter amount of data to read:");
            Amount = input.nextLong(); 
        
            if(Amount<=0){
              System.out.println("Invalid amount!");
              return;
            }
            
           boolean Result = Pc.getStorage().ReadData(Amount);
           
           if(Result)
           {
             System.out.println("Data read successfully!");
           }
           else 
           {
               System.out.println("Failed to read data!");
           }
            
    }
     private static void WriteDataToStorage(){
    
        if(!Pc.IsPowerOn())
        {
        System.out.println("Please turn on the computer first!");
         return ;
        }
            
        long Amount; 
            System.out.println("Enter amount of data to Write:");
            Amount = input.nextLong(); 
        
            if(Amount<=0){
              System.out.println("Invalid amount!");
              return;
            }
            
           boolean Result = Pc.getStorage().WriteData(Amount);
           
           if(Result)
           {
             System.out.println("Data Write successfully!");
           }
           else 
           {
               System.out.println("Failed to Write data!");
           }
            
    }
    
     private static void ConnectPeripheral(){
         int Type;
         boolean Result;
        
         System.out.println("Please Enter peripheral type to connect : ");
         System.out.println("1-)Printer.");
         System.out.println("2-)Keyboard."); 
         
         Type =input.nextInt();
         
         while(Type<1||Type>2)
         {
              System.out.println("Invalid choice! Try again:");
              Type = input.nextInt();
         }
         String Name;
         if(Type==1){
            
             System.out.println("Please Enter Name of the printer ? ");
             Name = input.next();
             Result = Pc.ConnectDevice(new Printer(Name));
         }
         else
         {
             boolean IsWireless;
             char ch = 'N';
            System.out.println("Please Enter Name of the Keyboard ? ");
             Name = input.next();
             System.out.println("Is Keyboard Wireless (Y\\N)? ");
             ch = input.next().charAt(0);
             
             if(ch=='Y'||ch=='y')
             {
                 IsWireless = true;
             }
             else 
                 IsWireless = false;
            
             Result = Pc.ConnectDevice(new Keyboard(Name,IsWireless));
         }
         
         if(Result)
             System.out.println("Connected Successfully!");
         else 
             System.out.println("Connected Fails!"); 
     }
     
     public static Connectable ChoosenDevice(){
         int Choice;
         int NumberOfConnectedDevices = Pc.GetNumberOfConnectedDevices();
         
        Pc.DisplayConnectedDevices();
        if (NumberOfConnectedDevices == 0) { 
        return null;
         }
        
        
        Choice =input.nextInt();
        while(Choice<1||Choice>NumberOfConnectedDevices)
        {
            System.out.println("Invalid Choice, pls Enter another : ");
            Choice=  input.nextInt();
        }
        
       return Pc.GetConnectedDevice(Choice-1);
        
        
     }
     public static void DisConnectDevice()
     {
     
       Connectable Device = ChoosenDevice();
       
       
        if (Device == null)
        return;
        
      if(Pc.DisConnectDevice(Device))
      {
          System.out.println("Disconnected Successfully!");
      }
      else 
             System.out.println("Disconnected Fails!");
     }
    
    private static void DisplayConnectedDevices()
    {
     Pc.DisplayConnectedDevices();
    }
    
    private static void ReplaceStorage()
    {
     if (Pc.IsPowerOn()) {
        System.out.println("Please turn off the computer first!");
        return;
    }

    System.out.println("Enter the new storage specifications:");
    Storage NewStorage = ChooseStorage();

    if (Pc.ReplaceStorage(NewStorage)) {
        System.out.println("Storage replaced successfully!");
    } else {
        System.out.println("Failed to replace storage!");
    }
    }
    
    private static void UpgradeRAM() {

    if (Pc.IsPowerOn()) {
        System.out.println("Please turn off the computer first!");
        return;
    }

    System.out.println("Enter New RAM Specifications:");
    RAM NewRAM = ChooseRAM();

    if (Pc.ReplaceRam(NewRAM)) {
        System.out.println("RAM Upgraded Successfully!");
    } else {
        System.out.println("Failed to Upgrade RAM!");
    }
}
    private static void ReplaceCPU() {

    if (Pc.IsPowerOn()) {
        System.out.println("Please turn off the computer first!");
        return;
    }

    System.out.println("Enter New CPU Specifications:");
    Cpu NewCPU = ChooseCPU();

    if (Pc.ReplaceCPU(NewCPU)) {
        System.out.println("CPU Replaced Successfully!");
    } else {
        System.out.println("Failed to Replace CPU!");
    }
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    private static void CreateComputerScreen(){ 
        
        
    if(Pc != null) {
        System.out.println("Computer already exists!");
        return;
    }

       Computer NewPc = new Computer();
        
       
        String ComputerName ;
        
        System.out.println("Please Enter Computer Specifications :-");
        System.out.println("---------------------------------------");
         System.out.println("********************************");
        System.out.println("pls Enter Computer Name : ");
          ComputerName = input.next();
          NewPc.setName(ComputerName);
         System.out.println("********************************");
        
        System.out.println("---------------------------------------");
        System.out.println("CPU Specifications :-)"); 
        System.out.println("---------------------------------------");
        NewPc.setCpu(ChooseCPU());
        System.out.println("---------------------------------------");
        System.out.println("RAM Specifications :-)");
        System.out.println("---------------------------------------");
         NewPc.setRam(ChooseRAM());
        System.out.println("---------------------------------------");
        System.out.println("Storage Specifications :-)");
        System.out.println("---------------------------------------");
        NewPc.setStorage(ChooseStorage());
        System.out.println("---------------------------------------");
        
        Pc = NewPc;
        System.out.println("Computer Created Successfully:-)"); 
    }
    
    private static void DisplayComputerSpecifications(){ 
    Pc.DisplayComputerSpecifications(); 
    }
    
    private static void PowerComputer(){
        
         
        int Choice;
        System.out.println("1-)On\n2-)Off");
        Choice = input.nextInt();
        while(Choice<1||Choice>2)
        {
            System.out.println("Invalid,please enter correct choice :");
            Choice = input.nextInt();
        }
        
        if(Choice==1){
            Pc.PowerOn();
        }
        else{
            Pc.ShutDown();
        }
         
    }
    
    private static void DisplayAvailableRAM(){
         
        System.out.println("Available Ram : "+ Pc.getRam().AvailableMemory()); 
         
    }
    private  static  void DisplayUsedRam(){
         
          System.out.println("Used Ram : "+ Pc.getRam().getUsedMemory());
            
    }
    private static void DisplayAvailableStorage(){
        
        System.out.println("Available Storage : "+Pc.getStorage().GetAvailableSpace());
          
    }
    private static void AllocateAndRelease(){
         
        if(!Pc.IsPowerOn()){
            System.out.println("The Computer status is off, pls go power on the computer then return to allocate or release");
            return;
        }
      
        int Choice;
         System.out.println("Do you want to\n1-)Allocate RAM\n2-)Release RAM\n3-)Write to RAM\n4-)Read from RAM");
        Choice = input.nextInt();
         while(Choice<1||Choice>4)
        {
            System.out.println("Invalid,please enter correct choice :");
            Choice = input.nextInt();
        }
        
        if(Choice==1){
            
            System.out.print("Enter Amount to Alocate :");
            long Amount = input.nextLong();
            
            if(Pc.getRam().AllocateMemory(Amount)){
                System.out.println("Alocated Successfully!");
            }
            else{
                 System.out.println("Alocated Faild!");
            } 
        }
        
        else if(Choice==2){
        System.out.print("Enter Amount to Relaese :");
         long Amount = input.nextLong();

    if(Pc.getRam().ReleaseMemory(Amount)){
        System.out.println("Released Successfully!");
    }
    else{
         System.out.println("Released Faild!");
    }
}
else{
    System.out.print("Enter Address :");
    long Address = input.nextLong();

    try{
        if(Choice==3){
            System.out.print("Enter Value :");
            int Value = input.nextInt();
            Pc.getRam().WriteMemory(Address, Value);
            System.out.println("Value written successfully!");
        }
        else{
            System.out.println("Value = " + Pc.getRam().ReadMemory(Address));
        }
    }
    catch(InvalidMemoryAddressException ex){
        System.out.println("Memory Address Error: " + ex.getMessage());
    }

             
        }
     
       
    }
    private static void DemonstratePolymorphism()
    {
         
          System.out.println("\n===========Polymorphism Demo===========\n");
        
        System.out.println("\n--- Storage Polymorphism ---");

        
        Storage HDDDevice = new HDD("HDD",1000);
        Storage SSDDevice = new SSD("SSD",500);
        
        System.out.println("Demo using HDD :-");
        
        HDDDevice.WriteData(300);
        HDDDevice.ReadData(100);
        
         System.out.println("Demo using SSD :-"); 
         SSDDevice.WriteData(300);
          SSDDevice.ReadData(100);
         
         System.out.println("\n--- Peripheral Polymorphism ---");
         
         Connectable PrinterDevice = new Printer("HP Printer");
         Connectable KeyboardDevice = new Keyboard("Logitech", true);
         
           System.out.println("\nUsing Printer:");
           
           PrinterDevice.Connect();
           PrinterDevice.Disconnect();
           
            System.out.println("\nUsing Keyboard:");

            KeyboardDevice.Connect();
             KeyboardDevice.Disconnect();

    
    
    }
    
    private static void BuildProgramScreen() {

    System.out.println("========== Build New Program ==========");

    System.out.print("Enter Program Name: ");
    String ProgramName = input.next();

    System.out.print("Enter Required Memory: ");
    long RequiredMemory = input.nextLong();

    Builder = new ProgramBuilder();
    Builder.CreateProgram(ProgramName, RequiredMemory);

     AddInstructions();

}
 private static void AddInstructions() {

    int Choice;
    boolean Finished = false;

    do {
        System.out.println("\n========== Add Instruction ==========");
        System.out.println("1-) LOAD");
        System.out.println("2-) ADD");
        System.out.println("3-) SUB");
        System.out.println("4-) DIV");
        System.out.println("5-) STORE");
        System.out.println("6-) PRINT");
        System.out.println("7-) HALT");
        System.out.println("8-) Finish Adding Instructions");

        System.out.print("Choose Instruction: ");
        Choice = input.nextInt();

        Instruction.Opcode Operation = null;
        Integer Operand = null;

        switch (Choice) {
            case 1: Operation = Instruction.Opcode.LOAD; break;
            case 2: Operation = Instruction.Opcode.ADD; break;
            case 3: Operation = Instruction.Opcode.SUB; break;
            case 4: Operation = Instruction.Opcode.DIV; break;
            case 5: Operation = Instruction.Opcode.STORE; break;
            case 6: Operation = Instruction.Opcode.PRINT; break;

            case 7:
                Operation = Instruction.Opcode.HALT;
                Finished = true;
                break;

            case 8:
                System.out.println("Program finished. HALT instruction will be added automatically.");
                Operation = Instruction.Opcode.HALT;
                Finished = true;
                break;
            default:
                System.out.println("Invalid choice!");
                continue;
        }

        if (Operation == Instruction.Opcode.LOAD ||
            Operation == Instruction.Opcode.ADD ||
            Operation == Instruction.Opcode.SUB ||
            Operation == Instruction.Opcode.DIV ||
            Operation == Instruction.Opcode.STORE) {

            System.out.print("Enter Operand: ");
            Operand = input.nextInt();
        }

        if (Operation!=null) {
            try {
                Builder.AddInstruction(Operation, Operand);
                System.out.println("Instruction added successfully!");
            }
            catch (InvalidInstructionException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

    } while (!Finished);    
}
    
    private static void ExecuteProgramScreen() {

    if (Builder == null || Builder.getCurrentProgram() == null) {
        System.out.println("Error: No program has been created yet.");
        return;
    }

    try {
        Pc.ExecuteProgram(Builder.getCurrentProgram()); 
        
    } catch (ComputerPoweredOffException ex) {
        System.out.println("Execution Failed: " + ex.getMessage());
    } catch (InsufficientMemoryException ex) {

        System.out.println("Memory Error: " + ex.getMessage());

    } catch (DivisionByZeroException ex) {

        System.out.println("Arithmetic Error: " + ex.getMessage());

    } catch (InvalidMemoryAddressException ex) {

        System.out.println("Memory Address Error: " + ex.getMessage());

    } catch (InvalidInstructionException ex) {

        System.out.println("Instruction Error: " + ex.getMessage()); 
    }  
}
    
    
    
    
    
    private static void Perform(enOptions Option){
    
     switch (Option) {
    case CreateComputer:
        CreateComputerScreen();
        break;

    case PowerComputer:
        PowerComputer();
        break;

    case ViewComputer:
        DisplayComputerSpecifications();
        break;

    case DisplayAvailableRam:
        DisplayAvailableRAM();
        break;

    case DisplayUsedRam:
        DisplayUsedRam();
        break;

    case AllocateRamAndReleaseRam:
        AllocateAndRelease();
        break;

    case DisplayAvailableStorageCapacity:
        DisplayAvailableStorage();
        break;
    

    case ReadDataFromStorage:
            ReadDataFromStorage();
            break;

        case WriteDataToStorage:
            WriteDataToStorage();
            break;

        case ConnectPeripheral:
            ConnectPeripheral();
            break;

        case DisConnectPeripheral:
            DisConnectDevice();
            break;

        case DisplayConnectedDevices:
            DisplayConnectedDevices();
            break;

        case ReplaceStorage:
            ReplaceStorage();
            break;

        case UpgradeRAM:
            UpgradeRAM();
            break;

        case ReplaceCPU:
            ReplaceCPU();
            break;
        case DemonstratePolymorphism :
            DemonstratePolymorphism();
            break;
            case BuildProgram:
             BuildProgramScreen();
            break; 
            case ExecuteProgram:
            ExecuteProgramScreen();
            break;
           case Exit:
            break;

        default:
            System.out.println("Invalid Choice!");
            break;
}
    
    
    }
    public static int Choice() {

    int Choice;

    System.out.println("Please Enter option : ");
    Choice = input.nextInt();

    while(Choice > 19 || Choice < 1) {
        System.out.println("Invalid, Pls Enter another choice :");
        Choice = input.nextInt();
    }

    return Choice;
}
      public static void DisplayMenu()
      { 
          
        System.out.println("---------------------------------------------------");
        System.out.println("                     Main Menu                     ");
        System.out.println("---------------------------------------------------");
        System.out.println("1-)Create a Computer");
        System.out.println("2-)Power Computer(On,Off)");
        System.out.println("3-)View computer's hardware specifications");
        System.out.println("4-)Display available RAM");
        System.out.println("5-)Display Used Ram");
        System.out.println("6-)Allocate RAM,Release RAM"); 
        System.out.println("7-)Display Available Storage Capacity");  
        System.out.println("8-) Read Data From Storage");
        System.out.println("9-) Write Data To Storage"); 
        System.out.println("10-) Connect Peripheral");
        System.out.println("11-) Disconnect Peripheral");
        System.out.println("12-) Display Connected Devices"); 
        System.out.println("13-) Replace Storage");
        System.out.println("14-) Upgrade RAM");
        System.out.println("15-) Replace CPU"); 
        System.out.println("16-)Demonstrate Polymorphism");
        System.out.println("17-) Build a Program");
        System.out.println("18-) Execute a Program");
        System.out.println("19-) Exit"); 
        System.out.println("---------------------------------------------------");
        
      }
      public static  void RUN()
    {
              while(true){
                  DisplayMenu();

        try{
            int SelectedChoice = Choice();

            if(SelectedChoice==19)
            {break;}

            if (Pc == null&&SelectedChoice!= 1&&SelectedChoice!=16&&SelectedChoice!=17){
                System.out.println("Please Create Computer first!");
                continue;
            }

            Perform(enOptions.values()[SelectedChoice - 1]);
        }
        catch(InputMismatchException ex){
            System.out.println("Invalid input! Please enter a valid number.");
            input.nextLine();
        }
        catch(IllegalArgumentException ex){
            System.out.println("Error: " + ex.getMessage());
        }
    }
}
      
}
    
    
    
    
    
    
    

