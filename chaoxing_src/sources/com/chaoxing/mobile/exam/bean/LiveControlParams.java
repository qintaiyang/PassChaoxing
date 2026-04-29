package com.chaoxing.mobile.exam.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LiveControlParams implements Parcelable {
    public static final Parcelable.Creator<LiveControlParams> CREATOR = new C12157a();
    private LiveFunConfig funConfig;
    private String liveId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.bean.LiveControlParams$a */
    public class C12157a implements Parcelable.Creator<LiveControlParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveControlParams createFromParcel(Parcel source) {
            return new LiveControlParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveControlParams[] newArray(int size) {
            return new LiveControlParams[size];
        }
    }

    public LiveControlParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveControlParams(Parcel in2) {
        this.liveId = in2.readString();
        this.funConfig = (LiveFunConfig) in2.readParcelable(LiveFunConfig.class.getClassLoader());
    }

    public LiveFunConfig getFunConfig() {
        return this.funConfig;
    }

    public String getLiveId() {
        return this.liveId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.liveId);
        dest.writeParcelable(this.funConfig, flags);
    }
}
