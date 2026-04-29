package com.chaoxing.mobile.intelligentclassroomfeitu.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.toofifi.mobile.bean.DeviceInfo;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeituScreenInfo implements Parcelable {
    public static final int ALLOW_SCREEN = 0;
    public static final Parcelable.Creator<FeituScreenInfo> CREATOR = new C16226a();
    public static final int NOT_ALLOWED_SCREEN = 1;
    private DeviceInfo deviceInfo;

    /* renamed from: ip */
    private String f58072ip;
    private boolean isChecked;
    private String pcname;
    private int role;
    private int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.bean.FeituScreenInfo$a */
    public class C16226a implements Parcelable.Creator<FeituScreenInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FeituScreenInfo createFromParcel(Parcel source) {
            return new FeituScreenInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FeituScreenInfo[] newArray(int size) {
            return new FeituScreenInfo[size];
        }
    }

    public FeituScreenInfo() {
        this.pcname = "";
        this.f58072ip = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            FeituScreenInfo feituScreenInfo = (FeituScreenInfo) o11;
            if (this.pcname.equals(feituScreenInfo.pcname) && this.f58072ip.equals(feituScreenInfo.f58072ip)) {
                return true;
            }
        }
        return false;
    }

    public DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public String getIp() {
        return this.f58072ip;
    }

    public String getPcname() {
        return this.pcname;
    }

    public int getRole() {
        return this.role;
    }

    public int getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Objects.hash(this.pcname, this.f58072ip);
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean checked) {
        this.isChecked = checked;
    }

    public void setDeviceInfo(DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public void setIp(String ip2) {
        this.f58072ip = ip2;
    }

    public void setPcname(String pcname) {
        this.pcname = pcname;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.pcname);
        parcel.writeString(this.f58072ip);
        parcel.writeInt(this.status);
        parcel.writeInt(this.role);
        parcel.writeByte(this.isChecked ? (byte) 1 : (byte) 0);
    }

    public FeituScreenInfo(Parcel in2) {
        this.pcname = "";
        this.f58072ip = "";
        this.pcname = in2.readString();
        this.f58072ip = in2.readString();
        this.status = in2.readInt();
        this.role = in2.readInt();
        this.isChecked = in2.readByte() != 0;
    }
}
