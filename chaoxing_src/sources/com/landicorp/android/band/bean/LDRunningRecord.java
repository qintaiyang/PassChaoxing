package com.landicorp.android.band.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.utils.ByteUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"NewApi"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDRunningRecord implements Parcelable {
    public static final Parcelable.Creator<LDRunningRecord> CREATOR = new Parcelable.Creator<LDRunningRecord>() { // from class: com.landicorp.android.band.bean.LDRunningRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDRunningRecord createFromParcel(Parcel parcel) {
            return new LDRunningRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDRunningRecord[] newArray(int i11) {
            return new LDRunningRecord[i11];
        }
    };
    private int count;
    private String date;
    private String endTime;
    private List<RunningRecordItem> items;
    private int pace;
    private String startTime;
    private double totalCalorie;
    private double totalDistance;
    private double totalWalkCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RunningRecordItem implements Parcelable {
        public static final Parcelable.Creator<RunningRecordItem> CREATOR = new Parcelable.Creator<RunningRecordItem>() { // from class: com.landicorp.android.band.bean.LDRunningRecord.RunningRecordItem.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public RunningRecordItem createFromParcel(Parcel parcel) {
                return new RunningRecordItem(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public RunningRecordItem[] newArray(int i11) {
                return new RunningRecordItem[i11];
            }
        };
        private int heartrate;
        private int timeoffset;

        public RunningRecordItem(Parcel parcel) {
            this.timeoffset = parcel.readInt();
            this.heartrate = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getHeartrate() {
            return this.heartrate;
        }

        public int getTimeoffset() {
            return this.timeoffset;
        }

        public void setHeartrate(int i11) {
            this.heartrate = i11;
        }

        public void setTimeoffset(int i11) {
            this.timeoffset = i11;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.timeoffset);
            parcel.writeInt(this.heartrate);
        }

        public RunningRecordItem() {
        }
    }

    public LDRunningRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDRunningRecord(Parcel parcel) {
        this.date = parcel.readString();
        this.startTime = parcel.readString();
        this.endTime = parcel.readString();
        this.totalDistance = parcel.readDouble();
        this.totalWalkCount = parcel.readDouble();
        this.totalCalorie = parcel.readDouble();
        this.pace = parcel.readInt();
        this.count = parcel.readInt();
        this.items = parcel.createTypedArrayList(RunningRecordItem.CREATOR);
    }

    private static LDRunningRecord parseRecordFromBytes(byte[] bArr) {
        LDRunningRecord lDRunningRecord = new LDRunningRecord();
        if (bArr != null && bArr.length == 1000) {
            lDRunningRecord.date = ByteUtils.byteArray2HexString(Arrays.copyOfRange(bArr, 0, 3));
            lDRunningRecord.startTime = ByteUtils.byteArray2HexString(Arrays.copyOfRange(bArr, 3, 6));
            lDRunningRecord.endTime = ByteUtils.byteArray2HexString(Arrays.copyOfRange(bArr, 6, 9));
            lDRunningRecord.totalDistance = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 9, 13));
            lDRunningRecord.totalWalkCount = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 13, 17));
            lDRunningRecord.totalCalorie = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 17, 21));
            lDRunningRecord.pace = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 21, 23));
            int iBytesToInt = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 23, 25));
            lDRunningRecord.count = iBytesToInt;
            lDRunningRecord.items = parseRunningRecordItemList(Arrays.copyOfRange(bArr, 25, (iBytesToInt * 3) + 25));
        }
        return lDRunningRecord;
    }

    public static ArrayList<LDRunningRecord> parseRecordList(byte[] bArr) {
        ArrayList<LDRunningRecord> arrayList = new ArrayList<>();
        if (bArr != null && bArr.length >= 1000) {
            int length = bArr.length / 1000;
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 1000;
                arrayList.add(parseRecordFromBytes(Arrays.copyOfRange(bArr, i12, i12 + 1000)));
            }
        }
        return arrayList;
    }

    private static RunningRecordItem parseRunningItemFromByte(byte[] bArr) {
        if (bArr == null || bArr.length != 3) {
            return null;
        }
        RunningRecordItem runningRecordItem = new RunningRecordItem();
        int iBytesToInt = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 0, 2));
        int iBytesToInt2 = com.landicorp.android.band.utils.ByteUtils.bytesToInt(Arrays.copyOfRange(bArr, 2, 3));
        runningRecordItem.setTimeoffset(iBytesToInt);
        runningRecordItem.setHeartrate(iBytesToInt2);
        return runningRecordItem;
    }

    private static ArrayList<RunningRecordItem> parseRunningRecordItemList(byte[] bArr) {
        ArrayList<RunningRecordItem> arrayList = new ArrayList<>();
        if (bArr != null && bArr.length >= 3) {
            int length = bArr.length / 3;
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = i11 * 3;
                RunningRecordItem runningItemFromByte = parseRunningItemFromByte(Arrays.copyOfRange(bArr, i12, i12 + 3));
                if (runningItemFromByte != null) {
                    arrayList.add(runningItemFromByte);
                }
            }
        }
        return arrayList;
    }

    public int getCount() {
        return this.count;
    }

    public String getDate() {
        return this.date;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public List<RunningRecordItem> getItems() {
        return this.items;
    }

    public int getPace() {
        return this.pace;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public double getTotalCalorie() {
        return this.totalCalorie;
    }

    public double getTotalDistance() {
        return this.totalDistance;
    }

    public double getTotalWalkCount() {
        return this.totalWalkCount;
    }

    public void setCount(int i11) {
        this.count = i11;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public void setItems(List<RunningRecordItem> list) {
        this.items = list;
    }

    public void setPace(int i11) {
        this.pace = i11;
    }

    public void setStartTime(String str) {
        this.startTime = str;
    }

    public void setTotalCalorie(double d11) {
        this.totalCalorie = d11;
    }

    public void setTotalDistance(double d11) {
        this.totalDistance = d11;
    }

    public void setTotalWalkCount(double d11) {
        this.totalWalkCount = d11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.date);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeDouble(this.totalDistance);
        parcel.writeDouble(this.totalWalkCount);
        parcel.writeDouble(this.totalCalorie);
        parcel.writeInt(this.pace);
        parcel.writeInt(this.count);
        parcel.writeTypedList(this.items);
    }
}
