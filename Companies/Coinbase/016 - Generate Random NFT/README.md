# Generate Random NFT

| Field | Value |
| --- | --- |
| Company | Coinbase |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, BINARY_SEARCH |
| Interview stage | ONSITE |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/coinbase/coding-questions/6791aa8374ebe9de6650635b/practice?questionId=6791b00b74ebe9de6650635c |

## Problem

You are provided with a JSON configuration containing various traits (e.g., "nose", "mouth", "eyes") and their respective possible values. You are asked to randomly generate *n* **random** [Non-fungible tokens (NFTs)](https://en.wikipedia.org/wiki/Non-fungible_token) based on these traits. Each NFT must select exactly one value for every trait. In this scenario, duplicates are permitted, meaning multiple generated NFTs can have the same combination of traits.

Example JSON Configuration:

```json
{
    "name": "config-1",
    "size": "large",
    "traits": {
        "nose": ["pointy", "tiny", "flat"],
        "mouth": ["small", "wide", "thin"],
        "eyes": ["blue", "green", "brown"]
    },
    ...
}
```

**Constraints:**
- You can assume the JSON string is valid and includes a `traits` field.  
- The number of traits can vary, and each trait can have one or more possible values.  
- *n* can be any positive integer.  

**Example:**
> **Input:** 
config = {
&nbsp;&nbsp;"name": "config-1",
&nbsp;&nbsp;"size": "large",
&nbsp;&nbsp;"traits": {
&nbsp;&nbsp;&nbsp;&nbsp;"nose": ["pointy", "tiny", "flat"],
&nbsp;&nbsp;&nbsp;&nbsp;"mouth": ["small", "wide", "thin"],
&nbsp;&nbsp;&nbsp;&nbsp;"eyes": ["blue", "green", "brown"]
&nbsp;&nbsp;}
},
n = 5  
**Output:**
[
&nbsp;&nbsp;{"nose": "pointy", "mouth": "small", "eyes": "blue"}, 
&nbsp;&nbsp;{"nose": "tiny", "mouth": "wide", "eyes": "green"}, 
&nbsp;&nbsp;{"nose": "flat", "mouth": "thin", "eyes": "brown"}, 
&nbsp;&nbsp;{"nose": "pointy", "mouth": "small", "eyes": "green"}, 
&nbsp;&nbsp;{"nose": "tiny", "mouth": "thin", "eyes": "blue"}
]
>
> **Explanation:** The above output contains 5 possible NFTs generated randomly using the provided traits. Each NFT is created by selecting one value at random for each trait.
