package com.chaoxing.mobile.resource.flower;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserFlowerData implements Parcelable {
    public static final Parcelable.Creator<UserFlowerData> CREATOR = new C21106a();
    private int circleCount;
    private int folowCount;
    private int friendsCount;
    private int mySpecialCount;
    private long mySpecialsSubCount;
    private float myStarCount;
    private int myfolowerCount;
    private int noteCount;
    private int note_topic_count;
    private int opendNoteCount;

    /* renamed from: pv */
    private int f77515pv;
    private int readDuration;
    private int subCount;
    private int tofolowCount;
    private int topicCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.UserFlowerData$a */
    public class C21106a implements Parcelable.Creator<UserFlowerData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserFlowerData createFromParcel(Parcel in2) {
            return new UserFlowerData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserFlowerData[] newArray(int size) {
            return new UserFlowerData[size];
        }
    }

    public UserFlowerData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserFlowerData(Parcel in2) {
        this.friendsCount = in2.readInt();
        this.noteCount = in2.readInt();
        this.opendNoteCount = in2.readInt();
        this.f77515pv = in2.readInt();
        this.subCount = in2.readInt();
        this.topicCount = in2.readInt();
        this.myStarCount = in2.readFloat();
        this.mySpecialsSubCount = in2.readLong();
        this.mySpecialCount = in2.readInt();
        this.note_topic_count = in2.readInt();
        this.readDuration = in2.readInt();
        this.circleCount = in2.readInt();
        this.folowCount = in2.readInt();
        this.myfolowerCount = in2.readInt();
        this.tofolowCount = in2.readInt();
    }

    public int getCircleCount() {
        return this.circleCount;
    }

    public int getFolowCount() {
        return this.folowCount;
    }

    public int getFriendsCount() {
        return this.friendsCount;
    }

    public int getMySpecialCount() {
        return this.mySpecialCount;
    }

    public long getMySpecialsSubCount() {
        return this.mySpecialsSubCount;
    }

    public float getMyStarCount() {
        return this.myStarCount;
    }

    public int getMyfolowerCount() {
        return this.myfolowerCount;
    }

    public int getNoteCount() {
        return this.noteCount;
    }

    public int getNote_topic_count() {
        return this.note_topic_count;
    }

    public int getOpendNoteCount() {
        return this.opendNoteCount;
    }

    public int getPv() {
        return this.f77515pv;
    }

    public int getReadDuration() {
        return this.readDuration;
    }

    public int getSubCount() {
        return this.subCount;
    }

    public int getTofolowCount() {
        return this.tofolowCount;
    }

    public int getTopicCount() {
        return this.topicCount;
    }

    public void setCircleCount(int circleCount) {
        this.circleCount = circleCount;
    }

    public void setFolowCount(int folowCount) {
        this.folowCount = folowCount;
    }

    public void setFriendsCount(int friendsCount) {
        this.friendsCount = friendsCount;
    }

    public void setMySpecialCount(int mySpecialCount) {
        this.mySpecialCount = mySpecialCount;
    }

    public void setMySpecialsSubCount(long mySpecialsSubCount) {
        this.mySpecialsSubCount = mySpecialsSubCount;
    }

    public void setMyStarCount(float myStarCount) {
        this.myStarCount = myStarCount;
    }

    public void setMyfolowerCount(int myfolowerCount) {
        this.myfolowerCount = myfolowerCount;
    }

    public void setNoteCount(int noteCount) {
        this.noteCount = noteCount;
    }

    public void setNote_topic_count(int note_topic_count) {
        this.note_topic_count = note_topic_count;
    }

    public void setOpendNoteCount(int opendNoteCount) {
        this.opendNoteCount = opendNoteCount;
    }

    public void setPv(int pv2) {
        this.f77515pv = pv2;
    }

    public void setReadDuration(int readDuration) {
        this.readDuration = readDuration;
    }

    public void setSubCount(int subCount) {
        this.subCount = subCount;
    }

    public void setTofolowCount(int tofolowCount) {
        this.tofolowCount = tofolowCount;
    }

    public void setTopicCount(int topicCount) {
        this.topicCount = topicCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.friendsCount);
        dest.writeInt(this.noteCount);
        dest.writeInt(this.opendNoteCount);
        dest.writeInt(this.f77515pv);
        dest.writeInt(this.subCount);
        dest.writeInt(this.topicCount);
        dest.writeFloat(this.myStarCount);
        dest.writeLong(this.mySpecialsSubCount);
        dest.writeInt(this.mySpecialCount);
        dest.writeInt(this.note_topic_count);
        dest.writeInt(this.readDuration);
        dest.writeInt(this.circleCount);
        dest.writeInt(this.folowCount);
        dest.writeInt(this.myfolowerCount);
        dest.writeInt(this.tofolowCount);
    }
}
