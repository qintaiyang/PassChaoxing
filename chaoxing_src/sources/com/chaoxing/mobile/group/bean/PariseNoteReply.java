package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseNoteReply implements Parcelable {
    public static final Parcelable.Creator<PariseNoteReply> CREATOR = new C13707a();
    private List<Attachment> attachment;
    private String content;
    private long createTime;
    private int createrId;
    private String creatorPuid;
    private String floor;

    /* renamed from: id */
    private long f46945id;
    private List<TopicImage> imgData;
    private String name;
    private int parent_id;
    private String photo;
    private TopicReply replyTo;
    private String replyToName;
    private int replyToUid;
    private List<TopicReply> second_data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseNoteReply$a */
    public class C13707a implements Parcelable.Creator<PariseNoteReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseNoteReply createFromParcel(Parcel in2) {
            return new PariseNoteReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseNoteReply[] newArray(int size) {
            return new PariseNoteReply[size];
        }
    }

    public PariseNoteReply() {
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

    public int getCreaterId() {
        return this.createrId;
    }

    public int getCreatorId() {
        return this.createrId;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public String getFloor() {
        return this.floor;
    }

    public long getId() {
        return this.f46945id;
    }

    public List<TopicImage> getImgData() {
        return this.imgData;
    }

    public String getName() {
        return this.name;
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

    public List<TopicReply> getSecond_data() {
        return this.second_data;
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

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreatorId(int creatorId) {
        this.createrId = creatorId;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setId(long id2) {
        this.f46945id = id2;
    }

    public void setImgData(List<TopicImage> imgData) {
        this.imgData = imgData;
    }

    public void setName(String name) {
        this.name = name;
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

    public void setSecond_data(List<TopicReply> second_data) {
        this.second_data = second_data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeLong(this.createTime);
        dest.writeInt(this.createrId);
        dest.writeString(this.name);
        dest.writeString(this.floor);
        dest.writeLong(this.f46945id);
        dest.writeInt(this.parent_id);
        dest.writeString(this.photo);
        dest.writeTypedList(this.second_data);
        dest.writeParcelable(this.replyTo, flags);
        dest.writeInt(this.replyToUid);
        dest.writeString(this.replyToName);
        dest.writeTypedList(this.imgData);
        dest.writeTypedList(this.attachment);
        dest.writeString(this.creatorPuid);
    }

    public PariseNoteReply(Parcel in2) {
        this.content = "";
        this.content = in2.readString();
        this.createTime = in2.readLong();
        this.createrId = in2.readInt();
        this.name = in2.readString();
        this.floor = in2.readString();
        this.f46945id = in2.readLong();
        this.parent_id = in2.readInt();
        this.photo = in2.readString();
        this.second_data = in2.createTypedArrayList(TopicReply.CREATOR);
        this.replyTo = (TopicReply) in2.readParcelable(TopicReply.class.getClassLoader());
        this.replyToUid = in2.readInt();
        this.replyToName = in2.readString();
        this.imgData = in2.createTypedArrayList(TopicImage.CREATOR);
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.creatorPuid = in2.readString();
    }
}
