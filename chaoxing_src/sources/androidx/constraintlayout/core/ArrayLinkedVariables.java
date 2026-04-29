package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ArrayLinkedVariables implements ArrayRow.ArrayRowVariables {
    private static final boolean DEBUG = false;
    private static final boolean FULL_NEW_CHECK = false;
    static final int NONE = -1;
    private static float epsilon = 0.001f;
    protected final Cache mCache;
    private final ArrayRow mRow;
    int currentSize = 0;
    private int ROW_SIZE = 8;
    private SolverVariable candidate = null;
    private int[] mArrayIndices = new int[8];
    private int[] mArrayNextIndices = new int[8];
    private float[] mArrayValues = new float[8];
    private int mHead = -1;
    private int mLast = -1;
    private boolean mDidFillOnce = false;

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void put(SolverVariable solverVariable, float f11) {
        if (f11 == 0.0f) {
            remove(solverVariable, true);
            return;
        }
        int i11 = this.mHead;
        if (i11 == -1) {
            this.mHead = 0;
            this.mArrayValues[0] = f11;
            this.mArrayIndices[0] = solverVariable.f1457id;
            this.mArrayNextIndices[0] = -1;
            solverVariable.usageInRowCount++;
            solverVariable.addToRow(this.mRow);
            this.currentSize++;
            if (this.mDidFillOnce) {
                return;
            }
            int i12 = this.mLast + 1;
            this.mLast = i12;
            int[] iArr = this.mArrayIndices;
            if (i12 >= iArr.length) {
                this.mDidFillOnce = true;
                this.mLast = iArr.length - 1;
                return;
            }
            return;
        }
        int i13 = -1;
        for (int i14 = 0; i11 != -1 && i14 < this.currentSize; i14++) {
            int i15 = this.mArrayIndices[i11];
            int i16 = solverVariable.f1457id;
            if (i15 == i16) {
                this.mArrayValues[i11] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i11;
            }
            i11 = this.mArrayNextIndices[i11];
        }
        int length = this.mLast;
        int i17 = length + 1;
        if (this.mDidFillOnce) {
            int[] iArr2 = this.mArrayIndices;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i17;
        }
        int[] iArr3 = this.mArrayIndices;
        if (length >= iArr3.length && this.currentSize < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.mArrayIndices;
                if (i18 >= iArr4.length) {
                    break;
                }
                if (iArr4[i18] == -1) {
                    length = i18;
                    break;
                }
                i18++;
            }
        }
        int[] iArr5 = this.mArrayIndices;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i19 = this.ROW_SIZE * 2;
            this.ROW_SIZE = i19;
            this.mDidFillOnce = false;
            this.mLast = length - 1;
            this.mArrayValues = Arrays.copyOf(this.mArrayValues, i19);
            this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.ROW_SIZE);
            this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.ROW_SIZE);
        }
        this.mArrayIndices[length] = solverVariable.f1457id;
        this.mArrayValues[length] = f11;
        if (i13 != -1) {
            int[] iArr6 = this.mArrayNextIndices;
            iArr6[length] = iArr6[i13];
            iArr6[i13] = length;
        } else {
            this.mArrayNextIndices[length] = this.mHead;
            this.mHead = length;
        }
        solverVariable.usageInRowCount++;
        solverVariable.addToRow(this.mRow);
        int i21 = this.currentSize + 1;
        this.currentSize = i21;
        if (!this.mDidFillOnce) {
            this.mLast++;
        }
        int[] iArr7 = this.mArrayIndices;
        if (i21 >= iArr7.length) {
            this.mDidFillOnce = true;
        }
        if (this.mLast >= iArr7.length) {
            this.mDidFillOnce = true;
            this.mLast = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void add(SolverVariable solverVariable, float f11, boolean z11) {
        float f12 = epsilon;
        if (f11 <= (-f12) || f11 >= f12) {
            int i11 = this.mHead;
            if (i11 == -1) {
                this.mHead = 0;
                this.mArrayValues[0] = f11;
                this.mArrayIndices[0] = solverVariable.f1457id;
                this.mArrayNextIndices[0] = -1;
                solverVariable.usageInRowCount++;
                solverVariable.addToRow(this.mRow);
                this.currentSize++;
                if (this.mDidFillOnce) {
                    return;
                }
                int i12 = this.mLast + 1;
                this.mLast = i12;
                int[] iArr = this.mArrayIndices;
                if (i12 >= iArr.length) {
                    this.mDidFillOnce = true;
                    this.mLast = iArr.length - 1;
                    return;
                }
                return;
            }
            int i13 = -1;
            for (int i14 = 0; i11 != -1 && i14 < this.currentSize; i14++) {
                int i15 = this.mArrayIndices[i11];
                int i16 = solverVariable.f1457id;
                if (i15 == i16) {
                    float[] fArr = this.mArrayValues;
                    float f13 = fArr[i11] + f11;
                    float f14 = epsilon;
                    if (f13 > (-f14) && f13 < f14) {
                        f13 = 0.0f;
                    }
                    fArr[i11] = f13;
                    if (f13 == 0.0f) {
                        if (i11 == this.mHead) {
                            this.mHead = this.mArrayNextIndices[i11];
                        } else {
                            int[] iArr2 = this.mArrayNextIndices;
                            iArr2[i13] = iArr2[i11];
                        }
                        if (z11) {
                            solverVariable.removeFromRow(this.mRow);
                        }
                        if (this.mDidFillOnce) {
                            this.mLast = i11;
                        }
                        solverVariable.usageInRowCount--;
                        this.currentSize--;
                        return;
                    }
                    return;
                }
                if (i15 < i16) {
                    i13 = i11;
                }
                i11 = this.mArrayNextIndices[i11];
            }
            int length = this.mLast;
            int i17 = length + 1;
            if (this.mDidFillOnce) {
                int[] iArr3 = this.mArrayIndices;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i17;
            }
            int[] iArr4 = this.mArrayIndices;
            if (length >= iArr4.length && this.currentSize < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.mArrayIndices;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        length = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.mArrayIndices;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i19 = this.ROW_SIZE * 2;
                this.ROW_SIZE = i19;
                this.mDidFillOnce = false;
                this.mLast = length - 1;
                this.mArrayValues = Arrays.copyOf(this.mArrayValues, i19);
                this.mArrayIndices = Arrays.copyOf(this.mArrayIndices, this.ROW_SIZE);
                this.mArrayNextIndices = Arrays.copyOf(this.mArrayNextIndices, this.ROW_SIZE);
            }
            this.mArrayIndices[length] = solverVariable.f1457id;
            this.mArrayValues[length] = f11;
            if (i13 != -1) {
                int[] iArr7 = this.mArrayNextIndices;
                iArr7[length] = iArr7[i13];
                iArr7[i13] = length;
            } else {
                this.mArrayNextIndices[length] = this.mHead;
                this.mHead = length;
            }
            solverVariable.usageInRowCount++;
            solverVariable.addToRow(this.mRow);
            this.currentSize++;
            if (!this.mDidFillOnce) {
                this.mLast++;
            }
            int i21 = this.mLast;
            int[] iArr8 = this.mArrayIndices;
            if (i21 >= iArr8.length) {
                this.mDidFillOnce = true;
                this.mLast = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void clear() {
        int i11 = this.mHead;
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            SolverVariable solverVariable = this.mCache.mIndexedVariables[this.mArrayIndices[i11]];
            if (solverVariable != null) {
                solverVariable.removeFromRow(this.mRow);
            }
            i11 = this.mArrayNextIndices[i11];
        }
        this.mHead = -1;
        this.mLast = -1;
        this.mDidFillOnce = false;
        this.currentSize = 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean contains(SolverVariable solverVariable) {
        int i11 = this.mHead;
        if (i11 == -1) {
            return false;
        }
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            if (this.mArrayIndices[i11] == solverVariable.f1457id) {
                return true;
            }
            i11 = this.mArrayNextIndices[i11];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void display() {
        int i11 = this.currentSize;
        System.out.print("{ ");
        for (int i12 = 0; i12 < i11; i12++) {
            SolverVariable variable = getVariable(i12);
            if (variable != null) {
                System.out.print(variable + " = " + getVariableValue(i12) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void divideByAmount(float f11) {
        int i11 = this.mHead;
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            float[] fArr = this.mArrayValues;
            fArr[i11] = fArr[i11] / f11;
            i11 = this.mArrayNextIndices[i11];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final float get(SolverVariable solverVariable) {
        int i11 = this.mHead;
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            if (this.mArrayIndices[i11] == solverVariable.f1457id) {
                return this.mArrayValues[i11];
            }
            i11 = this.mArrayNextIndices[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int getCurrentSize() {
        return this.currentSize;
    }

    public int getHead() {
        return this.mHead;
    }

    public final int getId(int i11) {
        return this.mArrayIndices[i11];
    }

    public final int getNextIndice(int i11) {
        return this.mArrayNextIndices[i11];
    }

    public SolverVariable getPivotCandidate() {
        SolverVariable solverVariable = this.candidate;
        if (solverVariable != null) {
            return solverVariable;
        }
        int i11 = this.mHead;
        SolverVariable solverVariable2 = null;
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            if (this.mArrayValues[i11] < 0.0f) {
                SolverVariable solverVariable3 = this.mCache.mIndexedVariables[this.mArrayIndices[i11]];
                if (solverVariable2 == null || solverVariable2.strength < solverVariable3.strength) {
                    solverVariable2 = solverVariable3;
                }
            }
            i11 = this.mArrayNextIndices[i11];
        }
        return solverVariable2;
    }

    public final float getValue(int i11) {
        return this.mArrayValues[i11];
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public SolverVariable getVariable(int i11) {
        int i12 = this.mHead;
        for (int i13 = 0; i12 != -1 && i13 < this.currentSize; i13++) {
            if (i13 == i11) {
                return this.mCache.mIndexedVariables[this.mArrayIndices[i12]];
            }
            i12 = this.mArrayNextIndices[i12];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float getVariableValue(int i11) {
        int i12 = this.mHead;
        for (int i13 = 0; i12 != -1 && i13 < this.currentSize; i13++) {
            if (i13 == i11) {
                return this.mArrayValues[i12];
            }
            i12 = this.mArrayNextIndices[i12];
        }
        return 0.0f;
    }

    public boolean hasAtLeastOnePositiveVariable() {
        int i11 = this.mHead;
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            if (this.mArrayValues[i11] > 0.0f) {
                return true;
            }
            i11 = this.mArrayNextIndices[i11];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int indexOf(SolverVariable solverVariable) {
        int i11 = this.mHead;
        if (i11 == -1) {
            return -1;
        }
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            if (this.mArrayIndices[i11] == solverVariable.f1457id) {
                return i11;
            }
            i11 = this.mArrayNextIndices[i11];
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void invert() {
        int i11 = this.mHead;
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            float[] fArr = this.mArrayValues;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.mArrayNextIndices[i11];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final float remove(SolverVariable solverVariable, boolean z11) {
        if (this.candidate == solverVariable) {
            this.candidate = null;
        }
        int i11 = this.mHead;
        if (i11 == -1) {
            return 0.0f;
        }
        int i12 = 0;
        int i13 = -1;
        while (i11 != -1 && i12 < this.currentSize) {
            if (this.mArrayIndices[i11] == solverVariable.f1457id) {
                if (i11 == this.mHead) {
                    this.mHead = this.mArrayNextIndices[i11];
                } else {
                    int[] iArr = this.mArrayNextIndices;
                    iArr[i13] = iArr[i11];
                }
                if (z11) {
                    solverVariable.removeFromRow(this.mRow);
                }
                solverVariable.usageInRowCount--;
                this.currentSize--;
                this.mArrayIndices[i11] = -1;
                if (this.mDidFillOnce) {
                    this.mLast = i11;
                }
                return this.mArrayValues[i11];
            }
            i12++;
            i13 = i11;
            i11 = this.mArrayNextIndices[i11];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int sizeInBytes() {
        return (this.mArrayIndices.length * 12) + 36;
    }

    public String toString() {
        int i11 = this.mHead;
        String str = "";
        for (int i12 = 0; i11 != -1 && i12 < this.currentSize; i12++) {
            str = ((str + " -> ") + this.mArrayValues[i11] + " : ") + this.mCache.mIndexedVariables[this.mArrayIndices[i11]];
            i11 = this.mArrayNextIndices[i11];
        }
        return str;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float use(ArrayRow arrayRow, boolean z11) {
        float f11 = get(arrayRow.variable);
        remove(arrayRow.variable, z11);
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.variables;
        int currentSize = arrayRowVariables.getCurrentSize();
        for (int i11 = 0; i11 < currentSize; i11++) {
            SolverVariable variable = arrayRowVariables.getVariable(i11);
            add(variable, arrayRowVariables.get(variable) * f11, z11);
        }
        return f11;
    }

    public ArrayLinkedVariables(ArrayRow arrayRow, Cache cache) {
        this.mRow = arrayRow;
        this.mCache = cache;
    }
}
