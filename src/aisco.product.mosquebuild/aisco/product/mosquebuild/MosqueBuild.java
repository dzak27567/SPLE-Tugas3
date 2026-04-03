package aisco.product.mosquebuild;

import java.util.ArrayList;
import java.util.List;
import aisco.program.core.Program;
import aisco.financialreport.core.FinancialReport;

public class MosqueBuild {
    private static FinancialReport income1;
    private static FinancialReport expense1;

    public static List<Program> addProgram() {
        System.out.println("\n Programs: ");
        List<Program> programs = new ArrayList<>();
        Program program = aisco.program.ProgramFactory.createProgram("aisco.program.periodic.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 202, "Gerakan Patungan Semen", "Pengumpulan dana semen untuk struktur masjid", "Masyarakat Sekitar", "DKM Masjid Al-Hidayah", "logo-masjid.png"), 
            "Jumat Berkah / Mingguan");
        programs.add(program);
        return programs;
    }

    public static List<FinancialReport> addIncome(List<Program> programs) {
        List<FinancialReport> incomes = new ArrayList<>();
        income1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "INC-05", "03-04-2026", 50000000, "Waqaf Tunai Pembangunan", programs.get(0), "111"), 
            "Cash / Tunai"
        );
        incomes.add(income1);
        return incomes;
    }

    public static List<FinancialReport> addExpense(List<Program> programs) {
        List<FinancialReport> expenses = new ArrayList<>();
        expense1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.expense.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "OUT-05", "06-04-2026", 45000000, "Pembelian Material Bangunan Semen dan Pasir", programs.get(0), "511")
        );
        expenses.add(expense1);
        return expenses;
    }
    
    public static void addSponsor() {
        System.out.println("\nSponsor List");
        aisco.sponsor.core.Sponsor sponsor = aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.finansial.SponsorImpl", 
            aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.core.SponsorImpl", 202, "H. Ahmad Sulaiman", "Finansial"));
        ((aisco.sponsor.finansial.SponsorImpl)sponsor).setFundingAmount(50000000);
        sponsor.processContribution();
    }

    public static void main(String[] args) {
        System.out.println("Product Mosque Build");
        
        List<Program> programs = addProgram();
        System.out.println(programs);
        
        List<FinancialReport> incomes = addIncome(programs);
        income1.printHeader();
        System.out.println(incomes);
        int totalincome = ((aisco.financialreport.income.FinancialReportImpl)income1).total(incomes);

        List<FinancialReport> expenses = addExpense(programs);
        expense1.printHeader();
        System.out.println(expenses);
        int totalexpense = ((aisco.financialreport.expense.FinancialReportImpl) expense1).total(expenses);

        addSponsor();
        
        int balance = totalincome - totalexpense;
        System.out.println("Balance: " + balance);
    }
}
