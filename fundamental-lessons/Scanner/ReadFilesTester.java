import java.io.IOException;
import java.util.ArrayList;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException{
        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");

        System.out.println(ReadFiles.fileContains("lorem.txt", "cat"));
        System.out.println(ReadFiles.topStudent("grades.txt"));

        ReadFiles.printRecords("grades.txt");

        ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");

        System.out.println(ReadFiles.average(scores));

        ReadFiles.recieptTotal("microcenter_reciept.txt");

        ReadFiles.deadParts("bench_test.txt", "motor");
    }
}

