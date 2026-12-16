# 7. Reverse Integer

**Difficulty:** 🟡 Medium  
**Language:** `Java`  
**Date:** `2026-12-16`  
**Problem Link:** [LeetCode Problem](https://leetcode.com/problems/reverse-integer/)  

### Performance

| Metric | Value | Percentile |
|---|---|---|
| **Runtime** | `1 ms` | Beats 100.0% |
| **Memory** | `40.8 MB` | Beats 6.8% |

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
        long num = 0;
        int a = x;
        if(a<0) a=0-x;
        while(a>0){
            num =((num*10)+(a%10));
            a/=10;
        }
        if(x<0){
            if((0-num)<Integer.MIN_VALUE) return 0;
            else return (int)(0-num);
        }
        else{
            if(num > Integer.MAX_VALUE) return 0;
            else return (int)num;
        }
    }
}
```
