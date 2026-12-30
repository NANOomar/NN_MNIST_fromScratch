package network;

public class Neuron {

    private double input;
    private double weight;
    private double bias;

    Neuron(double input, double weight , double bias){
        this.input = input;
        this.weight = weight;
        this.bias = bias;
    }

    public double getNeuronOutput() {
        return (this.input * this.weight + this.bias);
    }
}
