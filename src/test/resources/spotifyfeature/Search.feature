Feature: search song
Scenario: search a song functionality
Given GET search song payload is available
| songname | type | artist | year |
| Zaalima | track | Arijit Singh | 2023 |
When user calls with GET request
Then API executes with status code as 200