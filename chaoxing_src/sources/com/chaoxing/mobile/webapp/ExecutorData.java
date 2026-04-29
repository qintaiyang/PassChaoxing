package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.bean.LDAlarmClockRecord;
import com.landicorp.android.band.bean.LDDisplayOptionSwitch;
import com.landicorp.android.band.bean.LDPersonalInfo;
import com.landicorp.android.band.bean.LDReminderSwitch;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ExecutorData implements Parcelable {
    public static final Parcelable.Creator<ExecutorData> CREATOR = new C22849a();
    private String address;
    private String bindNameTag;
    private int cmd;
    private int day;
    private ArrayList<String> days;
    private LDDisplayOptionSwitch displayOptionSwitch;
    private DownloadDate downloadDate;
    private LDAlarmClockRecord ldAlarmClockRecord;
    private LDAlarmClockRecord.LDAlarmIdEnum ldAlarmIdEnum;
    private LDPersonalInfo ldPersonalInfo;
    private LDReminderSwitch ldReminderSwitch;
    private int scanTime;
    private int sportGloas;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DownloadDate implements Parcelable {
        public static final Parcelable.Creator<DownloadDate> CREATOR = new C22848a();
        public String name;
        public String url;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.webapp.ExecutorData$DownloadDate$a */
        public class C22848a implements Parcelable.Creator<DownloadDate> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DownloadDate createFromParcel(Parcel in2) {
                return new DownloadDate(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DownloadDate[] newArray(int size) {
                return new DownloadDate[size];
            }
        }

        public DownloadDate() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DownloadDate(Parcel in2) {
            this.url = in2.readString();
            this.name = in2.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.url);
            dest.writeString(this.name);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ExecutorData$a */
    public class C22849a implements Parcelable.Creator<ExecutorData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExecutorData createFromParcel(Parcel in2) {
            return new ExecutorData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExecutorData[] newArray(int size) {
            return new ExecutorData[size];
        }
    }

    public ExecutorData(Parcel in2) {
        this.cmd = 65535;
        this.days = new ArrayList<>();
        this.cmd = in2.readInt();
        this.scanTime = in2.readInt();
        this.address = in2.readString();
        this.sportGloas = in2.readInt();
        this.ldPersonalInfo = (LDPersonalInfo) in2.readParcelable(LDPersonalInfo.class.getClassLoader());
        this.day = in2.readInt();
        this.days = in2.createStringArrayList();
        this.bindNameTag = in2.readString();
        this.downloadDate = (DownloadDate) in2.readParcelable(DownloadDate.class.getClassLoader());
        this.displayOptionSwitch = (LDDisplayOptionSwitch) in2.readParcelable(LDDisplayOptionSwitch.class.getClassLoader());
        this.ldReminderSwitch = (LDReminderSwitch) in2.readParcelable(LDReminderSwitch.class.getClassLoader());
        this.ldAlarmClockRecord = (LDAlarmClockRecord) in2.readParcelable(LDAlarmClockRecord.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.address;
    }

    public String getBindNameTag() {
        return this.bindNameTag;
    }

    public int getCmd() {
        return this.cmd;
    }

    public int getDay() {
        return this.day;
    }

    public List<String> getDays() {
        return this.days;
    }

    public LDDisplayOptionSwitch getDisplayOptionSwitch() {
        return this.displayOptionSwitch;
    }

    public DownloadDate getDownloadDate() {
        return this.downloadDate;
    }

    public LDAlarmClockRecord getLdAlarmClockRecord() {
        return this.ldAlarmClockRecord;
    }

    public LDAlarmClockRecord.LDAlarmIdEnum getLdAlarmIdEnum() {
        return this.ldAlarmIdEnum;
    }

    public LDPersonalInfo getLdPersonalInfo() {
        return this.ldPersonalInfo;
    }

    public LDReminderSwitch getLdReminderSwitch() {
        return this.ldReminderSwitch;
    }

    public int getScanTime() {
        return this.scanTime;
    }

    public int getSportGloas() {
        return this.sportGloas;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setBindNameTag(String bindNameTag) {
        this.bindNameTag = bindNameTag;
    }

    public void setCmd(int cmd) {
        this.cmd = cmd;
    }

    public void setDay(int sportDay) {
        this.day = sportDay;
    }

    public void setDays(ArrayList<String> days) {
        this.days = days;
    }

    public void setDisplayOptionSwitch(LDDisplayOptionSwitch displayOptionSwitch) {
        this.displayOptionSwitch = displayOptionSwitch;
    }

    public void setDownloadDate(DownloadDate downloadDate) {
        this.downloadDate = downloadDate;
    }

    public void setLdAlarmClockRecord(LDAlarmClockRecord ldAlarmClockRecord) {
        this.ldAlarmClockRecord = ldAlarmClockRecord;
    }

    public void setLdAlarmIdEnum(LDAlarmClockRecord.LDAlarmIdEnum ldAlarmIdEnum) {
        this.ldAlarmIdEnum = ldAlarmIdEnum;
    }

    public void setLdPersonalInfo(LDPersonalInfo ldPersonalInfo) {
        this.ldPersonalInfo = ldPersonalInfo;
    }

    public void setLdReminderSwitch(LDReminderSwitch ldReminderSwitch) {
        this.ldReminderSwitch = ldReminderSwitch;
    }

    public void setScanTime(int scanTime) {
        this.scanTime = scanTime;
    }

    public void setSportGloas(int sportGloas) {
        this.sportGloas = sportGloas;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.cmd);
        dest.writeInt(this.scanTime);
        dest.writeString(this.address);
        dest.writeInt(this.sportGloas);
        dest.writeParcelable(this.ldPersonalInfo, flags);
        dest.writeInt(this.day);
        dest.writeStringList(this.days);
        dest.writeString(this.bindNameTag);
        dest.writeParcelable(this.downloadDate, flags);
        dest.writeParcelable(this.displayOptionSwitch, flags);
        dest.writeParcelable(this.ldReminderSwitch, flags);
        dest.writeParcelable(this.ldAlarmClockRecord, flags);
    }

    public ExecutorData() {
        this.cmd = 65535;
        this.days = new ArrayList<>();
    }
}
