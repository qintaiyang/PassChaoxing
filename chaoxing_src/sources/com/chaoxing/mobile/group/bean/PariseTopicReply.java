package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseTopicReply implements Parcelable {
    public static final Parcelable.Creator<PariseTopicReply> CREATOR = new C13713a();
    private List<Attachment> attachment;
    private String content;
    private long createTime;
    private String createrFacility;
    private int creatorId;
    private String creatorName;
    private String creatorPuid;
    private String floor;

    /* renamed from: id */
    private int f46950id;
    private List<TopicImage> imgData;
    private int parent_id;
    private String photo;
    private TopicReply replyTo;
    private String replyToName;
    private int replyToUid;
    private int topic_id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseTopicReply$a */
    public class C13713a implements Parcelable.Creator<PariseTopicReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseTopicReply createFromParcel(Parcel in2) {
            return new PariseTopicReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseTopicReply[] newArray(int size) {
            return new PariseTopicReply[size];
        }
    }

    public PariseTopicReply() {
        this.content = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public int getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorName() {
        return this.creatorName;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getFloor() {
        return this.floor;
    }

    public int getId() {
        return this.f46950id;
    }

    public List<TopicImage> getImgData() {
        return this.imgData;
    }

    public int getParent_id() {
        return this.parent_id;
    }

    public String getPhoto() {
        return this.photo;
    }

    public TopicReply getReplyTo() {
        return this.replyTo;
    }

    public String getReplyToName() {
        return this.replyToName;
    }

    public int getReplyToUid() {
        return this.replyToUid;
    }

    public int getTopic_id() {
        return this.topic_id;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setId(int id2) {
        this.f46950id = id2;
    }

    public void setImgData(List<TopicImage> imgData) {
        this.imgData = imgData;
    }

    public void setParent_id(int parent_id) {
        this.parent_id = parent_id;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setReplyTo(TopicReply replyTo) {
        this.replyTo = replyTo;
    }

    public void setReplyToName(String replyToName) {
        this.replyToName = replyToName;
    }

    public void setReplyToUid(int replyToUid) {
        this.replyToUid = replyToUid;
    }

    public void setTopic_id(int topic_id) {
        this.topic_id = topic_id;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeLong(this.createTime);
        dest.writeInt(this.creatorId);
        dest.writeString(this.creatorName);
        dest.writeString(this.floor);
        dest.writeInt(this.f46950id);
        dest.writeInt(this.parent_id);
        dest.writeInt(this.topic_id);
        dest.writeString(this.photo);
        dest.writeParcelable(this.replyTo, flags);
        dest.writeInt(this.replyToUid);
        dest.writeString(this.replyToName);
        dest.writeTypedList(this.imgData);
        dest.writeString(this.createrFacility);
        dest.writeTypedList(this.attachment);
        dest.writeString(this.creatorPuid);
    }

    public PariseTopicReply(Parcel in2) {
        this.content = "";
        this.content = in2.readString();
        this.createTime = in2.readLong();
        this.creatorId = in2.readInt();
        this.creatorName = in2.readString();
        this.floor = in2.readString();
        this.f46950id = in2.readInt();
        this.parent_id = in2.readInt();
        this.topic_id = in2.readInt();
        this.photo = in2.readString();
        this.replyTo = (TopicReply) in2.readParcelable(TopicReply.class.getClassLoader());
        this.replyToUid = in2.readInt();
        this.replyToName = in2.readString();
        this.imgData = in2.createTypedArrayList(TopicImage.CREATOR);
        this.createrFacility = in2.readString();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.creatorPuid = in2.readString();
    }
}
