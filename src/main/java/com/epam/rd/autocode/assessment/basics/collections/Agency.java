package com.epam.rd.autocode.assessment.basics.collections;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

import com.epam.rd.autocode.assessment.basics.entity.BodyType;
import com.epam.rd.autocode.assessment.basics.entity.Client;
import com.epam.rd.autocode.assessment.basics.entity.Order;
import com.epam.rd.autocode.assessment.basics.entity.Vehicle;

/**
 * Determines the functionality of the vehicle rental agency.
 * <p>This class manages in-memory collections of {@link Vehicle} and {@link Order} entities and
 * provides querying, filtering, grouping, and sorting operations using the Java Stream API.
 *
 * <p>The class implements the {@link Find} and {@link Sort} contracts and guarantees that all
 * returned collections are new instances and do not expose internal state.
 */
public class Agency implements Find, Sort {

    private final List<Vehicle> vehicles;

    private final List<Order> orders;

    public Agency() {
        this.orders = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    /**
     * Adds a vehicle to the agency fleet.
     *
     * @param vehicle the vehicle to be added;
     *                if {@code null}, the method performs no action.
     */
    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        vehicles.add(vehicle);
    }

    /**
     * Adds an order to the agency order list.
     *
     * @param order the order to be added;
     *              if {@code null}, the method performs no action.
     */
    public void addOrder(Order order) {
        if (order == null) {
            return;
        }
        orders.add(order);
    }

    @Override
    public List<Vehicle> sortByID() {
        return vehicles.stream()
                .sorted(Comparator.comparing(Vehicle::getId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> sortByYearOfProduction() {
        return vehicles.stream()
                .sorted(Comparator.comparing(Vehicle::getYearOfProduction))
                .collect(Collectors.toList());
    }

    @Override
    public List<Vehicle> sortByOdometer() {
        return vehicles.stream()
                .sorted(Comparator.comparing(Vehicle::getOdometer))
                .collect(Collectors.toList());
    }

    /**
     * Returns a set of vehicle makers available in the agency fleet.
     *
     * @return a set containing all unique vehicle makes
     */
    @Override
    public Set<String> findMakers() {

        return vehicles.stream()
                .map(Vehicle::getMake)
                .collect(Collectors.toSet());
    }

    /**
     * Retrieves all distinct vehicle body types available in the fleet.
     *
     * @return a set of unique vehicle body types
     */
    @Override
    public Set<BodyType> findBodytypes() {
        return vehicles.stream()
                .map(Vehicle::getBodyType)
                .collect(Collectors.toSet());
    }

    /**
     * Groups vehicles by their manufacturer.
     *
     * @return a map where the key is the vehicle make and
     *         the value is a list of vehicles produced by that manufacturer.
     */
    @Override
    public Map<String, List<Vehicle>> findVehicleGrouppedByMake() {
        return vehicles.stream()
                .collect(Collectors.groupingBy(Vehicle::getMake));
    }

    /**
     * Filters clients based on their average order price.
     *
     * <p>Only clients with at least one associated order are considered.
     * The average order price is calculated using {@link RoundingMode#HALF_UP}.
     *
     * @param clients the clients to evaluate
     * @param average the minimum allowed average order price
     * @return a list of clients whose average order price is not less than the given value
     */
    @Override
    public List<Client> findClientsWithAveragePriceNoLessThan(List<Client> clients, int average) {

        return clients.stream()
                .filter(client -> {
                    List<Order> clientOrders = orders.stream()
                            .filter(order -> order.getClientId() == client.getId())
                            .toList();

                    if (clientOrders.isEmpty()) {
                        return false;
                    }

                    BigDecimal avg = clientOrders.stream()
                            .map(Order::getPrice)
                            .reduce(BigDecimal.ZERO, BigDecimal::add)
                            .divide(BigDecimal.valueOf(clientOrders.size()), RoundingMode.HALF_UP);

                    return avg.compareTo(BigDecimal.valueOf(average)) >= 0;
                })
                .collect(Collectors.toList());
    }

    /**
     * Retrieves the top clients based on the total value of their orders.
     *
     * @param clients  the list of clients to be evaluated
     * @param maxCount the maximum number of clients to return
     * @return a list of top clients sorted by total order amount in descending order
     */
    @Override
    public List<Client> findTopClientsByPrices(List<Client> clients, int maxCount) {
        return clients.stream()
                .sorted(Comparator.comparing((Client client) -> orders.stream()
                        .filter(order -> order.getClientId() == client.getId())
                        .map(Order::getPrice)
                        .reduce(BigDecimal.ZERO, BigDecimal::add)
                ).reversed())
                .limit(maxCount)
                .collect(Collectors.toList());
    }

    /**
     * Calculates how many times each vehicle has been ordered and returns
     * the most frequently ordered vehicles.
     *
     * <p>Vehicles are ranked by the number of associated orders in descending order.
     * In case of equal order counts, vehicles are additionally ordered by their identifier.
     *
     * @param maxCount the maximum number of vehicles to return
     * @return a list of the most frequently ordered vehicles
     */
	@Override
	public List<Vehicle> findMostOrderedVehicles(int maxCount) {
		return vehicles.stream()
				.filter(v -> orders.stream()
						.anyMatch(o -> o.getVehicleId() == v.getId()))
				.sorted(
						Comparator
								.comparingLong(
										(Vehicle v) -> orders.stream()
												.filter(o -> o.getVehicleId() == v.getId())
												.count()
								)
								.reversed()
								.thenComparingLong(Vehicle::getId)
				)
				.limit(maxCount)
				.toList();
	}

}