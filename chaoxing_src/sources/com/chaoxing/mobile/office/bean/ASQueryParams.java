package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ASQueryParams implements Parcelable {
    public static final Parcelable.Creator<ASQueryParams> CREATOR = new C19929a();
    private int cPage;
    private boolean dailyEntry;
    private String date;
    private String dateTime;
    private int deptId;
    private int duty;
    private String enc;
    private int mode;
    private String month;
    private int orgId;
    private int pageSize;
    private int seq;
    private int serviceId;
    private int share;
    private String sign;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.ASQueryParams$a */
    public class C19929a implements Parcelable.Creator<ASQueryParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ASQueryParams createFromParcel(Parcel in2) {
            return new ASQueryParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ASQueryParams[] newArray(int size) {
            return new ASQueryParams[size];
        }
    }

    public ASQueryParams() {
        this.sign = "officeApp";
        this.pageSize = 300;
        this.dailyEntry = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDate() {
        return this.date;
    }

    public String getDateTime() {
        return this.dateTime;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public int getDuty() {
        return this.duty;
    }

    public String getEnc() {
        return this.enc;
    }

    public int getMode() {
        return this.mode;
    }

    public String getMonth() {
        return this.month;
    }

    public int getOrgId() {
        return this.orgId;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getServiceId() {
        return this.serviceId;
    }

    public int getShare() {
        return this.share;
    }

    public String getSign() {
        return this.sign;
    }

    public String getUid() {
        return this.uid;
    }

    public int getcPage() {
        return this.cPage;
    }

    public boolean isDailyEntry() {
        return this.dailyEntry;
    }

    public void setDailyEntry(boolean dailyEntry) {
        this.dailyEntry = dailyEntry;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setDuty(int duty) {
        this.duty = duty;
    }

    public void setEnc(String enc) {
        this.enc = enc;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public void setOrgId(int orgId) {
        this.orgId = orgId;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setServiceId(int serviceId) {
        this.serviceId = serviceId;
        setMode(serviceId == -1 ? 1 : 0);
    }

    public void setShare(int share) {
        this.share = share;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setcPage(int cPage) {
        this.cPage = cPage;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.date);
        parcel.writeString(this.dateTime);
        parcel.writeInt(this.deptId);
        parcel.writeInt(this.orgId);
        parcel.writeString(this.uid);
        parcel.writeString(this.sign);
        parcel.writeString(this.enc);
        parcel.writeString(this.month);
        parcel.writeInt(this.pageSize);
        parcel.writeByte(this.dailyEntry ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.duty);
        parcel.writeInt(this.share);
        parcel.writeInt(this.seq);
        parcel.writeInt(this.serviceId);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.cPage);
    }

    public ASQueryParams(Parcel in2) {
        this.sign = "officeApp";
        this.pageSize = 300;
        this.dailyEntry = true;
        this.date = in2.readString();
        this.dateTime = in2.readString();
        this.deptId = in2.readInt();
        this.orgId = in2.readInt();
        this.uid = in2.readString();
        this.sign = in2.readString();
        this.enc = in2.readString();
        this.month = in2.readString();
        this.pageSize = in2.readInt();
        this.dailyEntry = in2.readByte() != 0;
        this.duty = in2.readInt();
        this.share = in2.readInt();
        this.seq = in2.readInt();
        this.serviceId = in2.readInt();
        this.mode = in2.readInt();
        this.cPage = in2.readInt();
    }
}
