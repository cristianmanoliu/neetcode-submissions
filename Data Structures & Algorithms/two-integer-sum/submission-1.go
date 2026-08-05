func twoSum(nums []int, target int) []int {
	// Map from value to its index in the slice
	indexByValue := make(map[int]int)

	for i, v := range nums {
		// Compute the complement needed to reach the target
		complement := target - v

		// If we've already seen the complement, return the pair of indices
		if j, ok := indexByValue[complement]; ok {
			return []int{j, i}
		}

		// Store the current value's index for future complement checks
		indexByValue[v] = i
	}

	// If no solution is found (shouldn't happen per problem constraints), return nil
	return nil
}
