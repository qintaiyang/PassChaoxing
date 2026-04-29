package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import com.landicorp.android.band.utils.ByteUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSleepRecord implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDSleepRecord> CREATOR = new Parcelable.Creator<LDSleepRecord>() { // from class: com.landicorp.android.band.bean.LDSleepRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDSleepRecord createFromParcel(Parcel parcel) {
            return new LDSleepRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDSleepRecord[] newArray(int i11) {
            return new LDSleepRecord[i11];
        }
    };
    private byte mDayOfMonth;
    private byte mMonth;
    private List<LDSleepRecordItem> mSleepRecordItems;
    private short mYear;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LDSleepRecordItem implements Parcelable {
        public static final Parcelable.Creator<LDSleepRecordItem> CREATOR = new Parcelable.Creator<LDSleepRecordItem>() { // from class: com.landicorp.android.band.bean.LDSleepRecord.LDSleepRecordItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDSleepRecordItem createFromParcel(Parcel parcel) {
                return new LDSleepRecordItem(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDSleepRecordItem[] newArray(int i11) {
                return new LDSleepRecordItem[i11];
            }
        };
        private LDSleepStatus SleepStatus;
        private byte mEndHour;
        private byte mEndMinute;
        private byte mStartHour;
        private byte mStartMinute;

        public LDSleepRecordItem() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LDSleepRecordItem(Parcel parcel) {
            this.SleepStatus = (LDSleepStatus) parcel.readParcelable(LDSleepStatus.class.getClassLoader());
            this.mStartHour = parcel.readByte();
            this.mStartMinute = parcel.readByte();
            this.mEndHour = parcel.readByte();
            this.mEndMinute = parcel.readByte();
        }

        public byte getEndHour() {
            return this.mEndHour;
        }

        public byte getEndMinute() {
            return this.mEndMinute;
        }

        public LDSleepStatus getSleepStatus() {
            return this.SleepStatus;
        }

        public byte getStartHour() {
            return this.mStartHour;
        }

        public byte getStartMinute() {
            return this.mStartMinute;
        }

        public void setEndHour(byte b11) {
            this.mEndHour = b11;
        }

        public void setEndMinute(byte b11) {
            this.mEndMinute = b11;
        }

        public void setSleepStatus(LDSleepStatus lDSleepStatus) {
            this.SleepStatus = lDSleepStatus;
        }

        public void setStartHour(byte b11) {
            this.mStartHour = b11;
        }

        public void setStartMinute(byte b11) {
            this.mStartMinute = b11;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeParcelable(this.SleepStatus, i11);
            parcel.writeByte(this.mStartHour);
            parcel.writeByte(this.mStartMinute);
            parcel.writeByte(this.mEndHour);
            parcel.writeByte(this.mEndMinute);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LDSleepStatus implements Parcelable {
        SLEEP_STATUS_START(0),
        SLEEP_STATUS_LIGHT(2),
        SLEEP_STATUS_DEEP(1),
        SLEEP_STATUS_END(3),
        SLEEP_STATUS_TAKE_OFF(4);

        public static final Parcelable.Creator<LDSleepStatus> CREATOR = new Parcelable.Creator<LDSleepStatus>() { // from class: com.landicorp.android.band.bean.LDSleepRecord.LDSleepStatus.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDSleepStatus createFromParcel(Parcel parcel) {
                return LDSleepStatus.valueOf(parcel.readInt());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDSleepStatus[] newArray(int i11) {
                return new LDSleepStatus[i11];
            }
        };
        private int mValue;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public static LDSleepStatus valueOf(int i11) {
            LDSleepStatus lDSleepStatus = SLEEP_STATUS_START;
            if (i11 != 0) {
                if (i11 == 1) {
                    return SLEEP_STATUS_DEEP;
                }
                if (i11 == 2) {
                    return SLEEP_STATUS_LIGHT;
                }
                if (i11 == 3) {
                    return SLEEP_STATUS_END;
                }
                if (i11 == 4) {
                    return SLEEP_STATUS_TAKE_OFF;
                }
                if (i11 == 5) {
                    return SLEEP_STATUS_END;
                }
            }
            return lDSleepStatus;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static LDSleepStatus[] valuesCustom() {
            LDSleepStatus[] lDSleepStatusArrValuesCustom = values();
            int length = lDSleepStatusArrValuesCustom.length;
            LDSleepStatus[] lDSleepStatusArr = new LDSleepStatus[length];
            System.arraycopy(lDSleepStatusArrValuesCustom, 0, lDSleepStatusArr, 0, length);
            return lDSleepStatusArr;
        }

        public int getValue() {
            return this.mValue;
        }

        public void setValue(int i11) {
            this.mValue = i11;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.mValue);
        }

        LDSleepStatus(int i11) {
            this.mValue = i11;
        }
    }

    public LDSleepRecord() {
        this.mYear = (short) 0;
        this.mMonth = (byte) 0;
        this.mDayOfMonth = (byte) 0;
        this.mSleepRecordItems = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        return null;
    }

    public byte getDayOfMonth() {
        return this.mDayOfMonth;
    }

    public byte getMonth() {
        return this.mMonth;
    }

    public List<LDSleepRecordItem> getSleepRecordItems() {
        return this.mSleepRecordItems;
    }

    public short getYear() {
        return this.mYear;
    }

    public void setDayOfMonth(byte b11) {
        this.mDayOfMonth = b11;
    }

    public void setMonth(byte b11) {
        this.mMonth = b11;
    }

    public void setSleepRecordItems(List<LDSleepRecordItem> list) {
        this.mSleepRecordItems = list;
    }

    public void setYear(short s11) {
        this.mYear = s11;
    }

    public String toString() {
        String str = "Date:" + ((int) this.mYear) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + ((int) this.mMonth) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + ((int) this.mDayOfMonth) + "\n";
        for (LDSleepRecordItem lDSleepRecordItem : this.mSleepRecordItems) {
            str = String.valueOf(str) + ((int) lDSleepRecordItem.getStartHour()) + Constants.COLON_SEPARATOR + ((int) lDSleepRecordItem.getStartMinute()) + " ~ " + ((int) lDSleepRecordItem.getEndHour()) + Constants.COLON_SEPARATOR + ((int) lDSleepRecordItem.getEndMinute()) + "<" + lDSleepRecordItem.getSleepStatus() + ">\n";
        }
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mYear);
        parcel.writeByte(this.mMonth);
        parcel.writeByte(this.mDayOfMonth);
        parcel.writeTypedList(this.mSleepRecordItems);
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte[] bArr2 = new byte[2];
        byteBufferWrap.get(bArr2);
        short sBytesToShort = ByteUtils.bytesToShort(bArr2);
        byte b11 = byteBufferWrap.get();
        byte b12 = byteBufferWrap.get();
        byteBufferWrap.get();
        ArrayList arrayList = new ArrayList();
        LDSleepRecordItem lDSleepRecordItem = null;
        while (byteBufferWrap.hasRemaining()) {
            LDSleepRecordItem lDSleepRecordItem2 = new LDSleepRecordItem();
            byte b13 = byteBufferWrap.get();
            byte b14 = byteBufferWrap.get();
            byte b15 = byteBufferWrap.get();
            lDSleepRecordItem2.setSleepStatus(LDSleepStatus.valueOf(b13));
            lDSleepRecordItem2.setStartHour(b14);
            lDSleepRecordItem2.setStartMinute(b15);
            arrayList.add(lDSleepRecordItem2);
            if (lDSleepRecordItem != null) {
                lDSleepRecordItem.setEndHour(b14);
                lDSleepRecordItem.setEndMinute(b15);
            }
            lDSleepRecordItem = lDSleepRecordItem2;
        }
        if (arrayList.size() > 0 && lDSleepRecordItem != null) {
            lDSleepRecordItem.setEndHour((byte) 24);
            lDSleepRecordItem.setEndMinute((byte) 0);
        }
        this.mYear = sBytesToShort;
        this.mMonth = b11;
        this.mDayOfMonth = b12;
        this.mSleepRecordItems = arrayList;
    }

    public LDSleepRecord(Parcel parcel) {
        this.mYear = (short) parcel.readInt();
        this.mMonth = parcel.readByte();
        this.mDayOfMonth = parcel.readByte();
        this.mSleepRecordItems = parcel.createTypedArrayList(LDSleepRecordItem.CREATOR);
    }
}
