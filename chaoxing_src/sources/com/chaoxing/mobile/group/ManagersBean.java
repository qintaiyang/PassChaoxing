package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ManagersBean implements Parcelable {
    public static final Parcelable.Creator<ManagersBean> CREATOR = new C13548a();
    private int manager;
    private String personName;
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ManagersBean$a */
    public class C13548a implements Parcelable.Creator<ManagersBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ManagersBean createFromParcel(Parcel source) {
            return new ManagersBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ManagersBean[] newArray(int size) {
            return new ManagersBean[size];
        }
    }

    public ManagersBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ManagersBean(Parcel in2) {
        this.personName = in2.readString();
        this.puid = in2.readString();
        this.manager = in2.readInt();
    }

    public int getManager() {
        return this.manager;
    }

    public String getPersonName() {
        return this.personName;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setManager(int manager) {
        this.manager = manager;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.personName);
        dest.writeString(this.puid);
        dest.writeInt(this.manager);
    }

    public void readFromParcel(Parcel source) {
        this.personName = source.readString();
        this.puid = source.readString();
        this.manager = source.readInt();
    }
}
