package com.jsfcourse.calc;

import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named("calckredyt")
@RequestScoped
public class CalcKredyt {
	private String kwota;
	private String lata;
	private String procent;
	private Double rata;

	@Inject
	FacesContext ctx;

	public String getKwota() {
		return kwota;
	}

	public void setKwota(String kwota) {
		this.kwota = kwota;
	}

	public String getLata() {
		return lata;
	}

	public void setLata(String lata) {
		this.lata = lata;
	}

	public String getProcent() {
		return procent;
	}

	public void setProcent(String procent) {
		this.procent = procent;
	}
	
	
	public Double getRata() {
		return rata;
	}

	public void setRata(Double rata) {
		this.rata = rata;
	}

	public boolean doTheMath() {
		try {
		if (kwota == null || kwota.isEmpty()) {
				ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Nie podano kwoty kredytu", null));
				return false;
			}
			if (lata == null || lata.isEmpty()) {
				ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Nie podano liczby lat", null));
				return false;
		}
			if (procent == null || procent.isEmpty()) {
				ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Nie podano oprocentowania", null));
				return false;
			}
		double kw = Double.parseDouble(kwota);
			int lat = Integer.parseInt(lata);
			double proc = Double.parseDouble(procent);
			if (kw <= 0 || lat <= 0 || proc < 0) {
				ctx.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Wprowadzone wartości muszą być dodatnie", null));
				return false;
			}
			int miesiace = lat * 12; 
			double miesiecznaStopa = (proc / 100) / 12;
			if (miesiecznaStopa > 0) {
				rata = (kw * miesiecznaStopa) / (1 - Math.pow(1 + miesiecznaStopa, -miesiace));
			} else {
				rata = kw / miesiace;
			}
		ctx.addMessage(null, new FacesMessage(FacesMes