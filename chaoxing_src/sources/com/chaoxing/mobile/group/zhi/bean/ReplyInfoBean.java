package com.chaoxing.mobile.group.zhi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.AtToInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyInfoBean implements Parcelable {
    public static final Parcelable.Creator<ReplyInfoBean> CREATOR = new C16059a();
    private List<AtToInfo> atTo;
    private List<Attachment> attachment;
    private String bbsid;
    private String commentCreatorName;
    private int commentCreatorPuid;
    private String content;
    private String contentImgs;
    private String creatorName;
    private String creatorPhoto;
    private int creatorPuid;
    private int dataCreatorPuid;
    private String dataUuid;
    private int floor;
    private int hasSensitive;

    /* renamed from: id */
    private int f57479id;
    private long insertTime;
    private int isPraise;
    private int isTop;
    private String lastLevelUuid;
    private int parent_id;
    private int praiseCount;
    private ReplyInfoBean replyTo;
    private String replyToName;
    private String rootUuid;
    private List<ReplyInfoBean> secondComment;
    private long updateTime;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.bean.ReplyInfoBean$a */
    public class C16059a implements Parcelable.Creator<ReplyInfoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyInfoBean createFromParcel(Parcel source) {
            return new ReplyInfoBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyInfoBean[] newArray(int size) {
            return new ReplyInfoBean[size];
        }
    }

    public ReplyInfoBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReplyInfoBean(Parcel in2) {
        this.bbsid = in2.readString();
        this.content = in2.readString();
        this.contentImgs = in2.readString();
        this.creatorName = in2.readString();
        this.creatorPhoto = in2.readString();
        this.creatorPuid = in2.readInt();
        this.dataCreatorPuid = in2.readInt();
        this.dataUuid = in2.readString();
        this.floor = in2.readInt();
        this.hasSensitive = in2.readInt();
        this.f57479id = in2.readInt();
        this.insertTime = in2.readLong();
        this.isPraise = in2.readInt();
        this.isTop = in2.readInt();
        this.praiseCount = in2.readInt();
        this.secondComment = in2.createTypedArrayList(CREATOR);
        this.updateTime = in2.readLong();
        this.uuid = in2.readString();
        this.rootUuid = in2.readString();
        this.parent_id = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        ArrayList arrayList = new ArrayList();
        this.atTo = arrayList;
        in2.readList(arrayList, AtToInfo.class.getClassLoader());
        this.replyToName = in2.readString();
        this.replyTo = (ReplyInfoBean) in2.readParcelable(ReplyInfoBean.class.getClassLoader());
        this.commentCreatorName = in2.readString();
        this.commentCreatorPuid = in2.readInt();
        this.lastLevelUuid = in2.readString();
    }

    public List<AtToInfo> getAtTo() {
        return this.atTo;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getCommentCreatorName() {
        return this.commentCreatorName;
    }

    public int getCommentCreatorPuid() {
        return this.commentCreatorPuid;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentImgs() {
        return this.contentImgs;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorPhoto() {
        return this.creatorPhoto;
    }

    public int getCreatorPuid() {
        return this.creatorPuid;
    }

    public int getDataCreatorPuid() {
        return this.dataCreatorPuid;
    }

    public String getDataUuid() {
        return this.dataUuid;
    }

    public int getFloor() {
        return this.floor;
    }

    public int getHasSensitive() {
        return this.hasSensitive;
    }

    public int getId() {
        return this.f57479id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public int getIsPraise() {
        return this.isPraise;
    }

    public int getIsTop() {
        return this.isTop;
    }

    public String getLastLevelUuid() {
        return this.lastLevelUuid;
    }

    public int getParent_id() {
        return this.parent_id;
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public ReplyInfoBean getReplyTo() {
        return this.replyTo;
    }

    public String getReplyToName() {
        return this.replyToName;
    }

    public String getRootUuid() {
        return this.rootUuid;
    }

    public List<ReplyInfoBean> getSecondComment() {
        return this.secondComment;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAtTo(List<AtToInfo> atTo) {
        this.atTo = atTo;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setCommentCreatorName(String commentCreatorName) {
        this.commentCreatorName = commentCreatorName;
    }

    public void setCommentCreatorPuid(int commentCreatorPuid) {
        this.commentCreatorPuid = commentCreatorPuid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setContentImgs(String contentImgs) {
        this.contentImgs = contentImgs;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setCreatorPhoto(String creatorPhoto) {
        this.creatorPhoto = creatorPhoto;
    }

    public void setCreatorPuid(int creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setDataCreatorPuid(int dataCreatorPuid) {
        this.dataCreatorPuid = dataCreatorPuid;
    }

    public void setDataUuid(String dataUuid) {
        this.dataUuid = dataUuid;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public void setHasSensitive(int hasSensitive) {
        this.hasSensitive = hasSensitive;
    }

    public void setId(int id2) {
        this.f57479id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setIsPraise(int isPraise) {
        this.isPraise = isPraise;
    }

    public void setIsTop(int isTop) {
        this.isTop = isTop;
    }

    public void setLastLevelUuid(String lastLevelUuid) {
        this.lastLevelUuid = lastLevelUuid;
    }

    public void setParent_id(int parent_id) {
        this.parent_id = parent_id;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    public void setReplyTo(ReplyInfoBean replyTo) {
        this.replyTo = replyTo;
    }

    public void setReplyToName(String replyToName) {
        this.replyToName = replyToName;
    }

    public void setRootUuid(String rootUuid) {
        this.rootUuid = rootUuid;
    }

    public void setSecondComment(List<ReplyInfoBean> secondComment) {
        this.secondComment = secondComment;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.bbsid);
        dest.writeString(this.content);
        dest.writeString(this.contentImgs);
        dest.writeString(this.creatorName);
        dest.writeString(this.creatorPhoto);
        dest.writeInt(this.creatorPuid);
        dest.writeInt(this.dataCreatorPuid);
        dest.writeString(this.dataUuid);
        dest.writeInt(this.floor);
        dest.writeInt(this.hasSensitive);
        dest.writeInt(this.f57479id);
        dest.writeLong(this.insertTime);
        dest.writeInt(this.isPraise);
        dest.writeInt(this.isTop);
        dest.writeInt(this.praiseCount);
        dest.writeTypedList(this.secondComment);
        dest.writeLong(this.updateTime);
        dest.writeString(this.uuid);
        dest.writeString(this.rootUuid);
        dest.writeInt(this.parent_id);
        dest.writeTypedList(this.attachment);
        dest.writeList(this.atTo);
        dest.writeString(this.replyToName);
        dest.writeParcelable(this.replyTo, flags);
        dest.writeString(this.commentCreatorName);
        dest.writeInt(this.commentCreatorPuid);
        dest.writeString(this.lastLevelUuid);
    }

    public void readFromParcel(Parcel source) {
        this.bbsid = source.readString();
        this.content = source.readString();
        this.contentImgs = source.readString();
        this.creatorName = source.readString();
        this.creatorPhoto = source.readString();
        this.creatorPuid = source.readInt();
        this.dataCreatorPuid = source.readInt();
        this.dataUuid = source.readString();
        this.floor = source.readInt();
        this.hasSensitive = source.readInt();
        this.f57479id = source.readInt();
        this.insertTime = source.readLong();
        this.isPraise = source.readInt();
        this.isTop = source.readInt();
        this.praiseCount = source.readInt();
        this.secondComment = source.createTypedArrayList(CREATOR);
        this.updateTime = source.readLong();
        this.uuid = source.readString();
        this.rootUuid = source.readString();
        this.parent_id = source.readInt();
        this.attachment = source.createTypedArrayList(Attachment.CREATOR);
        ArrayList arrayList = new ArrayList();
        this.atTo = arrayList;
        source.readList(arrayList, AtToInfo.class.getClassLoader());
        this.replyToName = source.readString();
        this.replyTo = (ReplyInfoBean) source.readParcelable(ReplyInfoBean.class.getClassLoader());
        this.commentCreatorName = source.readString();
        this.commentCreatorPuid = source.readInt();
        this.lastLevelUuid = source.readString();
    }
}
