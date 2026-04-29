package com.chaoxing.mobile.settings;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Ping implements Parcelable {
    public static final Parcelable.Creator<Ping> CREATOR = new C21928a();
    private String delay;
    private String host;

    /* renamed from: ip */
    private String f80957ip;
    private String lost;
    private String realHost;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.Ping$a */
    public class C21928a implements Parcelable.Creator<Ping> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Ping createFromParcel(Parcel source) {
            return new Ping(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Ping[] newArray(int size) {
            return new Ping[size];
        }
    }

    public Ping() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Ping(Parcel in2) {
        this.realHost = in2.readString();
        this.host = in2.readString();
        this.f80957ip = in2.readString();
        this.delay = in2.readString();
        this.lost = in2.readString();
    }

    public String getDelay() {
        return this.delay;
    }

    public String getHost() {
        return this.host;
    }

    public String getIp() {
        return this.f80957ip;
    }

    public String getLost() {
        return this.lost;
    }

    public String getRealHost() {
        return this.realHost;
    }

    public void setDelay(String delay) {
        this.delay = delay;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setIp(String ip2) {
        this.f80957ip = ip2;
    }

    public void setLost(String lost) {
        this.lost = lost;
    }

    public void setRealHost(String realHost) {
        this.realHost = realHost;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.realHost);
        dest.writeString(this.host);
        dest.writeString(this.f80957ip);
        dest.writeString(this.delay);
        dest.writeString(this.lost);
    }
}
