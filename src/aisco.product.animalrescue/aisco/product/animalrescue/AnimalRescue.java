package aisco.product.animalrescue;

import java.util.ArrayList;
import java.util.List;
import aisco.program.core.Program;
import aisco.financialreport.core.FinancialReport;

public class AnimalRescue {
    private static FinancialReport income1;
    private static FinancialReport expense1;

    public static List<Program> addProgram() {
        System.out.println("\n Programs: ");
        List<Program> programs = new ArrayList<>();
        Program program = aisco.program.ProgramFactory.createProgram(
            "aisco.program.periodic.ProgramImpl", 
            aisco.program.ProgramFactory.createProgram("aisco.program.activity.ProgramImpl", 501, "Pakan Kucing Jalanan", "Memberi makan kucing dan anjing terlantar", "Hewan Liar", "Komunitas Pecinta Hewan", "logo-kucing.png"), 
            "Harian"
        );
        programs.add(program);
        return programs;
    }

    public static List<FinancialReport> addIncome(List<Program> programs) {
        List<FinancialReport> incomes = new ArrayList<>();
        income1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.income.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "INC-AR", "03-04-2026", 15000000, "Donasi PetShop", programs.get(0), "Kas Masuk"), 
            "Transfer Bank"
        );
        incomes.add(income1);
        return incomes;
    }

    public static List<FinancialReport> addExpense(List<Program> programs) {
        List<FinancialReport> expenses = new ArrayList<>();
        expense1 = aisco.financialreport.FinancialReportFactory.createFinancialReport(
            "aisco.financialreport.expense.FinancialReportImpl",
            aisco.financialreport.FinancialReportFactory.createFinancialReport("aisco.financialreport.core.FinancialReportImpl", "EXP-AR", "05-04-2026", 10000000, "Pembelian Pakan Kucing dan Obat", programs.get(0), "Pengeluaran Khusus")
        );
        expenses.add(expense1);
        return expenses;
    }
    
    public static void addSponsor() {
        System.out.println("\nSponsor List");
        aisco.sponsor.core.Sponsor sponsor = aisco.sponsor.SponsorFactory.createSponsor(
            "aisco.sponsor.finansial.SponsorImpl", 
            aisco.sponsor.SponsorFactory.createSponsor("aisco.sponsor.core.SponsorImpl", 501, "PetShop Sejahtera", "Finansial")
        );
        ((aisco.sponsor.finansial.SponsorImpl)sponsor).setFundingAmount(15000000);
        sponsor.processContribution();
    }

    public static void main(String[] args) {
        System.out.println("Product Animal Rescue");
        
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
