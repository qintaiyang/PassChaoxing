package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WfwUnitConfig implements Parcelable {
    public static final Parcelable.Creator<WfwUnitConfig> CREATOR = new C21078a();
    private String wfwUnitName;
    private String wfwfid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.WfwUnitConfig$a */
    public class C21078a implements Parcelable.Creator<WfwUnitConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WfwUnitConfig createFromParcel(Parcel in2) {
            return new WfwUnitConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WfwUnitConfig[] newArray(int size) {
            return new WfwUnitConfig[size];
        }
    }

    public WfwUnitConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WfwUnitConfig(Parcel in2) {
        this.wfwfid = in2.readString();
        this.wfwUnitName = in2.readString();
    }

    public String getWfwUnitName() {
        return this.wfwUnitName;
    }

    public String getWfwfid() {
        return this.wfwfid;
    }

    public void setWfwUnitName(String wfwUnitName) {
        this.wfwUnitName = wfwUnitName;
    }

    public void setWfwfid(String wfwfid) {
        this.wfwfid = wfwfid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.wfwfid);
        dest.writeString(this.wfwUnitName);
    }
}
