public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Number must be at least 1");
        }
        this.number = number;

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.size = size;
    }

    public void put(Student student) {
        if (!isFree()) {
            throw new IllegalArgumentException("locker " + number + " is occupied");
        }
        if (size < student.getBagSize()) {
            throw new IllegalArgumentException("student bag is bigger than locker size");
        }
        this.owner = student;
    }

    public boolean isFree() {
        return this.owner == null;
    }

    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker is free, there is no bag to take");
        }
        this.owner = null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public String getStatus() {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        return text + owner.getName() + ", bag " + owner.getBagSize() + " l";
    }

    public String getReportLine() {
        if (isFree()) {
            return getStatus();
        }
        return getStatus() + ", empty " + getEmptySpace() + " l";
    }
}

