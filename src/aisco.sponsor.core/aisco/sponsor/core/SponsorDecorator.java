package aisco.sponsor.core;

public abstract class SponsorDecorator extends SponsorComponent {
    public SponsorComponent sponsor;

    public SponsorDecorator() {
    }

    public SponsorDecorator(SponsorComponent sponsor) {
        this.sponsor = sponsor;
    }

    @Override
    public String toString() {
        return sponsor != null ? sponsor.getName() : "Sponsor";
    }
}
