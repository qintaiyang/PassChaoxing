package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicQuoteInfo implements Parcelable {
    public static final Parcelable.Creator<TopicQuoteInfo> CREATOR = new C13638a();
    private long deadline;
    private ReplySetting replySetting;
    private int sendNoticeToStu;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicQuoteInfo$a */
    public class C13638a implements Parcelable.Creator<TopicQuoteInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicQuoteInfo createFromParcel(Parcel in2) {
            return new TopicQuoteInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicQuoteInfo[] newArray(int size) {
            return new TopicQuoteInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDeadline() {
        return this.deadline;
    }

    public ReplySetting getReplySetting() {
        return this.replySetting;
    }

    public int getSendNoticeToStu() {
        return this.sendNoticeToStu;
    }

    public void setDeadline(long deadline) {
        this.deadline = deadline;
    }

    public void setReplySetting(ReplySetting replySetting) {
        this.replySetting = replySetting;
    }

    public void setSendNoticeToStu(int sendNoticeToStu) {
        this.sendNoticeToStu = sendNoticeToStu;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.deadline);
        dest.writeParcelable(this.replySetting, flags);
        dest.writeInt(this.sendNoticeToStu);
    }

    public TopicQuoteInfo(Parcel in2) {
        this.deadline = in2.readLong();
        this.replySetting = (ReplySetting) in2.readParcelable(ReplySetting.class.getClassLoader());
        this.sendNoticeToStu = in2.readInt();
    }

    public void readFromParcel(Parcel source) {
        this.deadline = source.readLong();
        this.replySetting = (ReplySetting) source.readParcelable(ReplySetting.class.getClassLoader());
        this.sendNoticeToStu = source.readInt();
    }
}
