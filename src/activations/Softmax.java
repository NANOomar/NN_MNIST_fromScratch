package activations;

import java.util.ArrayList;

public class Softmax {

    private ArrayList<Double> Softmax_output_arr;

    public Softmax(ArrayList<Double> inputs) throws IllegalArgumentException{
        double sum = 0;
        ArrayList row = new ArrayList<>();;
        for(double in : inputs){ //need to be calculated one time !!
            sum += Math.exp(in);
        }
        for(double in : inputs){

            row.add(Math.exp(in) / sum);
        }

        this.Softmax_output_arr = row;

    }

    public ArrayList<Double> getSoftmax_output() {
        return Softmax_output_arr;
    }

    public static void main(String[] args) {
        ArrayList<Double> temp = new ArrayList<>();
        temp.add(1.0);
        temp.add(2.0);
        temp.add(3.0);
        temp.add(4.0);
        temp.add(5.0);
        Softmax softmax = new Softmax(temp);
        System.out.println(softmax.getSoftmax_output());
        System.out.println(softmax.getSoftmax_output().size());
    }
}
