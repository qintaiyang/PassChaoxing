package com.chaoxing.monitor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new C23426a();
    public int aid;
    public String cpu;
    public String did;

    /* renamed from: dm */
    public String f86699dm;

    /* renamed from: fs */
    public String f86700fs;

    /* renamed from: m */
    public String f86701m;
    public int oid;

    /* renamed from: os */
    public String f86702os;
    public int root;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.bean.DeviceInfo$a */
    public class C23426a implements Parcelable.Creator<DeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceInfo createFromParcel(Parcel source) {
            return new DeviceInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeviceInfo[] newArray(int size) {
            return new DeviceInfo[size];
        }
    }

    public DeviceInfo() {
        this.f86702os = "android";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAid() {
        return this.aid;
    }

    public String getCpu() {
        return this.cpu;
    }

    public String getDid() {
        return this.did;
    }

    public String getDm() {
        return this.f86699dm;
    }

    public String getFs() {
        return this.f86700fs;
    }

    public String getM() {
        return this.f86701m;
    }

    public int getOid() {
        return this.oid;
    }

    public String getOs() {
        return this.f86702os;
    }

    public int getRoot() {
        return this.root;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public void setDm(String dm2) {
        this.f86699dm = dm2;
    }

    public void setFs(String fs2) {
        this.f86700fs = fs2;
    }

    public void setM(String m11) {
        this.f86701m = m11;
    }

    public void setOid(int oid) {
        this.oid = oid;
    }

    public void setOs(String os2) {
        this.f86702os = os2;
    }

    public void setRoot(int root) {
        this.root = root;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f86702os);
        dest.writeString(this.cpu);
        dest.writeInt(this.root);
        dest.writeString(this.f86699dm);
        dest.writeString(this.f86701m);
        dest.writeString(this.f86700fs);
        dest.writeString(this.did);
        dest.writeInt(this.aid);
        dest.writeInt(this.oid);
    }

    public DeviceInfo(Parcel in2) {
        this.f86702os = "android";
        this.f86702os = in2.readString();
        this.cpu = in2.readString();
        this.root = in2.readInt();
        this.f86699dm = in2.readString();
        this.f86701m = in2.readString();
        this.f86700fs = in2.readString();
        this.did = in2.readString();
        this.aid = in2.readInt();
        this.oid = in2.readInt();
    }

    public void readFromParcel(Parcel source) {
        this.f86702os = source.readString();
        this.cpu = source.readString();
        this.root = source.readInt();
        this.f86699dm = source.readString();
        this.f86701m = source.readString();
        this.f86700fs = source.readString();
        this.did = source.readString();
        this.aid = source.readInt();
        this.oid = source.readInt();
    }
}
