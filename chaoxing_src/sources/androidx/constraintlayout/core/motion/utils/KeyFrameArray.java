package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import java.io.PrintStream;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class KeyFrameArray {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CustomArray {
        private static final int EMPTY = 999;
        int count;
        int[] keys = new int[101];
        CustomAttribute[] values = new CustomAttribute[101];

        public void append(int i11, CustomAttribute customAttribute) {
            if (this.values[i11] != null) {
                remove(i11);
            }
            this.values[i11] = customAttribute;
            int[] iArr = this.keys;
            int i12 = this.count;
            this.count = i12 + 1;
            iArr[i12] = i11;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.keys, 999);
            Arrays.fill(this.values, (Object) null);
            this.count = 0;
        }

        public void dump() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.keys, this.count)));
            System.out.print("K: [");
            int i11 = 0;
            while (i11 < this.count) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i11 == 0 ? "" : ", ");
                sb2.append(valueAt(i11));
                printStream.print(sb2.toString());
                i11++;
            }
            System.out.println("]");
        }

        public int keyAt(int i11) {
            return this.keys[i11];
        }

        public void remove(int i11) {
            this.values[i11] = null;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = this.count;
                if (i12 >= i14) {
                    this.count = i14 - 1;
                    return;
                }
                int[] iArr = this.keys;
                if (i11 == iArr[i12]) {
                    iArr[i12] = 999;
                    i13++;
                }
                if (i12 != i13) {
                    iArr[i12] = iArr[i13];
                }
                i13++;
                i12++;
            }
        }

        public int size() {
            return this.count;
        }

        public CustomAttribute valueAt(int i11) {
            return this.values[this.keys[i11]];
        }

        public CustomArray() {
            clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CustomVar {
        private static final int EMPTY = 999;
        int count;
        int[] keys = new int[101];
        CustomVariable[] values = new CustomVariable[101];

        public void append(int i11, CustomVariable customVariable) {
            if (this.values[i11] != null) {
                remove(i11);
            }
            this.values[i11] = customVariable;
            int[] iArr = this.keys;
            int i12 = this.count;
            this.count = i12 + 1;
            iArr[i12] = i11;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.keys, 999);
            Arrays.fill(this.values, (Object) null);
            this.count = 0;
        }

        public void dump() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.keys, this.count)));
            System.out.print("K: [");
            int i11 = 0;
            while (i11 < this.count) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i11 == 0 ? "" : ", ");
                sb2.append(valueAt(i11));
                printStream.print(sb2.toString());
                i11++;
            }
            System.out.println("]");
        }

        public int keyAt(int i11) {
            return this.keys[i11];
        }

        public void remove(int i11) {
            this.values[i11] = null;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = this.count;
                if (i12 >= i14) {
                    this.count = i14 - 1;
                    return;
                }
                int[] iArr = this.keys;
                if (i11 == iArr[i12]) {
                    iArr[i12] = 999;
                    i13++;
                }
                if (i12 != i13) {
                    iArr[i12] = iArr[i13];
                }
                i13++;
                i12++;
            }
        }

        public int size() {
            return this.count;
        }

        public CustomVariable valueAt(int i11) {
            return this.values[this.keys[i11]];
        }

        public CustomVar() {
            clear();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FloatArray {
        private static final int EMPTY = 999;
        int count;
        int[] keys = new int[101];
        float[][] values = new float[101][];

        public void append(int i11, float[] fArr) {
            if (this.values[i11] != null) {
                remove(i11);
            }
            this.values[i11] = fArr;
            int[] iArr = this.keys;
            int i12 = this.count;
            this.count = i12 + 1;
            iArr[i12] = i11;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.keys, 999);
            Arrays.fill(this.values, (Object) null);
            this.count = 0;
        }

        public void dump() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.keys, this.count)));
            System.out.print("K: [");
            int i11 = 0;
            while (i11 < this.count) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i11 == 0 ? "" : ", ");
                sb2.append(Arrays.toString(valueAt(i11)));
                printStream.print(sb2.toString());
                i11++;
            }
            System.out.println("]");
        }

        public int keyAt(int i11) {
            return this.keys[i11];
        }

        public void remove(int i11) {
            this.values[i11] = null;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = this.count;
                if (i12 >= i14) {
                    this.count = i14 - 1;
                    return;
                }
                int[] iArr = this.keys;
                if (i11 == iArr[i12]) {
                    iArr[i12] = 999;
                    i13++;
                }
                if (i12 != i13) {
                    iArr[i12] = iArr[i13];
                }
                i13++;
                i12++;
            }
        }

        public int size() {
            return this.count;
        }

        public float[] valueAt(int i11) {
            return this.values[this.keys[i11]];
        }

        public FloatArray() {
            clear();
        }
    }
}
