package com.jsfcourse.calc;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

@Named
@RequestScoped
public class CalckredytBB {

    private Double kwota;
    private Double lata;
    private Double oprocentowanie;
    private Double wynik;

    public String doCalc() {
        try {
            if (kwota == null || lata == null || oprocentowanie == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Wprowadź wszystkie dane", null));
                return null;
            }

            double n = lata * 12;
            double r = oprocentowanie / 100 / 12;
            double q = 1 + r;
            wynik = kwota * Math.pow(q, n);

            return "showresult";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
             new FacesMessage(FacesMessage.SEVERITY_ERROR, "Błąd obliczeń – sprawdź poprawność danych", null));
            return null;
        }
    }
    public Double getKwota() { return kwota; }
    public void setKwota(Double kwota) { this.kwota = kwota; }

    public Double getLata() { return lata; }
    public void setLata(Double lata) { this.lata = lata; }

    public Double getOprocentowanie() { return oprocentowanie; }
    public void setOprocentowanie(Double oprocentowanie) { this.oprocentowanie = oprocentowanie; }

    public Double getWynik() { return wynik; }
    public void setWynik(Double wynik) { this.wynik = wynik; }
}
