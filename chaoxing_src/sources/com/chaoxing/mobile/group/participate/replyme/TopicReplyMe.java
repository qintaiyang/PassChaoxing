package com.chaoxing.mobile.group.participate.replyme;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.group.TopicImage;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyMe implements Parcelable {
    public static final Parcelable.Creator<TopicReplyMe> CREATOR = new C14243a();
    private List<Attachment> attachment;
    private Circle circle;
    private long create_time;
    private List<TopicImage> img_data;
    private String logo;
    private C14244a reply;
    private String replyCon;
    private long replyId;
    private String replyName;
    private int replyUid;
    private Topic topic;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.replyme.TopicReplyMe$a */
    public class C14243a implements Parcelable.Creator<TopicReplyMe> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicReplyMe createFromParcel(Parcel in2) {
            return new TopicReplyMe(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicReplyMe[] newArray(int size) {
            return new TopicReplyMe[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }

    public Circle getCircle() {
        return this.circle;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getLogo() {
        return this.logo;
    }

    public C14244a getReply() {
        return this.reply;
    }

    public String getReplyCon() {
        return this.replyCon;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public String getReplyName() {
        return this.replyName;
    }

    public int getReplyUid() {
        return this.replyUid;
    }

    public Topic getTopic() {
        return this.topic;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAttachment(List<Attachment> attachment) {
        this.attachment = attachment;
    }

    public void setCircle(Circle circle) {
        this.circle = circle;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setReply(C14244a reply) {
        this.reply = reply;
    }

    public void setReplyCon(String replyCon) {
        this.replyCon = replyCon;
    }

    public void setReplyId(long replyId) {
        this.replyId = replyId;
    }

    public void setReplyName(String replyName) {
        this.replyName = replyName;
    }

    public void setReplyUid(int replyUid) {
        this.replyUid = replyUid;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.attachment);
        dest.writeLong(this.create_time);
        dest.writeTypedList(this.img_data);
        dest.writeString(this.logo);
        dest.writeString(this.replyCon);
        dest.writeLong(this.replyId);
        dest.writeString(this.replyName);
        dest.writeLong(this.replyUid);
        dest.writeString(this.uuid);
    }

    public TopicReplyMe(Parcel in2) {
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.create_time = in2.readLong();
        this.img_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.logo = in2.readString();
        this.replyCon = in2.readString();
        this.replyId = in2.readLong();
        this.replyName = in2.readString();
        this.replyUid = in2.readInt();
        this.uuid = in2.readString();
    }
}
