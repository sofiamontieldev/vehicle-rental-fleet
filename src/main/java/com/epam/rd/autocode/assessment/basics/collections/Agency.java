package com.epam.rd.autocode.assessment.basics.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.epam.rd.autocode.assessment.basics.entity.BodyType;
import com.epam.rd.autocode.assessment.basics.entity.Client;
import com.epam.rd.autocode.assessment.basics.entity.Order;
import com.epam.rd.autocode.assessment.basics.entity.Vehicle;

public class Agency implements Find, Sort {

	private List<Vehicle> vehicles;

	private List<Order> orders;

	public Agency() {
	}

	@Override
	public List<Vehicle> sortByID() {
		throw new UnsupportedOperationException();
	}

	@Override
	public List<Vehicle> sortByYearOfProduction() {
		throw new UnsupportedOperationException();
	}

	@Override
	public List<Vehicle> sortByOdometer() {
		throw new UnsupportedOperationException();
	}

	@Override
	public Set<String> findMakers() {
		throw new UnsupportedOperationException();
	}

	@Override
	public Set<BodyType> findBodytypes() {
		throw new UnsupportedOperationException();
	}

	@Override
	public Map<String, List<Vehicle>> findVehicleGrouppedByMake() {
		throw new UnsupportedOperationException();
	}

	@Override
	public List<Client> findTopClientsByPrices(List<Client> clients, int maxCount) {
		throw new UnsupportedOperationException();
	}

	@Override
	public List<Client> findClientsWithAveragePriceNoLessThan(List<Client> clients, int average) {
		throw new UnsupportedOperationException();
	}

	@Override
	public List<Vehicle> findMostOrderedVehicles(int maxCount) {
		throw new UnsupportedOperationException();
	}

}