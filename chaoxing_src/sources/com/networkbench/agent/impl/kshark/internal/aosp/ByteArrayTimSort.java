package com.networkbench.agent.impl.kshark.internal.aosp;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ByteArrayTimSort {
    private static final boolean DEBUG = false;

    /* renamed from: a */
    private final byte[] f111317a;

    /* renamed from: c */
    private final ByteArrayComparator f111318c;
    private final int entrySize;
    private int minGallop;
    private final int[] runBase;
    private final int[] runLen;
    private int stackSize;
    private byte[] tmp;

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int MIN_MERGE = 32;
    private static final int MIN_GALLOP = 7;
    private static final int INITIAL_TMP_STORAGE_LENGTH = 256;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        private Companion() {
        }

        public final void sort(@NotNull byte[] a11, int i11, @NotNull ByteArrayComparator c11) {
            C35645f0.m144277q(a11, "a");
            C35645f0.m144277q(c11, "c");
            sort(a11, 0, a11.length / i11, i11, c11);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void checkStartAndEnd(int i11, int i12, int i13) {
            if (i12 < 0 || i13 > i11) {
                throw new ArrayIndexOutOfBoundsException("start < 0 || end > len. start=" + i12 + ", end=" + i13 + ", len=" + i11);
            }
            if (i12 <= i13) {
                return;
            }
            throw new IllegalArgumentException("start > end: " + i12 + " > " + i13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int gallopLeft(byte[] bArr, int i11, byte[] bArr2, int i12, int i13, int i14, int i15, ByteArrayComparator byteArrayComparator) {
            int i16;
            int i17;
            boolean unused = ByteArrayTimSort.DEBUG;
            int i18 = i12 + i14;
            if (byteArrayComparator.compare(i15, bArr, i11, bArr2, i18) > 0) {
                int i19 = i13 - i14;
                int i21 = 1;
                int i22 = 0;
                while (i21 < i19 && byteArrayComparator.compare(i15, bArr, i11, bArr2, i18 + i21) > 0) {
                    int i23 = (i21 * 2) + 1;
                    if (i23 <= 0) {
                        i23 = i19;
                    }
                    int i24 = i23;
                    i22 = i21;
                    i21 = i24;
                }
                if (i21 <= i19) {
                    i19 = i21;
                }
                i16 = i22 + i14;
                i17 = i19 + i14;
            } else {
                int i25 = i14 + 1;
                int i26 = 1;
                int i27 = 0;
                while (i26 < i25 && byteArrayComparator.compare(i15, bArr, i11, bArr2, i18 - i26) <= 0) {
                    int i28 = (i26 * 2) + 1;
                    if (i28 <= 0) {
                        i28 = i25;
                    }
                    int i29 = i28;
                    i27 = i26;
                    i26 = i29;
                }
                if (i26 <= i25) {
                    i25 = i26;
                }
                int i31 = i14 - i27;
                i16 = i14 - i25;
                i17 = i31;
            }
            if (ByteArrayTimSort.DEBUG) {
            }
            int i32 = i16 + 1;
            while (i32 < i17) {
                int i33 = ((i17 - i32) >>> 1) + i32;
                if (byteArrayComparator.compare(i15, bArr, i11, bArr2, i12 + i33) > 0) {
                    i32 = i33 + 1;
                } else {
                    i17 = i33;
                }
            }
            boolean unused2 = ByteArrayTimSort.DEBUG;
            return i17;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int gallopRight(byte[] bArr, int i11, byte[] bArr2, int i12, int i13, int i14, int i15, ByteArrayComparator byteArrayComparator) {
            int i16;
            int i17;
            boolean unused = ByteArrayTimSort.DEBUG;
            int i18 = i12 + i14;
            if (byteArrayComparator.compare(i15, bArr, i11, bArr2, i18) < 0) {
                int i19 = i14 + 1;
                int i21 = 1;
                int i22 = 0;
                while (i21 < i19 && byteArrayComparator.compare(i15, bArr, i11, bArr2, i18 - i21) < 0) {
                    int i23 = (i21 * 2) + 1;
                    if (i23 <= 0) {
                        i23 = i19;
                    }
                    int i24 = i23;
                    i22 = i21;
                    i21 = i24;
                }
                if (i21 <= i19) {
                    i19 = i21;
                }
                i17 = i14 - i19;
                i16 = i14 - i22;
            } else {
                int i25 = i13 - i14;
                int i26 = 1;
                int i27 = 0;
                while (i26 < i25 && byteArrayComparator.compare(i15, bArr, i11, bArr2, i18 + i26) >= 0) {
                    int i28 = (i26 * 2) + 1;
                    if (i28 <= 0) {
                        i28 = i25;
                    }
                    int i29 = i28;
                    i27 = i26;
                    i26 = i29;
                }
                if (i26 <= i25) {
                    i25 = i26;
                }
                i16 = i14 + i25;
                i17 = i27 + i14;
            }
            if (ByteArrayTimSort.DEBUG) {
            }
            int i31 = i17 + 1;
            while (i31 < i16) {
                int i32 = ((i16 - i31) >>> 1) + i31;
                if (byteArrayComparator.compare(i15, bArr, i11, bArr2, i12 + i32) < 0) {
                    i16 = i32;
                } else {
                    i31 = i32 + 1;
                }
            }
            boolean unused2 = ByteArrayTimSort.DEBUG;
            return i16;
        }

        private final void reverseRange(byte[] bArr, int i11, int i12, int i13) {
            while (true) {
                i12--;
                if (i11 >= i12) {
                    return;
                }
                int i14 = i11 * i13;
                int i15 = i12 * i13;
                for (int i16 = 0; i16 < i13; i16++) {
                    int i17 = i14 + i16;
                    byte b11 = bArr[i17];
                    int i18 = i15 + i16;
                    bArr[i17] = bArr[i18];
                    bArr[i18] = b11;
                }
                i11++;
            }
        }

        public final void sort(@NotNull byte[] a11, int i11, int i12, int i13, @NotNull ByteArrayComparator c11) {
            C35645f0.m144277q(a11, "a");
            C35645f0.m144277q(c11, "c");
            checkStartAndEnd(a11.length / i13, i11, i12);
            int i14 = i12 - i11;
            if (i14 < 2) {
                return;
            }
            if (i14 < ByteArrayTimSort.MIN_MERGE) {
                binarySort(a11, i11, i12, i11 + countRunAndMakeAscending(a11, i11, i12, i13, c11), i13, c11);
                return;
            }
            Companion companion = this;
            int i15 = i12;
            int i16 = i13;
            ByteArrayComparator byteArrayComparator = c11;
            ByteArrayTimSort byteArrayTimSort = new ByteArrayTimSort(a11, byteArrayComparator, i16, null);
            int iMinRunLength = minRunLength(i14);
            int i17 = i11;
            while (true) {
                int i18 = i16;
                ByteArrayComparator byteArrayComparator2 = byteArrayComparator;
                int iCountRunAndMakeAscending = companion.countRunAndMakeAscending(a11, i17, i15, i18, byteArrayComparator2);
                int i19 = i15;
                byteArrayComparator = byteArrayComparator2;
                i16 = i18;
                if (iCountRunAndMakeAscending < iMinRunLength) {
                    int i21 = i14 <= iMinRunLength ? i14 : iMinRunLength;
                    binarySort(a11, i17, i17 + i21, i17 + iCountRunAndMakeAscending, i16, byteArrayComparator);
                    iCountRunAndMakeAscending = i21;
                }
                byteArrayTimSort.pushRun(i17, iCountRunAndMakeAscending);
                byteArrayTimSort.mergeCollapse();
                int i22 = i17 + iCountRunAndMakeAscending;
                i14 -= iCountRunAndMakeAscending;
                if (i14 == 0) {
                    break;
                }
                companion = this;
                i15 = i19;
                i17 = i22;
            }
            boolean unused = ByteArrayTimSort.DEBUG;
            byteArrayTimSort.mergeForceCollapse();
            if (ByteArrayTimSort.DEBUG) {
                int unused2 = byteArrayTimSort.stackSize;
            }
        }

        private final void binarySort(byte[] bArr, int i11, int i12, int i13, int i14, ByteArrayComparator byteArrayComparator) {
            boolean unused = ByteArrayTimSort.DEBUG;
            if (i13 == i11) {
                i13++;
            }
            byte[] bArr2 = new byte[i14];
            while (i13 < i12) {
                int i15 = i13 * i14;
                for (int i16 = 0; i16 < i14; i16++) {
                    bArr2[i16] = bArr[i15 + i16];
                }
                boolean unused2 = ByteArrayTimSort.DEBUG;
                int i17 = i11;
                int i18 = i13;
                while (i17 < i18) {
                    int i19 = (i17 + i18) >>> 1;
                    byte[] bArr3 = bArr;
                    int i21 = i14;
                    ByteArrayComparator byteArrayComparator2 = byteArrayComparator;
                    if (byteArrayComparator2.compare(i21, bArr2, 0, bArr3, i19) < 0) {
                        i18 = i19;
                    } else {
                        i17 = i19 + 1;
                    }
                    byteArrayComparator = byteArrayComparator2;
                    i14 = i21;
                    bArr = bArr3;
                }
                byte[] bArr4 = bArr;
                int i22 = i14;
                ByteArrayComparator byteArrayComparator3 = byteArrayComparator;
                boolean unused3 = ByteArrayTimSort.DEBUG;
                int i23 = i13 - i17;
                if (i23 != 1) {
                    if (i23 != 2) {
                        System.arraycopy(bArr4, i17 * i22, bArr4, (i17 + 1) * i22, i23 * i22);
                    } else {
                        int i24 = i17 * i22;
                        int i25 = (i17 + 1) * i22;
                        int i26 = (i17 + 2) * i22;
                        for (int i27 = 0; i27 < i22; i27++) {
                            bArr4[i26 + i27] = bArr4[i25 + i27];
                        }
                        for (int i28 = 0; i28 < i22; i28++) {
                            bArr4[i25 + i28] = bArr4[i24 + i28];
                        }
                    }
                } else {
                    int i29 = i17 * i22;
                    int i31 = (i17 + 1) * i22;
                    for (int i32 = 0; i32 < i22; i32++) {
                        bArr4[i31 + i32] = bArr4[i29 + i32];
                    }
                }
                int i33 = i17 * i22;
                for (int i34 = 0; i34 < i22; i34++) {
                    bArr4[i33 + i34] = bArr2[i34];
                }
                i13++;
                byteArrayComparator = byteArrayComparator3;
                i14 = i22;
                bArr = bArr4;
            }
        }

        private final int countRunAndMakeAscending(byte[] bArr, int i11, int i12, int i13, ByteArrayComparator byteArrayComparator) {
            boolean unused = ByteArrayTimSort.DEBUG;
            int i14 = i11 + 1;
            if (i14 == i12) {
                return 1;
            }
            int iCompare = byteArrayComparator.compare(i13, bArr, i14, bArr, i11);
            int i15 = i11 + 2;
            if (iCompare < 0) {
                while (i15 < i12 && byteArrayComparator.compare(i13, bArr, i15, bArr, i15 - 1) < 0) {
                    i15++;
                }
                reverseRange(bArr, i11, i15, i13);
            } else {
                while (i15 < i12 && byteArrayComparator.compare(i13, bArr, i15, bArr, i15 - 1) >= 0) {
                    i15++;
                }
            }
            return i15 - i11;
        }

        private final int minRunLength(int i11) {
            boolean unused = ByteArrayTimSort.DEBUG;
            int i12 = 0;
            while (i11 >= ByteArrayTimSort.MIN_MERGE) {
                i12 |= i11 & 1;
                i11 >>= 1;
            }
            return i11 + i12;
        }
    }

    public /* synthetic */ ByteArrayTimSort(byte[] bArr, ByteArrayComparator byteArrayComparator, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, byteArrayComparator, i11);
    }

    private ByteArrayTimSort(byte[] bArr, ByteArrayComparator byteArrayComparator, int i11) {
        this.f111317a = bArr;
        this.f111318c = byteArrayComparator;
        this.entrySize = i11;
        this.minGallop = MIN_GALLOP;
        int length = bArr.length / i11;
        int i12 = INITIAL_TMP_STORAGE_LENGTH;
        this.tmp = new byte[i11 * (length < i12 * 2 ? length >>> 1 : i12)];
        int i13 = length < 120 ? 5 : length < 1542 ? 10 : length < 119151 ? 19 : 40;
        this.runBase = new int[i13];
        this.runLen = new int[i13];
    }

    private final byte[] ensureCapacity(int i11) {
        byte[] bArr = this.tmp;
        if (bArr == null) {
            C35645f0.m144253L();
        }
        int length = bArr.length;
        int i12 = this.entrySize;
        if (length < i11 * i12) {
            int i13 = (i11 >> 1) | i11;
            int i14 = i13 | (i13 >> 2);
            int i15 = i14 | (i14 >> 4);
            int i16 = i15 | (i15 >> 8);
            int i17 = (i16 | (i16 >> 16)) + 1;
            if (i17 >= 0) {
                i11 = Math.min(i17, (this.f111317a.length / i12) >>> 1);
            }
            this.tmp = new byte[i11 * this.entrySize];
        }
        byte[] bArr2 = this.tmp;
        if (bArr2 == null) {
            C35645f0.m144253L();
        }
        return bArr2;
    }

    private final void mergeAt(int i11) {
        byte[] bArr;
        int iGallopLeft;
        if (DEBUG) {
            int i12 = this.stackSize;
            if (i11 != i12 - 2) {
                int i13 = i12 - 3;
            }
        }
        int[] iArr = this.runBase;
        int i14 = iArr[i11];
        int[] iArr2 = this.runLen;
        int i15 = iArr2[i11];
        int i16 = i11 + 1;
        int i17 = iArr[i16];
        int i18 = iArr2[i16];
        iArr2[i11] = i15 + i18;
        int i19 = this.stackSize;
        if (i11 == i19 - 3) {
            int i21 = i11 + 2;
            iArr[i16] = iArr[i21];
            iArr2[i16] = iArr2[i21];
        }
        this.stackSize = i19 - 1;
        Companion companion = Companion;
        byte[] bArr2 = this.f111317a;
        int iGallopRight = companion.gallopRight(bArr2, i17, bArr2, i14, i15, 0, this.entrySize, this.f111318c);
        int i22 = i14 + iGallopRight;
        int i23 = i15 - iGallopRight;
        if (i23 == 0 || (iGallopLeft = companion.gallopLeft((bArr = this.f111317a), (i22 + i23) - 1, bArr, i17, i18, i18 - 1, this.entrySize, this.f111318c)) == 0) {
            return;
        }
        if (i23 <= iGallopLeft) {
            mergeLo(i22, i23, i17, iGallopLeft);
        } else {
            mergeHi(i22, i23, i17, iGallopLeft);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mergeCollapse() {
        while (true) {
            int i11 = this.stackSize;
            if (i11 <= 1) {
                return;
            }
            int i12 = i11 - 2;
            if (i12 >= 1) {
                int[] iArr = this.runLen;
                if (iArr[i11 - 3] > iArr[i12] + iArr[i11 - 1]) {
                    if (i12 >= 2) {
                        int[] iArr2 = this.runLen;
                        if (iArr2[i11 - 4] <= iArr2[i12] + iArr2[i11 - 3]) {
                            int[] iArr3 = this.runLen;
                            if (iArr3[i11 - 3] < iArr3[i11 - 1]) {
                                i12 = i11 - 3;
                            }
                        }
                    }
                    int[] iArr4 = this.runLen;
                    if (iArr4[i12] > iArr4[i11 - 1]) {
                        return;
                    }
                }
            }
            mergeAt(i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mergeForceCollapse() {
        while (true) {
            int i11 = this.stackSize;
            if (i11 <= 1) {
                return;
            }
            int i12 = i11 - 2;
            if (i12 > 0) {
                int[] iArr = this.runLen;
                if (iArr[i11 - 3] < iArr[i11 - 1]) {
                    i12 = i11 - 3;
                }
            }
            mergeAt(i12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        r13 = r9;
        r9 = r3;
        r3 = r13;
        r13 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
    
        r4 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.DEBUG;
        r8 = r7;
        r7 = r5;
        r5 = r6;
        r4 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.Companion.gallopRight(r5, r8, r7, r21, r9, r9 - 1, r11, r12);
        r5 = r7;
        r15 = r9 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e3, code lost:
    
        if (r15 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e5, code lost:
    
        r1 = r1 - r15;
        r3 = r3 - r15;
        r4 = r9 - r15;
        java.lang.System.arraycopy(r5, (r3 + 1) * r11, r5, (r1 + 1) * r11, r15 * r11);
        r9 = r3;
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
    
        if (r4 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fa, code lost:
    
        r4 = r5;
        r10 = r13;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ff, code lost:
    
        r19 = r9;
        r9 = r3;
        r3 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0104, code lost:
    
        r4 = r1 * r11;
        r8 = r8 * r11;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0109, code lost:
    
        if (r10 >= r11) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x010b, code lost:
    
        r5[r4 + r10] = r5[r8 + r10];
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0116, code lost:
    
        r1 = r1 - 1;
        r16 = r8 - 1;
        r6 = r9;
        r9 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011d, code lost:
    
        if (r9 != r14) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011f, code lost:
    
        r4 = r5;
        r2 = r9;
        r10 = r13;
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0126, code lost:
    
        r4 = r5;
        r2 = r9 - com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.Companion.gallopLeft(r5, r6, r5, 0, r9, r2 - 2, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0132, code lost:
    
        if (r2 == 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0134, code lost:
    
        r1 = r1 - r2;
        r7 = r16 - r2;
        r8 = r9 - r2;
        java.lang.System.arraycopy(r4, (r7 + 1) * r11, r5, (r1 + 1) * r11, r2 * r11);
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014a, code lost:
    
        if (r8 > r14) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014c, code lost:
    
        r9 = r6;
        r2 = r8;
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0150, code lost:
    
        r8 = r9;
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0153, code lost:
    
        r9 = r1 * r11;
        r10 = r6 * r11;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0158, code lost:
    
        if (r14 >= r11) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015a, code lost:
    
        r5[r9 + r14] = r5[r10 + r14];
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0165, code lost:
    
        r1 = r1 - 1;
        r6 = r6 - 1;
        r9 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x016b, code lost:
    
        if (r9 != 0) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016d, code lost:
    
        r2 = r8;
        r3 = r9;
        r10 = r13;
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b1, code lost:
    
        r14 = 1;
        r13 = r13 - 1;
        r10 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.MIN_GALLOP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b7, code lost:
    
        if (r15 < r10) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b9, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01bb, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bc, code lost:
    
        if (r2 < r10) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01be, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c0, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c2, code lost:
    
        if ((r2 | r15) != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c4, code lost:
    
        if (r13 >= 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c6, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01d1, code lost:
    
        r3 = r6;
        r2 = r8;
        r6 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00c8 A[EDGE_INSN: B:102:0x00c8->B:39:0x00c8 BREAK  A[LOOP:3: B:21:0x0077->B:91:0x01d6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6 A[LOOP:3: B:21:0x0077->B:91:0x01d6, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void mergeHi(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        byte[] bArr;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23 = i14;
        if (DEBUG && i12 > 0 && i23 > 0) {
            int i24 = i11 + i12;
        }
        byte[] bArr2 = this.f111317a;
        byte[] bArrEnsureCapacity = ensureCapacity(i23);
        int i25 = this.entrySize;
        int i26 = i23 * i25;
        int i27 = 0;
        System.arraycopy(bArr2, i13 * i25, bArrEnsureCapacity, 0, i26);
        int i28 = i11 + i12;
        int i29 = i23 - 1;
        int i31 = i13 + i23;
        int i32 = (i31 - 1) * i25;
        int i33 = (i28 - 1) * i25;
        for (int i34 = 0; i34 < i25; i34++) {
            bArr2[i32 + i34] = bArr2[i33 + i34];
        }
        int i35 = i31 - 2;
        int i36 = i28 - 2;
        int i37 = i12 - 1;
        if (i37 == 0) {
            System.arraycopy(bArrEnsureCapacity, 0, bArr2, (i35 - i29) * i25, i26);
            return;
        }
        int i38 = 1;
        if (i23 == 1) {
            int i39 = i35 - i37;
            System.arraycopy(bArr2, ((i36 - i37) + 1) * i25, bArr2, (i39 + 1) * i25, i37 * i25);
            int i41 = i39 * i25;
            int i42 = i29 * i25;
            while (i27 < i25) {
                bArr2[i41 + i27] = bArrEnsureCapacity[i42 + i27];
                i27++;
            }
            return;
        }
        ByteArrayComparator byteArrayComparator = this.f111318c;
        int i43 = this.minGallop;
        loop2: while (true) {
            i15 = i36;
            i16 = i37;
            i17 = i29;
            int i44 = 0;
            int i45 = 0;
            while (true) {
                boolean z11 = DEBUG;
                byte[] bArr3 = bArr2;
                int i46 = i25;
                ByteArrayComparator byteArrayComparator2 = byteArrayComparator;
                int iCompare = byteArrayComparator2.compare(i46, bArrEnsureCapacity, i17, bArr3, i15);
                byteArrayComparator = byteArrayComparator2;
                i25 = i46;
                bArr2 = bArr3;
                if (iCompare < 0) {
                    int i47 = i35 * i25;
                    int i48 = i15 * i25;
                    while (i27 < i25) {
                        bArr2[i47 + i27] = bArr2[i48 + i27];
                        i27++;
                    }
                    i35--;
                    i15--;
                    i44 += i38;
                    i16--;
                    if (i16 == 0) {
                        break loop2;
                    }
                    i45 = 0;
                    if ((i44 | i45) < i43) {
                        break;
                    } else {
                        i27 = 0;
                    }
                } else {
                    int i49 = i35 * i25;
                    int i51 = i17 * i25;
                    for (int i52 = 0; i52 < i25; i52++) {
                        bArr2[i49 + i52] = bArrEnsureCapacity[i51 + i52];
                    }
                    i35--;
                    i17--;
                    i45++;
                    i23--;
                    if (i23 == i38) {
                        break loop2;
                    }
                    i44 = 0;
                    if ((i44 | i45) < i43) {
                    }
                }
            }
            i43 = i19 + 2;
            i36 = i21;
            i23 = i22;
            i27 = 0;
            bArrEnsureCapacity = bArr;
            i29 = i17;
            i37 = i18;
        }
        i15 = i21;
        if (i43 < i38) {
            i43 = 1;
        }
        this.minGallop = i43;
        if (i23 != i38) {
            if (i23 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(bArr, 0, bArr2, (i35 - (i23 - 1)) * i25, i23 * i25);
            return;
        }
        int i53 = i35 - i16;
        System.arraycopy(bArr2, ((i15 - i16) + i38) * i25, bArr2, (i53 + 1) * i25, i16 * i25);
        int i54 = i53 * i25;
        int i55 = i17 * i25;
        for (int i56 = 0; i56 < i25; i56++) {
            bArr2[i54 + i56] = bArr[i55 + i56];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
    
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bb, code lost:
    
        r6 = r2;
        r7 = r8;
        r8 = r9;
        r9 = r1;
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c0, code lost:
    
        r2 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.DEBUG;
        r2 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.Companion.gallopRight(r5, r6, r7, r8, r9, 0, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        if (r2 == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
    
        java.lang.System.arraycopy(r7, r8 * r11, r5, r14 * r11, r2 * r11);
        r14 = r14 + r2;
        r4 = r8 + r2;
        r8 = r9 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d9, code lost:
    
        if (r8 > r3) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00db, code lost:
    
        r10 = r1;
        r9 = r4;
        r2 = r6;
        r1 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
    
        r9 = r4;
        r13 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e3, code lost:
    
        r13 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e5, code lost:
    
        r4 = r14 * r11;
        r8 = r6 * r11;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ea, code lost:
    
        if (r10 >= r11) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ec, code lost:
    
        r5[r4 + r10] = r5[r8 + r10];
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f7, code lost:
    
        r14 = r14 + 1;
        r8 = r6 + 1;
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fd, code lost:
    
        if (r15 != 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ff, code lost:
    
        r10 = r1;
        r2 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0101, code lost:
    
        r1 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
    
        r6 = r7;
        r7 = r5;
        r6 = r9;
        r4 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.Companion.gallopLeft(r6, r6, r7, r8, r15, 0, r11, r12);
        r7 = r6;
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0114, code lost:
    
        if (r4 == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        java.lang.System.arraycopy(r5, r8 * r11, r5, r14 * r11, r4 * r11);
        r14 = r14 + r4;
        r3 = r8 + r4;
        r15 = r15 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0124, code lost:
    
        if (r15 != 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0126, code lost:
    
        r10 = r1;
        r2 = r3;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012a, code lost:
    
        r3 = r8;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012c, code lost:
    
        r8 = r14 * r11;
        r9 = r6 * r11;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0131, code lost:
    
        if (r10 >= r11) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0133, code lost:
    
        r5[r8 + r10] = r7[r9 + r10];
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x013e, code lost:
    
        r14 = r14 + 1;
        r8 = r6 + 1;
        r9 = r13 - 1;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0145, code lost:
    
        if (r9 != 1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0147, code lost:
    
        r10 = r1;
        r2 = r3;
        r1 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0184, code lost:
    
        r1 = r1 - 1;
        r10 = com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort.MIN_GALLOP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0188, code lost:
    
        if (r2 < r10) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018a, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018c, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x018d, code lost:
    
        if (r4 < r10) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x018f, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0191, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0193, code lost:
    
        if ((r2 | r4) != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0195, code lost:
    
        if (r1 >= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0197, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01a3, code lost:
    
        r6 = r3;
        r3 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00bb A[EDGE_INSN: B:103:0x00bb->B:39:0x00bb BREAK  A[LOOP:3: B:20:0x0064->B:92:0x01a8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a8 A[LOOP:3: B:20:0x0064->B:92:0x01a8, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void mergeLo(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24 = i12;
        if (DEBUG && i24 > 0 && i14 > 0) {
            int i25 = i11 + i24;
        }
        byte[] bArr = this.f111317a;
        int i26 = this.entrySize;
        byte[] bArrEnsureCapacity = ensureCapacity(i24);
        int i27 = i11 * i26;
        int i28 = i24 * i26;
        System.arraycopy(bArr, i27, bArrEnsureCapacity, 0, i28);
        int i29 = i13 * i26;
        for (int i31 = 0; i31 < i26; i31++) {
            bArr[i27 + i31] = bArr[i29 + i31];
        }
        int i32 = 1;
        int i33 = i11 + 1;
        int i34 = i13 + 1;
        int i35 = i14 - 1;
        if (i35 == 0) {
            System.arraycopy(bArrEnsureCapacity, 0, bArr, i33 * i26, i28);
            return;
        }
        if (i24 == 1) {
            System.arraycopy(bArr, i34 * i26, bArr, i33 * i26, i35 * i26);
            int i36 = (i33 + i35) * i26;
            for (int i37 = 0; i37 < i26; i37++) {
                bArr[i36 + i37] = bArrEnsureCapacity[i37];
            }
            return;
        }
        ByteArrayComparator byteArrayComparator = this.f111318c;
        int i38 = this.minGallop;
        int i39 = 0;
        loop2: while (true) {
            i15 = i39;
            i16 = i33;
            i17 = i35;
            int i41 = 0;
            int i42 = 0;
            while (true) {
                boolean z11 = DEBUG;
                byte[] bArr2 = bArr;
                byte[] bArr3 = bArrEnsureCapacity;
                int i43 = i26;
                ByteArrayComparator byteArrayComparator2 = byteArrayComparator;
                int i44 = i34;
                int iCompare = byteArrayComparator2.compare(i43, bArr2, i44, bArr3, i15);
                byteArrayComparator = byteArrayComparator2;
                i26 = i43;
                bArr = bArr2;
                if (iCompare < 0) {
                    int i45 = i16 * i26;
                    int i46 = i44 * i26;
                    for (int i47 = 0; i47 < i26; i47++) {
                        bArr[i45 + i47] = bArr[i46 + i47];
                    }
                    i16++;
                    i34 = i44 + 1;
                    i42++;
                    i17--;
                    if (i17 == 0) {
                        break loop2;
                    }
                    i41 = 0;
                    if ((i41 | i42) < i38) {
                        break;
                    } else {
                        bArrEnsureCapacity = bArr3;
                    }
                } else {
                    int i48 = i16 * i26;
                    int i49 = i15 * i26;
                    for (int i51 = 0; i51 < i26; i51++) {
                        bArr[i48 + i51] = bArr3[i49 + i51];
                    }
                    i16++;
                    i15++;
                    i41++;
                    i24--;
                    i34 = i44;
                    if (i24 == i32) {
                        break loop2;
                    }
                    i42 = 0;
                    if ((i41 | i42) < i38) {
                    }
                }
            }
            i38 = i22 + 2;
            i34 = i23;
            i39 = i19;
            i24 = i21;
            i33 = i16;
            i35 = i17;
            i32 = 1;
        }
        if (i38 < i18) {
            i38 = 1;
        }
        this.minGallop = i38;
        if (i24 != i18) {
            if (i24 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(bArrEnsureCapacity, i15 * i26, bArr, i16 * i26, i24 * i26);
            return;
        }
        System.arraycopy(bArr, i34 * i26, bArr, i16 * i26, i17 * i26);
        int i52 = (i16 + i17) * i26;
        int i53 = i15 * i26;
        for (int i54 = 0; i54 < i26; i54++) {
            bArr[i52 + i54] = bArrEnsureCapacity[i53 + i54];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushRun(int i11, int i12) {
        int[] iArr = this.runBase;
        int i13 = this.stackSize;
        iArr[i13] = i11;
        this.runLen[i13] = i12;
        this.stackSize = i13 + 1;
    }
}
