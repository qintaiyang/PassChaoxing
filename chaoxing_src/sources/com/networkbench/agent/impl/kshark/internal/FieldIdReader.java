package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HprofRecord;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class FieldIdReader {
    private final int identifierByteSize;
    private int position;
    private final HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord record;

    private final int and(byte b11, int i11) {
        return b11 & i11;
    }

    public FieldIdReader(@NotNull HprofRecord.HeapDumpRecord.ObjectRecord.InstanceDumpRecord record, int i11) {
        C35645f0.m144277q(record, "record");
        this.record = record;
        this.identifierByteSize = i11;
    }

    private final long and(byte b11, long j11) {
        return j11 & b11;
    }

    private final long readByteId(int i11, byte[] bArr) {
        return bArr[i11];
    }

    private final long readIntId(int i11, byte[] bArr) {
        int i12 = ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11] & 255) << 24);
        return (bArr[i11 + 3] & 255) | i12 | ((bArr[i11 + 2] & 255) << 8);
    }

    private final long readLongId(int i11, byte[] bArr) {
        return (bArr[i11 + 7] & 255) | ((bArr[i11] & 255) << 56) | ((bArr[i11 + 1] & 255) << 48) | ((bArr[i11 + 2] & 255) << 40) | ((bArr[i11 + 3] & 255) << 32) | ((bArr[i11 + 4] & 255) << 24) | ((bArr[i11 + 5] & 255) << 16) | ((bArr[i11 + 6] & 255) << 8);
    }

    private final long readShortId(int i11, byte[] bArr) {
        return ((bArr[i11] & 255) << 8) | (bArr[i11 + 1] & 255);
    }

    public final long readId() {
        long byteId;
        int i11 = this.identifierByteSize;
        if (i11 == 1) {
            byteId = readByteId(this.position, this.record.getFieldValues());
        } else if (i11 == 2) {
            byteId = readShortId(this.position, this.record.getFieldValues());
        } else if (i11 == 4) {
            byteId = readIntId(this.position, this.record.getFieldValues());
        } else {
            if (i11 != 8) {
                throw new IllegalStateException("ID Length must be 1, 2, 4, or 8");
            }
            byteId = readLongId(this.position, this.record.getFieldValues());
        }
        this.position += this.identifierByteSize;
        return byteId;
    }

    public final void skipBytes(int i11) {
        this.position += i11;
    }
}
