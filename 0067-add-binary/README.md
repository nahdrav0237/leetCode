# 67. Add Binary

**Difficulty:** 🟡 Medium  
**Language:** `Java`  
**Date:** `2026-12-15`  
**Problem Link:** [LeetCode Problem](https://leetcode.com/problems/add-binary/)  

### Performance

| Metric | Value | Percentile |
|---|---|---|
| **Runtime** | `2 ms` | Beats 90.2% |
| **Memory** | `41.6 MB` | Beats 9.2% |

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
        int i = a.length() - 1, j = b.length() - 1;
        char carry = '0';
        StringBuilder s = new StringBuilder();
        while(i>=0 || j>=0 || carry == '1'){
            char ch1 = (i>=0) ? a.charAt(i) : '0';
            char ch2 = (j>=0) ? b.charAt(j) : '0';
            if(ch1 == '1' && (ch1 == ch2)){
                if(carry == '1'){
                    s.append('1');
                    carry = '1';
                }
                else{
                    s.append('0');
                    carry = '1';
                }
            }
            else if(ch1 == '1' || ch2 == '1'){
                if(carry == '1'){
                    s.append('0');
                    carry = '1';
                }
                else{
                    s.append('1');
                }
            }
            else if(carry == '1'){
                s.append('1');
                carry = '0';
            }
            else s.append('0');
            --i;--j;
        }
        return s.reverse().toString();
    }
}
```
