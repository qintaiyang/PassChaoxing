package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class PriorityGoalRow extends ArrayRow {
    private static final boolean DEBUG = false;
    static final int NOT_FOUND = -1;
    private static final float epsilon = 1.0E-4f;
    private int TABLE_SIZE;
    GoalVariableAccessor accessor;
    private SolverVariable[] arrayGoals;
    Cache mCache;
    private int numGoals;
    private SolverVariable[] sortArray;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class GoalVariableAccessor {
        PriorityGoalRow row;
        SolverVariable variable;

        public void add(SolverVariable solverVariable) {
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.variable.goalStrengthVector;
                float f11 = fArr[i11] + solverVariable.goalStrengthVector[i11];
                fArr[i11] = f11;
                if (Math.abs(f11) < 1.0E-4f) {
                    this.variable.goalStrengthVector[i11] = 0.0f;
                }
            }
        }

        public final boolean isNull() {
            for (int i11 = 0; i11 < 9; i11++) {
                if (this.variable.goalStrengthVector[i11] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public GoalVariableAccessor(PriorityGoalRow priorityGoalRow) {
            this.row = priorityGoalRow;
        }

        public boolean addToGoal(SolverVariable solverVariable, float f11) {
            boolean z11 = true;
            if (!this.variable.inGoal) {
                for (int i11 = 0; i11 < 9; i11++) {
                    float f12 = solverVariable.goalStrengthVector[i11];
                    if (f12 != 0.0f) {
                        float f13 = f12 * f11;
                        if (Math.abs(f13) < 1.0E-4f) {
                            f13 = 0.0f;
                        }
                        this.variable.goalStrengthVector[i11] = f13;
                    } else {
                        this.variable.goalStrengthVector[i11] = 0.0f;
                    }
                }
                return true;
            }
            for (int i12 = 0; i12 < 9; i12++) {
                float[] fArr = this.variable.goalStrengthVector;
                float f14 = fArr[i12] + (solverVariable.goalStrengthVector[i12] * f11);
                fArr[i12] = f14;
                if (Math.abs(f14) < 1.0E-4f) {
                    this.variable.goalStrengthVector[i12] = 0.0f;
                } else {
                    z11 = false;
                }
            }
            if (z11) {
                PriorityGoalRow.this.removeGoal(this.variable);
            }
            return false;
        }

        public void init(SolverVariable solverVariable) {
            this.variable = solverVariable;
        }

        public final boolean isNegative() {
            for (int i11 = 8; i11 >= 0; i11--) {
                float f11 = this.variable.goalStrengthVector[i11];
                if (f11 > 0.0f) {
                    return false;
                }
                if (f11 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isSmallerThan(SolverVariable solverVariable) {
            int i11 = 8;
            while (true) {
                if (i11 < 0) {
                    break;
                }
                float f11 = solverVariable.goalStrengthVector[i11];
                float f12 = this.variable.goalStrengthVector[i11];
                if (f12 == f11) {
                    i11--;
                } else if (f12 < f11) {
                    return true;
                }
            }
            return false;
        }

        public void reset() {
            Arrays.fill(this.variable.goalStrengthVector, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.variable != null) {
                for (int i11 = 0; i11 < 9; i11++) {
                    str = str + this.variable.goalStrengthVector[i11] + " ";
                }
            }
            return str + "] " + this.variable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeGoal(SolverVariable solverVariable) {
        int i11 = 0;
        while (i11 < this.numGoals) {
            if (this.arrayGoals[i11] == solverVariable) {
                while (true) {
                    int i12 = this.numGoals;
                    if (i11 >= i12 - 1) {
                        this.numGoals = i12 - 1;
                        solverVariable.inGoal = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.arrayGoals;
                        int i13 = i11 + 1;
                        solverVariableArr[i11] = solverVariableArr[i13];
                        i11 = i13;
                    }
                }
            } else {
                i11++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.numGoals = 0;
        this.constantValue = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SolverVariable getPivotCandidate(LinearSystem linearSystem, boolean[] zArr) {
        int i11 = -1;
        for (int i12 = 0; i12 < this.numGoals; i12++) {
            SolverVariable solverVariable = this.arrayGoals[i12];
            if (!zArr[solverVariable.f1457id]) {
                this.accessor.init(solverVariable);
                if (i11 == -1) {
                    if (this.accessor.isNegative()) {
                        i11 = i12;
                    }
                } else if (this.accessor.isSmallerThan(this.arrayGoals[i11])) {
                }
            }
        }
        if (i11 == -1) {
            return null;
        }
        return this.arrayGoals[i11];
    }

    private final void addToGoal(SolverVariable solverVariable) {
        int i11;
        int i12 = this.numGoals + 1;
        SolverVariable[] solverVariableArr = this.arrayGoals;
        if (i12 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.arrayGoals = solverVariableArr2;
            this.sortArray = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.arrayGoals;
        int i13 = this.numGoals;
        solverVariableArr3[i13] = solverVariable;
        int i14 = i13 + 1;
        this.numGoals = i14;
        if (i14 > 1 && solverVariableArr3[i13].f1457id > solverVariable.f1457id) {
            int i15 = 0;
            while (true) {
                i11 = this.numGoals;
                if (i15 >= i11) {
                    break;
                }
                this.sortArray[i15] = this.arrayGoals[i15];
                i15++;
            }
            Arrays.sort(this.sortArray, 0, i11, new Comparator<SolverVariable>() { // from class: androidx.constraintlayout.core.PriorityGoalRow.1
                @Override // java.util.Comparator
                public int compare(SolverVariable solverVariable2, SolverVariable solverVariable3) {
                    return solverVariable2.f1457id - solverVariable3.f1457id;
                }
            });
            for (int i16 = 0; i16 < this.numGoals; i16++) {
                this.arrayGoals[i16] = this.sortArray[i16];
            }
        }
        solverVariable.inGoal = true;
        solverVariable.addToRow(this);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void addError(SolverVariable solverVariable) {
        this.accessor.init(solverVariable);
        this.accessor.reset();
        solverVariable.goalStrengthVector[solverVariable.strength] = 1.0f;
        addToGoal(solverVariable);
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        return this.numGoals == 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public String toString() {
        String str = " goal -> (" + this.constantValue + ") : ";
        for (int i11 = 0; i11 < this.numGoals; i11++) {
            this.accessor.init(this.arrayGoals[i11]);
            str = str + this.accessor + " ";
        }
        return str;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void updateFromRow(LinearSystem linearSystem, ArrayRow arrayRow, boolean z11) {
        SolverVariable solverVariable = arrayRow.variable;
        if (solverVariable == null) {
            return;
        }
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.variables;
        int currentSize = arrayRowVariables.getCurrentSize();
        for (int i11 = 0; i11 < currentSize; i11++) {
            SolverVariable variable = arrayRowVariables.getVariable(i11);
            float variableValue = arrayRowVariables.getVariableValue(i11);
            this.accessor.init(variable);
            if (this.accessor.addToGoal(solverVariable, variableValue)) {
                addToGoal(variable);
            }
            this.constantValue += arrayRow.constantValue * variableValue;
        }
        removeGoal(solverVariable);
    }

    public PriorityGoalRow(Cache cache) {
        super(cache);
        this.TABLE_SIZE = 128;
        this.arrayGoals = new SolverVariable[128];
        this.sortArray = new SolverVariable[128];
        this.numGoals = 0;
        this.accessor = new GoalVariableAccessor(this);
        this.mCache = cache;
    }
}
