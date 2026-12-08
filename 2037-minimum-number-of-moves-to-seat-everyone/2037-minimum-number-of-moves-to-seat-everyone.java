
class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {

        int[] seatFreq = new int[101];
        int[] studentFreq = new int[101];
        for(int i = 0; i < seats.length; i++) {
            seatFreq[seats[i]]++;
        }
        for(int i = 0; i < students.length; i++) {
            studentFreq[students[i]]++;
        }

        int moves = 0;
        int seat = 1;
        int student = 1;
        while(seat <= 100 && student <= 100) {

            if(seatFreq[seat] == 0) {
                seat++;
            }
            else if(studentFreq[student] == 0) {
                student++;
            }
            else {
                moves += Math.abs(seat - student);

                seatFreq[seat]--;
                studentFreq[student]--;
            }
        }

        return moves;
    }
}
