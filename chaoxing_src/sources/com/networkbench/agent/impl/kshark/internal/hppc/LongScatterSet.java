package com.networkbench.agent.impl.kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LongScatterSet {
    private int assigned;
    private boolean hasEmptyKey;
    private long[] keys;
    private final double loadFactor;
    private int mask;
    private int resizeAt;

    public LongScatterSet() {
        this(0, 1, null);
    }

    public final boolean add(long j11) {
        if (j11 == 0) {
            boolean z11 = !this.hasEmptyKey;
            this.hasEmptyKey = true;
            return z11;
        }
        long[] jArr = this.keys;
        int i11 = this.mask;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                return false;
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        if (this.assigned == this.resizeAt) {
            allocateThenInsertThenRehash(iHashKey, j11);
        } else {
            jArr[iHashKey] = j11;
        }
        this.assigned++;
        return true;
    }

    public final void release() {
        this.assigned = 0;
        this.hasEmptyKey = false;
        allocateBuffers(HHPC.INSTANCE.minBufferSize(4, this.loadFactor));
    }

    public final boolean remove(long j11) {
        if (j11 == 0) {
            boolean z11 = this.hasEmptyKey;
            this.hasEmptyKey = false;
            return z11;
        }
        long[] jArr = this.keys;
        int i11 = this.mask;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                shiftConflictingKeys(iHashKey);
                return true;
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        return false;
    }

    public LongScatterSet(int i11) {
        this.keys = new long[0];
        this.loadFactor = 0.75d;
        ensureCapacity(i11);
    }

    private final void allocateBuffers(int i11) {
        long[] jArr = this.keys;
        try {
            this.keys = new long[i11 + 1];
            this.resizeAt = HHPC.INSTANCE.expandAtCount(i11, this.loadFactor);
            this.mask = i11 - 1;
        } catch (OutOfMemoryError e11) {
            this.keys = jArr;
            C35677v0 c35677v0 = C35677v0.f133720a;
            Locale locale = Locale.ROOT;
            C35645f0.m144268h(locale, "Locale.ROOT");
            String str = String.format(locale, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(size()), Integer.valueOf(i11)}, 2));
            C35645f0.m144268h(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e11);
        }
    }

    private final void allocateThenInsertThenRehash(int i11, long j11) {
        long[] jArr = this.keys;
        allocateBuffers(HHPC.INSTANCE.nextBufferSize(this.mask + 1, size(), this.loadFactor));
        jArr[i11] = j11;
        rehash(jArr);
    }

    private final int hashKey(long j11) {
        return HHPC.INSTANCE.mixPhi(j11);
    }

    private final void rehash(long[] jArr) {
        int i11;
        long[] jArr2 = this.keys;
        int i12 = this.mask;
        int length = jArr.length - 1;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            long j11 = jArr[length];
            if (j11 != 0) {
                int iHashKey = hashKey(j11);
                while (true) {
                    i11 = iHashKey & i12;
                    if (jArr2[i11] == 0) {
                        break;
                    } else {
                        iHashKey = i11 + 1;
                    }
                }
                jArr2[i11] = j11;
            }
        }
    }

    private final void shiftConflictingKeys(int i11) {
        int i12;
        long j11;
        long[] jArr = this.keys;
        int i13 = this.mask;
        while (true) {
            int i14 = 0;
            do {
                i14++;
                i12 = (i11 + i14) & i13;
                j11 = jArr[i12];
                if (j11 == 0) {
                    jArr[i11] = 0;
                    this.assigned--;
                    return;
                }
            } while (((i12 - hashKey(j11)) & i13) < i14);
            jArr[i11] = j11;
            i11 = i12;
        }
    }

    public final boolean contains(long j11) {
        if (j11 == 0) {
            return this.hasEmptyKey;
        }
        long[] jArr = this.keys;
        int i11 = this.mask;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                return true;
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        return false;
    }

    public final void ensureCapacity(int i11) {
        if (i11 > this.resizeAt) {
            long[] jArr = this.keys;
            allocateBuffers(HHPC.INSTANCE.minBufferSize(i11, this.loadFactor));
            if (size() != 0) {
                rehash(jArr);
            }
        }
    }

    public final int size() {
        return this.assigned + (this.hasEmptyKey ? 1 : 0);
    }

    public final void plusAssign(long j11) {
        add(j11);
    }

    public /* synthetic */ LongScatterSet(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 4 : i11);
    }
}
