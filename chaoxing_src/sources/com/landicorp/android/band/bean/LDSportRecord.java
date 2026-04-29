package com.landicorp.android.band.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import com.landicorp.android.band.utils.ByteUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSportRecord implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDSportRecord> CREATOR = new Parcelable.Creator<LDSportRecord>() { // from class: com.landicorp.android.band.bean.LDSportRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDSportRecord createFromParcel(Parcel parcel) {
            return new LDSportRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDSportRecord[] newArray(int i11) {
            return new LDSportRecord[i11];
        }
    };
    private final String TAG = getClass().getSimpleName();
    private int calorie;
    private int distance;
    private byte mDayOfMonth;
    private byte mMonth;
    private List<LDSportRecordItem> mSportRecordItems;
    private short mYear;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LDSportRecordItem implements LDTransferProtocol, Parcelable {
        public static final Parcelable.Creator<LDSportRecordItem> CREATOR = new Parcelable.Creator<LDSportRecordItem>() { // from class: com.landicorp.android.band.bean.LDSportRecord.LDSportRecordItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDSportRecordItem createFromParcel(Parcel parcel) {
                return new LDSportRecordItem(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDSportRecordItem[] newArray(int i11) {
                return new LDSportRecordItem[i11];
            }
        };
        private byte mEndHour;
        private byte mEndMinute;
        private byte mStartHour;
        private byte mStartMinute;
        private int mStep;
        private LDSportStateEnum state;

        public LDSportRecordItem() {
            this.mStep = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
        public byte[] toLandiBytes() {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
            byteBufferAllocate.put((byte) (this.mStep & 255));
            byteBufferAllocate.put((byte) ((this.mStep << 8) & 255));
            return byteBufferAllocate.array();
        }

        public byte getEndHour() {
            return this.mEndHour;
        }

        public byte getEndMinute() {
            return this.mEndMinute;
        }

        public byte getStartHour() {
            return this.mStartHour;
        }

        public byte getStartMinute() {
            return this.mStartMinute;
        }

        public LDSportStateEnum getState() {
            return this.state;
        }

        public int getSteps() {
            return this.mStep;
        }

        public void setEndHour(byte b11) {
            this.mEndHour = b11;
        }

        public void setEndMinute(byte b11) {
            this.mEndMinute = b11;
        }

        public void setStartHour(byte b11) {
            this.mStartHour = b11;
        }

        public void setStartMinute(byte b11) {
            this.mStartMinute = b11;
        }

        public void setState(LDSportStateEnum lDSportStateEnum) {
            this.state = lDSportStateEnum;
        }

        public void setSteps(int i11) {
            this.mStep = i11;
            if (i11 > 600) {
                this.state = LDSportStateEnum.RUN;
            } else {
                this.state = LDSportStateEnum.WALK;
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.mStep);
            parcel.writeByte(this.mStartHour);
            parcel.writeByte(this.mStartMinute);
            parcel.writeByte(this.mEndHour);
            parcel.writeByte(this.mEndMinute);
            parcel.writeInt(this.state.value);
        }

        public LDSportRecordItem(Parcel parcel) {
            this.mStep = parcel.readInt();
            this.mStartHour = parcel.readByte();
            this.mStartMinute = parcel.readByte();
            this.mEndHour = parcel.readByte();
            this.mEndMinute = parcel.readByte();
            this.state = LDSportStateEnum.fromValue(parcel.readByte());
        }

        @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
        public void generateFromLandiBytes(byte[] bArr) throws Exception {
            byte[] bArr2 = new byte[2];
            ByteBuffer.wrap(bArr).get(bArr2);
            byte b11 = bArr2[0];
            int i11 = (bArr2[1] & 255) | ((b11 & Byte.MAX_VALUE) << 8);
            this.mStep = i11;
            if (i11 <= 600 && (b11 & 128) != 128) {
                this.state = LDSportStateEnum.WALK;
            } else {
                this.state = LDSportStateEnum.RUN;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LDSportStateEnum {
        WALK(0),
        RUN(1);

        private int value;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static LDSportStateEnum[] valuesCustom() {
            LDSportStateEnum[] lDSportStateEnumArrValuesCustom = values();
            int length = lDSportStateEnumArrValuesCustom.length;
            LDSportStateEnum[] lDSportStateEnumArr = new LDSportStateEnum[length];
            System.arraycopy(lDSportStateEnumArrValuesCustom, 0, lDSportStateEnumArr, 0, length);
            return lDSportStateEnumArr;
        }

        public int value() {
            return this.value;
        }

        LDSportStateEnum(int i11) {
            this.value = i11;
        }

        public static LDSportStateEnum fromValue(int i11) {
            for (LDSportStateEnum lDSportStateEnum : valuesCustom()) {
                if (i11 == lDSportStateEnum.value) {
                    return lDSportStateEnum;
                }
            }
            throw new IllegalArgumentException();
        }
    }

    public LDSportRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    @SuppressLint({"NewApi"})
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap;
        if (bArr == null) {
            return;
        }
        if (bArr.length == 580) {
            byteBufferWrap = ByteBuffer.wrap(bArr);
        } else {
            if (bArr.length != 588) {
                return;
            }
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(Arrays.copyOfRange(bArr, 0, 580));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.put(bArr, 580, 4);
            this.distance = ByteUtils.bytesToInt(byteBufferAllocate.array());
            byteBufferAllocate.clear();
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.put(bArr, 584, 4);
            this.calorie = ByteUtils.bytesToInt(byteBufferAllocate2.array());
            byteBufferAllocate2.clear();
            byteBufferWrap = byteBufferWrap2;
        }
        byte[] bArr2 = new byte[2];
        byteBufferWrap.get(bArr2);
        short sBytesToShort = ByteUtils.bytesToShort(bArr2);
        byte b11 = byteBufferWrap.get();
        byte b12 = byteBufferWrap.get();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (byteBufferWrap.hasRemaining()) {
            byte[] bArr3 = new byte[2];
            byteBufferWrap.get(bArr3);
            int i12 = ((bArr3[0] & Byte.MAX_VALUE) << 8) | (bArr3[1] & 255);
            if (i12 > 0) {
                LDSportRecordItem lDSportRecordItem = new LDSportRecordItem();
                lDSportRecordItem.setSteps(i12);
                if ((bArr3[0] & 128) == 128) {
                    lDSportRecordItem.setState(LDSportStateEnum.RUN);
                }
                lDSportRecordItem.setStartHour((byte) (i11 / 60));
                lDSportRecordItem.setStartMinute((byte) (i11 % 60));
                int i13 = i11 + 5;
                lDSportRecordItem.setEndHour((byte) (i13 / 60));
                lDSportRecordItem.setEndMinute((byte) (i13 % 60));
                arrayList.add(lDSportRecordItem);
            }
            i11 += 5;
        }
        this.mYear = sBytesToShort;
        this.mMonth = b11;
        this.mDayOfMonth = b12;
        this.mSportRecordItems = arrayList;
    }

    public int getCalorie() {
        return this.calorie;
    }

    public byte getDayOfMonth() {
        return this.mDayOfMonth;
    }

    public int getDistance() {
        return this.distance;
    }

    public byte getMonth() {
        return this.mMonth;
    }

    public List<LDSportRecordItem> getSportRecordItems() {
        return this.mSportRecordItems;
    }

    public short getYear() {
        return this.mYear;
    }

    public void setCalorie(int i11) {
        this.calorie = i11;
    }

    public void setDayOfMonth(byte b11) {
        this.mDayOfMonth = b11;
    }

    public void setDistance(int i11) {
        this.distance = i11;
    }

    public void setMonth(byte b11) {
        this.mMonth = b11;
    }

    public void setSportRecordItems(List<LDSportRecordItem> list) {
        this.mSportRecordItems = list;
    }

    public void setYear(short s11) {
        this.mYear = s11;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.mSportRecordItems.size() * 2) + 4);
        byte[] bArr = new byte[2];
        byteBufferAllocate.put(bArr);
        this.mYear = ByteUtils.bytesToShort(bArr);
        byteBufferAllocate.put(this.mMonth);
        byteBufferAllocate.put(this.mDayOfMonth);
        Iterator<LDSportRecordItem> it = this.mSportRecordItems.iterator();
        while (it.hasNext()) {
            byteBufferAllocate.put(it.next().toLandiBytes());
        }
        return byteBufferAllocate.array();
    }

    public String toString() {
        String str = String.valueOf(String.valueOf("Date:" + ((int) this.mYear) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + ((int) this.mMonth) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + ((int) this.mDayOfMonth) + "\n") + "Calorie = " + this.calorie + "\n") + "distance = " + this.distance + "\n";
        for (LDSportRecordItem lDSportRecordItem : this.mSportRecordItems) {
            str = String.valueOf(str) + ((int) lDSportRecordItem.getStartHour()) + Constants.COLON_SEPARATOR + ((int) lDSportRecordItem.getStartMinute()) + " ~ " + ((int) lDSportRecordItem.getEndHour()) + Constants.COLON_SEPARATOR + ((int) lDSportRecordItem.getEndMinute()) + "<" + lDSportRecordItem.getState() + "=" + lDSportRecordItem.getSteps() + ">\n";
        }
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mYear);
        parcel.writeByte(this.mMonth);
        parcel.writeByte(this.mDayOfMonth);
        parcel.writeInt(this.distance);
        parcel.writeInt(this.calorie);
        parcel.writeTypedList(this.mSportRecordItems);
    }

    public LDSportRecord(Parcel parcel) {
        this.mYear = (short) parcel.readInt();
        this.mMonth = parcel.readByte();
        this.mDayOfMonth = parcel.readByte();
        this.distance = parcel.readInt();
        this.calorie = parcel.readInt();
        this.mSportRecordItems = parcel.createTypedArrayList(LDSportRecordItem.CREATOR);
    }
}
