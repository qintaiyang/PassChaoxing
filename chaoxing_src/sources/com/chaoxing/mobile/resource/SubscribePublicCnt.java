package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubscribePublicCnt implements Parcelable {
    public static final Parcelable.Creator<SubscribePublicCnt> CREATOR = new C21062a();
    private int cnt;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubscribePublicCnt$a */
    public class C21062a implements Parcelable.Creator<SubscribePublicCnt> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubscribePublicCnt createFromParcel(Parcel source) {
            return new SubscribePublicCnt(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubscribePublicCnt[] newArray(int size) {
            return new SubscribePublicCnt[size];
        }
    }

    public SubscribePublicCnt() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubscribePublicCnt(Parcel in2) {
        this.cnt = in2.readInt();
        this.puid = in2.readString();
    }

    public int getCnt() {
        return this.cnt;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setCnt(int cnt) {
        this.cnt = cnt;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cnt);
        dest.writeString(this.puid);
    }
}
