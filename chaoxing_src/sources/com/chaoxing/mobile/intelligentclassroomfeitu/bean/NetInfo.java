package com.chaoxing.mobile.intelligentclassroomfeitu.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NetInfo implements Parcelable {
    public static final Parcelable.Creator<NetInfo> CREATOR = new C16227a();

    /* renamed from: ip */
    private String f58073ip;
    private String netname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.bean.NetInfo$a */
    public class C16227a implements Parcelable.Creator<NetInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NetInfo createFromParcel(Parcel source) {
            return new NetInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NetInfo[] newArray(int size) {
            return new NetInfo[size];
        }
    }

    public NetInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NetInfo(Parcel in2) {
        this.f58073ip = in2.readString();
        this.netname = in2.readString();
    }

    public String getIp() {
        return this.f58073ip;
    }

    public String getNetname() {
        return this.netname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f58073ip);
        dest.writeString(this.netname);
    }
}
