package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OpenClassInfo implements Parcelable {
    public static final Parcelable.Creator<OpenClassInfo> CREATOR = new C7416a();
    private int bsid;
    private String chartid;
    private String clazzid;
    private String filepath;
    private String filetype;

    /* renamed from: id */
    private int f23568id;
    private int isbegins;
    private String liveData;
    private String name;
    private int sfdp;
    private int sffxs;
    private int sxs;
    private int synLive;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.OpenClassInfo$a */
    public class C7416a implements Parcelable.Creator<OpenClassInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OpenClassInfo createFromParcel(Parcel source) {
            return new OpenClassInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public OpenClassInfo[] newArray(int size) {
            return new OpenClassInfo[size];
        }
    }

    public OpenClassInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OpenClassInfo(Parcel in2) {
        this.f23568id = in2.readInt();
        this.uid = in2.readString();
        this.name = in2.readString();
        this.chartid = in2.readString();
        this.isbegins = in2.readInt();
        this.bsid = in2.readInt();
        this.clazzid = in2.readString();
        this.sfdp = in2.readInt();
        this.sffxs = in2.readInt();
        this.filepath = in2.readString();
        this.filetype = in2.readString();
        this.sxs = in2.readInt();
        this.synLive = in2.readInt();
        this.liveData = in2.readString();
    }

    public int getBsid() {
        return this.bsid;
    }

    public String getChartid() {
        return this.chartid;
    }

    public String getClazzid() {
        return this.clazzid;
    }

    public String getFilepath() {
        return this.filepath;
    }

    public String getFiletype() {
        return this.filetype;
    }

    public int getId() {
        return this.f23568id;
    }

    public int getIsbegins() {
        return this.isbegins;
    }

    public String getLiveData() {
        return this.liveData;
    }

    public String getName() {
        return this.name;
    }

    public int getSfdp() {
        return this.sfdp;
    }

    public int getSffxs() {
        return this.sffxs;
    }

    public int getSxs() {
        return this.sxs;
    }

    public int getSynLive() {
        return this.synLive;
    }

    public String getUid() {
        return this.uid;
    }

    public void setBsid(int bsid) {
        this.bsid = bsid;
    }

    public void setChartid(String chartid) {
        this.chartid = chartid;
    }

    public void setClazzid(String clazzid) {
        this.clazzid = clazzid;
    }

    public void setFilepath(String filepath) {
        this.filepath = filepath;
    }

    public void setFiletype(String filetype) {
        this.filetype = filetype;
    }

    public void setId(int id2) {
        this.f23568id = id2;
    }

    public void setIsbegins(int isbegins) {
        this.isbegins = isbegins;
    }

    public void setLiveData(String liveData) {
        this.liveData = liveData;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSfdp(int sfdp) {
        this.sfdp = sfdp;
    }

    public void setSffxs(int sffxs) {
        this.sffxs = sffxs;
    }

    public void setSxs(int sxs) {
        this.sxs = sxs;
    }

    public void setSynLive(int synLive) {
        this.synLive = synLive;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f23568id);
        dest.writeString(this.uid);
        dest.writeString(this.name);
        dest.writeString(this.chartid);
        dest.writeInt(this.isbegins);
        dest.writeInt(this.bsid);
        dest.writeString(this.clazzid);
        dest.writeInt(this.sfdp);
        dest.writeInt(this.sffxs);
        dest.writeString(this.filepath);
        dest.writeString(this.filetype);
        dest.writeInt(this.sxs);
        dest.writeInt(this.synLive);
        dest.writeString(this.liveData);
    }
}
