# 7. Reverse Integer

**Difficulty:** 🟡 Medium  
**Language:** `java`  
**Date:** `2026-12-16`  
**Problem Link:** [LeetCode Problem](https://leetcode.com/problems/reverse-integer/)  

**Tags:** `Math`  

## Description

Given a signed 32-bit integer `x`, return `x`* with its digits reversed*. If reversing `x` causes the value to go outside the signed 32-bit integer range `[-231, 231 - 1]`, then return `0`.

**Assume the environment does not allow you to store 64-bit integers (signed or unsigned).**

&nbsp;

Example 1:

```
**Input:** x = 123
**Output:** 321
```

Example 2:

```
**Input:** x = -123
**Output:** -321
```

Example 3:

```
**Input:** x = 120
**Output:** 21
```

&nbsp;

**Constraints:**

	- `-231 31 - 1`

## Solution

```java
class Solution {
    public int reverse(int x) {
        int a = x, rev = 0;
        a = Math.abs(a);
        while(a>0){
            if(x < 0 && 0-rev < Integer.MIN_VALUE / 10){
                return 0;
            }
            else if(rev > Integer.MAX_VALUE / 10) return 0;
            rev = (rev * 10) + (a%10);
            a/=10;
        }
        return (x < 0) ? 0 - rev : rev;
    }
}
```

## Notes

Manually synced from LeetCode editor
