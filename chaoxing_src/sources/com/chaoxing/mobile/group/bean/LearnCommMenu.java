package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LearnCommMenu implements Parcelable {
    public static final Parcelable.Creator<LearnCommMenu> CREATOR = new C13703a();
    private String logoUrl;
    private String operateType;
    private String showName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.LearnCommMenu$a */
    public class C13703a implements Parcelable.Creator<LearnCommMenu> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LearnCommMenu createFromParcel(Parcel source) {
            return new LearnCommMenu(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LearnCommMenu[] newArray(int size) {
            return new LearnCommMenu[size];
        }
    }

    public LearnCommMenu() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LearnCommMenu(Parcel in2) {
        this.showName = in2.readString();
        this.operateType = in2.readString();
        this.logoUrl = in2.readString();
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getOperateType() {
        return this.operateType;
    }

    public String getShowName() {
        return this.showName;
    }

    public void setLogoUrl(String pLogoUrl) {
        this.logoUrl = pLogoUrl;
    }

    public void setOperateType(String pOperateType) {
        this.operateType = pOperateType;
    }

    public void setShowName(String pShowName) {
        this.showName = pShowName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.showName);
        dest.writeString(this.operateType);
        dest.writeString(this.logoUrl);
    }
}
