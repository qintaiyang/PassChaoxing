package com.chaoxing.mobile.intelligentclassroom.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScreenInfo implements Parcelable {
    public static final int ALLOW_SCREEN = 0;
    public static final Parcelable.Creator<ScreenInfo> CREATOR = new C16106a();
    public static final int NOT_ALLOWED_SCREEN = 1;

    /* renamed from: ip */
    private String f57654ip;
    private boolean isChecked;
    private String pcname;
    private int role;
    private int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.bean.ScreenInfo$a */
    public class C16106a implements Parcelable.Creator<ScreenInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScreenInfo createFromParcel(Parcel source) {
            return new ScreenInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScreenInfo[] newArray(int size) {
            return new ScreenInfo[size];
        }
    }

    public ScreenInfo() {
        this.pcname = "";
        this.f57654ip = "";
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
            ScreenInfo screenInfo = (ScreenInfo) o11;
            if (this.pcname.equals(screenInfo.pcname) && this.f57654ip.equals(screenInfo.f57654ip)) {
                return true;
            }
        }
        return false;
    }

    public String getIp() {
        return this.f57654ip;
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
        return Objects.hash(this.pcname, this.f57654ip);
    }

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean checked) {
        this.isChecked = checked;
    }

    public void setIp(String ip2) {
        this.f57654ip = ip2;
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
        parcel.writeString(this.f57654ip);
        parcel.writeInt(this.status);
        parcel.writeInt(this.role);
        parcel.writeByte(this.isChecked ? (byte) 1 : (byte) 0);
    }

    public ScreenInfo(Parcel in2) {
        this.pcname = "";
        this.f57654ip = "";
        this.pcname = in2.readString();
        this.f57654ip = in2.readString();
        this.status = in2.readInt();
        this.role = in2.readInt();
        this.isChecked = in2.readByte() != 0;
    }
}
