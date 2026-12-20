package com.example.event_host_hub.model;

public class Host {
    private int id;
    private String fullName;
    private String city;
    private String languages;
    private String specialization;
    private double pricePerEvent;
    private int experienceYears;
    private boolean available = true;
    private double averageRating;

    public Host() {
    }

    public Host(int id, String fullName, String city, String languages, String specialization,
                double pricePerEvent, int experienceYears, boolean available, double averageRating) {
        this.id = id;
        this.fullName = fullName;
        this.city = city;
        this.languages = languages;
        this.specialization = specialization;
        this.pricePerEvent = pricePerEvent;
        this.experienceYears = experienceYears;
        this.available = available;
        this.averageRating = averageRating;
    }

    // ООП-метод: примерная стоимость с учётом длительности (в часах, стандарт — 5 часов)
    public double estimatePriceForHours(int hours) {
        if (hours <= 5) {
            return pricePerEvent;
        }
        int extraHours = hours - 5;
        return pricePerEvent + extraHours * (pricePerEvent * 0.15);
    }

    // ООП-метод: уровень ведущего по опыту
    public String getExperienceLevel() {
        if (experienceYears >= 7) {
            return "Senior Host";
        } else if (experienceYears >= 3) {
            return "Experienced Host";
        }
        return "Rising Host";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getLanguages() { return languages; }
    public void setLanguages(String languages) { this.languages = languages; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public double getPricePerEvent() { return pricePerEvent; }
    public void setPricePerEvent(double pricePerEvent) { this.pricePerEvent = pricePerEvent; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public double getAverageRating() { return averageRating; }
    public void setAverageRating(double averageRating) { this.averageRating = averageRating; }
}