package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;
import ax.C2815a;
import com.chaoxing.mobile.resource.Resource;
import ie.C33960f;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommendData implements Parcelable {
    public static final Parcelable.Creator<RecommendData> CREATOR = new C22243a();
    public static int PRAISE_NO = 0;
    public static int PRAISE_YES = 1;
    private String columnType;
    private ConfigInfo config;
    private String cover;
    private long creatorPuid;
    private List<ColumnData> data;
    private String dataType;

    /* renamed from: id */
    private int f81997id;
    private ResourceInfo info;
    private String info2;
    private int isPraise;
    private String moreLink;
    private int moreType;
    private OtherInfo other;
    private int praiseCount;
    private transient Resource rResource;
    private String readtime;
    private int replyCount;
    private String resourceId;
    private String resourceType;
    private int scholarStyle;
    private String sourceData;
    private String sourceUrl;
    private String statId;
    private int statusTag;
    private String styleType;
    private String summary;
    private String tags;
    private List<String> thumb;
    private long timeTag;
    private String title;
    private String url;
    private int webHeight;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendData$a */
    public class C22243a implements Parcelable.Creator<RecommendData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendData createFromParcel(Parcel in2) {
            return new RecommendData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RecommendData[] newArray(int size) {
            return new RecommendData[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.RecommendData$b */
    public class C22244b extends C2815a<Resource> {
        public C22244b() {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getColumnType() {
        return this.columnType;
    }

    public ConfigInfo getConfig() {
        return this.config;
    }

    public String getCover() {
        return this.cover;
    }

    public long getCreatorPuid() {
        return this.creatorPuid;
    }

    public List<ColumnData> getData() {
        return this.data;
    }

    public String getDataType() {
        return this.dataType;
    }

    public int getId() {
        return this.f81997id;
    }

    public ResourceInfo getInfo() {
        return this.info;
    }

    public String getInfo2() {
        return this.info2;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public String getMoreLink() {
        return this.moreLink;
    }

    public int getMoreType() {
        return this.moreType;
    }

    public OtherInfo getOther() {
        return this.other;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public String getReadtime() {
        return this.readtime;
    }

    public int getReplyCount() {
        return this.replyCount;
    }

    public Resource getResource() {
        if (this.rResource == null && C33960f.m137137m(this.sourceData)) {
            try {
                this.rResource = (Resource) C41243d.m166798a().m107936s(this.sourceData, new C22244b().m2969g());
            } catch (Exception unused) {
            }
        }
        return this.rResource;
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

    public String getTags() {
        return this.tags;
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

    public int getWebHeight() {
        return this.webHeight;
    }

    public void setColumnType(String columnType) {
        this.columnType = columnType;
    }

    public void setConfig(ConfigInfo config) {
        this.config = config;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public void setCreatorPuid(long creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setData(List<ColumnData> data) {
        this.data = data;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public void setId(int id2) {
        this.f81997id = id2;
    }

    public void setInfo(ResourceInfo info) {
        this.info = info;
    }

    public void setInfo2(String info2) {
        this.info2 = info2;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setMoreLink(String moreLink) {
        this.moreLink = moreLink;
    }

    public void setMoreType(int moreType) {
        this.moreType = moreType;
    }

    public void setOther(OtherInfo other) {
        this.other = other;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReadtime(String readtime) {
        this.readtime = readtime;
    }

    public void setReplyCount(int replyCount) {
        this.replyCount = replyCount;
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

    public void setTags(String tags) {
        this.tags = tags;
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

    public void setWebHeight(int webHeight) {
        this.webHeight = webHeight;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.creatorPuid);
        dest.writeString(this.dataType);
        dest.writeInt(this.f81997id);
        dest.writeParcelable(this.info, flags);
        dest.writeString(this.resourceId);
        dest.writeString(this.resourceType);
        dest.writeString(this.columnType);
        dest.writeString(this.tags);
        dest.writeStringList(this.thumb);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeString(this.moreLink);
        dest.writeInt(this.moreType);
        dest.writeString(this.styleType);
        dest.writeTypedList(this.data);
        dest.writeString(this.sourceData);
        dest.writeParcelable(this.other, flags);
        dest.writeString(this.info2);
        dest.writeInt(this.statusTag);
        dest.writeString(this.statId);
        dest.writeInt(this.webHeight);
        dest.writeString(this.summary);
        dest.writeString(this.cover);
        dest.writeInt(this.scholarStyle);
        dest.writeString(this.sourceUrl);
        dest.writeParcelable(this.config, flags);
        dest.writeLong(this.timeTag);
        dest.writeInt(this.praiseCount);
        dest.writeInt(this.replyCount);
        dest.writeInt(this.isPraise);
        dest.writeString(this.readtime);
    }

    public RecommendData(Parcel in2) {
        this.isPraise = 0;
        this.creatorPuid = in2.readLong();
        this.dataType = in2.readString();
        this.f81997id = in2.readInt();
        this.info = (ResourceInfo) in2.readParcelable(ResourceInfo.class.getClassLoader());
        this.resourceId = in2.readString();
        this.resourceType = in2.readString();
        this.columnType = in2.readString();
        this.tags = in2.readString();
        this.thumb = in2.createStringArrayList();
        this.title = in2.readString();
        this.url = in2.readString();
        this.moreLink = in2.readString();
        this.moreType = in2.readInt();
        this.styleType = in2.readString();
        this.data = in2.createTypedArrayList(ColumnData.CREATOR);
        this.sourceData = in2.readString();
        this.other = (OtherInfo) in2.readParcelable(OtherInfo.class.getClassLoader());
        this.info2 = in2.readString();
        this.statusTag = in2.readInt();
        this.statId = in2.readString();
        this.webHeight = in2.readInt();
        this.summary = in2.readString();
        this.cover = in2.readString();
        this.scholarStyle = in2.readInt();
        this.sourceUrl = in2.readString();
        this.config = (ConfigInfo) in2.readParcelable(ConfigInfo.class.getClassLoader());
        this.timeTag = in2.readLong();
        this.praiseCount = in2.readInt();
        this.replyCount = in2.readInt();
        this.isPraise = in2.readInt();
        this.readtime = in2.readString();
    }
}
