package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomeConfig implements Parcelable {
    public static final Parcelable.Creator<HomeConfig> CREATOR = new C24086a();
    private int canDel;
    private String displayname;
    private String dwcode;
    private int dwtype;
    private int hometype;

    /* renamed from: id */
    private int f90666id;
    private int isshowcode;
    private int rid;
    private int sort;
    private String weburl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.HomeConfig$a */
    public class C24086a implements Parcelable.Creator<HomeConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HomeConfig createFromParcel(Parcel parcel) {
            return new HomeConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public HomeConfig[] newArray(int i11) {
            return new HomeConfig[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCanDel() {
        return this.canDel;
    }

    public String getDisplayname() {
        return this.displayname;
    }

    public String getDwcode() {
        return this.dwcode;
    }

    public int getDwtype() {
        return this.dwtype;
    }

    public int getHometype() {
        return this.hometype;
    }

    public int getId() {
        return this.f90666id;
    }

    public int getIsshowcode() {
        return this.isshowcode;
    }

    public int getRid() {
        return this.rid;
    }

    public int getSort() {
        return this.sort;
    }

    public String getWeburl() {
        return this.weburl;
    }

    public void setCanDel(int i11) {
        this.canDel = i11;
    }

    public void setDisplayname(String str) {
        this.displayname = str;
    }

    public void setDwcode(String str) {
        this.dwcode = str;
    }

    public void setDwtype(int i11) {
        this.dwtype = i11;
    }

    public void setHometype(int i11) {
        this.hometype = i11;
    }

    public void setId(int i11) {
        this.f90666id = i11;
    }

    public void setIsshowcode(int i11) {
        this.isshowcode = i11;
    }

    public void setRid(int i11) {
        this.rid = i11;
    }

    public void setSort(int i11) {
        this.sort = i11;
    }

    public void setWeburl(String str) {
        this.weburl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.dwcode);
        parcel.writeInt(this.canDel);
        parcel.writeInt(this.dwtype);
        parcel.writeString(this.weburl);
        parcel.writeInt(this.isshowcode);
        parcel.writeString(this.displayname);
        parcel.writeInt(this.hometype);
        parcel.writeInt(this.f90666id);
        parcel.writeInt(this.sort);
        parcel.writeInt(this.rid);
    }

    public HomeConfig(Parcel parcel) {
        this.dwcode = parcel.readString();
        this.canDel = parcel.readInt();
        this.dwtype = parcel.readInt();
        this.weburl = parcel.readString();
        this.isshowcode = parcel.readInt();
        this.displayname = parcel.readString();
        this.hometype = parcel.readInt();
        this.f90666id = parcel.readInt();
        this.sort = parcel.readInt();
        this.rid = parcel.readInt();
    }
}
