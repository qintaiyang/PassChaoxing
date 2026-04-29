package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MeetRecordData implements Parcelable {
    public static final Parcelable.Creator<MeetRecordData> CREATOR = new C11261a();
    public String idStr;
    public RecordData mRecordData;
    public long meetId;
    public String recordData;
    public int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.MeetRecordData$a */
    public class C11261a implements Parcelable.Creator<MeetRecordData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MeetRecordData createFromParcel(Parcel in2) {
            return new MeetRecordData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MeetRecordData[] newArray(int size) {
            return new MeetRecordData[size];
        }
    }

    public MeetRecordData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MeetRecordData(Parcel in2) {
        this.meetId = in2.readLong();
        this.status = in2.readInt();
        this.idStr = in2.readString();
        this.recordData = in2.readString();
        this.mRecordData = (RecordData) in2.readParcelable(RecordData.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.meetId);
        dest.writeInt(this.status);
        dest.writeString(this.idStr);
        dest.writeString(this.recordData);
        dest.writeParcelable(this.mRecordData, flags);
    }
}
