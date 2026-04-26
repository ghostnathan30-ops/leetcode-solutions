# LeetCode Solutions

My personal collection of LeetCode problem solutions, organized by topic and written in multiple languages. Each solution includes comments explaining the approach and time/space complexity.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk)
![Python](https://img.shields.io/badge/Python-3776AB?style=flat-square&logo=python)
![C](https://img.shields.io/badge/C-00599C?style=flat-square&logo=c)

## Structure

```
LeetCode/
├── Arrays & Hashing/
│   ├── Java/
│   │   └── twoSum.java        # Two Sum — O(n) HashMap solution
│   ├── Python/
│   └── C/
└── ...
```

## Solutions

### Arrays & Hashing

| # | Problem | Difficulty | Languages | Approach |
|---|---------|-----------|-----------|----------|
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | 🟢 Easy | Java | HashMap — O(n) time, O(n) space |

## Approach

Each solution aims for optimal time and space complexity. Where multiple approaches exist, the brute-force solution is often included as a commented-out alternative so you can see the progression from naive to optimized.

## Running Solutions

### Java
```bash
cd "Arrays & Hashing/Java"
javac twoSum.java
java twoSum
```

### Python
```bash
python3 solution.py
```

### C
```bash
gcc solution.c -o solution && ./solution
```

## Goals

- Solve problems in multiple languages to reinforce language-agnostic thinking
- Focus on understanding patterns (sliding window, two pointers, HashMap tricks, etc.) over memorizing solutions
- Document time and space complexity for every solution

## License

MIT
