package models;

public class Crime {

    private int id;
    private String name;
    private String description;
    private int defaultSentence;

    //Gdy pobieramy z bazy to z id
    public Crime(int id, String name, String description, int defaultSentence) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.defaultSentence = defaultSentence;
    }

    //Gdy dojemy nowy to bez id
    public Crime(String name, String description, int defaultSentence) {
        this.name = name;
        this.description = description;
        this.defaultSentence = defaultSentence;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getDefaultSentence() { return defaultSentence; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setDefaultSentence(int defaultSentence) { this.defaultSentence = defaultSentence; }

    @Override
    public String toString() {
        return "Przestępstwo #" + id + ": " + name + " (domyślnie: " + defaultSentence + "mies.)";
    }
}
