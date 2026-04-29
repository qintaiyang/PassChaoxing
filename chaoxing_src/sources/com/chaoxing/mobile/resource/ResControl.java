package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResControl implements Parcelable {
    public static final Parcelable.Creator<ResControl> CREATOR = new C20834a();
    private String accountKey;
    private int available;
    private String cataName;
    private String cataid;
    private int loginId;
    private String loginUrl;
    private int needLogin;
    private String otherConfig;
    private String usable;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ResControl$a */
    public class C20834a implements Parcelable.Creator<ResControl> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResControl createFromParcel(Parcel source) {
            return new ResControl(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResControl[] newArray(int size) {
            return new ResControl[size];
        }
    }

    public ResControl() {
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
            ResControl resControl = (ResControl) o11;
            if (this.available != resControl.available || this.loginId != resControl.loginId || this.needLogin != resControl.needLogin) {
                return false;
            }
            String str = this.accountKey;
            if (str == null ? resControl.accountKey != null : !str.equals(resControl.accountKey)) {
                return false;
            }
            String str2 = this.cataName;
            if (str2 == null ? resControl.cataName != null : !str2.equals(resControl.cataName)) {
                return false;
            }
            String str3 = this.cataid;
            if (str3 == null ? resControl.cataid != null : !str3.equals(resControl.cataid)) {
                return false;
            }
            String str4 = this.loginUrl;
            if (str4 == null ? resControl.loginUrl != null : !str4.equals(resControl.loginUrl)) {
                return false;
            }
            String str5 = this.otherConfig;
            if (str5 == null ? resControl.otherConfig != null : !str5.equals(resControl.otherConfig)) {
                return false;
            }
            String str6 = this.usable;
            String str7 = resControl.usable;
            if (str6 == null ? str7 == null : str6.equals(str7)) {
                return true;
            }
        }
        return false;
    }

    public ResControl(Parcel in2) {
        this.accountKey = in2.readString();
        this.available = in2.readInt();
        this.cataName = in2.readString();
        this.cataid = in2.readString();
        this.loginId = in2.readInt();
        this.loginUrl = in2.readString();
        this.needLogin = in2.readInt();
        this.otherConfig = in2.readString();
        this.usable = in2.readString();
    }

    public String getAccountKey() {
        return this.accountKey;
    }

    public int getAvailable() {
        return this.available;
    }

    public String getCataName() {
        return this.cataName;
    }

    public String getCataid() {
        return this.cataid;
    }

    public int getLoginId() {
        return this.loginId;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public int getNeedLogin() {
        return this.needLogin;
    }

    public String getOtherConfig() {
        return this.otherConfig;
    }

    public String getUsable() {
        return this.usable;
    }

    public int hashCode() {
        String str = this.accountKey;
        int iHashCode = (((str != null ? str.hashCode() : 0) * 31) + this.available) * 31;
        String str2 = this.cataName;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.cataid;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.loginId) * 31;
        String str4 = this.loginUrl;
        int iHashCode4 = (((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.needLogin) * 31;
        String str5 = this.otherConfig;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.usable;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public void setAccountKey(String accountKey) {
        this.accountKey = accountKey;
    }

    public void setAvailable(int available) {
        this.available = available;
    }

    public void setCataName(String cataName) {
        this.cataName = cataName;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setLoginId(int loginId) {
        this.loginId = loginId;
    }

    public void setLoginUrl(String loginUrl) {
        this.loginUrl = loginUrl;
    }

    public void setNeedLogin(int needLogin) {
        this.needLogin = needLogin;
    }

    public void setOtherConfig(String otherConfig) {
        this.otherConfig = otherConfig;
    }

    public void setUsable(String usable) {
        this.usable = usable;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.accountKey);
        dest.writeInt(this.available);
        dest.writeString(this.cataName);
        dest.writeString(this.cataid);
        dest.writeInt(this.loginId);
        dest.writeString(this.loginUrl);
        dest.writeInt(this.needLogin);
        dest.writeString(this.otherConfig);
        dest.writeString(this.usable);
    }
}
