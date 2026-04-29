package org.threeten.p836bp.zone;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import org.threeten.p836bp.ZoneOffset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class Ser implements Externalizable {
    static final byte SZR = 1;
    static final byte ZOT = 2;
    static final byte ZOTRULE = 3;
    private static final long serialVersionUID = -8885321777449118786L;
    private Object object;
    private byte type;

    public Ser() {
    }

    private static Object readInternal(byte b11, DataInput dataInput) throws IOException, ClassNotFoundException {
        if (b11 == 1) {
            return StandardZoneRules.readExternal(dataInput);
        }
        if (b11 == 2) {
            return ZoneOffsetTransition.readExternal(dataInput);
        }
        if (b11 == 3) {
            return ZoneOffsetTransitionRule.readExternal(dataInput);
        }
        throw new StreamCorruptedException("Unknown serialized type");
    }

    public static void write(Object obj, DataOutput dataOutput) throws IOException {
        writeInternal((byte) 1, obj, dataOutput);
    }

    public Ser(byte b11, Object obj) {
        this.type = b11;
        this.object = obj;
    }

    private Object readResolve() {
        return this.object;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        writeInternal(this.type, this.object, objectOutput);
    }

    public static Object read(DataInput dataInput) throws IOException, ClassNotFoundException {
        return readInternal(dataInput.readByte(), dataInput);
    }

    public static long readEpochSec(DataInput dataInput) throws IOException {
        if ((dataInput.readByte() & 255) == 255) {
            return dataInput.readLong();
        }
        return ((((r0 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255)) * 900) - 4575744000L;
    }

    public static ZoneOffset readOffset(DataInput dataInput) throws IOException {
        byte b11 = dataInput.readByte();
        if (b11 == Byte.MAX_VALUE) {
            return ZoneOffset.ofTotalSeconds(dataInput.readInt());
        }
        return ZoneOffset.ofTotalSeconds(b11 * ISO7816.INS_GET_CHALLENGE);
    }

    private static void writeInternal(byte b11, Object obj, DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(b11);
        if (b11 != 1) {
            if (b11 != 2) {
                if (b11 == 3) {
                    ((ZoneOffsetTransitionRule) obj).writeExternal(dataOutput);
                    return;
                }
                throw new InvalidClassException("Unknown serialized type");
            }
            ((ZoneOffsetTransition) obj).writeExternal(dataOutput);
            return;
        }
        ((StandardZoneRules) obj).writeExternal(dataOutput);
    }

    public static void writeOffset(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int i11;
        int totalSeconds = zoneOffset.getTotalSeconds();
        if (totalSeconds % 900 == 0) {
            i11 = totalSeconds / 900;
        } else {
            i11 = 127;
        }
        dataOutput.writeByte(i11);
        if (i11 == 127) {
            dataOutput.writeInt(totalSeconds);
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        byte b11 = objectInput.readByte();
        this.type = b11;
        this.object = readInternal(b11, objectInput);
    }

    public static void writeEpochSec(long j11, DataOutput dataOutput) throws IOException {
        if (j11 >= -4575744000L && j11 < 10413792000L && j11 % 900 == 0) {
            int i11 = (int) ((j11 + 4575744000L) / 900);
            dataOutput.writeByte((i11 >>> 16) & 255);
            dataOutput.writeByte((i11 >>> 8) & 255);
            dataOutput.writeByte(i11 & 255);
            return;
        }
        dataOutput.writeByte(255);
        dataOutput.writeLong(j11);
    }
}
