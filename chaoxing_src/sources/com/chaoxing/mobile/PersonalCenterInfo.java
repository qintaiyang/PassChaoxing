package com.chaoxing.mobile;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PersonalCenterInfo implements Parcelable {
    public static final Parcelable.Creator<PersonalCenterInfo> CREATOR = new C8206a();
    private String opaclendurl;
    private String showName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.PersonalCenterInfo$a */
    public class C8206a implements Parcelable.Creator<PersonalCenterInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PersonalCenterInfo createFromParcel(Parcel source) {
            return new PersonalCenterInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersonalCenterInfo[] newArray(int size) {
            return new PersonalCenterInfo[size];
        }
    }

    public PersonalCenterInfo(Parcel source) {
        this.opaclendurl = source.readString();
        this.showName = source.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getOpaclendurl() {
        return this.opaclendurl;
    }

    public String getShowName() {
        return this.showName;
    }

    public void setOpaclendurl(String opaclendurl) {
        this.opaclendurl = opaclendurl;
    }

    public void setShowName(String showName) {
        this.showName = showName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.opaclendurl);
        dest.writeString(this.showName);
    }

    public PersonalCenterInfo() {
    }
}
