package com.chaoxing.mobile.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AgreeConfig implements Parcelable {
    public static final Parcelable.Creator<AgreeConfig> CREATOR = new C8215a();
    private int agreeLevel;
    private String agreeVersion;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.AgreeConfig$a */
    public class C8215a implements Parcelable.Creator<AgreeConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AgreeConfig createFromParcel(Parcel in2) {
            return new AgreeConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AgreeConfig[] newArray(int size) {
            return new AgreeConfig[size];
        }
    }

    public AgreeConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AgreeConfig(Parcel in2) {
        this.agreeVersion = in2.readString();
        this.agreeLevel = in2.readInt();
    }

    public int getAgreeLevel() {
        return this.agreeLevel;
    }

    public String getAgreeVersion() {
        return this.agreeVersion;
    }

    public void setAgreeLevel(int agreeLevel) {
        this.agreeLevel = agreeLevel;
    }

    public void setAgreeVersion(String agreeVersion) {
        this.agreeVersion = agreeVersion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.agreeVersion);
        dest.writeInt(this.agreeLevel);
    }
}
