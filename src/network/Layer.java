package network;
import activations.ReLU;
import activations.Softmax;
import data.MNISTLoader;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Random;
import java.util.ArrayList;

public class Layer{

    private ArrayList<ArrayList<Double>> weights = new ArrayList<>();
    ArrayList<Double> biases = new ArrayList<>();
    ArrayList<Double> inputs = new ArrayList<>();
    ArrayList<ArrayList<Double>> G_weights = new ArrayList<>();
    ArrayList<Double> G_biases = new ArrayList<>();
    ArrayList<Double> sums;
    ArrayList<Integer> answers = new ArrayList<>();
    private Random random = new Random();
    double alpha;
    boolean outputLayer;


    Layer(int numInputs, int numNeurons) throws IOException {
        super();
        double n = Math.sqrt(2.0/numInputs);
        this.alpha = 0.1;
        G_weights.add(new ArrayList<>(Collections.nCopies(numInputs, 0.0)));
        G_biases.add(0.0);

        for (int i = 0 ; i < numNeurons ; i++){
            ArrayList<Double> row = new ArrayList<>();
            for(int j = 0 ; j < numInputs ; j++){
                row.add(random.nextDouble(-n, n));
            }
            weights.add(row);
            biases.add(0.0);
        }
    }

    public ArrayList<Double> forward(ArrayList<Double> input , boolean isOutputLayer) {
        outputLayer = isOutputLayer;
        ArrayList<Double> output = new ArrayList<>();
        sums = new ArrayList<>();
        inputs = input;
        double sum = 0;

        for (int i = 0; i < weights.size(); i++) {
            sum = new Neuron(weights.get(i), biases.get(i)).getNeuronOutput(input);
            sums.add(sum);

        }

        if(!isOutputLayer){
            for (int i = 0; i < weights.size(); i++) {
                output.add(new ReLU(sums.get(i)).getReLU_output());
            }
            return output;
        }
        else {

            return new Softmax(sums).getSoftmax_output();
        }



    }
////////////////////////// i din;t understand this part AYAYYAAYY  // AI
public ArrayList<Double> backward(ArrayList<Double> grad) {
    // one gradient per INPUT, to send to the previous layer
    ArrayList<Double> prevGrad = new ArrayList<>(Collections.nCopies(inputs.size(), 0.0));

    for (int i = 0; i < weights.size(); i++) {      // each neuron
        double delta = grad.get(i);
        if (!outputLayer && sums.get(i) <= 0) delta = 0;

        G_biases.set(i, delta);
        for (int j = 0; j < inputs.size(); j++) {   // each input
            G_weights.get(i).set(j, inputs.get(j) * delta);
            prevGrad.set(j, prevGrad.get(j) + weights.get(i).get(j) * delta);
        }
    }
    return prevGrad;
}

    public void update() {
        for (int i = 0; i < weights.size(); i++) {            // for each neuron
            for (int j = 0; j < weights.get(i).size(); j++) { // for each weight
                double newWeight = weights.get(i).get(j) - alpha * G_weights.get(i).get(j); // step against the gradient
                weights.get(i).set(j, newWeight);             // store it
            }
            biases.set(i, biases.get(i) - alpha * G_biases.get(i));     // update the bias the same way
        }
    }
////////////////////////////////////////////////////////////////////////////////////////////////////

    public ArrayList<ArrayList<Double>> getWeights() {
        return weights;
    }

    public static void main(String[] args) throws IOException {
        Layer layer = new Layer(2, 2);
        ArrayList<Double> input = new ArrayList<>(java.util.List.of(1.0, 2.0, 3.0));
        System.out.println(layer.forward(input , true));
        System.out.println(layer.weights.size());
        System.out.println(layer.weights.getFirst());
    }
}
