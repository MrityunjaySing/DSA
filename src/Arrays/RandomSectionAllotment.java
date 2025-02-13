package Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RandomSectionAllotment {
    public static void main(String[] args) {
        int[] sectionSize = {121, 12, 13, 45, 67};
        int students = 10;
        int[] studentAllotment = allotRandomSections(sectionSize, students);
        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i+1) + " allotted section: " + studentAllotment[i]);
        }
    }

    public static int[] allotRandomSections(int[] sectionSize, int students) {
        List<Integer> sectionIDs = new ArrayList<>();
        for (int id : sectionSize) {
            sectionIDs.add(id);
        }

        Collections.shuffle(sectionIDs);

        int[] studentAllotment = new int[students];
        int index = 0;
        for (int i = 0; i < students; i++) {
            studentAllotment[i] = sectionIDs.get(index);
            index = (index + 1) % sectionIDs.size();
        }

        return studentAllotment;
    }
}
