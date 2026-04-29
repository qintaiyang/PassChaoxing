package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupManagerList implements Parcelable {
    public static final Parcelable.Creator<GroupManagerList> CREATOR = new C13525a();
    private String circleId;
    private long joinTime;
    private int manager;
    private String personId;
    private String personName;
    private String pic;
    private String puid;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupManagerList$a */
    public class C13525a implements Parcelable.Creator<GroupManagerList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupManagerList createFromParcel(Parcel source) {
            return new GroupManagerList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupManagerList[] newArray(int size) {
            return new GroupManagerList[size];
        }
    }

    public GroupManagerList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupManagerList(Parcel in2) {
        this.circleId = in2.readString();
        this.uid = in2.readString();
        this.joinTime = in2.readLong();
        this.puid = in2.readString();
        this.personId = in2.readString();
        this.personName = in2.readString();
        this.manager = in2.readInt();
        this.pic = in2.readString();
    }

    public String getCircleId() {
        return this.circleId;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public int getManager() {
        return this.manager;
    }

    public String getPersonId() {
        return this.personId;
    }

    public String getPersonName() {
        return this.personName;
    }

    public String getPic() {
        return this.pic;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getUid() {
        return this.uid;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setJoinTime(long joinTime) {
        this.joinTime = joinTime;
    }

    public void setManager(int manager) {
        this.manager = manager;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.circleId);
        dest.writeString(this.uid);
        dest.writeLong(this.joinTime);
        dest.writeString(this.puid);
        dest.writeString(this.personId);
        dest.writeString(this.personName);
        dest.writeInt(this.manager);
        dest.writeString(this.pic);
    }

    public void readFromParcel(Parcel source) {
        this.circleId = source.readString();
        this.uid = source.readString();
        this.joinTime = source.readLong();
        this.puid = source.readString();
        this.personId = source.readString();
        this.personName = source.readString();
        this.manager = source.readInt();
        this.pic = source.readString();
    }
}
