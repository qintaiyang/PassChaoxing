package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PullLinks implements Parcelable {
    public static final Parcelable.Creator<PullLinks> CREATOR = new C7417a();
    private String flvPullUrl;
    private String originalPullUrl;
    private String rtmpPullUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.PullLinks$a */
    public class C7417a implements Parcelable.Creator<PullLinks> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PullLinks createFromParcel(Parcel in2) {
            return new PullLinks(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PullLinks[] newArray(int size) {
            return new PullLinks[size];
        }
    }

    public PullLinks() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PullLinks(Parcel in2) {
        this.flvPullUrl = in2.readString();
        this.rtmpPullUrl = in2.readString();
        this.originalPullUrl = in2.readString();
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

    public void setFlvPullUrl(String flvPullUrl) {
        this.flvPullUrl = flvPullUrl;
    }

    public void setOriginalPullUrl(String originalPullUrl) {
        this.originalPullUrl = originalPullUrl;
    }

    public void setRtmpPullUrl(String rtmpPullUrl) {
        this.rtmpPullUrl = rtmpPullUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.flvPullUrl);
        dest.writeString(this.rtmpPullUrl);
        dest.writeString(this.originalPullUrl);
    }
}
