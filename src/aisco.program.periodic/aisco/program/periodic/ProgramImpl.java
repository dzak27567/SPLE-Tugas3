package aisco.program.periodic;

import aisco.program.core.ProgramComponent;
import aisco.program.core.ProgramDecorator;

public class ProgramImpl extends ProgramDecorator {
    private String periodType;

    public ProgramImpl(ProgramComponent program, String periodType) {
        super(program);
        this.periodType = periodType;
    }

    public String getPeriodType() {
        return periodType;
    }

    public void setPeriodType(String periodType) {
        this.periodType = periodType;
    }

    @Override
    public String getProgramName() {
        return program != null ? program.getProgramName() : super.getProgramName();
    }

    @Override
    public String toString() {
        String baseString = program != null ? program.toString() : super.toString();
        return baseString + " (Periode: " + periodType + ")";
    }
}
