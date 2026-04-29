package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMember implements Parcelable {
    public static final Parcelable.Creator<GroupMember> CREATOR = new C13527a();
    private long joinTime;
    private int manager;
    private int memberType;
    private String name;
    private String nick;
    private String pic;
    private String puid;
    private String schoolname;
    private String topicCount;
    private String uid;
    private UserTitle userTitle;
    private List<UserTitle> userTitles;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupMember$a */
    public class C13527a implements Parcelable.Creator<GroupMember> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupMember createFromParcel(Parcel source) {
            return new GroupMember(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupMember[] newArray(int size) {
            return new GroupMember[size];
        }
    }

    public GroupMember() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupMember(Parcel in2) {
        this.uid = in2.readString();
        this.nick = in2.readString();
        this.name = in2.readString();
        this.pic = in2.readString();
        this.manager = in2.readInt();
        this.schoolname = in2.readString();
        this.memberType = in2.readInt();
        this.puid = in2.readString();
        this.joinTime = in2.readLong();
        this.userTitle = (UserTitle) in2.readParcelable(UserTitle.class.getClassLoader());
        this.userTitles = in2.createTypedArrayList(UserTitle.CREATOR);
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public int getManager() {
        return this.manager;
    }

    public int getMemberType() {
        return this.memberType;
    }

    public String getName() {
        return this.name;
    }

    public String getNick() {
        return this.nick;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public String getTopicCount() {
        return this.topicCount;
    }

    public String getUid() {
        return this.uid;
    }

    public UserTitle getUserTitle() {
        return this.userTitle;
    }

    public List<UserTitle> getUserTitles() {
        return this.userTitles;
    }

    public void setJoinTime(long joinTime) {
        this.joinTime = joinTime;
    }

    public void setManager(int manager) {
        this.manager = manager;
    }

    public void setMemberType(int memberType) {
        this.memberType = memberType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setSchoolname(String schoolname) {
        this.schoolname = schoolname;
    }

    public void setTopicCount(String topicCount) {
        this.topicCount = topicCount;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUserTitle(UserTitle userTitle) {
        this.userTitle = userTitle;
    }

    public void setUserTitles(List<UserTitle> userTitles) {
        this.userTitles = userTitles;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.nick);
        dest.writeString(this.name);
        dest.writeString(this.pic);
        dest.writeInt(this.manager);
        dest.writeString(this.schoolname);
        dest.writeInt(this.memberType);
        dest.writeString(this.puid);
        dest.writeLong(this.joinTime);
        dest.writeParcelable(this.userTitle, flags);
        dest.writeTypedList(this.userTitles);
    }
}
