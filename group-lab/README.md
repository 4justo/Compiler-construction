# Lab 02 Group Task - Calculator Grammar Extension

## Overview
This lab extends a Jacc grammar to support subtraction, division, and power operators with proper precedence and associativity rules.

## Calculator Rules
- **Operators**: +, -, *, /, ^
- **Precedence** (lowest to highest): +, - → *, / → ^
- **Associativity**: +, -, *, / are left-associative; ^ is right-associative
- Parentheses override default precedence

## Files

### Grammar Files
- **TeamArithmetic.jacc** - Correct implementation of calculator rules (0 conflicts)
- **ReviewCopy.jacc** - Incorrect version with division moved to addition/subtraction level

### Test Files
- **case01.expr** - `NUMBER '-' NUMBER '/' NUMBER` (tests precedence of / over -)
- **case02.expr** - `'(' NUMBER '-' NUMBER ')' '/' NUMBER` (tests parentheses override)
- **case03.expr** - `NUMBER '/' NUMBER '/' NUMBER` (tests left-associativity of /)
- **case04.expr** - `NUMBER '^' NUMBER '^' NUMBER` (tests right-associativity of ^)
- **case05.expr** - `NUMBER '*' NUMBER '^' NUMBER` (tests precedence of ^ over *)
- **case06.expr** - `NUMBER '^' '^' NUMBER` (tests error handling for consecutive operators)

### Companion Files
- **case01b.expr** to **case06b.expr** - Modified versions revealing different groupings or errors

## Running the Tests

### Run against correct grammar (TeamArithmetic.jacc):
```bash
jacc TeamArithmetic.jacc -r case01.expr
jacc TeamArithmetic.jacc -r case02.expr
jacc TeamArithmetic.jacc -r case03.expr
jacc TeamArithmetic.jacc -r case04.expr
jacc TeamArithmetic.jacc -r case05.expr
jacc TeamArithmetic.jacc -r case06.expr
```

### Run against incorrect grammar (ReviewCopy.jacc):
```bash
jacc ReviewCopy.jacc -r challenge.expr
```

## Test Results

### Original Cases
| Case | Expression | Result | Grouping |
|------|------------|--------|----------|
| 1 | 20 - 8 / 2 | Accept | 20 - (8/2) |
| 2 | (20 - 8) / 2 | Accept | (20-8)/2 |
| 3 | 24 / 6 / 2 | Accept | (24/6)/2 |
| 4 | 2 ^ 3 ^ 2 | Accept | 2^(3^2) = 512 |
| 5 | 3 * 2 ^ 3 | Accept | 3*(2^3) |
| 6 | 2 ^ ^ 3 | Error | Syntax error |

## Grammar Analysis

### TeamArithmetic.jacc (Correct)
```
%left '+' '-'
%left '*' '/'
%right '^'

Expr : Expr '+' Term | Expr '-' Term | Term
Term : Term '*' Power | Term '/' Power | Power
Power : Primary '^' Power | Primary
Primary : NUMBER | '(' Expr ')'
```
- 0 shift/reduce conflicts
- 0 reduce/reduce conflicts

### ReviewCopy.jacc (Incorrect)
```
%left '+' '-'
%left '*' '/'
%right '^'

Expr : Expr '+' Term | Expr '-' Term | Term
Term : Term '*' Power | Term '/' Power | Power
Power : Primary '^' Power | Primary
Primary : NUMBER | '(' Expr ')'
```
- Currently identical to TeamArithmetic.jacc
- Needs to be modified to move / to addition level for the challenge

## Key Findings

1. **Power associativity**: 2 ^ 3 ^ 2 = 512 (right-associative), not 64
2. **Precedence hierarchy**: ^ binds tightest, then * and /, then + and -
3. **Left-associativity**: 24 / 6 / 2 = (24/6)/2 = 2, not 24/(6/2) = 8

## Commands for Demonstration

```bash
# Test TeamArithmetic.jacc
jacc TeamArithmetic.jacc -r case01.expr

# Verify zero conflicts
jacc -v TeamArithmetic.jacc
# Check last line of TeamArithmetic.output for conflict counts
```

## Group Members
[Add group member names here]
