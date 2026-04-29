package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectData implements Parcelable {
    public static final Parcelable.Creator<SubjectData> CREATOR = new C21054a();
    private String author;
    public String cover;
    private String createrName;
    private long createtime;

    /* renamed from: id */
    private int f77253id;
    private String jsonInfo;
    private String mooc_courseId;
    private String name;
    private int subCount;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.SubjectData$a */
    public class C21054a implements Parcelable.Creator<SubjectData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectData createFromParcel(Parcel in2) {
            return new SubjectData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectData[] newArray(int size) {
            return new SubjectData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCover() {
        return this.cover;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public int getId() {
        return this.f77253id;
    }

    public String getJsonInfo() {
        return this.jsonInfo;
    }

    public String getMooc_courseId() {
        return this.mooc_courseId;
    }

    public String getName() {
        return this.name;
    }

    public int getSubCount() {
        return this.subCount;
    }

    public String getUrl() {
        return this.url;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setCreatetime(long createtime) {
        this.createtime = createtime;
    }

    public void setId(int id2) {
        this.f77253id = id2;
    }

    public void setJsonInfo(String jsonInfo) {
        this.jsonInfo = jsonInfo;
    }

    public void setMooc_courseId(String mooc_courseId) {
        this.mooc_courseId = mooc_courseId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSubCount(int subCount) {
        this.subCount = subCount;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f77253id);
        dest.writeString(this.cover);
        dest.writeString(this.name);
        dest.writeString(this.author);
        dest.writeString(this.createrName);
        dest.writeInt(this.subCount);
        dest.writeLong(this.createtime);
        dest.writeString(this.url);
        dest.writeString(this.jsonInfo);
    }

    public SubjectData(Parcel in2) {
        this.f77253id = in2.readInt();
        this.cover = in2.readString();
        this.name = in2.readString();
        this.author = in2.readString();
        this.createrName = in2.readString();
        this.subCount = in2.readInt();
        this.createtime = in2.readLong();
        this.url = in2.readString();
        this.jsonInfo = in2.readString();
    }
}
