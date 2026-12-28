 
package computerproject;
 
public abstract class Storage {
    private String DeviceName;
    private long TotalCapacity;
    private long UsedCapacity;

   public Storage(String DeviceName, long TotalCapacity) {
       
    if (DeviceName == null || DeviceName.trim().isEmpty()) {
        throw new IllegalArgumentException("Device name cannot be empty.");
    }
    
    if (TotalCapacity <=0) {
        throw new IllegalArgumentException("Storage capacity must be positive.");
    } 
    
    this.DeviceName = DeviceName.trim();
    this.TotalCapacity = TotalCapacity;
    this.UsedCapacity = 0;
    
   }
     
    public String getDeviceName() {
        return DeviceName;
    }

    public long getTotalCapacity() {
        return TotalCapacity;
    }

    public long getUsedCapacity() {
        return UsedCapacity;
    }
    public long GetAvailableSpace(){
    return (TotalCapacity - UsedCapacity);
    }
    public boolean StoreData(long Amount){
        if(Amount<=0)return false;
        if(Amount>(GetAvailableSpace())) return false;
        
        UsedCapacity+=Amount;
        return true;
    }
    
    public boolean RemoveData(long Amount){
        if(Amount<=0) return false;
        if(Amount>(UsedCapacity))return false;
        
        UsedCapacity-=Amount;
        return true;
    }
    
    public abstract boolean ReadData(long amount);
    public abstract boolean WriteData(long amount);
    
    public void DisplaySpecifications() {
        System.out.println("-----------------------------------------");
       System.out.println("      Display Storage Specifications      ");
       System.out.println("------------------------------------------");
       System.out.println("Device Name : " + DeviceName);
       System.out.println("Total Capacity : " + TotalCapacity);
       System.out.println("Used Capacity : " + UsedCapacity);
       System.out.println("Available Storage : " + GetAvailableSpace());
       System.out.println("-----------------------------------------");
    }
    
    
    
    
}
