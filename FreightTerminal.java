package COMP2603;

import java.util.ArrayList;

/**
 * The hub that receives packages, packs them into containers,
 * dispatches containers, and produces financial reports.
 */
public class FreightTerminal {

    // TODO M1: These fields are declared but not yet initialised.
    // Your constructor (M2) must initialise them.
    private String terminalName;
    private ArrayList<Package> pendingPackages;
    private ArrayList<Container> activeContainers;
    private ArrayList<Container> dispatchedContainers;

    /**
     * TODO M2: Initialise terminalName and all three ArrayLists.
     */
    public FreightTerminal(String terminalName) {
        this.terminalName = terminalName;
        this.pendingPackages = new ArrayList<Package>();
        this.activeContainers = new ArrayList<Container>();
        this.dispatchedContainers = new ArrayList<Container>();
        // TODO M2
    }

    /**
     * TODO M4: Add a non-null package to pendingPackages.
     */
    public void receivePackage(Package p) {
        if (p != null) {
            pendingPackages.add(p);
        }
        // TODO M4
    }

    /**
     * TODO M4: Return the size of pendingPackages.
     */
    public int getPendingCount() {
        return pendingPackages.size(); // TODO M4
    }

    /**
     * TODO M8: This is the HARD method. Group pending packages by destination.
     *   1. Collect unique destinations in the order they first appear.
     *   2. For each destination, create a new Container (default capacity).
     *   3. Add all pending packages for that destination to the container.
     *   4. Move the container to activeContainers.
     *   5. Clear pendingPackages.
     *   6. Return the number of containers created.
     */
    public int packContainers() {
        ArrayList<String> destinations = new ArrayList<String>();

        for (int i = 0; i < pendingPackages.size(); i++) {
            Package p = pendingPackages.get(i);

            if (!destinations.contains(p.getDestination())) {
                destinations.add(p.getDestination());
            }
        }

        for (int i = 0; i < destinations.size(); i++) {
            String dest = destinations.get(i);
            Container container = new Container(dest);

            for(int j = 0; j < pendingPackages.size(); j++) {
                Package p = pendingPackages.get(j);

                if (p.getDestination().equals(dest)) {
                    container.addPackage(p);
                }
            }
            activeContainers.add(container);
        }
        pendingPackages.clear();

        return destinations.size(); // TODO M8
    }

    /**
     * TODO M9: Move all activeContainers to dispatchedContainers.
     *   Clear activeContainers. Return the count dispatched.
     */
    public int dispatchAll() {
        int count = activeContainers.size();

        dispatchedContainers.addAll(activeContainers);
        activeContainers.clear();

        return count; // TODO M9
    }

    /**
     * TODO M9: Return the sum of getTotalRevenue() across all
     *   dispatched containers.
     */
    public double getTotalRevenue() {
        double total = 0.0;

        for(int i = 0; i < dispatchedContainers.size(); i++) {
            total = total + dispatchedContainers.get(i).getTotalRevenue();
        }

        total = Math.round(total * 100.0) / 100.0;

        return total; // TODO M9
    }

    /**
     * TODO M9: Return the sum of getPackageCount() across all
     *   dispatched containers.
     */
    public int getTotalPackagesShipped() {
        int total = 0;

        for(int i = 0; i < dispatchedContainers.size(); i++){
            total = total + dispatchedContainers.get(i).getPackageCount();
        }
        return total; // TODO M9
    }

    /**
     * TODO M9: Search pending, active containers, and dispatched
     *   containers for a package with the given tracking ID.
     *   Return the Package or null if not found.
     */
    public Package findPackage(String trackingId) {
        for(int i = 0; i < pendingPackages.size(); i++) {
            Package p = pendingPackages.get(i);

            if(p.getTrackingId().equals(trackingId)) {
                return p;
            }
        }
        for(int i = 0; i < activeContainers.size(); i++) {
            Container c = activeContainers.get(i);

            for (int j = 0; j < c.getPackages().size(); j++) {
                Package p = c.getPackages().get(j);

                if (p.getTrackingId().equals(trackingId)) {
                    return p;
                }
            }
        }
        for(int i = 0; i < dispatchedContainers.size(); i++) {
            Container c = dispatchedContainers.get(i);

            for(int j = 0; j < c.getPackages().size(); j++) {
                Package p = c.getPackages().get(j);

                if (p.getTrackingId().equals(trackingId)) {
                    return p;
                }
            }
        }


        return null; // TODO M9
    }

    /**
     * Returns the list of active containers (for printing manifests in Driver).
     */
    public ArrayList<Container> getActiveContainers() {
        return activeContainers;
    }

    /**
     * TODO M10: Print the formatted daily report.
     * Format:
     *   === Daily Report: Port of Spain Hub ===
     *   Packages received:  12
     *   Containers packed:  5
     *   Packages shipped:   12
     *   Total revenue:      $3248.50
     *
     *   Revenue by destination:
     *     Trinidad:    $199.50 (3 packages)
     *     Barbados:    $1403.00 (3 packages)
     *     ...
     */
    public void printDailyReport() {
        System.out.println("===Daily Report: " + terminalName + " ===");
        System.out.println("Packages received: " + getTotalPackagesShipped());
        System.out.println("Containers packed: " + dispatchedContainers.size());
        System.out.println("Packages shipped:  " + getTotalPackagesShipped());
        System.out.println("Total revenue:     " + String.format("$%.2f", getTotalRevenue()));
        System.out.println();
        System.out.println("Revenue by destination:");

        for(int i = 0; i < dispatchedContainers.size(); i++) {
            Container c = dispatchedContainers.get(i);

            System.out.printf("  %-12s $%.2f (%d packages)%n", c.getDestination() + ":", c.getTotalRevenue(), c.getPackageCount());

        }
        // TODO M10
    }
}
