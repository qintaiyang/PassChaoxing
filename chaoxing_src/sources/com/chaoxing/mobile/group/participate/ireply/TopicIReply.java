package com.chaoxing.mobile.group.participate.ireply;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.TopicImage;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicIReply implements Parcelable {
    public static final Parcelable.Creator<TopicIReply> CREATOR = new C14229a();
    private Circle circle;
    private boolean isTopicInv;
    private String replyCon;
    private long replyCreate_time;
    private long replyId;
    private List<TopicImage> replyImg_data;
    private long replyUid;
    private Topic topic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.participate.ireply.TopicIReply$a */
    public class C14229a implements Parcelable.Creator<TopicIReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicIReply createFromParcel(Parcel in2) {
            return new TopicIReply(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicIReply[] newArray(int size) {
            return new TopicIReply[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Circle getCircle() {
        return this.circle;
    }

    public String getReplyCon() {
        return this.replyCon;
    }

    public long getReplyCreate_time() {
        return this.replyCreate_time;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public List<TopicImage> getReplyImg_data() {
        return this.replyImg_data;
    }

    public long getReplyUid() {
        return this.replyUid;
    }

    public Topic getTopic() {
        return this.topic;
    }

    public boolean isTopicInv() {
        return this.isTopicInv;
    }

    public void setCircle(Circle circle) {
        this.circle = circle;
    }

    public void setReplyCon(String replyCon) {
        this.replyCon = replyCon;
    }

    public void setReplyCreate_time(long replyCreate_time) {
        this.replyCreate_time = replyCreate_time;
    }

    public void setReplyId(long replyId) {
        this.replyId = replyId;
    }

    public void setReplyImg_data(List<TopicImage> replyImg_data) {
        this.replyImg_data = replyImg_data;
    }

    public void setReplyUid(long replyUid) {
        this.replyUid = replyUid;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public void setTopicInv(boolean topicInv) {
        this.isTopicInv = topicInv;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.circle, i11);
        parcel.writeByte(this.isTopicInv ? (byte) 1 : (byte) 0);
        parcel.writeString(this.replyCon);
        parcel.writeLong(this.replyCreate_time);
        parcel.writeLong(this.replyId);
        parcel.writeTypedList(this.replyImg_data);
        parcel.writeLong(this.replyUid);
        parcel.writeParcelable(this.topic, i11);
    }

    public TopicIReply(Parcel in2) {
        boolean z11;
        this.circle = (Circle) in2.readParcelable(Circle.class.getClassLoader());
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.isTopicInv = z11;
        this.replyCon = in2.readString();
        this.replyCreate_time = in2.readLong();
        this.replyId = in2.readLong();
        this.replyImg_data = in2.createTypedArrayList(TopicImage.CREATOR);
        this.replyUid = in2.readLong();
        this.topic = (Topic) in2.readParcelable(Topic.class.getClassLoader());
    }
}
