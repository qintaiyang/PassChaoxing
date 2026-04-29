package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViolationPerson implements Parcelable {
    public static final Parcelable.Creator<ViolationPerson> CREATOR = new C11273a();
    private long violationCountTime;
    private String violationPuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.ViolationPerson$a */
    public class C11273a implements Parcelable.Creator<ViolationPerson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ViolationPerson createFromParcel(Parcel in2) {
            return new ViolationPerson(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ViolationPerson[] newArray(int size) {
            return new ViolationPerson[size];
        }
    }

    public ViolationPerson(Parcel in2) {
        this.violationCountTime = 5000L;
        this.violationPuid = in2.readString();
        this.violationCountTime = in2.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getViolationPuid() {
        return this.violationPuid;
    }

    public void setViolationCountTime(long violationCountTime) {
        this.violationCountTime = violationCountTime;
        C6335d.m22919d().mo22909i("violationPerson", "------setViolationCountTime------violationCountTime==" + violationCountTime);
    }

    public void setViolationPuid(String violationPuid) {
        this.violationPuid = violationPuid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.violationPuid);
        parcel.writeLong(this.violationCountTime);
    }

    public long getViolationCountTime() {
        C6335d.m22919d().mo22909i("violationPerson", "------getViolationCountTime------violationCountTime==" + this.violationCountTime);
        return this.violationCountTime;
    }

    public ViolationPerson() {
        this.violationCountTime = 5000L;
    }

    public ViolationPerson(String violationPuid, long violationCountTime) {
        this.violationPuid = violationPuid;
        this.violationCountTime = violationCountTime;
        C6335d.m22919d().mo22909i("violationPerson", "------ViolationPerson------violationCountTime==" + violationCountTime);
    }
}
