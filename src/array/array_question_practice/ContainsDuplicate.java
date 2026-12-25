//Question 1: Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

package array.array_question_practice;

public class ContainsDuplicate {
  public static boolean findDuplicate(int[] arr){
    for(int i = 0; i < arr.length; i++){
      for(int j = i + 1; j < arr.length; j++){
        if(arr[i] == arr[j]){
          return true;
        }
      }
    }
    return false;
  }
  public static void main(String[] args) {
      int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 2};
      System.out.println(findDuplicate(num));
  }
}
