package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RemindListBean implements Parcelable {
    public static final Parcelable.Creator<RemindListBean> CREATOR = new C13592a();
    private String bbsid;
    private String endTime;

    /* renamed from: id */
    private int f46678id;
    private String[] namesList;
    private String puids;
    private String startTime;
    private long updateTime;
    private String uuid;
    private String weeks;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.RemindListBean$a */
    public class C13592a implements Parcelable.Creator<RemindListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RemindListBean createFromParcel(Parcel source) {
            return new RemindListBean(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RemindListBean[] newArray(int size) {
            return new RemindListBean[size];
        }
    }

    public RemindListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RemindListBean(Parcel in2) {
        this.puids = in2.readString();
        this.weeks = in2.readString();
        this.namesList = in2.createStringArray();
        this.startTime = in2.readString();
        this.updateTime = in2.readLong();
        this.endTime = in2.readString();
        this.f46678id = in2.readInt();
        this.bbsid = in2.readString();
        this.uuid = in2.readString();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public int getId() {
        return this.f46678id;
    }

    public String[] getNamesList() {
        return this.namesList;
    }

    public String getPuids() {
        return this.puids;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getWeeks() {
        return this.weeks;
    }

    public void setBbsid(String bbsid) {
        this.bbsid = bbsid;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setId(int id2) {
        this.f46678id = id2;
    }

    public void setNamesList(String[] namesList) {
        this.namesList = namesList;
    }

    public void setPuids(String puids) {
        this.puids = puids;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setWeeks(String weeks) {
        this.weeks = weeks;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puids);
        dest.writeString(this.weeks);
        dest.writeStringArray(this.namesList);
        dest.writeString(this.startTime);
        dest.writeLong(this.updateTime);
        dest.writeString(this.endTime);
        dest.writeInt(this.f46678id);
        dest.writeString(this.bbsid);
        dest.writeString(this.uuid);
    }

    public void readFromParcel(Parcel source) {
        this.puids = source.readString();
        this.weeks = source.readString();
        this.namesList = source.createStringArray();
        this.startTime = source.readString();
        this.updateTime = source.readLong();
        this.endTime = source.readString();
        this.f46678id = source.readInt();
        this.bbsid = source.readString();
        this.uuid = source.readString();
    }
}
