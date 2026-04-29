package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Region implements Parcelable {
    public static final Parcelable.Creator<Region> CREATOR = new C8338a();
    private String appLogo;
    private String appUrl;
    private long creationDate;
    private String creatorId;
    private String creatorName;
    private int fid;

    /* renamed from: id */
    private int f27095id;
    private int level;
    private String name;
    private int toolbarType;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.Region$a */
    public class C8338a implements Parcelable.Creator<Region> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Region createFromParcel(Parcel parcel) {
            return new Region(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Region[] newArray(int i11) {
            return new Region[i11];
        }
    }

    public Region() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Region(Parcel parcel) {
        this.appLogo = parcel.readString();
        this.appUrl = parcel.readString();
        this.creationDate = parcel.readLong();
        this.creatorId = parcel.readString();
        this.creatorName = parcel.readString();
        this.fid = parcel.readInt();
        this.f27095id = parcel.readInt();
        this.level = parcel.readInt();
        this.name = parcel.readString();
        this.type = parcel.readInt();
        this.toolbarType = parcel.readInt();
    }

    public String getAppLogo() {
        return this.appLogo;
    }

    public String getAppUrl() {
        return this.appUrl;
    }

    public long getCreationDate() {
        return this.creationDate;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public int getFid() {
        return this.fid;
    }

    public int getId() {
        return this.f27095id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public void setAppLogo(String str) {
        this.appLogo = str;
    }

    public void setAppUrl(String str) {
        this.appUrl = str;
    }

    public void setCreationDate(long j11) {
        this.creationDate = j11;
    }

    public void setCreatorId(String str) {
        this.creatorId = str;
    }

    public void setCreatorName(String str) {
        this.creatorName = str;
    }

    public void setFid(int i11) {
        this.fid = i11;
    }

    public void setId(int i11) {
        this.f27095id = i11;
    }

    public void setLevel(int i11) {
        this.level = i11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setToolbarType(int i11) {
        this.toolbarType = i11;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.appLogo);
        parcel.writeString(this.appUrl);
        parcel.writeLong(this.creationDate);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.creatorName);
        parcel.writeInt(this.fid);
        parcel.writeInt(this.f27095id);
        parcel.writeInt(this.level);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeInt(this.toolbarType);
    }
}
