
package exceptions;

/**
 * ArrayProcessor provides array manipulation methods.
 *
 * In this refactored version, getArrayLength uses
 * clean, idiomatic Java instead of exceptions
 * for normal loop control termination.
 *
 * @author mdixon
 */
public class ArrayProcessor {

    /**
     * Gets the length of the given array.
     *
     * @param a the array for which the length is required.
     * @return the length of the array, or 0 if array is null.
     */
    public int getArrayLength(Object[] a) {

        // Defensive null checking
        if (a == null) {
            return 0;
        }

        // Return the actual length of the array
        return a.length;
    }
}
