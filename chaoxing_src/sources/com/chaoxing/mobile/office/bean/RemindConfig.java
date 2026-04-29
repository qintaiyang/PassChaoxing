package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"bindRemindId"}, entity = RemindInfo.class, onDelete = 5, parentColumns = {"remindId"})}, indices = {@Index(unique = true, value = {"bindRemindId"})}, tableName = "punch_remind_config")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindConfig implements Parcelable {
    public static final Parcelable.Creator<RemindConfig> CREATOR = new C19972a();
    private long bindRemindId;
    private long clockId1;
    private long clockId2;
    private long clockId3;
    private long clockId4;
    private long clockId5;
    private long clockId6;
    private long clockId7;

    /* renamed from: id */
    @PrimaryKey
    private long f73503id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.RemindConfig$a */
    public class C19972a implements Parcelable.Creator<RemindConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemindConfig createFromParcel(Parcel in2) {
            return new RemindConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RemindConfig[] newArray(int size) {
            return new RemindConfig[size];
        }
    }

    public RemindConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RemindConfig(Parcel in2) {
        this.f73503id = in2.readLong();
        this.bindRemindId = in2.readLong();
        this.clockId1 = in2.readLong();
        this.clockId2 = in2.readLong();
        this.clockId3 = in2.readLong();
        this.clockId4 = in2.readLong();
        this.clockId5 = in2.readLong();
        this.clockId6 = in2.readLong();
        this.clockId7 = in2.readLong();
    }

    public long getBindRemindId() {
        return this.bindRemindId;
    }

    public long getClockId1() {
        return this.clockId1;
    }

    public long getClockId2() {
        return this.clockId2;
    }

    public long getClockId3() {
        return this.clockId3;
    }

    public long getClockId4() {
        return this.clockId4;
    }

    public long getClockId5() {
        return this.clockId5;
    }

    public long getClockId6() {
        return this.clockId6;
    }

    public long getClockId7() {
        return this.clockId7;
    }

    public long getId() {
        return this.f73503id;
    }

    public void setBindRemindId(long bindRemindId) {
        this.bindRemindId = bindRemindId;
    }

    public void setClockId1(long clockId1) {
        this.clockId1 = clockId1;
    }

    public void setClockId2(long clockId2) {
        this.clockId2 = clockId2;
    }

    public void setClockId3(long clockId3) {
        this.clockId3 = clockId3;
    }

    public void setClockId4(long clockId4) {
        this.clockId4 = clockId4;
    }

    public void setClockId5(long clockId5) {
        this.clockId5 = clockId5;
    }

    public void setClockId6(long clockId6) {
        this.clockId6 = clockId6;
    }

    public void setClockId7(long clockId7) {
        this.clockId7 = clockId7;
    }

    public void setId(long id2) {
        this.f73503id = id2;
    }

    public String toString() {
        return "clockId1= " + this.clockId1 + "\n clockId2= " + this.clockId2 + "\n clockId3= " + this.clockId3 + "\n clockId4= " + this.clockId4 + "\n clockId5= " + this.clockId5 + "\n clockId6= " + this.clockId6 + "\n clockId7= " + this.clockId7;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f73503id);
        dest.writeLong(this.bindRemindId);
        dest.writeLong(this.clockId1);
        dest.writeLong(this.clockId2);
        dest.writeLong(this.clockId3);
        dest.writeLong(this.clockId4);
        dest.writeLong(this.clockId5);
        dest.writeLong(this.clockId6);
        dest.writeLong(this.clockId7);
    }
}
