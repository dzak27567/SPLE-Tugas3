package aisco.sponsor.core;

public abstract class SponsorComponent implements Sponsor {
    protected int id;
    protected String name;
    protected String type;

    public SponsorComponent() {
    }

    public SponsorComponent(int id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public void processContribution() {
        System.out.println("Processing generic contribution for " + name);
    }
}
