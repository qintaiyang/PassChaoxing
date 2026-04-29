package com.networkbench.agent.impl.kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LongLongScatterMap {
    private int assigned;
    private boolean hasEmptyKey;
    private long[] keys;
    private double loadFactor;
    private int mask;
    private int resizeAt;
    private long[] values;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ForEachCallback {
        void onEntry(long j11, long j12);
    }

    public LongLongScatterMap() {
        this(0, 1, null);
    }

    public final int getSlot(long j11) {
        if (j11 == 0) {
            if (this.hasEmptyKey) {
                return this.mask + 1;
            }
            return -1;
        }
        long[] jArr = this.keys;
        int i11 = this.mask;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                return iHashKey;
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        return -1;
    }

    public final void release() {
        this.assigned = 0;
        this.hasEmptyKey = false;
        allocateBuffers(HHPC.INSTANCE.minBufferSize(4, this.loadFactor));
    }

    public LongLongScatterMap(int i11) {
        this.keys = new long[0];
        this.values = new long[0];
        this.loadFactor = 0.75d;
        ensureCapacity(i11);
    }

    private final void allocateBuffers(int i11) {
        long[] jArr = this.keys;
        long[] jArr2 = this.values;
        int i12 = i11 + 1;
        try {
            this.keys = new long[i12];
            this.values = new long[i12];
            this.resizeAt = HHPC.INSTANCE.expandAtCount(i11, this.loadFactor);
            this.mask = i11 - 1;
        } catch (OutOfMemoryError e11) {
            this.keys = jArr;
            this.values = jArr2;
            C35677v0 c35677v0 = C35677v0.f133720a;
            Locale locale = Locale.ROOT;
            C35645f0.m144268h(locale, "Locale.ROOT");
            String str = String.format(locale, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.mask + 1), Integer.valueOf(i11)}, 2));
            C35645f0.m144268h(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e11);
        }
    }

    private final void allocateThenInsertThenRehash(int i11, long j11, long j12) {
        long[] jArr = this.keys;
        long[] jArr2 = this.values;
        allocateBuffers(HHPC.INSTANCE.nextBufferSize(this.mask + 1, getSize(), this.loadFactor));
        jArr[i11] = j11;
        jArr2[i11] = j12;
        rehash(jArr, jArr2);
    }

    private final int hashKey(long j11) {
        return HHPC.INSTANCE.mixPhi(j11);
    }

    private final void rehash(long[] jArr, long[] jArr2) {
        int i11;
        long[] jArr3 = this.keys;
        long[] jArr4 = this.values;
        int i12 = this.mask;
        int length = jArr.length - 1;
        jArr3[jArr3.length - 1] = jArr[length];
        jArr4[jArr4.length - 1] = jArr2[length];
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
                    if (jArr3[i11] == 0) {
                        break;
                    } else {
                        iHashKey = i11 + 1;
                    }
                }
                jArr3[i11] = j11;
                jArr4[i11] = jArr2[length];
            }
        }
    }

    private final void shiftConflictingKeys(int i11) {
        int i12;
        long j11;
        long[] jArr = this.keys;
        long[] jArr2 = this.values;
        int i13 = this.mask;
        while (true) {
            int i14 = 0;
            do {
                i14++;
                i12 = (i11 + i14) & i13;
                j11 = jArr[i12];
                if (j11 == 0) {
                    jArr[i11] = 0;
                    jArr2[i11] = 0;
                    this.assigned--;
                    return;
                }
            } while (((i12 - hashKey(j11)) & i13) < i14);
            jArr[i11] = j11;
            jArr2[i11] = jArr2[i12];
            i11 = i12;
        }
    }

    public final boolean containsKey(long j11) {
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
            long[] jArr2 = this.values;
            allocateBuffers(HHPC.INSTANCE.minBufferSize(i11, this.loadFactor));
            if (isEmpty()) {
                return;
            }
            rehash(jArr, jArr2);
        }
    }

    @NotNull
    public final InterfaceC36625m<LongLongPair> entrySequence() {
        final int i11 = this.mask + 1;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        return SequencesKt__SequencesKt.m149294u(new InterfaceC39199a<LongLongPair>() { // from class: com.networkbench.agent.impl.kshark.internal.hppc.LongLongScatterMap.entrySequence.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // q50.InterfaceC39199a
            @Nullable
            public final LongLongPair invoke() {
                Ref.IntRef intRef2 = intRef;
                int i12 = intRef2.element;
                if (i12 < i11) {
                    intRef2.element = i12 + 1;
                    while (intRef.element < i11) {
                        long[] jArr = LongLongScatterMap.this.keys;
                        Ref.IntRef intRef3 = intRef;
                        int i13 = intRef3.element;
                        long j11 = jArr[i13];
                        if (j11 != 0) {
                            return TuplesKt.m118658to(j11, LongLongScatterMap.this.values[intRef.element]);
                        }
                        intRef3.element = i13 + 1;
                    }
                }
                if (intRef.element != i11 || !LongLongScatterMap.this.hasEmptyKey) {
                    return null;
                }
                intRef.element++;
                return TuplesKt.m118658to(0L, LongLongScatterMap.this.values[i11]);
            }
        });
    }

    public final void forEach(@NotNull ForEachCallback forEachCallback) {
        long j11;
        C35645f0.m144277q(forEachCallback, "forEachCallback");
        int i11 = this.mask + 1;
        int i12 = -1;
        while (true) {
            if (i12 < i11) {
                do {
                    i12++;
                    if (i12 < i11) {
                        j11 = this.keys[i12];
                    }
                } while (j11 == 0);
                forEachCallback.onEntry(j11, this.values[i12]);
            }
            if (i12 != i11 || !this.hasEmptyKey) {
                return;
            }
            i12++;
            forEachCallback.onEntry(0L, this.values[i11]);
        }
    }

    public final int getSize() {
        return this.assigned + (this.hasEmptyKey ? 1 : 0);
    }

    public final long getSlotValue(int i11) {
        return this.values[i11];
    }

    public final long remove(long j11) {
        int i11 = this.mask;
        if (j11 == 0) {
            this.hasEmptyKey = false;
            long[] jArr = this.values;
            int i12 = i11 + 1;
            long j12 = jArr[i12];
            jArr[i12] = 0;
            return j12;
        }
        long[] jArr2 = this.keys;
        int iHashKey = hashKey(j11) & i11;
        long j13 = jArr2[iHashKey];
        while (j13 != 0) {
            if (j13 == j11) {
                long j14 = this.values[iHashKey];
                shiftConflictingKeys(iHashKey);
                return j14;
            }
            iHashKey = (iHashKey + 1) & i11;
            j13 = jArr2[iHashKey];
        }
        return 0L;
    }

    public final long set(long j11, long j12) {
        int i11 = this.mask;
        if (j11 == 0) {
            this.hasEmptyKey = true;
            long[] jArr = this.values;
            int i12 = i11 + 1;
            long j13 = jArr[i12];
            jArr[i12] = j12;
            return j13;
        }
        long[] jArr2 = this.keys;
        int iHashKey = hashKey(j11) & i11;
        long j14 = jArr2[iHashKey];
        while (j14 != 0) {
            if (j14 == j11) {
                long[] jArr3 = this.values;
                long j15 = jArr3[iHashKey];
                jArr3[iHashKey] = j12;
                return j15;
            }
            iHashKey = (iHashKey + 1) & i11;
            j14 = jArr2[iHashKey];
        }
        if (this.assigned == this.resizeAt) {
            allocateThenInsertThenRehash(iHashKey, j11, j12);
        } else {
            int i13 = iHashKey;
            jArr2[i13] = j11;
            this.values[i13] = j12;
        }
        this.assigned++;
        return 0L;
    }

    public final long get(long j11) {
        boolean z11;
        int slot = getSlot(j11);
        if (slot != -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return getSlotValue(slot);
        }
        throw new IllegalArgumentException(("Unknown key " + j11).toString());
    }

    public final boolean isEmpty() {
        if (getSize() == 0) {
            return true;
        }
        return false;
    }

    public /* synthetic */ LongLongScatterMap(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 4 : i11);
    }
}
