package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupUser implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C13536a();
    private String circleId;
    private int clickCount;

    /* renamed from: id */
    private String f46532id;
    private long joinTime;
    private String personId;
    private String photo;
    private int status;
    private String username;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupUser$a */
    public class C13536a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupUser[] newArray(int size) {
            return new GroupUser[0];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupUser createFromParcel(Parcel source) {
            return new GroupUser(source);
        }
    }

    public GroupUser() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupUser(Parcel source) {
        this.circleId = source.readString();
        this.clickCount = source.readInt();
        this.f46532id = source.readString();
        this.joinTime = source.readLong();
        this.personId = source.readString();
        this.photo = source.readString();
        this.status = source.readInt();
        this.username = source.readString();
    }

    public String getCircleId() {
        return this.circleId;
    }

    public int getClickCount() {
        return this.clickCount;
    }

    public String getId() {
        return this.f46532id;
    }

    public long getJoinTime() {
        return this.joinTime;
    }

    public String getPersonId() {
        return this.personId;
    }

    public String getPhoto() {
        return this.photo;
    }

    public int getStatus() {
        return this.status;
    }

    public String getUsername() {
        return this.username;
    }

    public void setCircleId(String circleId) {
        this.circleId = circleId;
    }

    public void setClickCount(int clickCount) {
        this.clickCount = clickCount;
    }

    public void setId(String id2) {
        this.f46532id = id2;
    }

    public void setJoinTime(long joinTime) {
        this.joinTime = joinTime;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.circleId);
        dest.writeInt(this.clickCount);
        dest.writeString(this.f46532id);
        dest.writeLong(this.joinTime);
        dest.writeString(this.personId);
        dest.writeString(this.photo);
        dest.writeInt(this.status);
        dest.writeString(this.username);
    }
}
