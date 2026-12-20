public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity is less than 1");
        }
        lockers = new Locker[capacity];
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    private Locker findBest(int bagSize) {
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= bagSize) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }
        return best;
    }


    public Locker find(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student) {
        if (find(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker locker = findBest(student.getBagSize());
        if (locker == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        locker.put(student);

        return locker;
    }

    public Locker take(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        locker.take();

        return locker;
    }

    public Locker where(String name) {
        Locker locker = find(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }

        return locker;
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            System.out.println(locker.getStatus());
        }
    }

    public void report() {
        for (int i = 0; i < count; i++) {
            System.out.println(lockers[i].getReportLine());
        }
        int occupied = 0;
        int occupiedVolume = 0;
        int freeVolume = 0;
        int bags = 0;
        int empty = 0;
        int allsize = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            allsize += locker.getSize();
            if (!locker.isFree()) {
                occupied++;
                bags += locker.getOwner().getBagSize();
            } else {
                freeVolume += locker.getSize();
            }
        }
        System.out.println("Occupied lockers: " + occupied + " of " + count);
        occupiedVolume = allsize - freeVolume;
        empty = occupiedVolume - bags;

        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bags + " l, empty " + empty + " l)");

    }
}
