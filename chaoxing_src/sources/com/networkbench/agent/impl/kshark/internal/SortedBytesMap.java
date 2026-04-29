package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.internal.hppc.LongObjectPair;
import com.networkbench.agent.impl.kshark.internal.hppc.TuplesKt;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import y50.C41577u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class SortedBytesMap {
    private final int bytesPerEntry;
    private final int bytesPerKey;
    private final int bytesPerValue;
    private final boolean longIdentifiers;
    private final int size;
    private final byte[] sortedEntries;

    @NotNull
    public final InterfaceC36625m<LongObjectPair<ByteSubArray>> entrySequence() {
        return SequencesKt___SequencesKt.m149353N1(C35411r0.m143174E1(C41577u.m168316W1(0, this.size)), new InterfaceC39210l<Integer, LongObjectPair<? extends ByteSubArray>>() { // from class: com.networkbench.agent.impl.kshark.internal.SortedBytesMap.entrySequence.1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ LongObjectPair<? extends ByteSubArray> invoke(Integer num) {
                return invoke(num.intValue());
            }

            {
                super(1);
            }

            @NotNull
            public final LongObjectPair<ByteSubArray> invoke(int i11) {
                return TuplesKt.m118659to(SortedBytesMap.this.keyAt(i11), new ByteSubArray(SortedBytesMap.this.sortedEntries, (SortedBytesMap.this.bytesPerEntry * i11) + SortedBytesMap.this.bytesPerKey, SortedBytesMap.this.bytesPerValue, SortedBytesMap.this.longIdentifiers));
            }
        });
    }

    private final int binarySearch(long j11) {
        int i11 = this.size - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            long jKeyAt = keyAt(i13);
            if (jKeyAt < j11) {
                i12 = i13 + 1;
            } else {
                if (jKeyAt <= j11) {
                    return i13;
                }
                i11 = i13 - 1;
            }
        }
        return ~i12;
    }

    @NotNull
    public final ByteSubArray getAtIndex(int i11) {
        return new ByteSubArray(this.sortedEntries, (i11 * this.bytesPerEntry) + this.bytesPerKey, this.bytesPerValue, this.longIdentifiers);
    }

    public final int getSize() {
        return this.size;
    }

    public final long keyAt(int i11) {
        return this.longIdentifiers ? ByteSubArrayKt.readLong(this.sortedEntries, i11 * this.bytesPerEntry) : ByteSubArrayKt.readInt(this.sortedEntries, r3);
    }

    public SortedBytesMap(boolean z11, int i11, @NotNull byte[] sortedEntries) {
        int i12;
        C35645f0.m144277q(sortedEntries, "sortedEntries");
        this.longIdentifiers = z11;
        this.bytesPerValue = i11;
        this.sortedEntries = sortedEntries;
        if (z11) {
            i12 = 8;
        } else {
            i12 = 4;
        }
        this.bytesPerKey = i12;
        int i13 = i12 + i11;
        this.bytesPerEntry = i13;
        this.size = sortedEntries.length / i13;
    }

    public final boolean contains(long j11) {
        if (binarySearch(j11) >= 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public final ByteSubArray get(long j11) {
        int iBinarySearch = binarySearch(j11);
        if (iBinarySearch < 0) {
            return null;
        }
        return getAtIndex(iBinarySearch);
    }

    public final int indexOf(long j11) {
        return binarySearch(j11);
    }
}
