package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendNote implements Parcelable {
    public static final Parcelable.Creator<RecommendNote> CREATOR = new C22246a();
    private String author;
    private String creatorPuid;
    private String dataType;
    private int fieldFormat;
    private boolean isEnd;
    private int praiseCount;
    private int readCount;
    private int replyCount;
    private int resourceDataType;
    private String resourceId;
    private String resourceType;
    private int scholarStyle;
    private String sourceData;
    private String sourceUrl;
    private String statId;
    private String styleType;
    private String summary;
    private List<String> thumb;
    private long timeTag;
    private String title;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendNote$a */
    public class C22246a implements Parcelable.Creator<RecommendNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendNote createFromParcel(Parcel in2) {
            return new RecommendNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendNote[] newArray(int size) {
            return new RecommendNote[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getDataType() {
        return this.dataType;
    }

    public int getFieldFormat() {
        return this.fieldFormat;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public int getReadCount() {
        return this.readCount;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public int getResourceDataType() {
        return this.resourceDataType;
    }

    public String getResourceId() {
        return this.resourceId;
    }

    public String getResourceType() {
        return this.resourceType;
    }

    public int getScholarStyle() {
        return this.scholarStyle;
    }

    public String getSourceData() {
        return this.sourceData;
    }

    public String getSourceUrl() {
        return this.sourceUrl;
    }

    public String getStatId() {
        return this.statId;
    }

    public String getStyleType() {
        return this.styleType;
    }

    public String getSummary() {
        return this.summary;
    }

    public List<String> getThumb() {
        return this.thumb;
    }

    public long getTimeTag() {
        return this.timeTag;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isEnd() {
        return this.isEnd;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public void setEnd(boolean end) {
        this.isEnd = end;
    }

    public void setFieldFormat(int fieldFormat) {
        this.fieldFormat = fieldFormat;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public void setReplyCount(int replyCount) {
        this.replyCount = replyCount;
    }

    public void setResourceDataType(int resourceDataType) {
        this.resourceDataType = resourceDataType;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public void setScholarStyle(int scholarStyle) {
        this.scholarStyle = scholarStyle;
    }

    public void setSourceData(String sourceData) {
        this.sourceData = sourceData;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public void setStatId(String statId) {
        this.statId = statId;
    }

    public void setStyleType(String styleType) {
        this.styleType = styleType;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public void setThumb(List<String> thumb) {
        this.thumb = thumb;
    }

    public void setTimeTag(long timeTag) {
        this.timeTag = timeTag;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.author);
        dest.writeString(this.creatorPuid);
        dest.writeString(this.dataType);
        dest.writeInt(this.fieldFormat);
        dest.writeInt(this.praiseCount);
        dest.writeInt(this.readCount);
        dest.writeInt(this.replyCount);
        dest.writeInt(this.resourceDataType);
        dest.writeString(this.resourceId);
        dest.writeString(this.resourceType);
        dest.writeInt(this.scholarStyle);
        dest.writeString(this.sourceData);
        dest.writeString(this.sourceUrl);
        dest.writeString(this.statId);
        dest.writeString(this.styleType);
        dest.writeString(this.summary);
        dest.writeStringList(this.thumb);
        dest.writeString(this.title);
        dest.writeString(this.url);
    }

    public RecommendNote(Parcel in2) {
        this.author = in2.readString();
        this.creatorPuid = in2.readString();
        this.dataType = in2.readString();
        this.fieldFormat = in2.readInt();
        this.praiseCount = in2.readInt();
        this.readCount = in2.readInt();
        this.replyCount = in2.readInt();
        this.resourceDataType = in2.readInt();
        this.resourceId = in2.readString();
        this.resourceType = in2.readString();
        this.scholarStyle = in2.readInt();
        this.sourceData = in2.readString();
        this.sourceUrl = in2.readString();
        this.statId = in2.readString();
        this.styleType = in2.readString();
        this.summary = in2.readString();
        this.thumb = in2.createStringArrayList();
        this.title = in2.readString();
        this.url = in2.readString();
    }
}
