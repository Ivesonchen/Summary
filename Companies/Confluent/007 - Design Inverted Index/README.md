# Design Inverted Index

| Field | Value |
| --- | --- |
| Company | Confluent |
| Difficulty | HARD |
| Topics | STRING, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/confluent/coding-questions/6779fd08dcf91f8e3c1c3111/practice?questionId=677ae48578175fce2ecdfc0a |

## Problem

Given a list of documents, each with a unique document ID and associated text. Implement a system that allows efficient searching of phrases within these documents. The search is **case-insensitive** and the system should be capable of handling searching over one million documents.

Implement the `DocumentLibrary` class:
- `DocumentLibrary(List<List<String>> documents)` Initialize a document library with a list of document IDs and text.
- `List<String> search(String phrase)` Find all document IDs that contain the phrase (case-insensitive).

**Constraints:**
- Number of documents ≤ 10<sup>6</sup>.
- Length of each document's text ≤ 10<sup>4</sup> characters.
- Number of search queries ≤ 10<sup>5</sup>.
- The length of the search phrase is between  [1, 10<sup>4</sup> ] characters.
- Document text contains only words, spaces, and specific symbols (`"."`, `","`, `"?"`, `"!"`).

**Example**

>**Input:**
> ["DocumentLibrary", "search", "search", "search", "search"]
>
> [
> &emsp;&emsp;[
> &emsp;&emsp;&emsp;&emsp;["1", "Cloud computing is the on-demand availability of computer system resources."], 
> &emsp;&emsp;&emsp;&emsp;["2", "One integrated service for metrics uptime cloud monitoring dashboards and alerts reduces time spent navigating between systems."], 
> &emsp;&emsp;&emsp;&emsp;["3", "Monitor entire cloud infrastructure, whether in the cloud computing is or in virtualized data centers."]
> &emsp;&emsp;],
> &emsp;&emsp;["cloud"], 
> &emsp;&emsp;["cloud monitoring"], 
> &emsp;&emsp;["Cloud computing is"], 
> &emsp;&emsp;["serverless computing"]
> ]
>
>**Output:**
[null, ["1", "2", "3"], ["2"], ["1", "3"], [ ]]
>
>**Explanation:**  
> - `DocumentLibrary library = new DocumentLibrary(documents);`  // Initializes with the given list of documents.  
> - `library.search("cloud");` // Return ["1", "2", "3"]. All documents contain the word "cloud".  
> - `library.search("cloud monitoring");` // Return ["2"]. Only document 2 matches.  
> - `library.search("Cloud computing is");` // Return ["1", "3"].
> - `library.search("serverless computing");` // Return []. No documents match the query.

## Signature

```java
public List<String> search(String phrase)
```

## Test cases

**Case 1**

```
# DocumentLibrary
Input:    arg0 = [["1", "Cloud computing is the on-demand availability of computer system resources."], ["2", "One integrated service for metrics uptime cloud monitoring dashboards and alerts reduces time spent navigating between systems."], ["3", "Monitor entire cloud infrastructure, whether in the cloud computing is or in virtualized data centers."]]
Expected: null
# search
Input:    phrase = "cloud"
Expected: ["1", "2", "3"]
# search
Input:    phrase = "cloud monitoring"
Expected: ["2"]
# search
Input:    phrase = "Cloud computing is"
Expected: ["1", "3"]
# search
Input:    phrase = "serverless computing"
Expected: []
```

**Case 2**

```
# DocumentLibrary
Input:    arg0 = [["1", "Artificial intelligence is the new electricity."], ["2", "Machine learning provides tools for artificial intelligence."], ["3", "Deep learning is a subset of machine learning."]]
Expected: null
# search
Input:    phrase = "Artificial"
Expected: ["1", "2"]
# search
Input:    phrase = "machine learning"
Expected: ["2", "3"]
# search
Input:    phrase = "Computer vision"
Expected: []
```

**Case 3**

```
# DocumentLibrary
Input:    arg0 = [["A", "The quick brown fox jumps over the lazy dog."], ["B", "A journey of a thousand miles begins with a single step."], ["C", "To be or not to be, that is the question."]]
Expected: null
# search
Input:    phrase = "a"
Expected: ["B"]
# search
Input:    phrase = "The quick brown fox jumps over the lazy dog"
Expected: ["A"]
# search
Input:    phrase = "to"
Expected: ["C"]
```
