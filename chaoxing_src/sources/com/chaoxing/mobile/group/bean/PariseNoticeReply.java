package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.TopicImage;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseNoticeReply implements Parcelable {
    public static final Parcelable.Creator<PariseNoticeReply> CREATOR = new C13709a();
    private String attachment;
    private String content;
    private long createTime;
    private int creatorId;
    private String creatorPuid;

    /* renamed from: id */
    private long f46947id;
    private List<TopicImage> imgData;
    private ArrayList<Attachment> list_attachment;
    private String name;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.PariseNoticeReply$a */
    public class C13709a implements Parcelable.Creator<PariseNoticeReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PariseNoticeReply createFromParcel(Parcel in2) {
            return new PariseNoticeReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PariseNoticeReply[] newArray(int size) {
            return new PariseNoticeReply[size];
        }
    }

    public PariseNoticeReply() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PariseNoticeReply(Parcel in2) {
        this.f46947id = in2.readLong();
        this.title = in2.readString();
        this.content = in2.readString();
        this.imgData = in2.createTypedArrayList(TopicImage.CREATOR);
        this.creatorId = in2.readInt();
        this.createTime = in2.readLong();
        this.name = in2.readString();
        this.list_attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.attachment = in2.readString();
        this.creatorPuid = in2.readString();
    }

    public String getAttachment() {
        return this.attachment;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getCreatorId() {
        return this.creatorId;
    }

    public String getCreatorPuid() {
        return this.creatorPuid;
    }

    public long getId() {
        return this.f46947id;
    }

    public List<TopicImage> getImgData() {
        return this.imgData;
    }

    public ArrayList<Attachment> getList_attachment() {
        return this.list_attachment;
    }

    public String getName() {
        return this.name;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreatorId(int creatorId) {
        this.creatorId = creatorId;
    }

    public void setCreatorPuid(String creatorPuid) {
        this.creatorPuid = creatorPuid;
    }

    public void setId(long id2) {
        this.f46947id = id2;
    }

    public void setImgData(List<TopicImage> imgData) {
        this.imgData = imgData;
    }

    public void setList_attachment(ArrayList<Attachment> list_attachment) {
        this.list_attachment = list_attachment;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f46947id);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeTypedList(this.imgData);
        dest.writeInt(this.creatorId);
        dest.writeLong(this.createTime);
        dest.writeString(this.name);
        dest.writeTypedList(this.list_attachment);
        dest.writeString(this.attachment);
        dest.writeString(this.creatorPuid);
    }
}
