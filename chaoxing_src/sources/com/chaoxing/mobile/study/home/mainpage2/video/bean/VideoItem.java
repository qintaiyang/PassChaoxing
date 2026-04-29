package com.chaoxing.mobile.study.home.mainpage2.video.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.group.UserAuth;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class VideoItem implements Parcelable {
    public static final Parcelable.Creator<VideoItem> CREATOR = new C22502a();
    private transient AttVideo attVideoInfo;
    private String bbsid;
    private long commentCount;
    private String content;
    private String coverUrl;
    private String creatorName;
    private String creatorPhoto;
    private String creatorPuid;
    private int height;

    /* renamed from: id */
    private String f83032id;
    private long insertTime;
    private String introduce;
    private int isBanner;
    private int isPraise;
    private long lastPlayTime;
    private long praiseCount;
    private String title;
    private int toolbarType;

    /* renamed from: top, reason: collision with root package name */
    private int f152694top;
    private int type;
    private long updateTime;
    private long usageCount;
    private UserAuth userAuth;
    private String uuid;
    private String webUrl;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem$a */
    public class C22502a implements Parcelable.Creator<VideoItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VideoItem createFromParcel(Parcel in2) {
            return new VideoItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VideoItem[] newArray(int size) {
            return new VideoItem[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAspectRatio() {
        AttVideo attVideo = this.attVideoInfo;
        if (attVideo == null) {
            return -1.0f;
        }
        int videoWidth = attVideo.getVideoWidth();
        int videoHeight = this.attVideoInfo.getVideoHeight();
        if (videoWidth <= 0 || videoHeight <= 0) {
            return -1.0f;
        }
        return (videoWidth * 1.0f) / videoHeight;
    }

    public AttVideo getAttVideoInfo() {
        return this.attVideoInfo;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public long getCommentCount() {
        return this.commentCount;
    }

    public String getContent() {
        return this.content;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorPhoto() {
        return this.creatorPhoto;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.f83032id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getIntroduce() {
        return this.introduce;
    }

    public int getIsBanner() {
        return this.isBanner;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public long getLastPlayTime() {
        return this.lastPlayTime;
    }

    public long getPraiseCount() {
        return this.praiseCount;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public int getTop() {
        return this.f152694top;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public long getUsageCount() {
        return this.usageCount;
    }

    public UserAuth getUserAuth() {
        return this.userAuth;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public int getWidth() {
        return this.width;
    }

    public void setAttVideoInfo(AttVideo attVideoInfo) {
        this.attVideoInfo = attVideoInfo;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCommentCount(long commentCount) {
        this.commentCount = commentCount;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setCreatorPhoto(String creatorPhoto) {
        this.creatorPhoto = creatorPhoto;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setId(String id2) {
        this.f83032id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public void setIsBanner(int isBanner) {
        this.isBanner = isBanner;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setLastPlayTime(long lastPlayTime) {
        this.lastPlayTime = lastPlayTime;
    }

    public void setPraiseCount(long praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setTop(int top2) {
        this.f152694top = top2;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUsageCount(long usageCount) {
        this.usageCount = usageCount;
    }

    public void setUserAuth(UserAuth userAuth) {
        this.userAuth = userAuth;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setWebUrl(String webUrl) {
        this.webUrl = webUrl;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f83032id);
        dest.writeString(this.bbsid);
        dest.writeString(this.uuid);
        dest.writeString(this.content);
        dest.writeString(this.coverUrl);
        dest.writeString(this.creatorName);
        dest.writeString(this.creatorPhoto);
        dest.writeString(this.creatorPuid);
        dest.writeString(this.introduce);
        dest.writeString(this.title);
        dest.writeInt(this.f152694top);
        dest.writeInt(this.type);
        dest.writeLong(this.commentCount);
        dest.writeLong(this.praiseCount);
        dest.writeLong(this.usageCount);
        dest.writeLong(this.insertTime);
        dest.writeLong(this.updateTime);
        dest.writeInt(this.isPraise);
        dest.writeString(this.webUrl);
        dest.writeLong(this.lastPlayTime);
        dest.writeInt(this.isBanner);
        dest.writeInt(this.toolbarType);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeParcelable(this.userAuth, flags);
    }

    public VideoItem(Parcel in2) {
        this.f83032id = in2.readString();
        this.bbsid = in2.readString();
        this.uuid = in2.readString();
        this.content = in2.readString();
        this.coverUrl = in2.readString();
        this.creatorName = in2.readString();
        this.creatorPhoto = in2.readString();
        this.creatorPuid = in2.readString();
        this.introduce = in2.readString();
        this.title = in2.readString();
        this.f152694top = in2.readInt();
        this.type = in2.readInt();
        this.commentCount = in2.readLong();
        this.praiseCount = in2.readLong();
        this.usageCount = in2.readLong();
        this.insertTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.isPraise = in2.readInt();
        this.webUrl = in2.readString();
        this.lastPlayTime = in2.readLong();
        this.isBanner = in2.readInt();
        this.toolbarType = in2.readInt();
        this.width = in2.readInt();
        this.height = in2.readInt();
        this.userAuth = (UserAuth) in2.readParcelable(UserAuth.class.getClassLoader());
    }
}
