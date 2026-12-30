package network;
import java.util.Random;
import java.util.ArrayList;

public class Layer {

    ArrayList<Double> weights = new ArrayList<>();
    Random random = new Random();

    Layer(int numInputs, int numNeurons){
        for (int i = 0 ; i < numInputs ; i++){
            weights.add(random.nextDouble(Math.max(0 , 2/numInputs)));
        }
    }

}
