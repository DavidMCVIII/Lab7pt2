import java.util.Arrays;
/**
 * The ArrayMethods class contains a sample integer array and methods
 * that perform basic operations such as counting, summing, averaging,
 * and finding the maximum value and its index.
 *
 * @author David Castaneda 
 * @version v1.0
 * @since 11/25/2025
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};

    /**
     * Method using for each with counter to return number of elements
     * @return number of elements in the array 
     */
    public int count (){
        int count = 0;
        for(int value : myArray){
            count++;
        }
        return count;
    }

    /**
     * Method using for each to sum elements in myArray
     * @return sum of element values in myArray 
     */
    public int sum (){
        int accumulator = 0;
        for(int value : myArray){
            accumulator+=value;
        }
        return accumulator;
    }

    /**
     * Method using for each to average elements in myArray
     * @return average of element values in myArray 
     */
    public double average (){
        return (double)sum() / count();
    }

    /**
     * Method using for eac to find the largest number in the array
     * @return the max value in myArray 
     */
    public int findMax(){
        int max; 
        max = myArray[0];
        for(int value : myArray){
            if(value > max)
                max = value;
        }
        return max;

    }

    /**
     * Use for loop to find the max index of myArray 
     * @return the max Index 
     */
    public int findIndexOfMax(){
        int max; 
        int index = 0; //index of largest value
        max = myArray[0];
        for(int i = 0; i < myArray.length; i++){
            if(myArray[i] > max){
                max = myArray[i];
                index = i;
            }
        }
        return index;
    }

    /**
     * Method to find right most index of key. If not found, return -1
     * @param key value to be assessed 
     * @return right most index of key passed in
     */
    public int findLast(int key){
        int index = -1; 
        for (int i = myArray.length - 1; i >= 0; i--){
            if (myArray[i] == key){
                index = i;
                return index;
            }
        }
        return index; 
    }

    /**
     * Finds all the indices in myArray where the specified key appears.
     * @param key the value to search for in the array
     * @return an array of indices where the key is found in myArray
     */
    public int [ ] findAll(int key){
        int instances = 0;//number of times the key is found
        for (int i = 0; i < myArray.length; i++){
            if (myArray[i] == key){
                instances ++;

            }
        }
        int[] indices = new int[instances];
        int element = 0;
        for (int i = 0; i < myArray.length; i++){
            if (myArray[i] == key){
                indices [element] = i;
                element ++; 

            }
        }
        return indices;
    }

    /**
     * Creates and returns a copy of the internal myArray.
     * @return a new array containing the same elements as myArray
     */
    public int [] copyArray(){
        return Arrays.copyOf(myArray, myArray.length);
    }

    /**
     * Returns the original myArray reference.
     * @return the internal myArray
     */
    public int [] getArray(){
        return myArray;
    }

    /**
     * Reverses the order of elements in the input array in place.
     * @param inArray the array to be reversed
     * @return the same array reference with elements in reversed order
     */
    public int[] reverseArray(int[] inArray){
        for (int left = 0, right = inArray.length -1; left < right; left++, right--){
            int temp = inArray[left]; 
            inArray [left] = inArray[right];
            inArray[right] = temp;       
        }
        return inArray;

    }

    /**
     *prints an int array, nicely formatted
     *@param inArray int array to print
     */
    public void print(int[ ] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
}
//end ArrayMethods