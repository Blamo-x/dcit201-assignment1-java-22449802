// Name: Appiah Kwame Oheneba Agyabinti
// Student ID: 22449802
// Question 2 - Inheritance
public class Taxi extends Vehicle{
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, 4 , baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if(airConditioned){
            return fare + (20.0/100 * fare);
        }
        return fare;
    }

    @Override
    public String getDetails(){
        if(airConditioned){
            return super.getDetails()+ " | A/C: Yes";
        }
        return super.getDetails()+ " | A/C: No";
    }

}
