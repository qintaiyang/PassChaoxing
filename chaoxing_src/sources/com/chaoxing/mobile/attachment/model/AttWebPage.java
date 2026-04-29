package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.bean.SourceConfig;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttWebPage implements Parcelable {
    public static final Parcelable.Creator<AttWebPage> CREATOR = new C8333a();
    private String chapter;
    private String content;
    private boolean delete;
    private String extract;
    private String insertTime;
    private int isDataTrack;
    private String logo;
    private String realTitle;
    private int resType;
    private int showContent;
    private SourceConfig sourceConfig;
    private String title;
    private int toolbarType;
    private int type;
    private String updateTime;
    private String url;
    private String uuid_isDataTrack;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttWebPage$a */
    public class C8333a implements Parcelable.Creator<AttWebPage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttWebPage createFromParcel(Parcel parcel) {
            return new AttWebPage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttWebPage[] newArray(int i11) {
            return new AttWebPage[i11];
        }
    }

    public AttWebPage() {
        this.toolbarType = 2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChapter() {
        return this.chapter;
    }

    public String getContent() {
        return this.content;
    }

    public String getExtract() {
        return this.extract;
    }

    public String getInsertTime() {
        return this.insertTime;
    }

    public int getIsDataTrack() {
        return this.isDataTrack;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getRealTitle() {
        return this.realTitle;
    }

    public int getResType() {
        return this.resType;
    }

    public int getShowContent() {
        return this.showContent;
    }

    public SourceConfig getSourceConfig() {
        return this.sourceConfig;
    }

    public String getTime() {
        return !TextUtils.isEmpty(this.updateTime) ? getUpdateTime() : getInsertTime();
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getType() {
        return this.type;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUuid_isDataTrack() {
        return this.uuid_isDataTrack;
    }

    public boolean isDelete() {
        return this.delete;
    }

    public void setChapter(String str) {
        this.chapter = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDelete(boolean z11) {
        this.delete = z11;
    }

    public void setExtract(String str) {
        this.extract = str;
    }

    public void setInsertTime(String str) {
        this.insertTime = str;
    }

    public void setIsDataTrack(int i11) {
        this.isDataTrack = i11;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setRealTitle(String str) {
        this.realTitle = str;
    }

    public void setResType(int i11) {
        this.resType = i11;
    }

    public void setShowContent(int i11) {
        this.showContent = i11;
    }

    public void setSourceConfig(SourceConfig sourceConfig) {
        this.sourceConfig = sourceConfig;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setToolbarType(int i11) {
        this.toolbarType = i11;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUuid_isDataTrack(String str) {
        this.uuid_isDataTrack = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.logo);
        parcel.writeString(this.title);
        parcel.writeString(this.realTitle);
        parcel.writeString(this.content);
        parcel.writeString(this.url);
        parcel.writeInt(this.showContent);
        parcel.writeInt(this.toolbarType);
        parcel.writeParcelable(this.sourceConfig, i11);
        parcel.writeString(this.chapter);
        parcel.writeString(this.extract);
        parcel.writeInt(this.resType);
        parcel.writeInt(this.type);
        parcel.writeString(this.uuid_isDataTrack);
        parcel.writeInt(this.isDataTrack);
    }

    public AttWebPage(Parcel parcel) {
        this.toolbarType = 2;
        this.logo = parcel.readString();
        this.title = parcel.readString();
        this.realTitle = parcel.readString();
        this.content = parcel.readString();
        this.url = parcel.readString();
        this.showContent = parcel.readInt();
        this.toolbarType = parcel.readInt();
        this.sourceConfig = (SourceConfig) parcel.readParcelable(SourceConfig.class.getClassLoader());
        this.chapter = parcel.readString();
        this.extract = parcel.readString();
        this.resType = parcel.readInt();
        this.type = parcel.readInt();
        this.uuid_isDataTrack = parcel.readString();
        this.isDataTrack = parcel.readInt();
    }
}
