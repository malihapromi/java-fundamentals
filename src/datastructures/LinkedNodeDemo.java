package datastructures;

public class LinkedNodeDemo {
    public static void main(String[] args) {
        // Declare the default nodes
        LinkedNode<String> head;
        LinkedNode<String> trail1;
        LinkedNode<String> trail2;

        // Data of the default nodes
        String[] node_data = {
                "sleeping late",
                "attending a party",
                "going to bed"
        };

        // Define the nodes
        head = new LinkedNode<String>(node_data[0]);
        trail1 = new LinkedNode<String>(node_data[1]);
        trail2 = new LinkedNode<String>(node_data[2]);

        // Connect them
        head.setNextNode(trail1);
        trail1.setNextNode(trail2);

        // Check them
        // Output: sleeping late,attending a party,going to bed
        System.out.println(head.toText());

        // Add further items
        String[] new_data = {
                "visit the canteen",
                "attend a lecture",
                "tell heaven from hell",
                "blue skies from pain",
                "smile from a veil"
        };

        LinkedNode<String> new_head = new LinkedNode<String>(new_data[0]);
        LinkedNode<String> current = new_head;
        for (int i = 1; i < new_data.length; i++) {
            current.next_ = new LinkedNode<String>(new_data[i]);
            current = current.next_;
        }
        trail2.next_ = new_head;

        // Print the whole list again
        System.out.println(head.toText());

        // Create a list, now with weekdays
        LinkedNode<String> daysOfTheWeek = new LinkedNode<String>("Monday");
        daysOfTheWeek.setNextNode(new LinkedNode<String>("Thursday"));
        daysOfTheWeek.getNextNode().setNextNode(new LinkedNode<String>("Friday"));
        System.out.println(daysOfTheWeek.toText());
        LinkedNode<String> node_2 = daysOfTheWeek.getNextNode();

        daysOfTheWeek.setNextNode(new LinkedNode<String>("Tuesday"));
        daysOfTheWeek.getNextNode().setNextNode(new LinkedNode<String>("Wednesday"));
        daysOfTheWeek.getNextNode().getNextNode().setNextNode(node_2);

        // Print them all
        System.out.println(daysOfTheWeek.toText());
    }
}
