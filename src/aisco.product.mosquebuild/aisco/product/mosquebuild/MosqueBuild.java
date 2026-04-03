package aisco.product.mosquebuild;

public class MosqueBuild {
    public static void main(String[] args) {
        System.out.println("=== Product: Pembangunan Masjid (Mosque Construction) ===");
        
        aisco.program.core.Program program = aisco.program.ProgramFactory.createProgram("aisco.program.periodic.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 202, "Gerakan Patungan Semen", "Pengumpulan dana semen untuk struktur masjid", "Masyarakat Sekitar", "DKM Masjid Al-Hidayah", "logo-masjid.png"), 
            "Jumat Berkah / Mingguan");
        System.out.println("Program Didaftarkan: " + program.toString());

        aisco.sponsor.core.Sponsor sponsor = aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.finansial.SponsorImpl", 
            aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.core.SponsorImpl", 202, "H. Ahmad Sulaiman", "Finansial"));
        ((aisco.sponsor.finansial.SponsorImpl)sponsor).setFundingAmount(50000000);
        sponsor.processContribution();

        System.out.println("\nLaporan Keuangan:");
        aisco.financialreport.core.FinancialReport income = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "INC-05", "03-04-2026", 50000000, "Waqaf Tunai Pembangunan", program, "111"), 
            "Cash / Tunai");
        income.printHeader();
        System.out.println(income.toString());
    }
}
