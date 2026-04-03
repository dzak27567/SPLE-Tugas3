package aisco.product.disasterrelief;

public class DisasterRelief {
    public static void main(String[] args) {
        System.out.println("=== Product: Posko Bencana Alam (Disaster Relief) ===");
        
        aisco.program.core.Program program = aisco.program.ProgramFactory.createProgram("aisco.program.category.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.operational.ProgramImpl", 101, "Distribusi Logistik Bencana", "Membagikan sembako dan tenda darurat", "Warga Terdampak"), 
            "Bencana Alam / Tanggap Darurat");
        System.out.println("Program Didaftarkan: " + program.toString());

        aisco.sponsor.core.Sponsor sponsor = aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.finansial.SponsorImpl", 
            aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.core.SponsorImpl", 101, "PT. Tambang Emas Maju", "Finansial"));
        ((aisco.sponsor.finansial.SponsorImpl)sponsor).setFundingAmount(100000000);
        sponsor.processContribution();

        System.out.println("\nLaporan Keuangan:");
        aisco.financialreport.core.FinancialReport income = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "IN-01", "04-03-2026", 100000000, "Dana Sponsor Utama", program, "110"), 
            "Transfer Bank");
        income.printHeader();
        System.out.println(income.toString());
    }
}
