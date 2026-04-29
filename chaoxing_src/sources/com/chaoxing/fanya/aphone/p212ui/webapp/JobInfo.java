package com.chaoxing.fanya.aphone.p212ui.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class JobInfo implements Parcelable {
    public static final Parcelable.Creator<JobInfo> CREATOR = new C7386a();
    private boolean isPass;
    private String jobid;
    private String jtoken;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.webapp.JobInfo$a */
    public class C7386a implements Parcelable.Creator<JobInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JobInfo createFromParcel(Parcel source) {
            return new JobInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JobInfo[] newArray(int size) {
            return new JobInfo[size];
        }
    }

    public JobInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JobInfo(Parcel in2) {
        this.jobid = in2.readString();
        this.isPass = in2.readByte() != 0;
        this.jtoken = in2.readString();
    }

    public String getJobid() {
        return this.jobid;
    }

    public String getJtoken() {
        return this.jtoken;
    }

    public boolean isPass() {
        return this.isPass;
    }

    public void setJobid(String jobid) {
        this.jobid = jobid;
    }

    public void setJtoken(String jtoken) {
        this.jtoken = jtoken;
    }

    public void setPass(boolean pass) {
        this.isPass = pass;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.jobid);
        parcel.writeByte(this.isPass ? (byte) 1 : (byte) 0);
        parcel.writeString(this.jtoken);
    }
}
