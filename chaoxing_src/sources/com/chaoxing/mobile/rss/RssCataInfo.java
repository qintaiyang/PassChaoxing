package com.chaoxing.mobile.rss;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.IResourceInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssCataInfo implements IResourceInfo {
    public static final Parcelable.Creator<RssCataInfo> CREATOR = new C21830a();
    private String cataId;
    private String cataName;
    private String childUrl;
    private String cover;
    private int insertTime;
    private String intro;
    private int resourceType;
    private int sorder;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rss.RssCataInfo$a */
    public class C21830a implements Parcelable.Creator<RssCataInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RssCataInfo createFromParcel(Parcel source) {
            return new RssCataInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RssCataInfo[] newArray(int size) {
            return new RssCataInfo[size];
        }
    }

    public RssCataInfo(Parcel source) {
        this.cataName = source.readString();
        this.cataId = source.readString();
        this.insertTime = source.readInt();
        this.sorder = source.readInt();
        this.intro = source.readString();
        this.resourceType = source.readInt();
        this.childUrl = source.readString();
        this.cover = source.readString();
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public boolean canCancelSub() {
        return true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCataId() {
        return this.cataId;
    }

    public String getCataName() {
        return this.cataName;
    }

    public String getChildUrl() {
        return this.childUrl;
    }

    public String getCover() {
        return this.cover;
    }

    public int getInsertTime() {
        return this.insertTime;
    }

    public String getIntro() {
        return this.intro;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public int getSorder() {
        return this.sorder;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public int myResourceType() {
        return this.resourceType;
    }

    @Override // com.chaoxing.mobile.IResourceInfo
    public String mySiteId() {
        return this.cataId;
    }

    public void setCataId(String cataId) {
        this.cataId = cataId;
    }

    public void setCataName(String cataName) {
        this.cataName = cataName;
    }

    public void setChildUrl(String childUrl) {
        this.childUrl = childUrl;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setInsertTime(int insertTime) {
        this.insertTime = insertTime;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public void setResourceType(int resourceType) {
        this.resourceType = resourceType;
    }

    public void setSorder(int sorder) {
        this.sorder = sorder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cataName);
        dest.writeString(this.cataId);
        dest.writeInt(this.insertTime);
        dest.writeInt(this.sorder);
        dest.writeString(this.intro);
        dest.writeInt(this.resourceType);
        dest.writeString(this.childUrl);
        dest.writeString(this.cover);
    }

    public RssCataInfo() {
    }
}
