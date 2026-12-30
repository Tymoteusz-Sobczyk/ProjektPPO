package models;

public class Cell {

    private int id;
    private int number;
    private String pavilion;
    private int floor;
    private int capacity;
    private CellType type;
    private CellStatus status;

    public Cell (int id, int number, String pavilion, int floor, int capacity, CellType type, CellStatus status){
        this.id = id;
        this.number = number;
        this.pavilion = pavilion;
        this.floor = floor;
        this.capacity = capacity;
        this.type = type;
        this.status = status;
    }

    public Cell(int number, String pavilion, int floor, int capacity, CellType type, CellStatus status) {
        this.number = number;
        this.pavilion = pavilion;
        this.floor = floor;
        this.capacity = capacity;
        this.type = type;
        this.status = status;
    }

    public int getId() { return id; }
    public int getNumber() { return number; }
    public String getPavilion() { return pavilion; }
    public int getFloor() { return floor; }
    public int getCapacity() { return capacity; }
    public CellType getType() { return type; }
    public CellStatus getStatus() { return status; }

    public void setNumber(int number) { this.number = number; }
    public void setPavilion(String pavilion) { this.pavilion = pavilion; }
    public void setFloor(int floor) { this.floor = floor; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setType(CellType type) { this.type = type; }
    public void setStatus(CellStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Cell #" + id + " (nr " + number + ", pav " + pavilion + ", fl " + floor
                + ", cap " + capacity + ", " + type + ", " + status + ")";
    }
}
