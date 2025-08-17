package com.seed.library.utility;

import java.util.Collections;

public class SortUtil {
	public static void sortByName(StoreUtil storeUtil) {
		Collections.sort(storeUtil.getRecords(), new CompareBooksByName());
	}

	public static void sortByPrice(StoreUtil storeUtil) {
		Collections.sort(storeUtil.getRecords(), new CompareBooksByPrice());
	}
}
