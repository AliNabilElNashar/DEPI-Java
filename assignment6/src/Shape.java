public abstract class Shape implements measurable {
    //fields
    protected String name;

    //constructor
    public Shape(String name) {
        this.name = name;
    }

    //concrete methods
    public String getName() {
        return name;
    }

}
