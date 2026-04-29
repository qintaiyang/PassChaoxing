package com.landicorp.android.band.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import com.landicorp.lklB3.LakalaB3TagDef;
import com.landicorp.util.ByteUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDAlarmClockRecord implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDAlarmClockRecord> CREATOR = new Parcelable.Creator<LDAlarmClockRecord>() { // from class: com.landicorp.android.band.bean.LDAlarmClockRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDAlarmClockRecord createFromParcel(Parcel parcel) {
            return new LDAlarmClockRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDAlarmClockRecord[] newArray(int i11) {
            return new LDAlarmClockRecord[i11];
        }
    };
    private final String TAG = getClass().getSimpleName();
    private LDWeekRepeat alarmClockRepeats;
    private byte hour;
    private LDAlarmIdEnum index;
    private boolean isOpen;
    private byte minute;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LDAlarmIdEnum {
        ALARM1(LakalaB3TagDef.alarmClock1_tag),
        ALARM2(LakalaB3TagDef.alarmClock2_tag),
        ALARM3(LakalaB3TagDef.alarmClock3_tag),
        ALARM4(LakalaB3TagDef.alarmClock4_tag),
        ALARM5(LakalaB3TagDef.alarmClock5_tag);

        private int value;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static LDAlarmIdEnum[] valuesCustom() {
            LDAlarmIdEnum[] lDAlarmIdEnumArrValuesCustom = values();
            int length = lDAlarmIdEnumArrValuesCustom.length;
            LDAlarmIdEnum[] lDAlarmIdEnumArr = new LDAlarmIdEnum[length];
            System.arraycopy(lDAlarmIdEnumArrValuesCustom, 0, lDAlarmIdEnumArr, 0, length);
            return lDAlarmIdEnumArr;
        }

        public int value() {
            return this.value;
        }

        LDAlarmIdEnum(int i11) {
            this.value = i11;
        }

        public static LDAlarmIdEnum fromValue(int i11) {
            for (LDAlarmIdEnum lDAlarmIdEnum : valuesCustom()) {
                if (i11 == lDAlarmIdEnum.value) {
                    return lDAlarmIdEnum;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    public LDAlarmClockRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDWeekRepeat getAlarmClockRepeats() {
        return this.alarmClockRepeats;
    }

    public byte getHour() {
        return this.hour;
    }

    public LDAlarmIdEnum getIndex() {
        return this.index;
    }

    public byte getMinute() {
        return this.minute;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void setAlarmClockRepeats(LDWeekRepeat lDWeekRepeat) {
        this.alarmClockRepeats = lDWeekRepeat;
    }

    public void setHour(byte b11) {
        this.hour = b11;
    }

    public void setIndex(LDAlarmIdEnum lDAlarmIdEnum) {
        this.index = lDAlarmIdEnum;
    }

    public void setMinute(byte b11) {
        this.minute = b11;
    }

    public void setOpen(boolean z11) {
        this.isOpen = z11;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    @SuppressLint({"NewApi"})
    public byte[] toLandiBytes() throws UnsupportedEncodingException {
        byte[] bytes;
        int length;
        if (TextUtils.isEmpty(this.title)) {
            bytes = null;
            length = 0;
        } else {
            try {
                bytes = this.title.getBytes("GBK");
                length = bytes.length;
            } catch (UnsupportedEncodingException unused) {
                return null;
            }
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
        byteBufferAllocate.put(ByteUtils.hex2byte(String.format("%02d%02d", Byte.valueOf(this.hour), Byte.valueOf(this.minute))));
        byte b11 = this.alarmClockRepeats.toByte();
        if (this.isOpen) {
            b11 = (byte) (b11 | 128);
        }
        byteBufferAllocate.put(b11);
        byteBufferAllocate.put((byte) (length & 255));
        if (bytes != null) {
            byteBufferAllocate.put(bytes);
        }
        return byteBufferAllocate.array();
    }

    public String toString() {
        return "id =" + this.index + "\ntime = " + ((int) this.hour) + Constants.COLON_SEPARATOR + ((int) this.minute) + "\nisOpen = " + this.isOpen + "\ntitle = " + this.title + this.alarmClockRepeats.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.hour);
        parcel.writeByte(this.minute);
        parcel.writeByte(this.isOpen ? (byte) 1 : (byte) 0);
        parcel.writeString(this.title);
        parcel.writeByte(this.alarmClockRepeats.toByte());
        parcel.writeInt(this.index.value);
    }

    public LDAlarmClockRecord(Parcel parcel) {
        this.hour = parcel.readByte();
        this.minute = parcel.readByte();
        this.isOpen = parcel.readByte() != 0;
        this.title = parcel.readString();
        this.alarmClockRepeats = LDWeekRepeat.fromeByte(parcel.readByte());
        this.index = LDAlarmIdEnum.fromValue(parcel.readInt());
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    @SuppressLint({"NewApi"})
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        String strByteArray2HexString = ByteUtils.byteArray2HexString(new byte[]{byteBufferWrap.get()});
        String strByteArray2HexString2 = ByteUtils.byteArray2HexString(new byte[]{byteBufferWrap.get()});
        this.hour = Byte.parseByte(strByteArray2HexString);
        this.minute = Byte.parseByte(strByteArray2HexString2);
        byte b11 = byteBufferWrap.get();
        this.alarmClockRepeats = LDWeekRepeat.fromeByte(b11);
        if ((b11 & 128) == 128) {
            this.isOpen = true;
        } else {
            this.isOpen = false;
        }
        int i11 = byteBufferWrap.get();
        if (byteBufferWrap.remaining() >= i11) {
            byte[] bArr2 = new byte[i11];
            byteBufferWrap.get(bArr2);
            this.title = new String(bArr2, "GBK");
        }
    }
}
