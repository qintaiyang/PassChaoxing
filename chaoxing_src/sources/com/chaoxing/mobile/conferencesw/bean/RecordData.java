package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RecordData implements Parcelable {
    public static final Parcelable.Creator<RecordData> CREATOR = new C11267a();
    public String localPathPrefix;
    public String recoding_id;
    public String recordPuid;
    public int recordStatus;
    public String resourceId;
    public String sid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.RecordData$a */
    public class C11267a implements Parcelable.Creator<RecordData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecordData createFromParcel(Parcel in2) {
            return new RecordData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecordData[] newArray(int size) {
            return new RecordData[size];
        }
    }

    public RecordData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecordData(Parcel in2) {
        this.resourceId = in2.readString();
        this.recordPuid = in2.readString();
        this.sid = in2.readString();
        this.localPathPrefix = in2.readString();
        this.recordStatus = in2.readInt();
        this.recoding_id = in2.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.resourceId);
        dest.writeString(this.recordPuid);
        dest.writeString(this.sid);
        dest.writeString(this.localPathPrefix);
        dest.writeInt(this.recordStatus);
        dest.writeString(this.recoding_id);
    }
}
