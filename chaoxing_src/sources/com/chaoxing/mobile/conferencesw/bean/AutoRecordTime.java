package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AutoRecordTime implements Parcelable {
    public static final Parcelable.Creator<AutoRecordTime> CREATOR = new C11245a();
    public long autoRecordEndTime;
    public long autoRecordStartTime;
    public int autoRecordType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.AutoRecordTime$a */
    public class C11245a implements Parcelable.Creator<AutoRecordTime> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AutoRecordTime createFromParcel(Parcel in2) {
            return new AutoRecordTime(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AutoRecordTime[] newArray(int size) {
            return new AutoRecordTime[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.autoRecordStartTime);
        dest.writeLong(this.autoRecordEndTime);
        dest.writeInt(this.autoRecordType);
    }

    public AutoRecordTime(Parcel in2) {
        this.autoRecordStartTime = in2.readLong();
        this.autoRecordEndTime = in2.readLong();
        this.autoRecordType = in2.readInt();
    }
}
