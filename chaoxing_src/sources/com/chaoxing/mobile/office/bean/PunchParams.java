package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.location.BDLocation;
import com.baidu.mapapi.search.core.PoiInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchParams implements Parcelable {
    public static final Parcelable.Creator<PunchParams> CREATOR = new C19968a();
    private boolean abnormalPunch;
    private BDLocation bdLocation;
    private BluetoothInfoBean bluetoothInfo;
    private boolean bluetoothPunch;
    private int duty;
    private String facePictureBase64;
    private int fid;
    private boolean locationPunch;
    private String objectId;
    private PoiInfo poiInfo;
    private PunchRecord punchRecord;
    private int punchValidType;
    private String remark;
    private int seq;
    private int shouldPunchPosition;
    private boolean showIcon;
    private int updatePunchPosition;
    private WiFiBean wiFiBean;
    private boolean wiFiPunch;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchParams$a */
    public class C19968a implements Parcelable.Creator<PunchParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchParams createFromParcel(Parcel in2) {
            return new PunchParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchParams[] newArray(int size) {
            return new PunchParams[size];
        }
    }

    public PunchParams() {
        this.updatePunchPosition = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BDLocation getBdLocation() {
        return this.bdLocation;
    }

    public BluetoothInfoBean getBluetoothInfo() {
        return this.bluetoothInfo;
    }

    public int getDuty() {
        return this.duty;
    }

    public String getFacePictureBase64() {
        return this.facePictureBase64;
    }

    public int getFid() {
        return this.fid;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public PunchRecord getPunchRecord() {
        return this.punchRecord;
    }

    public int getPunchValidType() {
        return this.punchValidType;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getSeq() {
        return this.seq;
    }

    public int getUpdatePunchPosition() {
        return this.updatePunchPosition;
    }

    public WiFiBean getWiFiBean() {
        return this.wiFiBean;
    }

    public boolean isAbnormalPunch() {
        return this.abnormalPunch;
    }

    public boolean isBluetoothPunch() {
        return this.bluetoothPunch;
    }

    public boolean isLocationPunch() {
        return this.locationPunch;
    }

    public boolean isShowIcon() {
        return this.showIcon;
    }

    public boolean isUpdatePunch() {
        return this.updatePunchPosition != -1;
    }

    public boolean isWiFiPunch() {
        return this.wiFiPunch;
    }

    public void setAbnormalPunch(boolean abnormalPunch) {
        this.abnormalPunch = abnormalPunch;
    }

    public void setBdLocation(BDLocation bdLocation) {
        this.bdLocation = bdLocation;
    }

    public void setBluetoothInfo(BluetoothInfoBean bluetoothInfo) {
        this.bluetoothInfo = bluetoothInfo;
    }

    public void setBluetoothPunch(boolean bluetoothPunch) {
        this.bluetoothPunch = bluetoothPunch;
    }

    public void setDuty(int duty) {
        this.duty = duty;
    }

    public void setFacePictureBase64(String facePictureBase64) {
        this.facePictureBase64 = facePictureBase64;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setLocationPunch(boolean locationPunch) {
        this.locationPunch = locationPunch;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPoiInfo(PoiInfo poiInfo) {
        this.poiInfo = poiInfo;
    }

    public void setPunchRecord(PunchRecord punchRecord) {
        this.punchRecord = punchRecord;
    }

    public void setPunchValidType(int punchValidType) {
        this.punchValidType = punchValidType;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setShouldPunchPosition(int shouldPunchPosition) {
        this.shouldPunchPosition = shouldPunchPosition;
    }

    public void setShowIcon(boolean showIcon) {
        this.showIcon = showIcon;
    }

    public void setUpdatePunchPosition(int position) {
        this.updatePunchPosition = position;
    }

    public void setWiFiBean(WiFiBean wiFiBean) {
        this.wiFiBean = wiFiBean;
    }

    public void setWiFiPunch(boolean wiFiPunch) {
        this.wiFiPunch = wiFiPunch;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.updatePunchPosition);
        parcel.writeByte(this.abnormalPunch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.remark);
        parcel.writeString(this.objectId);
        parcel.writeParcelable(this.bdLocation, i11);
        parcel.writeParcelable(this.poiInfo, i11);
        parcel.writeByte(this.showIcon ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.duty);
        parcel.writeInt(this.seq);
        parcel.writeParcelable(this.punchRecord, i11);
        parcel.writeInt(this.shouldPunchPosition);
        parcel.writeByte(this.wiFiPunch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.facePictureBase64);
        parcel.writeParcelable(this.wiFiBean, i11);
        parcel.writeByte(this.bluetoothPunch ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.bluetoothInfo, i11);
        parcel.writeByte(this.locationPunch ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.fid);
        parcel.writeInt(this.punchValidType);
    }

    public PunchParams(Parcel in2) {
        this.updatePunchPosition = -1;
        this.updatePunchPosition = in2.readInt();
        this.abnormalPunch = in2.readByte() != 0;
        this.remark = in2.readString();
        this.objectId = in2.readString();
        this.bdLocation = (BDLocation) in2.readParcelable(BDLocation.class.getClassLoader());
        this.poiInfo = (PoiInfo) in2.readParcelable(PoiInfo.class.getClassLoader());
        this.showIcon = in2.readByte() != 0;
        this.duty = in2.readInt();
        this.seq = in2.readInt();
        this.punchRecord = (PunchRecord) in2.readParcelable(PunchRecord.class.getClassLoader());
        this.shouldPunchPosition = in2.readInt();
        this.wiFiPunch = in2.readByte() != 0;
        this.facePictureBase64 = in2.readString();
        this.wiFiBean = (WiFiBean) in2.readParcelable(WiFiBean.class.getClassLoader());
        this.bluetoothPunch = in2.readByte() != 0;
        this.bluetoothInfo = (BluetoothInfoBean) in2.readParcelable(BluetoothInfoBean.class.getClassLoader());
        this.locationPunch = in2.readByte() != 0;
        this.fid = in2.readInt();
        this.punchValidType = in2.readInt();
    }
}
