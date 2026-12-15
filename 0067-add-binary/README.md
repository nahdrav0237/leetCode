# 67. Add Binary

**Difficulty:** 🟡 Medium  
**Language:** `java`  
**Date:** `2026-12-15`  
**Problem Link:** [LeetCode Problem](https://leetcode.com/problems/add-binary/)  

**Tags:** `Math` `String` `Bit Manipulation` `Simulation`  

## Description

Given two binary strings `a` and `b`, return *their sum as a binary string*.

&nbsp;

Example 1:

```
**Input:** a = "11", b = "1"
**Output:** "100"
```

Example 2:

```
**Input:** a = "1010", b = "1011"
**Output:** "10101"
```

&nbsp;

**Constraints:**

	- `1 4`

	- `a` and `b` consist&nbsp;only of `'0'` or `'1'` characters.

	- Each string does not contain leading zeros except for the zero itself.

## Solution

```java
class Solution {
    public String addBinary(String a, String b) {
        StringBuilder ans = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1;
        int c = 0;
        while(i>=0 || j>=0){
            int m = (i>=0) ? a.charAt(i--) - '0' : 0;
            int n = (j>=0) ? b.charAt(j--) - '0' : 0;
            int total = m+n+c;
            switch(total){
                case 3 : ans.append(1);
                c = 1;
                break;
                case 2 : ans.append(0);
                c = 1;
                break;
                case 1 : ans.append(1);
                c = 0;
                break;
                case 0 : ans.append(0);
                break;
            }
        }
        if(c>0) ans.append(1);
        return ans.reverse().toString();
    }
}
```

## Notes

Manually synced from LeetCode editor
