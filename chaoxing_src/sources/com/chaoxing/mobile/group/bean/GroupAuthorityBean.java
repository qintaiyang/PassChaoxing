package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupAuthorityBean implements Parcelable {
    public static final Parcelable.Creator<GroupAuthorityBean> CREATOR = new C13689a();
    private String authority;
    private String bbsid;

    /* renamed from: id */
    private int f46917id;
    private long insertTime;
    private int puid;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.GroupAuthorityBean$a */
    public class C13689a implements Parcelable.Creator<GroupAuthorityBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupAuthorityBean createFromParcel(Parcel source) {
            return new GroupAuthorityBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupAuthorityBean[] newArray(int size) {
            return new GroupAuthorityBean[size];
        }
    }

    public GroupAuthorityBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupAuthorityBean(Parcel in2) {
        this.authority = in2.readString();
        this.bbsid = in2.readString();
        this.f46917id = in2.readInt();
        this.insertTime = in2.readLong();
        this.puid = in2.readInt();
        this.updateTime = in2.readLong();
    }

    public String getAuthority() {
        return this.authority;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public int getId() {
        return this.f46917id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getPuid() {
        return this.puid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setAuthority(String authority) {
        this.authority = authority;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setId(int id2) {
        this.f46917id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPuid(int puid) {
        this.puid = puid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.authority);
        dest.writeString(this.bbsid);
        dest.writeInt(this.f46917id);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.puid);
        dest.writeLong(this.updateTime);
    }

    public void readFromParcel(Parcel source) {
        this.authority = source.readString();
        this.bbsid = source.readString();
        this.f46917id = source.readInt();
        this.insertTime = source.readLong();
        this.puid = source.readInt();
        this.updateTime = source.readLong();
    }
}
