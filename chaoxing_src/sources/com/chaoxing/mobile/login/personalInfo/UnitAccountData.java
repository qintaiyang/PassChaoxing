package com.chaoxing.mobile.login.personalInfo;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UnitAccountData implements Parcelable {
    public static final int CERTIFY_STATUS_DOING = 2;
    public static final int CERTIFY_STATUS_DONE = 1;
    public static final int CERTIFY_STATUS_FAIL = 3;
    public static final int CERTIFY_STATUS_UNDO = 0;
    public static final Parcelable.Creator<UnitAccountData> CREATOR = new C16821a();
    private List<UnitItem> fids;
    private int isCertify;
    private int lastfid;
    private String lastschoolname;
    private String lastuname;
    private String openid1;
    private String openid2;
    private String openid4;
    private String trustuname;
    private String trustunitname;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.UnitAccountData$a */
    public class C16821a implements Parcelable.Creator<UnitAccountData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitAccountData createFromParcel(Parcel in2) {
            return new UnitAccountData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitAccountData[] newArray(int size) {
            return new UnitAccountData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<UnitItem> getFids() {
        return this.fids;
    }

    public int getIsCertify() {
        return this.isCertify;
    }

    public int getLastfid() {
        return this.lastfid;
    }

    public String getLastschoolname() {
        return this.lastschoolname;
    }

    public String getLastuname() {
        return this.lastuname;
    }

    public String getOpenid1() {
        return this.openid1;
    }

    public String getOpenid2() {
        return this.openid2;
    }

    public String getOpenid4() {
        return this.openid4;
    }

    public String getTrustuname() {
        return this.trustuname;
    }

    public String getTrustunitname() {
        return this.trustunitname;
    }

    public String getUname() {
        return this.uname;
    }

    public void setFids(List<UnitItem> fids) {
        this.fids = fids;
    }

    public void setIsCertify(int isCertify) {
        this.isCertify = isCertify;
    }

    public void setLastfid(int lastfid) {
        this.lastfid = lastfid;
    }

    public void setLastschoolname(String lastschoolname) {
        this.lastschoolname = lastschoolname;
    }

    public void setLastuname(String lastuname) {
        this.lastuname = lastuname;
    }

    public void setOpenid1(String openid1) {
        this.openid1 = openid1;
    }

    public void setOpenid2(String openid2) {
        this.openid2 = openid2;
    }

    public void setOpenid4(String openid4) {
        this.openid4 = openid4;
    }

    public void setTrustuname(String trustuname) {
        this.trustuname = trustuname;
    }

    public void setTrustunitname(String trustunitname) {
        this.trustunitname = trustunitname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uname);
        dest.writeString(this.openid4);
        dest.writeString(this.openid1);
        dest.writeString(this.openid2);
        dest.writeInt(this.isCertify);
        dest.writeInt(this.lastfid);
        dest.writeString(this.lastschoolname);
        dest.writeString(this.lastuname);
        dest.writeString(this.trustuname);
        dest.writeString(this.trustunitname);
        dest.writeTypedList(this.fids);
    }

    public UnitAccountData(Parcel in2) {
        this.lastfid = -1;
        this.uname = in2.readString();
        this.openid4 = in2.readString();
        this.openid1 = in2.readString();
        this.openid2 = in2.readString();
        this.isCertify = in2.readInt();
        this.lastfid = in2.readInt();
        this.lastschoolname = in2.readString();
        this.lastuname = in2.readString();
        this.trustuname = in2.readString();
        this.trustunitname = in2.readString();
        this.fids = in2.createTypedArrayList(UnitItem.CREATOR);
    }
}
