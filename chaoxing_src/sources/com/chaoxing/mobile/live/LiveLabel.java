package com.chaoxing.mobile.live;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LiveLabel implements Parcelable {
    public static final Parcelable.Creator<LiveLabel> CREATOR = new C16473a();
    private String labelName;
    private String labelUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveLabel$a */
    public class C16473a implements Parcelable.Creator<LiveLabel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveLabel createFromParcel(Parcel in2) {
            return new LiveLabel(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveLabel[] newArray(int size) {
            return new LiveLabel[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getLabelName() {
        return this.labelName;
    }

    public String getLabelUrl() {
        return this.labelUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.labelName);
        dest.writeString(this.labelUrl);
    }

    public LiveLabel(Parcel in2) {
        this.labelName = in2.readString();
        this.labelUrl = in2.readString();
    }
}
