// Name: Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 2 - Inheritance

public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) * 1.5;
    }
    @Override
    public String getDetails(){
        if(hasWifi){
            return super.getDetails()+ " | Wi-Fi: Yes";
        }
        return super.getDetails()+ " | Wi-Fi: No";
    }
}
