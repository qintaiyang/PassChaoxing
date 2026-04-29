package org.threeten.p305bp.zone;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import org.threeten.p305bp.ZoneOffset;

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

    private static Object readInternal(byte b2, DataInput dataInput) throws IOException, ClassNotFoundException {
        if (b2 == 1) {
            return StandardZoneRules.readExternal(dataInput);
        }
        if (b2 == 2) {
            return ZoneOffsetTransition.readExternal(dataInput);
        }
        if (b2 == 3) {
            return ZoneOffsetTransitionRule.readExternal(dataInput);
        }
        throw new StreamCorruptedException("Unknown serialized type");
    }

    public static void write(Object obj, DataOutput dataOutput) throws IOException {
        writeInternal((byte) 1, obj, dataOutput);
    }

    public Ser(byte b2, Object obj) {
        this.type = b2;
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
        byte b2 = dataInput.readByte();
        if (b2 == Byte.MAX_VALUE) {
            return ZoneOffset.ofTotalSeconds(dataInput.readInt());
        }
        return ZoneOffset.ofTotalSeconds(b2 * 900);
    }

    private static void writeInternal(byte b2, Object obj, DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(b2);
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 == 3) {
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
        int i9;
        int totalSeconds = zoneOffset.getTotalSeconds();
        if (totalSeconds % 900 == 0) {
            i9 = totalSeconds / 900;
        } else {
            i9 = 127;
        }
        dataOutput.writeByte(i9);
        if (i9 == 127) {
            dataOutput.writeInt(totalSeconds);
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        byte b2 = objectInput.readByte();
        this.type = b2;
        this.object = readInternal(b2, objectInput);
    }

    public static void writeEpochSec(long j9, DataOutput dataOutput) throws IOException {
        if (j9 >= -4575744000L && j9 < 10413792000L && j9 % 900 == 0) {
            int i9 = (int) ((j9 + 4575744000L) / 900);
            dataOutput.writeByte((i9 >>> 16) & 255);
            dataOutput.writeByte((i9 >>> 8) & 255);
            dataOutput.writeByte(i9 & 255);
            return;
        }
        dataOutput.writeByte(255);
        dataOutput.writeLong(j9);
    }
}
