package com.epam.rd.autocode.assessment.basics.collections;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.epam.rd.autocode.assessment.basics.entity.BodyType;
import com.epam.rd.autocode.assessment.basics.entity.Client;
import com.epam.rd.autocode.assessment.basics.entity.Order;
import com.epam.rd.autocode.assessment.basics.entity.Vehicle;

public class Agency implements Find, Sort {

    private final List<Vehicle> vehicles;

    private final List<Order> orders;

    public Agency() {
        this.orders = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return;
        }
        vehicles.add(vehicle);
    }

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

    @Override
    public Set<String> findMakers() {

        return vehicles.stream()
                .map(Vehicle::getMake)
                .collect(Collectors.toSet());
    }

    @Override
    public Set<BodyType> findBodytypes() {
        return vehicles.stream()
                .map(Vehicle::getBodyType)
                .collect(Collectors.toSet());
    }

    @Override
    public Map<String, List<Vehicle>> findVehicleGrouppedByMake() {
        return vehicles.stream()
                .collect(Collectors.groupingBy(Vehicle::getMake));
    }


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