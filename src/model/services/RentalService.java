package model.services;

import java.time.Duration;

import model.entities.CarRental;
import model.entities.Invoice;

public class RentalService {
	
	private Double pricePerDay;
	private Double pricePerHour;
	String country;
	private TaxService taxService;

	public RentalService(Double pricePerDay, Double pricePerHour, String country) {
		this.pricePerDay = pricePerDay;
		this.pricePerHour = pricePerHour;
		this.country= country;
	}
	
	public void processInvoice(CarRental carRental) {
		double minutes = Duration.between(carRental.getStart(), carRental.getFinish()).toMinutes();
		double hours = Math.ceil(minutes/60.0);
		double days = Math.ceil(hours/24.0);
		
		double basicPayment;
		if(hours <= 12.0) {
			basicPayment = pricePerHour * hours;
		}
		else {
			basicPayment = pricePerDay * days;
		}
		
		if(carRental.getCountry().equals("BR")) {
			taxService = new BrazilTaxService();
		}
		else {
			taxService = new UsaTaxService();
		}
		
		double tax = taxService.tax(basicPayment);
		carRental.setInvoice(new Invoice(basicPayment, tax));
	}
	
	
	
	
}
