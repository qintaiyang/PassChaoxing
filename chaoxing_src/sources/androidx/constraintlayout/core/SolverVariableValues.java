package androidx.constraintlayout.core;

import androidx.constraintlayout.core.ArrayRow;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {
    private static final boolean DEBUG = false;
    private static final boolean HASH = true;
    private static float epsilon = 0.001f;
    protected final Cache mCache;
    private final ArrayRow mRow;
    private final int NONE = -1;
    private int SIZE = 16;
    private int HASH_SIZE = 16;
    int[] keys = new int[16];
    int[] nextKeys = new int[16];
    int[] variables = new int[16];
    float[] values = new float[16];
    int[] previous = new int[16];
    int[] next = new int[16];
    int mCount = 0;
    int head = -1;

    private void displayHash() {
        for (int i11 = 0; i11 < this.HASH_SIZE; i11++) {
            if (this.keys[i11] != -1) {
                String str = hashCode() + " hash [" + i11 + "] => ";
                int i12 = this.keys[i11];
                boolean z11 = false;
                while (!z11) {
                    str = str + " " + this.variables[i12];
                    int i13 = this.nextKeys[i12];
                    if (i13 != -1) {
                        i12 = i13;
                    } else {
                        z11 = true;
                    }
                }
                System.out.println(str);
            }
        }
    }

    private int findEmptySlot() {
        for (int i11 = 0; i11 < this.SIZE; i11++) {
            if (this.variables[i11] == -1) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int sizeInBytes() {
        return 0;
    }

    private void addToHashMap(SolverVariable solverVariable, int i11) {
        int[] iArr;
        int i12 = solverVariable.f1457id % this.HASH_SIZE;
        int[] iArr2 = this.keys;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            iArr2[i12] = i11;
        } else {
            while (true) {
                iArr = this.nextKeys;
                int i14 = iArr[i13];
                if (i14 == -1) {
                    break;
                } else {
                    i13 = i14;
                }
            }
            iArr[i13] = i11;
        }
        this.nextKeys[i11] = -1;
    }

    private void addVariable(int i11, SolverVariable solverVariable, float f11) {
        this.variables[i11] = solverVariable.f1457id;
        this.values[i11] = f11;
        this.previous[i11] = -1;
        this.next[i11] = -1;
        solverVariable.addToRow(this.mRow);
        solverVariable.usageInRowCount++;
        this.mCount++;
    }

    private void increaseSize() {
        int i11 = this.SIZE * 2;
        this.variables = Arrays.copyOf(this.variables, i11);
        this.values = Arrays.copyOf(this.values, i11);
        this.previous = Arrays.copyOf(this.previous, i11);
        this.next = Arrays.copyOf(this.next, i11);
        this.nextKeys = Arrays.copyOf(this.nextKeys, i11);
        for (int i12 = this.SIZE; i12 < i11; i12++) {
            this.variables[i12] = -1;
            this.nextKeys[i12] = -1;
        }
        this.SIZE = i11;
    }

    private void removeFromHashMap(SolverVariable solverVariable) {
        int[] iArr;
        int i11;
        int i12 = solverVariable.f1457id;
        int i13 = i12 % this.HASH_SIZE;
        int[] iArr2 = this.keys;
        int i14 = iArr2[i13];
        if (i14 == -1) {
            return;
        }
        if (this.variables[i14] == i12) {
            int[] iArr3 = this.nextKeys;
            iArr2[i13] = iArr3[i14];
            iArr3[i14] = -1;
            return;
        }
        while (true) {
            iArr = this.nextKeys;
            i11 = iArr[i14];
            if (i11 == -1 || this.variables[i11] == i12) {
                break;
            } else {
                i14 = i11;
            }
        }
        if (i11 == -1 || this.variables[i11] != i12) {
            return;
        }
        iArr[i14] = iArr[i11];
        iArr[i11] = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void add(SolverVariable solverVariable, float f11, boolean z11) {
        float f12 = epsilon;
        if (f11 <= (-f12) || f11 >= f12) {
            int iIndexOf = indexOf(solverVariable);
            if (iIndexOf == -1) {
                put(solverVariable, f11);
                return;
            }
            float[] fArr = this.values;
            float f13 = fArr[iIndexOf] + f11;
            fArr[iIndexOf] = f13;
            float f14 = epsilon;
            if (f13 <= (-f14) || f13 >= f14) {
                return;
            }
            fArr[iIndexOf] = 0.0f;
            remove(solverVariable, z11);
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        int i11 = this.mCount;
        for (int i12 = 0; i12 < i11; i12++) {
            SolverVariable variable = getVariable(i12);
            if (variable != null) {
                variable.removeFromRow(this.mRow);
            }
        }
        for (int i13 = 0; i13 < this.SIZE; i13++) {
            this.variables[i13] = -1;
            this.nextKeys[i13] = -1;
        }
        for (int i14 = 0; i14 < this.HASH_SIZE; i14++) {
            this.keys[i14] = -1;
        }
        this.mCount = 0;
        this.head = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void display() {
        int i11 = this.mCount;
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
        int i11 = this.mCount;
        int i12 = this.head;
        for (int i13 = 0; i13 < i11; i13++) {
            float[] fArr = this.values;
            fArr[i12] = fArr[i12] / f11;
            i12 = this.next[i12];
            if (i12 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int getCurrentSize() {
        return this.mCount;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public SolverVariable getVariable(int i11) {
        int i12 = this.mCount;
        if (i12 == 0) {
            return null;
        }
        int i13 = this.head;
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 == i11 && i13 != -1) {
                return this.mCache.mIndexedVariables[this.variables[i13]];
            }
            i13 = this.next[i13];
            if (i13 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float getVariableValue(int i11) {
        int i12 = this.mCount;
        int i13 = this.head;
        for (int i14 = 0; i14 < i12; i14++) {
            if (i14 == i11) {
                return this.values[i13];
            }
            i13 = this.next[i13];
            if (i13 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int indexOf(SolverVariable solverVariable) {
        if (this.mCount != 0 && solverVariable != null) {
            int i11 = solverVariable.f1457id;
            int i12 = this.keys[i11 % this.HASH_SIZE];
            if (i12 == -1) {
                return -1;
            }
            if (this.variables[i12] == i11) {
                return i12;
            }
            do {
                i12 = this.nextKeys[i12];
                if (i12 == -1) {
                    break;
                }
            } while (this.variables[i12] != i11);
            if (i12 != -1 && this.variables[i12] == i11) {
                return i12;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void invert() {
        int i11 = this.mCount;
        int i12 = this.head;
        for (int i13 = 0; i13 < i11; i13++) {
            float[] fArr = this.values;
            fArr[i12] = fArr[i12] * (-1.0f);
            i12 = this.next[i12];
            if (i12 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void put(SolverVariable solverVariable, float f11) {
        float f12 = epsilon;
        if (f11 > (-f12) && f11 < f12) {
            remove(solverVariable, true);
            return;
        }
        if (this.mCount == 0) {
            addVariable(0, solverVariable, f11);
            addToHashMap(solverVariable, 0);
            this.head = 0;
            return;
        }
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf != -1) {
            this.values[iIndexOf] = f11;
            return;
        }
        if (this.mCount + 1 >= this.SIZE) {
            increaseSize();
        }
        int i11 = this.mCount;
        int i12 = this.head;
        int i13 = -1;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = this.variables[i12];
            int i16 = solverVariable.f1457id;
            if (i15 == i16) {
                this.values[i12] = f11;
                return;
            }
            if (i15 < i16) {
                i13 = i12;
            }
            i12 = this.next[i12];
            if (i12 == -1) {
                break;
            }
        }
        insertVariable(i13, solverVariable, f11);
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i11 = this.mCount;
        for (int i12 = 0; i12 < i11; i12++) {
            SolverVariable variable = getVariable(i12);
            if (variable != null) {
                String str2 = str + variable + " = " + getVariableValue(i12) + " ";
                int iIndexOf = indexOf(variable);
                String str3 = str2 + "[p: ";
                String str4 = (this.previous[iIndexOf] != -1 ? str3 + this.mCache.mIndexedVariables[this.variables[this.previous[iIndexOf]]] : str3 + "none") + ", n: ";
                str = (this.next[iIndexOf] != -1 ? str4 + this.mCache.mIndexedVariables[this.variables[this.next[iIndexOf]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float use(ArrayRow arrayRow, boolean z11) {
        float f11 = get(arrayRow.variable);
        remove(arrayRow.variable, z11);
        SolverVariableValues solverVariableValues = (SolverVariableValues) arrayRow.variables;
        int currentSize = solverVariableValues.getCurrentSize();
        int i11 = 0;
        int i12 = 0;
        while (i11 < currentSize) {
            int i13 = solverVariableValues.variables[i12];
            if (i13 != -1) {
                add(this.mCache.mIndexedVariables[i13], solverVariableValues.values[i12] * f11, z11);
                i11++;
            }
            i12++;
        }
        return f11;
    }

    public SolverVariableValues(ArrayRow arrayRow, Cache cache) {
        this.mRow = arrayRow;
        this.mCache = cache;
        clear();
    }

    private void insertVariable(int i11, SolverVariable solverVariable, float f11) {
        int iFindEmptySlot = findEmptySlot();
        addVariable(iFindEmptySlot, solverVariable, f11);
        if (i11 != -1) {
            this.previous[iFindEmptySlot] = i11;
            int[] iArr = this.next;
            iArr[iFindEmptySlot] = iArr[i11];
            iArr[i11] = iFindEmptySlot;
        } else {
            this.previous[iFindEmptySlot] = -1;
            if (this.mCount > 0) {
                this.next[iFindEmptySlot] = this.head;
                this.head = iFindEmptySlot;
            } else {
                this.next[iFindEmptySlot] = -1;
            }
        }
        int i12 = this.next[iFindEmptySlot];
        if (i12 != -1) {
            this.previous[i12] = iFindEmptySlot;
        }
        addToHashMap(solverVariable, iFindEmptySlot);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean contains(SolverVariable solverVariable) {
        if (indexOf(solverVariable) != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float get(SolverVariable solverVariable) {
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf != -1) {
            return this.values[iIndexOf];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float remove(SolverVariable solverVariable, boolean z11) {
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf == -1) {
            return 0.0f;
        }
        removeFromHashMap(solverVariable);
        float f11 = this.values[iIndexOf];
        if (this.head == iIndexOf) {
            this.head = this.next[iIndexOf];
        }
        this.variables[iIndexOf] = -1;
        int[] iArr = this.previous;
        int i11 = iArr[iIndexOf];
        if (i11 != -1) {
            int[] iArr2 = this.next;
            iArr2[i11] = iArr2[iIndexOf];
        }
        int i12 = this.next[iIndexOf];
        if (i12 != -1) {
            iArr[i12] = iArr[iIndexOf];
        }
        this.mCount--;
        solverVariable.usageInRowCount--;
        if (z11) {
            solverVariable.removeFromRow(this.mRow);
        }
        return f11;
    }
}
