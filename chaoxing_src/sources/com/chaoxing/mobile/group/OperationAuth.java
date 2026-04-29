package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OperationAuth implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C13587a();
    private int add;
    private int addTopicToFolder;
    private int canAnonymousAddReply;
    private int canClickReadCount;
    private int canSeeReadCount;
    private int choiceSet;
    private int delTopicFromFolder;
    private int delete;
    private int reply;
    private int scoreSet;
    private int topSet;
    private int update;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.OperationAuth$a */
    public class C13587a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel source) {
            return new OperationAuth(source);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int size) {
            return new OperationAuth[size];
        }
    }

    public OperationAuth() {
        this.canSeeReadCount = 1;
        this.canClickReadCount = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAdd() {
        return this.add;
    }

    public int getAddTopicToFolder() {
        return this.addTopicToFolder;
    }

    public int getCanAnonymousAddReply() {
        return this.canAnonymousAddReply;
    }

    public int getCanClickReadCount() {
        return this.canClickReadCount;
    }

    public int getCanSeeReadCount() {
        return this.canSeeReadCount;
    }

    public int getChoiceSet() {
        return this.choiceSet;
    }

    public int getDelTopicFromFolder() {
        return this.delTopicFromFolder;
    }

    public int getDelete() {
        return this.delete;
    }

    public int getReply() {
        return this.reply;
    }

    public int getScoreSet() {
        return this.scoreSet;
    }

    public int getTopSet() {
        return this.topSet;
    }

    public int getUpdate() {
        return this.update;
    }

    public void setAdd(int add) {
        this.add = add;
    }

    public void setAddTopicToFolder(int addTopicToFolder) {
        this.addTopicToFolder = addTopicToFolder;
    }

    public void setCanAnonymousAddReply(int canAnonymousAddReply) {
        this.canAnonymousAddReply = canAnonymousAddReply;
    }

    public void setCanClickReadCount(int canClickReadCount) {
        this.canClickReadCount = canClickReadCount;
    }

    public void setCanSeeReadCount(int canSeeReadCount) {
        this.canSeeReadCount = canSeeReadCount;
    }

    public void setChoiceSet(int choiceSet) {
        this.choiceSet = choiceSet;
    }

    public void setDelTopicFromFolder(int delTopicFromFolder) {
        this.delTopicFromFolder = delTopicFromFolder;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setReply(int reply) {
        this.reply = reply;
    }

    public void setScoreSet(int scoreSet) {
        this.scoreSet = scoreSet;
    }

    public void setTopSet(int topSet) {
        this.topSet = topSet;
    }

    public void setUpdate(int update) {
        this.update = update;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.add);
        dest.writeInt(this.delete);
        dest.writeInt(this.update);
        dest.writeInt(this.topSet);
        dest.writeInt(this.reply);
        dest.writeInt(this.addTopicToFolder);
        dest.writeInt(this.delTopicFromFolder);
        dest.writeInt(this.choiceSet);
        dest.writeInt(this.scoreSet);
        dest.writeInt(this.canAnonymousAddReply);
        dest.writeInt(this.canSeeReadCount);
        dest.writeInt(this.canClickReadCount);
    }

    public OperationAuth(Parcel source) {
        this.canSeeReadCount = 1;
        this.canClickReadCount = 1;
        this.add = source.readInt();
        this.delete = source.readInt();
        this.update = source.readInt();
        this.topSet = source.readInt();
        this.reply = source.readInt();
        this.addTopicToFolder = source.readInt();
        this.delTopicFromFolder = source.readInt();
        this.choiceSet = source.readInt();
        this.scoreSet = source.readInt();
        this.canAnonymousAddReply = source.readInt();
        this.canSeeReadCount = source.readInt();
        this.canClickReadCount = source.readInt();
    }
}
