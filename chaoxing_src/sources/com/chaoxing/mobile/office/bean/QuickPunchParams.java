package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.util.C22766f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class QuickPunchParams implements Parcelable {
    public static final Parcelable.Creator<QuickPunchParams> CREATOR = new C19971a();
    private String address;
    private int automic;
    private int detectCheatOpen;
    private int duty;
    private int fid;
    private boolean hasAttendanceRules;
    private String latLng;
    private boolean punchCard;
    private String punchName;
    private List<PunchNameBean> punchNameList;
    private int punchValidType;
    private int seq;
    private String wifiMac;
    private String wifiName;
    private boolean wifiPunch;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.QuickPunchParams$a */
    public class C19971a implements Parcelable.Creator<QuickPunchParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public QuickPunchParams createFromParcel(Parcel in2) {
            return new QuickPunchParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public QuickPunchParams[] newArray(int size) {
            return new QuickPunchParams[size];
        }
    }

    public QuickPunchParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public QuickPunchParams(Parcel in2) {
        this.hasAttendanceRules = in2.readByte() != 0;
        this.punchCard = in2.readByte() != 0;
        this.seq = in2.readInt();
        this.latLng = in2.readString();
        this.wifiMac = in2.readString();
        this.wifiPunch = in2.readByte() != 0;
        this.address = in2.readString();
        this.wifiName = in2.readString();
        this.duty = in2.readInt();
        this.punchName = in2.readString();
        this.punchNameList = in2.createTypedArrayList(PunchNameBean.CREATOR);
        this.fid = in2.readInt();
        this.punchValidType = in2.readInt();
        this.detectCheatOpen = in2.readInt();
    }

    public String getAddress() {
        return this.address;
    }

    public int getAutomic() {
        return this.automic;
    }

    public int getDetectCheatOpen() {
        return this.detectCheatOpen;
    }

    public int getDuty() {
        return this.duty;
    }

    public String getEndName() {
        return !C22766f.m91330a(this.punchNameList) ? this.punchNameList.get(0).getEndName() : "";
    }

    public int getFid() {
        return this.fid;
    }

    public String getLatLng() {
        return this.latLng;
    }

    public String getPunchName() {
        return this.punchName;
    }

    public List<PunchNameBean> getPunchNameList() {
        return this.punchNameList;
    }

    public int getPunchValidType() {
        return this.punchValidType;
    }

    public int getSeq() {
        return this.seq;
    }

    public String getStartName() {
        return !C22766f.m91330a(this.punchNameList) ? this.punchNameList.get(0).getStartName() : "";
    }

    public String getWifiMac() {
        return this.wifiMac;
    }

    public String getWifiName() {
        return this.wifiName;
    }

    public boolean isPunchCard() {
        return this.punchCard;
    }

    public boolean isWifiPunch() {
        return this.wifiPunch;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAutomic(int automic) {
        this.automic = automic;
    }

    public void setDetectCheatOpen(int detectCheatOpen) {
        this.detectCheatOpen = detectCheatOpen;
    }

    public void setDuty(int duty) {
        this.duty = duty;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setHasAttendanceRules(boolean z11) {
        this.hasAttendanceRules = z11;
        setAutomic(!z11 ? 1 : 0);
    }

    public void setLatLng(String latLng) {
        this.latLng = latLng;
    }

    public void setPunchCard(boolean punchCard) {
        this.punchCard = punchCard;
    }

    public void setPunchName(String punchName) {
        this.punchName = punchName;
    }

    public void setPunchNameList(List<PunchNameBean> punchNameList) {
        this.punchNameList = punchNameList;
    }

    public void setPunchValidType(int punchValidType) {
        this.punchValidType = punchValidType;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setWifiMac(String wifiMac) {
        this.wifiMac = wifiMac;
    }

    public void setWifiName(String wifiName) {
        this.wifiName = wifiName;
    }

    public void setWifiPunch(boolean wifiPunch) {
        this.wifiPunch = wifiPunch;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.hasAttendanceRules ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.punchCard ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.seq);
        parcel.writeString(this.latLng);
        parcel.writeString(this.wifiMac);
        parcel.writeByte(this.wifiPunch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.address);
        parcel.writeString(this.wifiName);
        parcel.writeInt(this.duty);
        parcel.writeString(this.punchName);
        parcel.writeTypedList(this.punchNameList);
        parcel.writeInt(this.fid);
        parcel.writeInt(this.punchValidType);
        parcel.writeInt(this.detectCheatOpen);
    }
}
