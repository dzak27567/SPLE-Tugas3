package aisco.product.disasterrelief;

import java.util.ArrayList;
import java.util.List;
import aisco.program.core.Program;
import aisco.financialreport.core.FinancialReport;

public class DisasterRelief {
    private static FinancialReport income1;
    private static FinancialReport expense1;

    public static List<Program> addProgram() {
        System.out.println("\n Programs: ");
        List<Program> programs = new ArrayList<>();
        
        Program program1 = aisco.program.ProgramFactory.createProgram("aisco.program.category.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.operational.ProgramImpl", 101, "Distribusi Logistik Bencana", "Membagikan sembako dan tenda darurat", "Warga Terdampak"), 
            "Bencana Alam / Tanggap Darurat");
        
        Program program2 = aisco.program.ProgramFactory.createProgram("aisco.program.category.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 102, "Trauma Healing", "Pemulihan psikologis anak-anak", "Anak-anak Korban Bencana", "Psikolog Relawan", "logo-healing.png"), 
            "Pemulihan Bencana");

        programs.add(program1);
        programs.add(program2);
        return programs;
    }

    public static List<FinancialReport> addIncome(List<Program> programs) {
        List<FinancialReport> incomes = new ArrayList<>();
        income1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "IN-01", "04-03-2026", 100000000, "Dana Sponsor Utama", programs.get(0), "110"), 
            "Transfer Bank");
        incomes.add(income1);
        return incomes;
    }

    public static List<FinancialReport> addExpense(List<Program> programs) {
        List<FinancialReport> expenses = new ArrayList<>();
        expense1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.expense.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "OUT-01", "05-03-2026", 25000000, "Pembelian Tenda Darurat", programs.get(0), "510"));
        expenses.add(expense1);
        return expenses;
    }
    
    public static void addSponsor() {
        System.out.println("\nSponsor List");
        aisco.sponsor.core.Sponsor sponsor = aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.finansial.SponsorImpl", 
            aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.core.SponsorImpl", 101, "PT. Tambang Emas Maju", "Finansial"));
        ((aisco.sponsor.finansial.SponsorImpl)sponsor).setFundingAmount(100000000);
        sponsor.processContribution();
    }

    public static void main(String[] args) {
        System.out.println("Product Disaster Relief");
        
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
