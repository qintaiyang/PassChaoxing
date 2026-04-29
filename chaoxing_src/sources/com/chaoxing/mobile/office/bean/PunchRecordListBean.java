package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchRecordListBean implements Parcelable {
    public static final Parcelable.Creator<PunchRecordListBean> CREATOR = new C19970a();
    private int[] autoPunchNodeList;
    private List<PunchRecord> clockinList;
    private boolean isManager;
    private List<PunchRecord> leaveAndGoOutUsers;
    private List<PunchRecord> punchList;
    private List<PunchNameBean> punchNameList;
    private List<PunchOnOffBean> punchOnOff;
    private int punchShowStatus;
    private String punchTimeStr;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchRecordListBean$a */
    public class C19970a implements Parcelable.Creator<PunchRecordListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchRecordListBean createFromParcel(Parcel in2) {
            return new PunchRecordListBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchRecordListBean[] newArray(int size) {
            return new PunchRecordListBean[size];
        }
    }

    public PunchRecordListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PunchRecordListBean(Parcel in2) {
        Parcelable.Creator<PunchRecord> creator = PunchRecord.CREATOR;
        this.clockinList = in2.createTypedArrayList(creator);
        this.punchList = in2.createTypedArrayList(creator);
        this.punchNameList = in2.createTypedArrayList(PunchNameBean.CREATOR);
        this.isManager = in2.readByte() != 0;
        this.punchTimeStr = in2.readString();
        this.punchShowStatus = in2.readInt();
        this.punchOnOff = in2.createTypedArrayList(PunchOnOffBean.CREATOR);
        this.leaveAndGoOutUsers = in2.createTypedArrayList(creator);
        this.autoPunchNodeList = in2.createIntArray();
    }

    public int[] getAutoPunchNodeList() {
        return this.autoPunchNodeList;
    }

    public List<PunchRecord> getClockinList() {
        return this.clockinList;
    }

    public List<PunchRecord> getLeaveAndGoOutUsers() {
        return this.leaveAndGoOutUsers;
    }

    public List<PunchRecord> getPunchList() {
        return this.punchList;
    }

    public List<PunchNameBean> getPunchNameList() {
        return this.punchNameList;
    }

    public List<PunchOnOffBean> getPunchOnOff() {
        return this.punchOnOff;
    }

    public int getPunchShowStatus() {
        return this.punchShowStatus;
    }

    public String getPunchTimeStr() {
        return this.punchTimeStr;
    }

    public boolean isManager() {
        return this.isManager;
    }

    public void setAutoPunchNodeList(int[] autoPunchNodeList) {
        this.autoPunchNodeList = autoPunchNodeList;
    }

    public void setClockinList(List<PunchRecord> clockinList) {
        this.clockinList = clockinList;
    }

    public void setLeaveAndGoOutUsers(List<PunchRecord> leaveAndGoOutUsers) {
        this.leaveAndGoOutUsers = leaveAndGoOutUsers;
    }

    public void setManager(boolean manager) {
        this.isManager = manager;
    }

    public void setPunchList(List<PunchRecord> punchList) {
        this.punchList = punchList;
    }

    public void setPunchNameList(List<PunchNameBean> punchNameList) {
        this.punchNameList = punchNameList;
    }

    public void setPunchOnOff(List<PunchOnOffBean> punchOnOff) {
        this.punchOnOff = punchOnOff;
    }

    public void setPunchShowStatus(int punchShowStatus) {
        this.punchShowStatus = punchShowStatus;
    }

    public void setPunchTimeStr(String punchTimeStr) {
        this.punchTimeStr = punchTimeStr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.clockinList);
        parcel.writeTypedList(this.punchList);
        parcel.writeTypedList(this.punchNameList);
        parcel.writeByte(this.isManager ? (byte) 1 : (byte) 0);
        parcel.writeString(this.punchTimeStr);
        parcel.writeInt(this.punchShowStatus);
        parcel.writeTypedList(this.punchOnOff);
        parcel.writeTypedList(this.leaveAndGoOutUsers);
        parcel.writeIntArray(this.autoPunchNodeList);
    }
}
