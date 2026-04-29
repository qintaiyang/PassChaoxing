package com.networkbench.agent.impl.kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LongObjectScatterMap<T> {
    private int assigned;
    private boolean hasEmptyKey;
    private int mask;
    private int resizeAt;
    private long[] keys = new long[0];
    private T[] values = (T[]) new Object[0];
    private double loadFactor = 0.75d;

    @Nullable
    public final T get(long j11) {
        if (j11 == 0) {
            if (this.hasEmptyKey) {
                return this.values[this.mask + 1];
            }
            return null;
        }
        long[] jArr = this.keys;
        int i11 = this.mask;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                return this.values[iHashKey];
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        return null;
    }

    public final void release() {
        this.assigned = 0;
        this.hasEmptyKey = false;
        allocateBuffers(HHPC.INSTANCE.minBufferSize(4, this.loadFactor));
    }

    private final void allocateBuffers(int i11) {
        long[] jArr = this.keys;
        T[] tArr = this.values;
        int i12 = i11 + 1;
        try {
            this.keys = new long[i12];
            this.values = (T[]) new Object[i12];
            this.resizeAt = HHPC.INSTANCE.expandAtCount(i11, this.loadFactor);
            this.mask = i11 - 1;
        } catch (OutOfMemoryError e11) {
            this.keys = jArr;
            this.values = tArr;
            C35677v0 c35677v0 = C35677v0.f133720a;
            Locale locale = Locale.ROOT;
            C35645f0.m144268h(locale, "Locale.ROOT");
            String str = String.format(locale, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.mask + 1), Integer.valueOf(i11)}, 2));
            C35645f0.m144268h(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e11);
        }
    }

    private final void allocateThenInsertThenRehash(int i11, long j11, T t11) {
        long[] jArr = this.keys;
        T[] tArr = this.values;
        allocateBuffers(HHPC.INSTANCE.nextBufferSize(this.mask + 1, getSize(), this.loadFactor));
        jArr[i11] = j11;
        tArr[i11] = t11;
        rehash(jArr, tArr);
    }

    private final int hashKey(long j11) {
        return HHPC.INSTANCE.mixPhi(j11);
    }

    private final void rehash(long[] jArr, T[] tArr) {
        int i11;
        long[] jArr2 = this.keys;
        T[] tArr2 = this.values;
        int i12 = this.mask;
        int length = jArr.length - 1;
        jArr2[jArr2.length - 1] = jArr[length];
        tArr2[tArr2.length - 1] = tArr[length];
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
                tArr2[i11] = tArr[length];
            }
        }
    }

    private final void shiftConflictingKeys(int i11) {
        int i12;
        long j11;
        long[] jArr = this.keys;
        T[] tArr = this.values;
        int i13 = this.mask;
        while (true) {
            int i14 = 0;
            do {
                i14++;
                i12 = (i11 + i14) & i13;
                j11 = jArr[i12];
                if (j11 == 0) {
                    jArr[i11] = 0;
                    tArr[i11] = null;
                    this.assigned--;
                    return;
                }
            } while (((i12 - hashKey(j11)) & i13) < i14);
            jArr[i11] = j11;
            tArr[i11] = tArr[i12];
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
            T[] tArr = this.values;
            allocateBuffers(HHPC.INSTANCE.minBufferSize(i11, this.loadFactor));
            if (isEmpty()) {
                return;
            }
            rehash(jArr, tArr);
        }
    }

    @NotNull
    public final InterfaceC36625m<LongObjectPair<T>> entrySequence() {
        final int i11 = this.mask + 1;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        return SequencesKt__SequencesKt.m149294u(new InterfaceC39199a<LongObjectPair<? extends T>>() { // from class: com.networkbench.agent.impl.kshark.internal.hppc.LongObjectScatterMap.entrySequence.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @Nullable
            public final LongObjectPair<T> invoke() {
                Ref.IntRef intRef2 = intRef;
                int i12 = intRef2.element;
                if (i12 < i11) {
                    intRef2.element = i12 + 1;
                    while (intRef.element < i11) {
                        long[] jArr = LongObjectScatterMap.this.keys;
                        Ref.IntRef intRef3 = intRef;
                        int i13 = intRef3.element;
                        long j11 = jArr[i13];
                        if (j11 != 0) {
                            Object obj = LongObjectScatterMap.this.values[intRef.element];
                            if (obj == null) {
                                C35645f0.m144253L();
                            }
                            return TuplesKt.m118659to(j11, obj);
                        }
                        intRef3.element = i13 + 1;
                    }
                }
                if (intRef.element != i11 || !LongObjectScatterMap.this.hasEmptyKey) {
                    return null;
                }
                intRef.element++;
                Object obj2 = LongObjectScatterMap.this.values[i11];
                if (obj2 == null) {
                    C35645f0.m144253L();
                }
                return TuplesKt.m118659to(0L, obj2);
            }
        });
    }

    public final int getSize() {
        return this.assigned + (this.hasEmptyKey ? 1 : 0);
    }

    @Nullable
    public final T remove(long j11) {
        int i11 = this.mask;
        if (j11 == 0) {
            this.hasEmptyKey = false;
            T[] tArr = this.values;
            int i12 = i11 + 1;
            T t11 = tArr[i12];
            tArr[i12] = null;
            return t11;
        }
        long[] jArr = this.keys;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                T t12 = this.values[iHashKey];
                shiftConflictingKeys(iHashKey);
                return t12;
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        return null;
    }

    @Nullable
    public final T set(long j11, T t11) {
        int i11 = this.mask;
        if (j11 == 0) {
            this.hasEmptyKey = true;
            T[] tArr = this.values;
            int i12 = i11 + 1;
            T t12 = tArr[i12];
            tArr[i12] = t11;
            return t12;
        }
        long[] jArr = this.keys;
        int iHashKey = hashKey(j11) & i11;
        long j12 = jArr[iHashKey];
        while (j12 != 0) {
            if (j12 == j11) {
                T[] tArr2 = this.values;
                T t13 = tArr2[iHashKey];
                tArr2[iHashKey] = t11;
                return t13;
            }
            iHashKey = (iHashKey + 1) & i11;
            j12 = jArr[iHashKey];
        }
        if (this.assigned == this.resizeAt) {
            allocateThenInsertThenRehash(iHashKey, j11, t11);
        } else {
            jArr[iHashKey] = j11;
            this.values[iHashKey] = t11;
        }
        this.assigned++;
        return null;
    }

    public LongObjectScatterMap() {
        ensureCapacity(4);
    }

    public final boolean isEmpty() {
        if (getSize() == 0) {
            return true;
        }
        return false;
    }

    private static /* synthetic */ void getValues$annotations() {
    }
}
