# Campground Carpool

| Field | Value |
| --- | --- |
| Company | Atlassian |
| Difficulty | HARD |
| Topics | HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/atlassian/coding-questions/68c86e51df5a6365aa774b10/practice?questionId=68c86e64df5a6365aa774b11 |

## Problem

You and your friends are planning a trip to a Campground. Only two of you have cars, so you'll be **carpooling**. Each driver starts from a different location, and both set out for the Campground **at the same time**.

The roads form linear, directed routes:

* Each location leads to at most one other location (there are no branches, cycles, or detours), and all roads eventually lead to the Campground.
* For each starting location, there is a unique, non-branching path to the Campground.
* Each road segment is represented as `[from, to, duration]`, where `from` and `to` are locations, and `duration` is the time in minutes to travel that segment.

Along the way, you will pick up other friends who are waiting at specific locations. Each friend's home is located somewhere along the route, given as `[name, home]`.

**Pickup Rules:**

* Both cars travel their unique paths toward the Campground.
* A person is picked up by the **first** car that arrives at their location.
* If both cars arrive at a location at the same time, that person may join **either** car (you may assign such cases arbitrarily).

Given the following inputs:

* `roads`: a list of road segments, where each element is `[from, to, duration]`
* `starts`: a list of the two starting locations of the cars
* `people`: a list of `[name, home]`, indicating each person and their home location

Return a list containing two sublists:
* The `$$i^{\text{th}}$$` sublist corresponds to the car that starts from `starts[i]`.
* Each sublist contains the names of people picked up by car `$$i$$`, listed in the order they were picked up along the car's route.

 **Constraints**

* For each `start` in `starts`, there is a unique, non-branching path to the Campground.
* All roads eventually lead to the Campground.
* `$$1$$` ≤ `roads.length` ≤ `$$10^4$$`
* `$$1$$` ≤ `people.length` ≤ `$$10^4$$`
* `duration` > `$$0$$`

**Example 1:**

> **Input:** roads = \[\["Bridgewater", "Caledonia", "30"], \["Caledonia", "New Grafton", "15"], \["New Grafton", "Campground", "5"], \["Milton", "New Grafton", "30"], \["Liverpool", "Milton", "10"]], starts = \["Bridgewater", "Liverpool"], people = \[\["Jessie", "Bridgewater"], \["Travis", "Caledonia"], \["Jeremy", "New Grafton"], \["Katie", "Liverpool"]]
> **Output:** \[\["Jessie", "Travis"], \["Katie", "Jeremy"]]
> **Explanation:** Car 0, starting from "Bridgewater", picks up "Jessie" and "Travis". Car 1, starting from "Liverpool", picks up "Katie" and "Jeremy". The car that arrives first at a person's home will pick them up.
<img src="https://res.cloudinary.com/algro/image/upload/v1758738632/production/post/68c86e51df5a6365aa774b10/poadhlb0beosusfjxlk8.png" alt="" height="300" width="500" />

**Example 2:**

> **Input:** roads = \[\["Riverport", "Chester", "50"], \["Chester", "Campground", "60"], \["Halifax", "Chester", "40"]], starts = \["Riverport", "Halifax"], people = \[\["Colin", "Riverport"], \["Sam", "Chester"], \["Alyssa", "Halifax"]]
> **Output:** [["Colin"],["Alyssa","Sam"]]

**Example 3:**

> **Input:** roads = \[\["Riverport", "Bridgewater", "1"], \["Bridgewater", "Liverpool", "1"], \["Liverpool", "Campground", "1"]], starts = \["Riverport", "Bridgewater"], people = \[\["Colin", "Riverport"], \["Jessie", "Bridgewater"], \["Sam", "Liverpool"]]
> **Output:** \[\["Colin"], \["Jessie", "Sam"]]

## Signature

```java
public List<List<String>> carpool(String[][] roads, String[] starts, String[][] people)
```

## Test cases

**Case 1**

```
Input:    roads = [["Bridgewater", "Caledonia", "30"], ["Caledonia", "New Grafton", "15"], ["New Grafton", "Campground", "5"], ["Milton", "New Grafton", "30"], ["Liverpool", "Milton", "10"]]
Input:    starts = ["Bridgewater", "Liverpool"]
Input:    people = [["Jessie", "Bridgewater"], ["Travis", "Caledonia"], ["Jeremy", "New Grafton"], ["Katie", "Liverpool"]]
Expected: [["Jessie", "Travis"], ["Katie", "Jeremy"]]
```

**Case 2**

```
Input:    roads = [["Riverport", "Chester", "40"], ["Chester", "Campground", "60"], ["Halifax", "Chester", "40"]]
Input:    starts = ["Riverport", "Halifax"]
Input:    people = [["Colin", "Riverport"], ["Sam", "Chester"], ["Alyssa", "Halifax"]]
Expected: [["Colin", "Sam"], ["Alyssa"]]
```

**Case 3**

```
Input:    roads = [["Riverport", "Bridgewater", "1"], ["Bridgewater", "Liverpool", "1"], ["Liverpool", "Campground", "1"]]
Input:    starts = ["Riverport", "Bridgewater"]
Input:    people = [["Colin", "Riverport"], ["Jessie", "Bridgewater"], ["Sam", "Liverpool"]]
Expected: [["Colin"], ["Jessie", "Sam"]]
```

**Case 4**

```
Input:    roads = [["Riverport", "Bridgewater", "1"], ["Bridgewater", "Liverpool", "1"], ["Liverpool", "Campground", "1"]]
Input:    starts = ["Bridgewater", "Riverport"]
Input:    people = [["Colin", "Riverport"], ["Jessie", "Bridgewater"], ["Sam", "Liverpool"]]
Expected: [["Jessie", "Sam"], ["Colin"]]
```

**Case 5**

```
Input:    roads = [["Riverport", "Bridgewater", "1"], ["Bridgewater", "Liverpool", "1"], ["Liverpool", "Campground", "1"]]
Input:    starts = ["Riverport", "Liverpool"]
Input:    people = [["Colin", "Riverport"], ["Jessie", "Bridgewater"], ["Sam", "Liverpool"]]
Expected: [["Colin", "Jessie"], ["Sam"]]
```

**Case 6**

```
Input:    roads = [["CityA", "CityB", "20"], ["CityB", "CityC", "25"], ["CityC", "CityD", "15"], ["CityD", "Campground", "10"], ["TownE", "TownF", "30"], ["TownF", "CityD", "20"], ["VillageG", "VillageH", "15"], ["VillageH", "CityC", "35"], ["PortI", "PortJ", "40"], ["PortJ", "TownF", "25"], ["StationK", "StationL", "18"], ["StationL", "CityB", "22"]]
Input:    starts = ["CityA", "TownE"]
Input:    people = [["Alice", "CityA"], ["Bob", "CityB"], ["Charlie", "CityC"], ["Diana", "CityD"], ["Eve", "TownE"], ["Frank", "TownF"], ["Grace", "VillageG"], ["Henry", "VillageH"], ["Iris", "PortI"], ["Jack", "PortJ"], ["Kate", "StationK"], ["Liam", "StationL"]]
Expected: [["Alice", "Bob", "Charlie"], ["Eve", "Frank", "Diana"]]
```

**Case 7**

```
Input:    roads = [["Alpha", "Beta", "12"], ["Beta", "Gamma", "18"], ["Gamma", "Delta", "20"], ["Delta", "Echo", "15"], ["Echo", "Foxtrot", "25"], ["Foxtrot", "Campground", "8"], ["Zulu", "Yankee", "35"], ["Yankee", "Xray", "20"], ["Xray", "Echo", "30"], ["Quebec", "Romeo", "10"], ["Romeo", "Sierra", "15"], ["Sierra", "Tango", "20"], ["Tango", "Foxtrot", "18"], ["Uniform", "Victor", "22"], ["Victor", "Whiskey", "28"], ["Whiskey", "Delta", "25"]]
Input:    starts = ["Alpha", "Zulu"]
Input:    people = [["Alex", "Alpha"], ["Ben", "Beta"], ["Chris", "Gamma"], ["David", "Delta"], ["Ethan", "Echo"], ["Felix", "Foxtrot"], ["Zoe", "Zulu"], ["Yara", "Yankee"], ["Xavier", "Xray"], ["Quinn", "Quebec"], ["Ryan", "Romeo"], ["Sophie", "Sierra"], ["Tyler", "Tango"], ["Uma", "Uniform"], ["Vera", "Victor"], ["Will", "Whiskey"]]
Expected: [["Alex", "Ben", "Chris", "David", "Ethan", "Felix"], ["Zoe", "Yara", "Xavier"]]
```

**Case 8**

```
Input:    roads = [["Start1", "Middle", "10"], ["Middle", "End", "10"], ["Start2", "Middle", "15"]]
Input:    starts = ["Start1", "Start2"]
Input:    people = [["Alice", "Middle"], ["Bob", "Middle"], ["Charlie", "Middle"], ["David", "Start1"], ["Eve", "Start2"]]
Expected: [["David", "Alice", "Bob", "Charlie"], ["Eve"]]
```

**Case 9**

```
Input:    roads = [["A", "C", "30"], ["C", "B", "5"], ["B", "D", "10"], ["D", "Camp", "5"], ["X", "Y", "20"], ["Y", "Z", "15"]]
Input:    starts = ["A", "X"]
Input:    people = [["PersonA", "A"], ["Person1", "D"], ["Person2", "C"], ["Person3", "B"], ["PersonX", "X"], ["Person4", "Y"]]
Expected: [["PersonA", "Person2", "Person3", "Person1"], ["PersonX", "Person4"]]
```

**Case 10**

```
Input:    roads = [["Town1", "Town2", "40"], ["Town2", "Town3", "20"], ["Town3", "Campground", "10"], ["City1", "City2", "35"], ["City2", "City3", "25"], ["City3", "Campground", "15"]]
Input:    starts = ["Town1", "City1"]
Input:    people = [["Amy", "Town1"], ["Beth", "Town2"], ["Carol", "Town3"], ["Dan", "City1"], ["Eva", "City2"], ["Frank", "City3"]]
Expected: [["Amy", "Beth", "Carol"], ["Dan", "Eva", "Frank"]]
```
