class Student {
    int id;
    private String name;
    private int marks;
    private int rank;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }
    public int getRank() { return rank; }

    public void setName(String name) { this.name = name; }
    public void setMarks(int marks) { this.marks = marks; }
    public void setRank(int rank) { this.rank = rank; }

    @Override
    public String toString() {
        return id + " | " + name + " | Marks: " + marks + " | Rank: " + rank;
    }
}