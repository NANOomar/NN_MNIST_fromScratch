package data;

import java.io.*;
import java.util.ArrayList;

public class MNISTLoader {
    private static final File training_csv_DS = new File("/home/nano/Desktop/java/NN_MNIST_fromScratch/dataset/MNIST/mnist_train.csv");
    private static final File testing_csv_DS = new File("/home/nano/Desktop/java/NN_MNIST_fromScratch/dataset/MNIST/mnist_test.csv");

    public ArrayList<ArrayList<Integer>> training_DS = new ArrayList<>();
    public ArrayList<ArrayList<Integer>> testing_DS = new ArrayList<>();
    public ArrayList<Integer> training_ASR = new ArrayList<>();
    public ArrayList<Integer> testing_ASR = new ArrayList<>();


    protected MNISTLoader() throws IOException{
        BufferedReader br_training_DS = null;
        BufferedReader br_testing_DS = null;
        try {
            br_training_DS = new BufferedReader(new FileReader(training_csv_DS));
            br_testing_DS = new BufferedReader(new FileReader(testing_csv_DS));
        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        }catch (IOException ex){
            System.out.println(ex.getMessage());
        }

        if(br_testing_DS == null || br_training_DS == null) return;

        String ligne_training;
        String ligne_testing;

        while((ligne_training = br_training_DS.readLine()) != null){
            String[] temp =  ligne_training.split(",");
            ArrayList<Integer> row = new ArrayList<>();
            for(int i = 1; i < temp.length ; i++){
                row.add(Integer.parseInt(temp[i]));
            }
            training_ASR.add(Integer.parseInt(temp[0]));
            training_DS.add(row);
        }
        while((ligne_testing = br_testing_DS.readLine()) != null){
            String[] temp =  ligne_testing.split(",");
            ArrayList<Integer> row = new ArrayList<>();
            for(int i = 0; i < temp.length ; i++){
                row.add(Integer.parseInt(temp[i]));
            }
            testing_DS.add(row);
            training_ASR.add(Integer.parseInt(temp[0]));
        }

//        int j = 0;
//        for(ArrayList<Integer> l : training_DS){
//            System.out.println(training_ASR.get(j) + "|");
////            for(int i : l){
////                System.out.println(i);
////            }
//            if(j>2) break;
//
//                j++;
//        }
    }

    public ArrayList<ArrayList<Integer>> getTraining_DS() {
        return training_DS;
    }

    public static void main(String[] args) throws IOException {
        MNISTLoader mnistLoader = new MNISTLoader();

        System.out.println(mnistLoader.training_ASR.get(0));
        System.out.println(mnistLoader.training_DS.get(0));

    }



}
