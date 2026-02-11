public class Main {

    public  static boolean isRotation(String s1, String s2) {

        return (s1 + s1).contains(s2);
    }

    public static void main (String[] args) {
        System.out.println( isRotation("abcd", "cdab") );
        System.out.println( isRotation("aab", "aba") );
        System.out.println( isRotation("abcd", "acbd") );
    }
}


/*
Strings Rotations of Each Other

"You are given two strings s1 and s2, of equal lengths. The task is to check if s2 is a rotated version of the string s1.

Note: A string is a rotation of another if it can be formed by moving characters from the start to the end (or vice versa) without rearranging them.
"


Examples :

Input: s1 = "abcd", s2 = "cdab"
Output: true
Explanation: After 2 right rotations, s1 will become equal to s2.

Input: s1 = "aab", s2 = "aba"
Output: true
Explanation: After 1 left rotation, s1 will become equal to s2.

Input: s1 = "abcd", s2 = "acbd"
Output: false
Explanation: Strings are not rotations of each other.
*/