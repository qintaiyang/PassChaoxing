package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SourceConfig implements Parcelable {
    public static final Parcelable.Creator<SourceConfig> CREATOR = new C8295a();
    private String aidEncKey;
    private String author;
    private String cataid;
    private String chapterId;

    /* renamed from: id */
    private String f27087id;
    private String issue;
    private String level;
    private String magname;
    private String page;
    private int pageType;
    private String sourceDetail;
    private String subjectLink;
    private String subjectLogo;
    private String subjectTitle;
    private String teacherfactor;
    private String year;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.SourceConfig$a */
    public class C8295a implements Parcelable.Creator<SourceConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SourceConfig createFromParcel(Parcel parcel) {
            return new SourceConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SourceConfig[] newArray(int i11) {
            return new SourceConfig[i11];
        }
    }

    public SourceConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SourceConfig(Parcel parcel) {
        this.cataid = parcel.readString();
        this.magname = parcel.readString();
        this.author = parcel.readString();
        this.year = parcel.readString();
        this.issue = parcel.readString();
        this.page = parcel.readString();
        this.level = parcel.readString();
        this.aidEncKey = parcel.readString();
        this.pageType = parcel.readInt();
        this.sourceDetail = parcel.readString();
        this.f27087id = parcel.readString();
        this.chapterId = parcel.readString();
        this.subjectLogo = parcel.readString();
        this.subjectTitle = parcel.readString();
        this.subjectLink = parcel.readString();
        this.teacherfactor = parcel.readString();
    }

    public String getAidEncKey() {
        return this.aidEncKey;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getId() {
        return this.f27087id;
    }

    public String getIssue() {
        return this.issue;
    }

    public String getLevel() {
        return this.level;
    }

    public String getMagname() {
        return this.magname;
    }

    public String getPage() {
        return this.page;
    }

    public int getPageType() {
        return this.pageType;
    }

    public String getSourceDetail() {
        return this.sourceDetail;
    }

    public String getSubjectLink() {
        return this.subjectLink;
    }

    public String getSubjectLogo() {
        return this.subjectLogo;
    }

    public String getSubjectTitle() {
        return this.subjectTitle;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public String getYear() {
        return this.year;
    }

    public void setAidEncKey(String str) {
        this.aidEncKey = str;
    }

    public void setAuthor(String str) {
        this.author = str;
    }

    public void setCataid(String str) {
        this.cataid = str;
    }

    public void setChapterId(String str) {
        this.chapterId = str;
    }

    public void setId(String str) {
        this.f27087id = str;
    }

    public void setIssue(String str) {
        this.issue = str;
    }

    public void setLevel(String str) {
        this.level = str;
    }

    public void setMagname(String str) {
        this.magname = str;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setPageType(int i11) {
        this.pageType = i11;
    }

    public void setSourceDetail(String str) {
        this.sourceDetail = str;
    }

    public void setSubjectLink(String str) {
        this.subjectLink = str;
    }

    public void setSubjectLogo(String str) {
        this.subjectLogo = str;
    }

    public void setSubjectTitle(String str) {
        this.subjectTitle = str;
    }

    public void setTeacherfactor(String str) {
        this.teacherfactor = str;
    }

    public void setYear(String str) {
        this.year = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cataid);
        parcel.writeString(this.magname);
        parcel.writeString(this.author);
        parcel.writeString(this.year);
        parcel.writeString(this.issue);
        parcel.writeString(this.page);
        parcel.writeString(this.level);
        parcel.writeString(this.aidEncKey);
        parcel.writeInt(this.pageType);
        parcel.writeString(this.sourceDetail);
        parcel.writeString(this.f27087id);
        parcel.writeString(this.chapterId);
        parcel.writeString(this.subjectLogo);
        parcel.writeString(this.subjectTitle);
        parcel.writeString(this.subjectLink);
        parcel.writeString(this.teacherfactor);
    }
}
