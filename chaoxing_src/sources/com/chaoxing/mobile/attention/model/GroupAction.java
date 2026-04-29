package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class GroupAction implements Parcelable {
    public static final Parcelable.Creator<GroupAction> CREATOR = new C8474a();
    private int action;
    private Circle circle;
    private long insertTime;
    private Invitation invitation;
    private String pic;
    private String reply;
    private String schoolname;
    private String timeStr;
    private Topic topic;
    private int uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.GroupAction$a */
    public class C8474a implements Parcelable.Creator<GroupAction> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupAction createFromParcel(Parcel source) {
            return new GroupAction(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupAction[] newArray(int size) {
            return new GroupAction[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAction() {
        return this.action;
    }

    public Circle getCircle() {
        return this.circle;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public Invitation getInvitation() {
        return this.invitation;
    }

    public String getPic() {
        return this.pic;
    }

    public String getReply() {
        return this.reply;
    }

    public String getTimeStr() {
        return this.timeStr;
    }

    public Topic getTopic() {
        return this.topic;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setAction(int action) {
        this.action = action;
    }

    public void setCircle(Circle circle) {
        this.circle = circle;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setInvitation(Invitation invitation) {
        this.invitation = invitation;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public void setTimeStr(String timeStr) {
        this.timeStr = timeStr;
    }

    public void setTopic(Topic topic) {
        this.topic = topic;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.action);
        dest.writeParcelable(this.circle, flags);
        dest.writeLong(this.insertTime);
        dest.writeString(this.pic);
        dest.writeParcelable(this.invitation, flags);
        dest.writeString(this.reply);
        dest.writeString(this.timeStr);
        dest.writeParcelable(this.topic, flags);
        dest.writeInt(this.uid);
        dest.writeString(this.uname);
    }

    public GroupAction(Parcel source) {
        this.action = source.readInt();
        this.circle = (Circle) source.readParcelable(Circle.class.getClassLoader());
        this.insertTime = source.readLong();
        this.pic = source.readString();
        this.invitation = (Invitation) source.readParcelable(Invitation.class.getClassLoader());
        this.reply = source.readString();
        this.timeStr = source.readString();
        this.topic = (Topic) source.readParcelable(Topic.class.getClassLoader());
        this.uid = source.readInt();
        this.uname = source.readString();
    }
}
