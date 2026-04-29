package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyPosition implements Parcelable {
    public static final Parcelable.Creator<ReplyPosition> CREATOR = new C13601a();
    private int allCount;
    private int hasPreviousReply;
    private String lastValue;
    private int record;
    private long root_id;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ReplyPosition$a */
    public class C13601a implements Parcelable.Creator<ReplyPosition> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyPosition createFromParcel(Parcel in2) {
            return new ReplyPosition(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyPosition[] newArray(int size) {
            return new ReplyPosition[size];
        }
    }

    public ReplyPosition(Parcel in2) {
        this.allCount = in2.readInt();
        this.record = in2.readInt();
        this.root_id = in2.readLong();
        this.lastValue = in2.readString();
        this.uuid = in2.readString();
        this.hasPreviousReply = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAllCount() {
        return this.allCount;
    }

    public int getHasPreviousReply() {
        return this.hasPreviousReply;
    }

    public String getLastValue() {
        return this.lastValue;
    }

    public int getRecord() {
        return this.record;
    }

    public long getRoot_id() {
        return this.root_id;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public void setHasPreviousReply(int hasPreviousReply) {
        this.hasPreviousReply = hasPreviousReply;
    }

    public void setLastValue(String lastValue) {
        this.lastValue = lastValue;
    }

    public void setRecord(int record) {
        this.record = record;
    }

    public void setRoot_id(long root_id) {
        this.root_id = root_id;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.allCount);
        dest.writeInt(this.record);
        dest.writeLong(this.root_id);
        dest.writeString(this.lastValue);
        dest.writeString(this.uuid);
        dest.writeInt(this.hasPreviousReply);
    }

    public ReplyPosition() {
    }
}
