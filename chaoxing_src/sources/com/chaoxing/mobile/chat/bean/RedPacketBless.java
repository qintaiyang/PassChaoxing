package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RedPacketBless implements Parcelable {
    public static final Parcelable.Creator<RedPacketBless> CREATOR = new C8604a();
    private String bless;
    private String prizeBless;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.RedPacketBless$a */
    public class C8604a implements Parcelable.Creator<RedPacketBless> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RedPacketBless createFromParcel(Parcel source) {
            return new RedPacketBless(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RedPacketBless[] newArray(int size) {
            return new RedPacketBless[size];
        }
    }

    public RedPacketBless() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RedPacketBless(Parcel in2) {
        this.bless = in2.readString();
        this.prizeBless = in2.readString();
    }

    public String getBless() {
        return this.bless;
    }

    public String getPrizeBless() {
        return this.prizeBless;
    }

    public void setBless(String bless) {
        this.bless = bless;
    }

    public void setPrizeBless(String prizeBless) {
        this.prizeBless = prizeBless;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bless);
        dest.writeString(this.prizeBless);
    }
}
