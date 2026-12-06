package il.ac.tau.cs.software1.inventory;

import java.util.Arrays;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collArr;
    private int count;

	public NaiveInventory() {
		this.collArr = new Collectible[INITIAL_CAPACITY];
        this.count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collArr.length) {
            collArr = Arrays.copyOf(collArr, collArr.length * 2);
        }
        collArr[count] = collectible;
        count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
        for (int i = 0; i < count; i++) {
            totalWeight += collArr[i].getWeight();
        }
        return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collArr;
	}
}
