package com.chaoxing.study.mine;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class StatisticCount implements Parcelable {
    public static final Parcelable.Creator<StatisticCount> CREATOR = new C24669a();
    private long notePraiseCount;
    private long noteReadCount;
    private long topicPraiseCount;
    private long topicReadCount;
    private long totalPraiseCount;
    private long totalReadCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.StatisticCount$a */
    public class C24669a implements Parcelable.Creator<StatisticCount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StatisticCount createFromParcel(Parcel in2) {
            return new StatisticCount(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StatisticCount[] newArray(int size) {
            return new StatisticCount[size];
        }
    }

    public StatisticCount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StatisticCount(Parcel in2) {
        this.topicPraiseCount = in2.readLong();
        this.noteReadCount = in2.readLong();
        this.notePraiseCount = in2.readLong();
        this.topicReadCount = in2.readLong();
        this.totalReadCount = in2.readLong();
        this.totalPraiseCount = in2.readLong();
    }

    public long getNotePraiseCount() {
        return this.notePraiseCount;
    }

    public long getNoteReadCount() {
        return this.noteReadCount;
    }

    public long getTopicPraiseCount() {
        return this.topicPraiseCount;
    }

    public long getTopicReadCount() {
        return this.topicReadCount;
    }

    public long getTotalPraiseCount() {
        return this.totalPraiseCount;
    }

    public long getTotalReadCount() {
        return this.totalReadCount;
    }

    public void setNotePraiseCount(long notePraiseCount) {
        this.notePraiseCount = notePraiseCount;
    }

    public void setNoteReadCount(long noteReadCount) {
        this.noteReadCount = noteReadCount;
    }

    public void setTopicPraiseCount(long topicPraiseCount) {
        this.topicPraiseCount = topicPraiseCount;
    }

    public void setTopicReadCount(long topicReadCount) {
        this.topicReadCount = topicReadCount;
    }

    public void setTotalPraiseCount(long totalPraiseCount) {
        this.totalPraiseCount = totalPraiseCount;
    }

    public void setTotalReadCount(long totalReadCount) {
        this.totalReadCount = totalReadCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.topicPraiseCount);
        dest.writeLong(this.noteReadCount);
        dest.writeLong(this.notePraiseCount);
        dest.writeLong(this.topicReadCount);
        dest.writeLong(this.totalReadCount);
        dest.writeLong(this.totalPraiseCount);
    }
}
