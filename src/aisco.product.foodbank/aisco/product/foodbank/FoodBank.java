package aisco.product.foodbank;

import java.util.ArrayList;
import java.util.List;
import aisco.program.core.Program;
import aisco.financialreport.core.FinancialReport;

public class FoodBank {
    private static FinancialReport income1;
    private static FinancialReport expense1;

    public static List<Program> addProgram() {
        System.out.println("\n Programs: ");
        List<Program> programs = new ArrayList<>();
        Program program = aisco.program.ProgramFactory.createProgram(
            "aisco.program.periodic.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 601, "Dapur Umum Gratis", "Menyediakan makanan bergizi gratis", "Masyarakat Prasejahtera", "Dinas Sosial", "logo-dapur.png"), 
            "Mingguan"
        );
        programs.add(program);
        return programs;
    }

    public static List<FinancialReport> addIncome(List<Program> programs) {
        List<FinancialReport> incomes = new ArrayList<>();
        income1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "INC-FB", "03-04-2026", 75000000, "Sponsorship PT Pangan", programs.get(0), "Pemasukan Utama"), 
            "Transfer Bank"
        );
        incomes.add(income1);
        return incomes;
    }

    public static List<FinancialReport> addExpense(List<Program> programs) {
        List<FinancialReport> expenses = new ArrayList<>();
        expense1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.expense.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "EXP-FB", "05-04-2026", 50000000, "Belanja Bahan Baku Dapur", programs.get(0), "Pengeluaran Operasional")
        );
        expenses.add(expense1);
        return expenses;
    }
    
    public static void addSponsor() {
        System.out.println("\nSponsor List");
        aisco.sponsor.core.Sponsor sponsor = aisco.sponsor.SponsorFactory.createSponsor(
            "aisco.sponsor.finansial.SponsorImpl", 
            aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.core.SponsorImpl", 601, "PT. Pangan Nusantara", "Finansial")
        );
        ((aisco.sponsor.finansial.SponsorImpl)sponsor).setFundingAmount(75000000);
        sponsor.processContribution();
    }

    public static void main(String[] args) {
        System.out.println("Product Food Bank");
        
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
