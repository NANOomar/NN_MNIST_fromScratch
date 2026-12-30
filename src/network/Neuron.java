package network;

import java.util.ArrayList;

public class Neuron {


    private ArrayList<Double> weight;
    private double bias;

    Neuron(ArrayList<Double> weight , double bias){
        this.weight = weight;
        this.bias = bias;
    }

    public double getNeuronOutput(ArrayList<Double> inputs) {
        double sum = bias;
        for(int i = 1 ; i < weight.size() ; i++){
            sum += inputs.get(i) * weight.get(i);
        }
        return sum;
    }
}
