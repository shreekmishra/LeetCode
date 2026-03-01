# 🧩 LeetCode Solutions

A collection of well-documented LeetCode solutions written in **Java 17**, built with Gradle, and organized for easy reference.

## 📂 Project Structure

```
LeetCode/
├── src/main/java/com/krish/leetcode/
│   ├── HIndex.java
│   ├── JumpGame.java
│   ├── JumpGame2.java
│   ├── MajorityElement.java
│   ├── MaxProfileCalculator2.java
│   └── MergeSortedArray.java
├── build.gradle
├── settings.gradle
└── gradlew / gradlew.bat
```

## 📝 Solutions

| #   | Problem                          | Difficulty | Approach                          | Time   | Space |
| --- | -------------------------------- | ---------- | --------------------------------- | ------ | ----- |
| 45  | [Jump Game II][45]               | Medium     | Greedy (BFS-Level)                | O(n)   | O(1)  |
| 55  | [Jump Game][55]                  | Medium     | Greedy (furthest reachable index) | O(n)   | O(1)  |
| 88  | [Merge Sorted Array][88]         | Easy       | Two-Pointer Backward Pass         | O(m+n) | O(1)  |
| 122 | [Best Time to Buy and Sell Stock II][122] | Medium | Peak-Valley (single pass)   | O(n)   | O(1)  |
| 169 | [Majority Element][169]          | Easy       | Boyer-Moore Voting Algorithm      | O(n)   | O(1)  |
| 274 | [H-Index][274]                   | Medium     | Sorting / Counting Sort           | O(n)   | O(n)  |

[45]: https://leetcode.com/problems/jump-game-ii/description/
[55]: https://leetcode.com/problems/jump-game/description/
[88]: https://leetcode.com/problems/merge-sorted-array/description/
[122]: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/description
[169]: https://leetcode.com/problems/majority-element/description/
[274]: https://leetcode.com/problems/h-index/description/

## 🛠️ Tech Stack

- **Language:** Java 17
- **Build Tool:** Gradle
- **Testing:** JUnit 5

## 🚀 Getting Started

### Prerequisites

- JDK 17+

### Build & Run

```bash
# Build the project
./gradlew build

# Run a specific solution (example: JumpGame)
./gradlew run -PmainClass=com.krish.leetcode.JumpGame
```

### Run Tests

```bash
./gradlew test
```

## 🤝 Contributing

1. Create a new Java class under `src/main/java/com/krish/leetcode/`
2. Include a Javadoc header with:
   - Link to the LeetCode problem
   - Problem description & difficulty
   - Approach explanation with a walkthrough example
   - Time & space complexity analysis
3. Add a `main` method with sample test cases
4. Update the **Solutions** table in this README

## 📄 License

This project is for educational and personal use.
