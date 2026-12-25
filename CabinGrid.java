public class CabinGrid {
    public Booking[][] grid;
    public int rows, cols, booked;

    public CabinGrid(int r, int c) {
        rows = r;
        cols = c;
        grid = new Booking[r][c];
        booked = 0;
    }

    public boolean isFull() {
        return booked >= (rows * cols);
    }

    public int getAvailableSeats() {
        return (rows * cols) - booked;
    }

    public boolean isValidSeat(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public boolean isSeatFree(int r, int c) {
        return isValidSeat(r, c) && grid[r][c] == null;
    }

    public int[] getFreeSeat() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == null) return new int[]{r, c};
            }
        }
        return null;
    }

    public void assignSeat(int r, int c, Booking b) {
        grid[r][c] = b;
        booked++;
    }

    public void releaseSeat(int r, int c) {
        grid[r][c] = null;
        booked--;
    }

    public void printSeatMap() {
        System.out.println("Seat Map [XX = Booked, O = Free] (" + getAvailableSeats() + "/" + (rows * cols) + " free):");
        System.out.print("     ");
        for (int c = 0; c < cols; c++) {
            System.out.print("C" + c + "   ");
        }
        System.out.println();
        for (int r = 0; r < rows; r++) {
            System.out.printf("R%-2d: ", r);
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != null) System.out.print("[XX] ");
                else System.out.print("[ O] ");
            }
            System.out.println();
        }
    }
}
