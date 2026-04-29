package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayComparator;
import com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayTimSort;
import java.util.Arrays;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class UnsortedByteEntries {
    private int assigned;
    private final int bytesPerEntry;
    private final int bytesPerValue;
    private int currentCapacity;
    private byte[] entries;
    private final double growthFactor;
    private final int initialCapacity;
    private final boolean longIdentifiers;
    private final MutableByteSubArray subArray;
    private int subArrayIndex;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class MutableByteSubArray {
        public MutableByteSubArray() {
        }

        public final void writeByte(byte b11) {
            int i11 = UnsortedByteEntries.this.subArrayIndex;
            UnsortedByteEntries.this.subArrayIndex++;
            if (i11 >= 0 && UnsortedByteEntries.this.bytesPerEntry >= i11) {
                int i12 = ((UnsortedByteEntries.this.assigned - 1) * UnsortedByteEntries.this.bytesPerEntry) + i11;
                byte[] bArr = UnsortedByteEntries.this.entries;
                if (bArr == null) {
                    C35645f0.m144253L();
                }
                bArr[i12] = b11;
                return;
            }
            throw new IllegalArgumentException(("Index " + i11 + " should be between 0 and " + UnsortedByteEntries.this.bytesPerEntry).toString());
        }

        public final void writeId(long j11) {
            if (UnsortedByteEntries.this.longIdentifiers) {
                writeLong(j11);
            } else {
                writeInt((int) j11);
            }
        }

        public final void writeInt(int i11) {
            int i12 = UnsortedByteEntries.this.subArrayIndex;
            UnsortedByteEntries.this.subArrayIndex += 4;
            if (!(i12 >= 0 && i12 <= UnsortedByteEntries.this.bytesPerEntry + (-4))) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Index ");
                sb2.append(i12);
                sb2.append(" should be between 0 and ");
                sb2.append(UnsortedByteEntries.this.bytesPerEntry - 4);
                throw new IllegalArgumentException(sb2.toString().toString());
            }
            int i13 = ((UnsortedByteEntries.this.assigned - 1) * UnsortedByteEntries.this.bytesPerEntry) + i12;
            byte[] bArr = UnsortedByteEntries.this.entries;
            if (bArr == null) {
                C35645f0.m144253L();
            }
            bArr[i13] = (byte) ((i11 >>> 24) & 255);
            bArr[i13 + 1] = (byte) ((i11 >>> 16) & 255);
            bArr[i13 + 2] = (byte) ((i11 >>> 8) & 255);
            bArr[i13 + 3] = (byte) (i11 & 255);
        }

        public final void writeLong(long j11) {
            int i11 = UnsortedByteEntries.this.subArrayIndex;
            UnsortedByteEntries.this.subArrayIndex += 8;
            if (!(i11 >= 0 && i11 <= UnsortedByteEntries.this.bytesPerEntry - 8)) {
                throw new IllegalArgumentException(("Index " + i11 + " should be between 0 and " + (UnsortedByteEntries.this.bytesPerEntry - 8)).toString());
            }
            int i12 = ((UnsortedByteEntries.this.assigned - 1) * UnsortedByteEntries.this.bytesPerEntry) + i11;
            byte[] bArr = UnsortedByteEntries.this.entries;
            if (bArr == null) {
                C35645f0.m144253L();
            }
            bArr[i12] = (byte) ((j11 >>> 56) & 255);
            bArr[i12 + 1] = (byte) ((j11 >>> 48) & 255);
            bArr[i12 + 2] = (byte) ((j11 >>> 40) & 255);
            bArr[i12 + 3] = (byte) ((j11 >>> 32) & 255);
            bArr[i12 + 4] = (byte) ((j11 >>> 24) & 255);
            bArr[i12 + 5] = (byte) ((j11 >>> 16) & 255);
            bArr[i12 + 6] = (byte) ((j11 >>> 8) & 255);
            bArr[i12 + 7] = (byte) (j11 & 255);
        }

        public final void writeTruncatedLong(long j11, int i11) {
            int i12 = UnsortedByteEntries.this.subArrayIndex;
            UnsortedByteEntries.this.subArrayIndex += i11;
            if (!(i12 >= 0 && i12 <= UnsortedByteEntries.this.bytesPerEntry - i11)) {
                throw new IllegalArgumentException(("Index " + i12 + " should be between 0 and " + (UnsortedByteEntries.this.bytesPerEntry - i11)).toString());
            }
            int i13 = ((UnsortedByteEntries.this.assigned - 1) * UnsortedByteEntries.this.bytesPerEntry) + i12;
            byte[] bArr = UnsortedByteEntries.this.entries;
            if (bArr == null) {
                C35645f0.m144253L();
            }
            int i14 = (i11 - 1) * 8;
            while (i14 >= 8) {
                bArr[i13] = (byte) (255 & (j11 >>> i14));
                i14 -= 8;
                i13++;
            }
            bArr[i13] = (byte) (j11 & 255);
        }
    }

    public UnsortedByteEntries(int i11, boolean z11, int i12, double d11) {
        this.bytesPerValue = i11;
        this.longIdentifiers = z11;
        this.initialCapacity = i12;
        this.growthFactor = d11;
        this.bytesPerEntry = i11 + (z11 ? 8 : 4);
        this.subArray = new MutableByteSubArray();
    }

    private final int and(byte b11, int i11) {
        return b11 & i11;
    }

    private final long and(byte b11, long j11) {
        return j11 & b11;
    }

    private final void growEntries(int i11) {
        int i12 = this.bytesPerEntry;
        byte[] bArr = new byte[i11 * i12];
        System.arraycopy(this.entries, 0, bArr, 0, this.assigned * i12);
        this.entries = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readInt(byte[] bArr, int i11) {
        int i12 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24);
        return (bArr[i11 + 3] & 255) | i12 | ((bArr[i11 + 2] & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long readLong(byte[] bArr, int i11) {
        return (bArr[i11 + 7] & 255) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
    }

    @NotNull
    public final MutableByteSubArray append(long j11) {
        if (this.entries == null) {
            int i11 = this.initialCapacity;
            this.currentCapacity = i11;
            this.entries = new byte[i11 * this.bytesPerEntry];
        } else {
            int i12 = this.currentCapacity;
            if (i12 == this.assigned) {
                int i13 = (int) (i12 * this.growthFactor);
                growEntries(i13);
                this.currentCapacity = i13;
            }
        }
        this.assigned++;
        this.subArrayIndex = 0;
        this.subArray.writeId(j11);
        return this.subArray;
    }

    @NotNull
    public final SortedBytesMap moveToSortedMap() {
        if (this.assigned == 0) {
            return new SortedBytesMap(this.longIdentifiers, this.bytesPerValue, new byte[0]);
        }
        byte[] bArrCopyOf = this.entries;
        if (bArrCopyOf == null) {
            C35645f0.m144253L();
        }
        ByteArrayTimSort.Companion.sort(bArrCopyOf, 0, this.assigned, this.bytesPerEntry, new ByteArrayComparator() { // from class: com.networkbench.agent.impl.kshark.internal.UnsortedByteEntries.moveToSortedMap.1
            @Override // com.networkbench.agent.impl.kshark.internal.aosp.ByteArrayComparator
            public int compare(int i11, @NotNull byte[] o1Array, int i12, @NotNull byte[] o2Array, int i13) {
                C35645f0.m144277q(o1Array, "o1Array");
                C35645f0.m144277q(o2Array, "o2Array");
                return UnsortedByteEntries.this.longIdentifiers ? (UnsortedByteEntries.this.readLong(o1Array, i12 * i11) > UnsortedByteEntries.this.readLong(o2Array, i13 * i11) ? 1 : (UnsortedByteEntries.this.readLong(o1Array, i12 * i11) == UnsortedByteEntries.this.readLong(o2Array, i13 * i11) ? 0 : -1)) : C35645f0.m144280t(UnsortedByteEntries.this.readInt(o1Array, i12 * i11), UnsortedByteEntries.this.readInt(o2Array, i13 * i11));
            }
        });
        int length = bArrCopyOf.length;
        int i11 = this.assigned;
        int i12 = this.bytesPerEntry;
        if (length > i11 * i12) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i11 * i12);
            C35645f0.m144268h(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        }
        this.entries = null;
        this.assigned = 0;
        return new SortedBytesMap(this.longIdentifiers, this.bytesPerValue, bArrCopyOf);
    }

    public /* synthetic */ UnsortedByteEntries(int i11, boolean z11, int i12, double d11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, z11, (i13 & 4) != 0 ? 4 : i12, (i13 & 8) != 0 ? 2.0d : d11);
    }
}
