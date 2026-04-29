package com.chaoxing.mobile.study.home.invitecode;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCode implements Parcelable {
    public static final Parcelable.Creator<InviteCode> CREATOR = new C22138a();
    private int canDel;
    private String displayname;
    private String dwcode;
    private int dwtype;
    private long fid;
    private int hometype;

    /* renamed from: id */
    private int f81630id;
    private int isActive;
    public transient boolean isExistCode;
    private int isshowcode;
    private int sort;
    private int source;
    private int toolbarMode;
    private String weburl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCode$a */
    public class C22138a implements Parcelable.Creator<InviteCode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteCode createFromParcel(Parcel in2) {
            return new InviteCode(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InviteCode[] newArray(int size) {
            return new InviteCode[size];
        }
    }

    public InviteCode() {
        this.fid = -1L;
        this.isExistCode = true;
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

    public long getFid() {
        return this.fid;
    }

    public int getHometype() {
        return this.hometype;
    }

    public int getId() {
        return this.f81630id;
    }

    public int getIsActive() {
        return this.isActive;
    }

    public int getIsshowcode() {
        return this.isshowcode;
    }

    public int getSort() {
        return this.sort;
    }

    public int getSource() {
        return this.source;
    }

    public int getToolbarMode() {
        return this.toolbarMode;
    }

    public String getWeburl() {
        return this.weburl;
    }

    public void setCanDel(int canDel) {
        this.canDel = canDel;
    }

    public void setDisplayname(String displayname) {
        this.displayname = displayname;
    }

    public void setDwcode(String dwcode) {
        this.dwcode = dwcode;
    }

    public void setDwtype(int dwtype) {
        this.dwtype = dwtype;
    }

    public void setFid(long fid) {
        this.fid = fid;
    }

    public void setHometype(int hometype) {
        this.hometype = hometype;
    }

    public void setId(int id2) {
        this.f81630id = id2;
    }

    public void setIsActive(int isActive) {
        this.isActive = isActive;
    }

    public void setIsshowcode(int isshowcode) {
        this.isshowcode = isshowcode;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setSource(int source) {
        this.source = source;
    }

    public void setToolbarMode(int toolbarMode) {
        this.toolbarMode = toolbarMode;
    }

    public void setWeburl(String weburl) {
        this.weburl = weburl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.canDel);
        dest.writeString(this.displayname);
        dest.writeString(this.dwcode);
        dest.writeInt(this.dwtype);
        dest.writeInt(this.hometype);
        dest.writeInt(this.f81630id);
        dest.writeInt(this.isActive);
        dest.writeInt(this.isshowcode);
        dest.writeInt(this.sort);
        dest.writeString(this.weburl);
        dest.writeInt(this.toolbarMode);
        dest.writeLong(this.fid);
        dest.writeInt(this.source);
    }

    public InviteCode(Parcel in2) {
        this.fid = -1L;
        this.isExistCode = true;
        this.canDel = in2.readInt();
        this.displayname = in2.readString();
        this.dwcode = in2.readString();
        this.dwtype = in2.readInt();
        this.hometype = in2.readInt();
        this.f81630id = in2.readInt();
        this.isActive = in2.readInt();
        this.isshowcode = in2.readInt();
        this.sort = in2.readInt();
        this.weburl = in2.readString();
        this.toolbarMode = in2.readInt();
        this.fid = in2.readLong();
        this.source = in2.readInt();
    }
}
