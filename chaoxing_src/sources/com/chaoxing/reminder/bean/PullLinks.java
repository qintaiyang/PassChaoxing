package com.chaoxing.reminder.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PullLinks implements Parcelable {
    public static final Parcelable.Creator<PullLinks> CREATOR = new C23970a();
    private String flvPullUrl;
    private String originalPullUrl;
    private String rtmpPullUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reminder.bean.PullLinks$a */
    public class C23970a implements Parcelable.Creator<PullLinks> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PullLinks createFromParcel(Parcel parcel) {
            return new PullLinks(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PullLinks[] newArray(int i11) {
            return new PullLinks[i11];
        }
    }

    public PullLinks() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PullLinks(Parcel parcel) {
        this.flvPullUrl = parcel.readString();
        this.rtmpPullUrl = parcel.readString();
        this.originalPullUrl = parcel.readString();
    }

    public String getFlvPullUrl() {
        return this.flvPullUrl;
    }

    public String getOriginalPullUrl() {
        return this.originalPullUrl;
    }

    public String getRtmpPullUrl() {
        return this.rtmpPullUrl;
    }

    public void setFlvPullUrl(String str) {
        this.flvPullUrl = str;
    }

    public void setOriginalPullUrl(String str) {
        this.originalPullUrl = str;
    }

    public void setRtmpPullUrl(String str) {
        this.rtmpPullUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.flvPullUrl);
        parcel.writeString(this.rtmpPullUrl);
        parcel.writeString(this.originalPullUrl);
    }
}
