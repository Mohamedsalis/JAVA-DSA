int marks[] = {85, 67, 92, 45, 78};

        int highest = marks[0];
        int lowest = marks[0];

        for(int i = 1; i < marks.length; i++) {

            if(marks[i] > highest) {
                highest = marks[i];
            }

            if(marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);