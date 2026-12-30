package activations;

public class ReLU {
    private double ReLU_output;

    public ReLU(double input){
        if(input < 0 ){
            input = 0;
        }
        this.ReLU_output = input;

    }

    public double getReLU_output() {
        return ReLU_output;
    }
}
