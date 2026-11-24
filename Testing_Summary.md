# Testing Summary

We tested the program with the three CSV files from the assignment and this is what we checked

- All 100 riders and 30 drivers and 40 rides load and the program prints the count for each file
- A missing file gives -1 and loading the same riders twice adds nothing the second time
- Riders and drivers come out sorted by ID and rides come out sorted by pickup location then ride ID without any sorting
- Searching riders by ID or name or home city works and two riders with the same name both show up
- Searching drivers by vehicle type works and so does searching rides by pickup location or rider name or pickup time range
- A rider or driver with an ID that already exists is refused and so is a driver whose plate is already used
- A wrong phone number or plate or time slot throws IllegalArgumentException
- If the rider or driver already has an overlapping ride the new ride is refused and we check this with one findKey on the schedule
- Back to back rides are allowed when one starts exactly when the other ends
- Shared rides need two different riders and if any check fails nothing changes
- Each new ride gets the next ID and a cancelled ID is never used again
- Cancelling a ride takes it out of all three ride indexes and every schedule
- Removing a rider deletes their private rides and takes them out of their shared rides and a shared ride left with no riders gets deleted
- Removing a driver deletes all their rides
- Available drivers for a time slot only shows free drivers of that type
- Key comparisons for rider IDs 1 and 50 and 100 and 101 are 1 and 50 and 100 and 100 because the IDs were loaded in order so the tree is one long chain
- We tried every menu option from 0 to 12 and typing letters where a number is needed just prints a message
