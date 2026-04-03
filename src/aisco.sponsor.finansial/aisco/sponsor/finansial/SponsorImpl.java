package aisco.sponsor.finansial;

import aisco.sponsor.core.SponsorComponent;
import aisco.sponsor.core.SponsorDecorator;

public class SponsorImpl extends SponsorDecorator {
    private double fundingAmount;

    public SponsorImpl(SponsorComponent sponsor) {
        super(sponsor);
    }

    public void setFundingAmount(double amount) {
        this.fundingAmount = amount;
    }

    public double getFundingAmount() {
        return fundingAmount;
    }

    @Override
    public void processContribution() {
        if (sponsor != null) {
            sponsor.processContribution();
        }
        System.out.println("Processing finansial contribution: Menerima dana sebesar Rp" + fundingAmount + " dari Sponsor.");
    }
}
