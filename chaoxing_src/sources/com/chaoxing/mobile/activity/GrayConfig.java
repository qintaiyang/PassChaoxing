package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
class GrayConfig implements Parcelable {
    public static final Parcelable.Creator<GrayConfig> CREATOR = new C8217a();
    private String graySer;
    private String grayVer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.GrayConfig$a */
    public class C8217a implements Parcelable.Creator<GrayConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GrayConfig createFromParcel(Parcel in2) {
            return new GrayConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GrayConfig[] newArray(int size) {
            return new GrayConfig[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getGraySer() {
        return this.graySer;
    }

    public String getGrayVer() {
        return this.grayVer;
    }

    public void setGraySer(String graySer) {
        this.graySer = graySer;
    }

    public void setGrayVer(String grayVer) {
        this.grayVer = grayVer;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.graySer);
        dest.writeString(this.grayVer);
    }

    public GrayConfig(Parcel in2) {
        this.graySer = in2.readString();
        this.grayVer = in2.readString();
    }
}
