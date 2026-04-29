package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplySetting implements Parcelable {
    public static final Parcelable.Creator<ReplySetting> CREATOR = new C13602a();
    private int allowViewReply;
    private int recordAnonymousScore;
    private int replyCanAnonymous;
    private int timesLimit;
    private int wordsLimit;
    private int wordsMax;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ReplySetting$a */
    public class C13602a implements Parcelable.Creator<ReplySetting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplySetting createFromParcel(Parcel in2) {
            return new ReplySetting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplySetting[] newArray(int size) {
            return new ReplySetting[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAllowViewReply() {
        return this.allowViewReply;
    }

    public int getRecordAnonymousScore() {
        return this.recordAnonymousScore;
    }

    public int getReplyCanAnonymous() {
        return this.replyCanAnonymous;
    }

    public int getTimesLimit() {
        return this.timesLimit;
    }

    public int getWordsLimit() {
        return this.wordsLimit;
    }

    public int getWordsMax() {
        return this.wordsMax;
    }

    public void setAllowViewReply(int allowViewReply) {
        this.allowViewReply = allowViewReply;
    }

    public void setRecordAnonymousScore(int recordAnonymousScore) {
        this.recordAnonymousScore = recordAnonymousScore;
    }

    public void setReplyCanAnonymous(int replyCanAnonymous) {
        this.replyCanAnonymous = replyCanAnonymous;
    }

    public void setTimesLimit(int timesLimit) {
        this.timesLimit = timesLimit;
    }

    public void setWordsLimit(int wordsLimit) {
        this.wordsLimit = wordsLimit;
    }

    public void setWordsMax(int wordsMax) {
        this.wordsMax = wordsMax;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.timesLimit);
        dest.writeInt(this.wordsLimit);
        dest.writeInt(this.wordsMax);
        dest.writeInt(this.allowViewReply);
        dest.writeInt(this.replyCanAnonymous);
    }

    public ReplySetting(Parcel in2) {
        this.timesLimit = in2.readInt();
        this.wordsLimit = in2.readInt();
        this.wordsMax = in2.readInt();
        this.allowViewReply = in2.readInt();
        this.replyCanAnonymous = in2.readInt();
    }

    public void readFromParcel(Parcel source) {
        this.timesLimit = source.readInt();
        this.wordsLimit = source.readInt();
        this.wordsMax = source.readInt();
        this.allowViewReply = source.readInt();
        this.replyCanAnonymous = source.readInt();
    }
}
