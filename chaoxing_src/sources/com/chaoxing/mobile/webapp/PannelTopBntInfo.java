package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PannelTopBntInfo implements Parcelable {
    public static final Parcelable.Creator<PannelTopBntInfo> CREATOR = new C22859a();
    private String logo;
    private String msgType;
    private String name;
    private int state;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.PannelTopBntInfo$a */
    public class C22859a implements Parcelable.Creator<PannelTopBntInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PannelTopBntInfo createFromParcel(Parcel in2) {
            return new PannelTopBntInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PannelTopBntInfo[] newArray(int size) {
            return new PannelTopBntInfo[size];
        }
    }

    public PannelTopBntInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PannelTopBntInfo(String name) {
        this.name = name;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMsgType() {
        return this.msgType;
    }

    public String getName() {
        return this.name;
    }

    public int getState() {
        return this.state;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setState(int state) {
        this.state = state;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeInt(this.state);
        dest.writeString(this.msgType);
    }

    public PannelTopBntInfo(Parcel in2) {
        this.logo = in2.readString();
        this.name = in2.readString();
        this.state = in2.readInt();
        this.msgType = in2.readString();
    }
}
