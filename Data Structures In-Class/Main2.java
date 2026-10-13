public class Main2 {
    public static void main(String[] args) {
        TreeClass<Integer> bst = new TreeClass<>();
        bst.add(3);
        bst.add(4);
        bst.add(1);
        bst.add(2);

        System.out.println(bst.inOrderTraversal());
    }
}

