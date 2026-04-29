package com.chaoxing.xingyun.apm.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DevData implements Parcelable {
    public static final Parcelable.Creator<DevData> CREATOR = new C25184a();
    private int aid;
    private String did;

    /* renamed from: dm */
    private String f95635dm;
    private int isRoot;

    /* renamed from: os */
    private String f95636os;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.bean.DevData$a */
    public class C25184a implements Parcelable.Creator<DevData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DevData createFromParcel(Parcel in2) {
            return new DevData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DevData[] newArray(int size) {
            return new DevData[size];
        }
    }

    public DevData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DevData(Parcel in2) {
        this.did = in2.readString();
        this.aid = in2.readInt();
        this.f95636os = in2.readString();
        this.f95635dm = in2.readString();
        this.isRoot = in2.readInt();
    }

    public int getAid() {
        return this.aid;
    }

    public String getDid() {
        return this.did;
    }

    public String getDm() {
        return this.f95635dm;
    }

    public int getIsRoot() {
        return this.isRoot;
    }

    public String getOs() {
        return this.f95636os;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public void setDm(String dm2) {
        this.f95635dm = dm2;
    }

    public void setIsRoot(int isRoot) {
        this.isRoot = isRoot;
    }

    public void setOs(String os2) {
        this.f95636os = os2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.did);
        dest.writeInt(this.aid);
        dest.writeString(this.f95636os);
        dest.writeString(this.f95635dm);
        dest.writeInt(this.isRoot);
    }
}
