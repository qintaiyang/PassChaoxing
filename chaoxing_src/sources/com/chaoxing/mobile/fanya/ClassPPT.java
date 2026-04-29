package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassPPT implements Parcelable {
    public static final Parcelable.Creator<ClassPPT> CREATOR = new C12228a();
    private long aid;
    private int childFileNum;
    private int childFolderNum;
    private String extraInfo;
    private String logo;
    private long paid;
    private int shareType;
    private double sort;
    private String subtitle;
    private String title;
    private String tjTitle;
    public int topsign;
    private int type;
    private String typeTitle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ClassPPT$a */
    public class C12228a implements Parcelable.Creator<ClassPPT> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassPPT createFromParcel(Parcel source) {
            return new ClassPPT(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassPPT[] newArray(int size) {
            return new ClassPPT[size];
        }
    }

    public ClassPPT() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassPPT(Parcel in2) {
        this.tjTitle = in2.readString();
        this.logo = in2.readString();
        this.sort = in2.readDouble();
        this.typeTitle = in2.readString();
        this.title = in2.readString();
        this.type = in2.readInt();
        this.aid = in2.readLong();
        this.extraInfo = in2.readString();
        this.subtitle = in2.readString();
        this.shareType = in2.readInt();
        this.childFolderNum = in2.readInt();
        this.childFileNum = in2.readInt();
        this.paid = in2.readLong();
        this.topsign = in2.readInt();
    }

    public long getAid() {
        return this.aid;
    }

    public int getChildFileNum() {
        return this.childFileNum;
    }

    public int getChildFolderNum() {
        return this.childFolderNum;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public String getLogo() {
        return this.logo;
    }

    public long getPaid() {
        return this.paid;
    }

    public int getShareType() {
        return this.shareType;
    }

    public double getSort() {
        return this.sort;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTjTitle() {
        return this.tjTitle;
    }

    public int getTopsign() {
        return this.topsign;
    }

    public int getType() {
        return this.type;
    }

    public String getTypeTitle() {
        return this.typeTitle;
    }

    public void setAid(long aid) {
        this.aid = aid;
    }

    public void setChildFileNum(int childFileNum) {
        this.childFileNum = childFileNum;
    }

    public void setChildFolderNum(int childFolderNum) {
        this.childFolderNum = childFolderNum;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setPaid(long paid) {
        this.paid = paid;
    }

    public void setShareType(int shareType) {
        this.shareType = shareType;
    }

    public void setSort(double sort) {
        this.sort = sort;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTjTitle(String tjTitle) {
        this.tjTitle = tjTitle;
    }

    public void setTopsign(int topsign) {
        this.topsign = topsign;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setTypeTitle(String typeTitle) {
        this.typeTitle = typeTitle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.tjTitle);
        dest.writeString(this.logo);
        dest.writeDouble(this.sort);
        dest.writeString(this.typeTitle);
        dest.writeString(this.title);
        dest.writeInt(this.type);
        dest.writeLong(this.aid);
        dest.writeString(this.extraInfo);
        dest.writeString(this.subtitle);
        dest.writeInt(this.shareType);
        dest.writeInt(this.childFolderNum);
        dest.writeInt(this.childFileNum);
        dest.writeLong(this.paid);
        dest.writeInt(this.topsign);
    }
}
