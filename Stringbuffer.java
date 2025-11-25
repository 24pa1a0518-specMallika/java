class Stringbuffer{
    public static void main(String[] args) {
        StringBuffer s = new StringBuffer("hello mallika");
        // Delete characters from index 2 to 5
        s.delete(2, 5);
        System.out.println("After delete: " + s);
        // Delete one character at a specific index (acts like remove)
        s.deleteCharAt(2);
        System.out.println("After deleteCharAt: " + s);
    }
}



