class Rectangle {
    int length;
    int width;
    int area;
    // Constructor 1: No parameters
    Rectangle() {
        length = 1;
        width = 1;
    }

    // Constructor 2: One parameter
    Rectangle(int side) {
        length = side;
        width = side;
    }

    // Constructor 3: Two parameters
    Rectangle(int l, int w) {
        length = l;
        width = w;
    }

    void display() {
        System.out.println("Length: " + length + ", Width: " + width);
        System.out.println("area is "+(length*width));
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();         // Uses no-arg constructor
        Rectangle r2 = new Rectangle(5);        // Uses one-arg constructor
        Rectangle r3 = new Rectangle(4, 8);     // Uses two-arg constructor

        r1.display();
        r2.display();
        r3.display();
    }
}
