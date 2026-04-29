package com.chaoxing.mobile.personalinfo.dynamic.module;

import android.os.Parcel;
import android.os.Parcelable;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Subject implements Parcelable {
    public static final Parcelable.Creator<Subject> CREATOR = new C20333a();
    private String author;
    private int collection;
    private int comment;
    private String courseIdentifier;
    private String course_Id;
    private String coverUrl;
    private long createTime;
    private String creatorId;
    private String fid;
    private int forward;

    /* renamed from: id */
    private String f75054id;
    private long lastModifyTime;
    private int level;
    private String name;
    private String parentId;

    @InterfaceC41491c(PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE)
    private boolean privates;
    private long publishTime;
    private boolean published;
    private int status;
    private String subjectType;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.module.Subject$a */
    public class C20333a implements Parcelable.Creator<Subject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Subject createFromParcel(Parcel in2) {
            return new Subject(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Subject[] newArray(int size) {
            return new Subject[size];
        }
    }

    public Subject() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Subject(Parcel in2) {
        this.author = in2.readString();
        this.collection = in2.readInt();
        this.comment = in2.readInt();
        this.courseIdentifier = in2.readString();
        this.course_Id = in2.readString();
        this.coverUrl = in2.readString();
        this.createTime = in2.readLong();
        this.creatorId = in2.readString();
        this.fid = in2.readString();
        this.forward = in2.readInt();
        this.f75054id = in2.readString();
        this.lastModifyTime = in2.readLong();
        this.level = in2.readInt();
        this.name = in2.readString();
        this.parentId = in2.readString();
        this.privates = in2.readByte() != 0;
        this.publishTime = in2.readLong();
        this.published = in2.readByte() != 0;
        this.status = in2.readInt();
        this.subjectType = in2.readString();
        this.type = in2.readInt();
    }

    public String getAuthor() {
        return this.author;
    }

    public int getCollection() {
        return this.collection;
    }

    public int getComment() {
        return this.comment;
    }

    public String getCourseIdentifier() {
        return this.courseIdentifier;
    }

    public String getCourse_Id() {
        return this.course_Id;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreatorId() {
        return this.creatorId;
    }

    public String getFid() {
        return this.fid;
    }

    public int getForward() {
        return this.forward;
    }

    public String getId() {
        return this.f75054id;
    }

    public long getLastModifyTime() {
        return this.lastModifyTime;
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public String getParentId() {
        return this.parentId;
    }

    public long getPublishTime() {
        return this.publishTime;
    }

    public int getStatus() {
        return this.status;
    }

    public String getSubjectType() {
        return this.subjectType;
    }

    public int getType() {
        return this.type;
    }

    public boolean isPrivates() {
        return this.privates;
    }

    public boolean isPublished() {
        return this.published;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCollection(int collection) {
        this.collection = collection;
    }

    public void setComment(int comment) {
        this.comment = comment;
    }

    public void setCourseIdentifier(String courseIdentifier) {
        this.courseIdentifier = courseIdentifier;
    }

    public void setCourse_Id(String course_Id) {
        this.course_Id = course_Id;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setForward(int forward) {
        this.forward = forward;
    }

    public void setId(String id2) {
        this.f75054id = id2;
    }

    public void setLastModifyTime(long lastModifyTime) {
        this.lastModifyTime = lastModifyTime;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setPrivates(boolean privates) {
        this.privates = privates;
    }

    public void setPublishTime(long publishTime) {
        this.publishTime = publishTime;
    }

    public void setPublished(boolean published) {
        this.published = published;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setSubjectType(String subjectType) {
        this.subjectType = subjectType;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.author);
        parcel.writeInt(this.collection);
        parcel.writeInt(this.comment);
        parcel.writeString(this.courseIdentifier);
        parcel.writeString(this.course_Id);
        parcel.writeString(this.coverUrl);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.creatorId);
        parcel.writeString(this.fid);
        parcel.writeInt(this.forward);
        parcel.writeString(this.f75054id);
        parcel.writeLong(this.lastModifyTime);
        parcel.writeInt(this.level);
        parcel.writeString(this.name);
        parcel.writeString(this.parentId);
        parcel.writeByte(this.privates ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.publishTime);
        parcel.writeByte(this.published ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.status);
        parcel.writeString(this.subjectType);
        parcel.writeInt(this.type);
    }
}
