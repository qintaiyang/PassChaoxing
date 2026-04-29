package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MyReply implements Parcelable {
    public static final Parcelable.Creator<MyReply> CREATOR = new C13553a();
    private Circle circle;
    private long create_time;
    private String createrFacility;
    private List<TopicImage> img_data;
    private String logo;
    private String name;
    private Reply reply;
    private int replyAllCount;
    private String replyCon;
    private int replyCurNum;
    private long replyId;
    private String replyName;
    private int replyUid;
    private TopicInfo topic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.MyReply$a */
    public class C13553a implements Parcelable.Creator<MyReply> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MyReply createFromParcel(Parcel source) {
            return new MyReply(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MyReply[] newArray(int size) {
            return new MyReply[size];
        }
    }

    public MyReply() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setCircle(Circle circle) {
        this.circle = circle;
    }

    public MyReply(Parcel source) {
        this.circle = (Circle) source.readParcelable(Circle.class.getClassLoader());
        this.reply = (Reply) source.readParcelable(Reply.class.getClassLoader());
        this.replyCon = source.readString();
        this.replyId = source.readLong();
        this.replyName = source.readString();
        this.replyUid = source.readInt();
        this.topic = (TopicInfo) source.readParcelable(TopicInfo.class.getClassLoader());
        this.create_time = source.readLong();
        this.logo = source.readString();
        this.name = source.readString();
        source.readList(this.img_data, TopicImage.class.getClassLoader());
        this.replyCurNum = source.readInt();
        this.replyAllCount = source.readInt();
        this.createrFacility = source.readString();
    }

    public Circle getCircle() {
        return this.circle;
    }

    public long getCreate_time() {
        return this.create_time;
    }

    public String getCreaterFacility() {
        return this.createrFacility;
    }

    public List<TopicImage> getImg_data() {
        return this.img_data;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public Reply getReply() {
        return this.reply;
    }

    public int getReplyAllCount() {
        return this.replyAllCount;
    }

    public String getReplyCon() {
        return this.replyCon;
    }

    public int getReplyCurNum() {
        return this.replyCurNum;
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

    public TopicInfo getTopic() {
        return this.topic;
    }

    public void setCircle(Reply reply) {
        this.reply = reply;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public void setCreaterFacility(String createrFacility) {
        this.createrFacility = createrFacility;
    }

    public void setImg_data(List<TopicImage> img_data) {
        this.img_data = img_data;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setReply(Reply reply) {
        this.reply = reply;
    }

    public void setReplyAllCount(int replyAllCount) {
        this.replyAllCount = replyAllCount;
    }

    public void setReplyCon(String replyCon) {
        this.replyCon = replyCon;
    }

    public void setReplyCurNum(int replyCurNum) {
        this.replyCurNum = replyCurNum;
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

    public void setTopic(TopicInfo topic) {
        this.topic = topic;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.circle, flags);
        dest.writeParcelable(this.reply, flags);
        dest.writeString(this.replyCon);
        dest.writeLong(this.replyId);
        dest.writeString(this.replyName);
        dest.writeInt(this.replyUid);
        dest.writeParcelable(this.topic, flags);
        dest.writeLong(this.create_time);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeList(this.img_data);
        dest.writeInt(this.replyCurNum);
        dest.writeInt(this.replyAllCount);
        dest.writeString(this.createrFacility);
    }
}
