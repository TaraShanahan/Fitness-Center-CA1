package ghg.entity;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.NamedQuery;

@NamedQuery(name = "Emmission.findAll", query = "SELECT e FROM Emmission e")
@Entity
@Table(name="Emmissions")
public class Emmission {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id; 
	
	private String categoryCode;
	private String  description;
	private String gasUnits;
	private double predValue;
	private double actValue;
	private int year;
	private String scenario;
	private String sourceType;
	
	public Emmission() {
		
	}
	public Emmission(String categoryCode, String description, String gasUnits, double predValue, double actValue, int year, String scenario, String sourceType) {
		this.categoryCode = categoryCode;
		this.description = description; 
		this.gasUnits = gasUnits;
		this.predValue = predValue; 
		this.actValue = actValue; 
		this.year = year; 
		this.scenario = scenario; 
		this.sourceType = sourceType; 
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCategoryCode() {
		return categoryCode;
	}

	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getGasUnits() {
		return gasUnits;
	}

	public void setGasUnits(String gasUnits) {
		this.gasUnits = gasUnits;
	}

	public double getPredValue() {
		return predValue;
	}

	public void setPredValue(double predValue) {
		this.predValue = predValue;
	}

	public double getActValue() {
		return actValue;
	}

	public void setActValue(double actValue) {
		this.actValue = actValue;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getScenario() {
		return scenario;
	}

	public void setScenario(String scenario) {
		this.scenario = scenario;
	}

	public String getSourceType() {
		return sourceType;
	}

	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

	

}

