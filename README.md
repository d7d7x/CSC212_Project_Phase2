# CSC 212 Project, Phase 2: Ride-Sharing System (BST)

Fall 2026 · Deadline: **December 3, 2026**

## What's in this repo

| Path | Contents |
|---|---|
| `I*.java`, `IndexName.java`, `VehicleType.java` | Phase 2 interfaces given with the spec (do not change) |
| `LinkedList.java`, `Node.java`, `DateTime.java` | Reused unchanged from Phase 1 |
| `drivers_30.csv`, `riders_100.csv`, `rides_40.csv` | Input data, loaded in this order at start-up |

Every class to write already exists as a stub that compiles. The owner's name is at the top of each file, and each method has a `// TODO (<name>)` comment:

| File | Owner |
|---|---|
| `BSTNode.java`, `Person.java`, `Rider.java` | Abdulrahman Aldawood |
| `Driver.java` | Nawaf bin Jurayyan |
| `TimeSlot.java`, `Ride.java`, `PrivateRide.java`, `SharedRide.java` | Mohammed Saud Altamimi |
| `BST.java`, `RideSharingSystem.java`, `Main.java` | Shared: the owner is written on each method / menu option |

## Open in VS Code

1. Install the **Extension Pack for Java** (VS Code suggests it when you open the folder). It comes with its own JDK, so nothing else is needed.
2. **File > Open Folder** and pick this repo's folder (the one with `Main.java`), not a parent folder.
3. Press **F5** (or **Run > Start Debugging** and pick **Run Main**). The program runs in the terminal from the repo folder, so the CSV files are found by name and you can type menu input.

## Work division

| Student | ID | Area | Hard-rate | Size | Effort |
|---|---|---|---|---|---|
| Mohammed Saud Altamimi | 446104657 | Time slots + rides (scheduling and cancelling) | 2.8 / 5 | 29 | 81 |
| Nawaf bin Jurayyan | 446107041 | BST traversals + drivers + ride listings + statistics | 2.2 / 5 | 36.5 | 80.5 |
| Abdulrahman Aldawood | 446102850 | BST core + riders + menu skeleton | 2.7 / 5 | 30.5 | 82.5 |

### Mohammed: time slots + rides
- **Classes:** `TimeSlot`, `Ride` (abstract, compare by ride ID, no setters), `PrivateRide`, `SharedRide` (participants in a `BST<Integer, IRider>`)
- **BST:** `height()`
- **System:** `schedulePrivateRide`, `scheduleSharedRide`, `cancelRide` + private `deleteRide(IRide)` helper (**deliver Nov 25**), `getSharedRideParticipants`
- **Main:** options 5, 10, 11, 0
- **Report:** Q4 (time slots as keys), class diagram, Q1 rows for his methods

### Nawaf: BST traversals + drivers + listings + statistics
- **BST:** `inOrder()`, `rangeSearch(low, high)`, `nbKeyComp(key)`
- **Classes:** `Driver` (plate `[A-Z]{3}[0-9]{4}`, compare by ID)
- **System:** `addDriver`, `searchDriverById`, `searchDriversByVehicleType`, `getAllDrivers`, `loadDriversFromCSV`, `loadRidesFromCSV`, `removeDriver`, `findAvailableDrivers`, `searchRidesByPickupLocation`, `getAllRidesAlphabetically`, `searchRidesByPickupTimeRange`, `indexSize`, `indexHeight`, `nbKeyCompRiderById`
- **Main:** options 2, 6, 8, 9
- **Report:** Q3 (real tree shapes), Q1 rows, final assembly (PDF + ZIP, submit on LMS)

### Abdulrahman: BST core + riders + menu skeleton
- **BST:** `BSTNode<K, T>` (fields `key`, `data`, `left`, `right`), BST core: `empty`, `size`, `findKey`, `retrieve`, `insert`, `removeKey` (**deliver Nov 20**)
- **System:** `RideSharingSystem` skeleton (9 indexes, `nextRideId = 1`) + the two BST-inside-BST helpers, `addRider`, `searchRiderById`, `searchRidersByName`, `searchRidersByHomeCity`, `getAllRiders`, `loadRidersFromCSV`, `removeRider`, `searchRidesByRiderName`
- **Classes:** `Person`, `Rider` (new order: `id, name, email, phoneNumber, homeCity`)
- **Main:** menu loop, start-up loading, `MM/DD/YYYY HH:MM` date reader, options 1, 3, 4, 7, 12
- **Report:** Q2 (BSTs inside BSTs), cover sheet + division of work, Q1 rows

## Agreements

- `BSTNode` fields: `key`, `data`, `left`, `right`.
- Two helpers in `RideSharingSystem`: add a value to the inner BST under an outer key (create it if new); remove a value and drop the outer key if the inner BST becomes empty.
- `private void deleteRide(IRide ride)` removes a ride from every index and schedule. `cancelRide`, `removeRider` and `removeDriver` all use it.
- Ride index keys: by ID `ride.getRideId()`, by location `ride.getPickupLocation()`, by time `ride.getTimeSlot().getStart()`. Schedule key: `ride.getTimeSlot()`.
- `RideSharingSystem` never prints. All input and output is in `Main`.

## Timeline

| Dates | Mohammed | Nawaf | Abdulrahman |
|---|---|---|---|
| Nov 18–20 | TimeSlot, ride classes, height | inOrder, rangeSearch, nbKeyComp, Driver | **BST core + helpers + Person/Rider (deliver Nov 20)** |
| Nov 21–25 | **Both schedule methods, deleteRide/cancelRide (deliver Nov 25)** | addDriver, driver searches, load drivers, ride listings, time range | addRider, rider searches, load riders, searchRidesByRiderName |
| Nov 26–28 | getSharedRideParticipants; help test cascades | removeDriver, findAvailableDrivers, load rides, statistics | removeRider; menu skeleton and date reader |
| Nov 28–30 | Main options 5, 10, 11, 0 | Main options 2, 6, 8, 9 | Main options 1, 3, 4, 7, 12 |
| Nov 30 | Test Nawaf's code | Test Abdulrahman's code | Test Mohammed's code |
| Dec 1–2 | Q4, class diagram, Q1 rows | Run options 2 and 6, write Q3, Q1 rows | Q2, cover sheet, Q1 rows |
| Dec 3 | Final check | **Assemble PDF + ZIP, submit on LMS** | Final check |

All three must attend the demo after submission.

## Changed from Phase 1 (easy to miss)

- Every stored collection is a BST. `LinkedList` is only for returning results.
- `Rider` constructor order is now `(id, name, email, phoneNumber, homeCity)`.
- Email no longer has to be unique; vehicle plates still do.
- Rides have one `ITimeSlot`, compare by ride ID, and have no setters.
- Conflicts are checked only with `getSchedule().findKey(slot)`, never with a loop.
- Scheduling returns the new ride ID or -1; loading returns the count or -1. Ride IDs start at 1 and are never reused.
- A shared ride needs at least 2 different riders.
- Copy a person's schedule with `inOrder()` before deleting their rides; never remove from a tree while walking it.
- Listings must be O(n) in-order traversals with no sorting; searches must be O(h).
