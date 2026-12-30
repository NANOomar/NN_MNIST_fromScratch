package network;
import activations.ReLU;
import data.MNISTLoader;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Random;
import java.util.ArrayList;

public class Layer{

    private ArrayList<ArrayList<Double>> weights = new ArrayList<>();
    ArrayList<Double> biases = new ArrayList<>();
    private Random random = new Random();


    Layer(int numInputs, int numNeurons) throws IOException {
        super();
        double n = Math.sqrt(2.0/numInputs);

        for (int i = 0 ; i < numNeurons ; i++){
            ArrayList<Double> row = new ArrayList<>();
            for(int j = 0 ; j < numInputs ; j++){
                row.add(random.nextDouble(-n, n));
            }
            weights.add(row);
            biases.add(0.0);
        }
    }

    public ArrayList<Double> forward(ArrayList<Double> input) {
        ArrayList<Double> output = new ArrayList<>();

        for (int i = 0; i < weights.size(); i++) {
            Neuron neuron = new Neuron(weights.get(i), biases.get(i));
            double sum = neuron.getNeuronOutput(input);
            output.add(new ReLU(sum).getReLU_output());
        }
        return output;
    }

    public ArrayList<ArrayList<Double>> getWeights() {
        return weights;
    }

    public static void main(String[] args) throws IOException {
        Layer layer = new Layer(3, 2);
        ArrayList<Double> input = new ArrayList<>(java.util.List.of(1.0, 2.0, 3.0));
        System.out.println(layer.forward(input));
    }
}
