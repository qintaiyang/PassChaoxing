package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchOnOffBean implements Parcelable {
    public static final Parcelable.Creator<PunchOnOffBean> CREATOR = new C19967a();
    private boolean endPunchOn;
    private boolean startPunchOn;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchOnOffBean$a */
    public class C19967a implements Parcelable.Creator<PunchOnOffBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchOnOffBean createFromParcel(Parcel in2) {
            return new PunchOnOffBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchOnOffBean[] newArray(int size) {
            return new PunchOnOffBean[size];
        }
    }

    public PunchOnOffBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PunchOnOffBean(Parcel in2) {
        this.startPunchOn = in2.readByte() != 0;
        this.endPunchOn = in2.readByte() != 0;
    }

    public boolean isEndPunchOn() {
        return this.endPunchOn;
    }

    public boolean isStartPunchOn() {
        return this.startPunchOn;
    }

    public void setEndPunchOn(boolean endPunchOn) {
        this.endPunchOn = endPunchOn;
    }

    public void setStartPunchOn(boolean startPunchOn) {
        this.startPunchOn = startPunchOn;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.startPunchOn ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.endPunchOn ? (byte) 1 : (byte) 0);
    }
}
