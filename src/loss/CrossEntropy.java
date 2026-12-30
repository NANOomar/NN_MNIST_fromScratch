package loss;

import java.util.ArrayList;
import java.util.Arrays;

public class CrossEntropy {
    private double loss;

    CrossEntropy(ArrayList<Double> outputs , ArrayList<Double> predictions){
        double sum = 0;

        for(int i = 0 ; i < outputs.size() ; i++){
            sum += outputs.get(i) * Math.log(Math.max(predictions.get(i), 1e-15));
        }
        this.loss = (-sum);
    }

    public double getLoss() {
        return loss;
    }


    public static void main(String[] args) {
        ArrayList<Double> outputs1 = new ArrayList<>(Arrays.asList(1.0, 0.0, 0.0));
        ArrayList<Double> predictions1 = new ArrayList<>(Arrays.asList(0.999, 0.0005, 0.0005));

        CrossEntropy ce1 = new CrossEntropy(outputs1, predictions1);
        System.out.println("Test 1 (perfect predictions, expect ~0.0010): "
                + ce1.getLoss());
    }
}
