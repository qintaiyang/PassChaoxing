package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UnitConfigInfo implements Parcelable {
    public static final Parcelable.Creator<UnitConfigInfo> CREATOR = new C24094a();
    private int addressbookDataType;
    private int allowSendBySameUnitAndFollowedEachother;
    private int fid;
    private int forbidSendMessageBetweenStu;
    private int imProvider;
    private Mirror mirror;
    private String schoolname;
    private String uname;
    private int unitPrivate;
    private String webCourseUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.UnitConfigInfo$a */
    public class C24094a implements Parcelable.Creator<UnitConfigInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UnitConfigInfo createFromParcel(Parcel parcel) {
            return new UnitConfigInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UnitConfigInfo[] newArray(int i11) {
            return new UnitConfigInfo[i11];
        }
    }

    public UnitConfigInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnitConfigInfo(Parcel parcel) {
        this.imProvider = parcel.readInt();
        this.unitPrivate = parcel.readInt();
        this.mirror = (Mirror) parcel.readParcelable(Mirror.class.getClassLoader());
        this.fid = parcel.readInt();
        this.webCourseUrl = parcel.readString();
        this.schoolname = parcel.readString();
        this.uname = parcel.readString();
        this.addressbookDataType = parcel.readInt();
        this.forbidSendMessageBetweenStu = parcel.readInt();
        this.allowSendBySameUnitAndFollowedEachother = parcel.readInt();
    }

    public int getAddressbookDataType() {
        return this.addressbookDataType;
    }

    public int getAllowSendBySameUnitAndFollowedEachother() {
        return this.allowSendBySameUnitAndFollowedEachother;
    }

    public int getFid() {
        return this.fid;
    }

    public int getForbidSendMessageBetweenStu() {
        return this.forbidSendMessageBetweenStu;
    }

    public int getImProvider() {
        return this.imProvider;
    }

    public Mirror getMirror() {
        return this.mirror;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public String getUname() {
        return this.uname;
    }

    public int getUnitPrivate() {
        return this.unitPrivate;
    }

    public String getWebCourseUrl() {
        return this.webCourseUrl;
    }

    public void setAddressbookDataType(int i11) {
        this.addressbookDataType = i11;
    }

    public void setAllowSendBySameUnitAndFollowedEachother(int i11) {
        this.allowSendBySameUnitAndFollowedEachother = i11;
    }

    public void setFid(int i11) {
        this.fid = i11;
    }

    public void setForbidSendMessageBetweenStu(int i11) {
        this.forbidSendMessageBetweenStu = i11;
    }

    public void setImProvider(int i11) {
        this.imProvider = i11;
    }

    public void setMirror(Mirror mirror) {
        this.mirror = mirror;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public void setUname(String str) {
        this.uname = str;
    }

    public void setUnitPrivate(int i11) {
        this.unitPrivate = i11;
    }

    public void setWebCourseUrl(String str) {
        this.webCourseUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.imProvider);
        parcel.writeInt(this.unitPrivate);
        parcel.writeParcelable(this.mirror, i11);
        parcel.writeInt(this.fid);
        parcel.writeString(this.webCourseUrl);
        parcel.writeString(this.schoolname);
        parcel.writeString(this.uname);
        parcel.writeInt(this.addressbookDataType);
        parcel.writeInt(this.forbidSendMessageBetweenStu);
        parcel.writeInt(this.allowSendBySameUnitAndFollowedEachother);
    }
}
