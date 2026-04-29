package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.chaoxing.mobile.office.utils.C20143w1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "punch_remind")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindInfo implements Parcelable {
    public static final Parcelable.Creator<RemindInfo> CREATOR = new C19973a();
    private String content;
    private long happenTime;
    private int looperType;
    private int open;
    private int operation;
    private int priority;
    private String puid;
    private int read;

    @PrimaryKey(autoGenerate = true)
    private long remindId;
    private long remindTime;
    private int remindType;
    private String repeat;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Looper {
        EVERY_DAY,
        EVERY_WORKING_DAY,
        WEEK_DAY
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.RemindInfo$a */
    public class C19973a implements Parcelable.Creator<RemindInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemindInfo createFromParcel(Parcel in2) {
            return new RemindInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RemindInfo[] newArray(int size) {
            return new RemindInfo[size];
        }
    }

    public RemindInfo() {
        this.looperType = Looper.EVERY_WORKING_DAY.ordinal();
        this.open = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public long getHappenTime() {
        return this.happenTime;
    }

    public int getLooperType() {
        return this.looperType;
    }

    public int getOpen() {
        return this.open;
    }

    public int getOperation() {
        return this.operation;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRead() {
        return this.read;
    }

    public long getRemindId() {
        return this.remindId;
    }

    public long getRemindTime() {
        return this.remindTime;
    }

    public int getRemindType() {
        return this.remindType;
    }

    public String getRepeat() {
        return this.repeat;
    }

    public String getTitle() {
        return this.title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setHappenTime(long happenTime) {
        this.happenTime = happenTime;
    }

    public void setLooperType(int looperType) {
        this.looperType = looperType;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setOperation(int operation) {
        this.operation = operation;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRead(int read) {
        this.read = read;
    }

    public void setRemindId(long remindId) {
        this.remindId = remindId;
    }

    public void setRemindTime(long remindTime) {
        this.remindTime = remindTime;
    }

    public void setRemindType(int remindType) {
        this.remindType = remindType;
    }

    public void setRepeat(String repeat) {
        this.repeat = repeat;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String toString() {
        return "remindId= " + this.remindId + "\n remindTime= " + C20143w1.m79489f(this.remindTime) + " \n happenTime= " + C20143w1.m79489f(this.happenTime) + "\nrepeat= " + this.repeat;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.remindId);
        dest.writeString(this.puid);
        dest.writeLong(this.remindTime);
        dest.writeLong(this.happenTime);
        dest.writeInt(this.operation);
        dest.writeInt(this.remindType);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeInt(this.read);
        dest.writeInt(this.priority);
        dest.writeString(this.repeat);
        dest.writeInt(this.open);
        dest.writeLong(this.looperType);
    }

    public RemindInfo(Parcel in2) {
        this.looperType = Looper.EVERY_WORKING_DAY.ordinal();
        this.open = 1;
        this.remindId = in2.readLong();
        this.puid = in2.readString();
        this.remindTime = in2.readLong();
        this.happenTime = in2.readLong();
        this.operation = in2.readInt();
        this.remindType = in2.readInt();
        this.title = in2.readString();
        this.content = in2.readString();
        this.read = in2.readInt();
        this.priority = in2.readInt();
        this.repeat = in2.readString();
        this.open = in2.readInt();
        this.looperType = in2.readInt();
    }
}
