package com.chaoxing.mobile.personal.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class JobPosition implements Parcelable {
    public static final Parcelable.Creator<JobPosition> CREATOR = new C20301a();

    /* renamed from: id */
    private long f74894id;
    private String text;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.model.JobPosition$a */
    public class C20301a implements Parcelable.Creator<JobPosition> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JobPosition createFromParcel(Parcel in2) {
            return new JobPosition(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JobPosition[] newArray(int size) {
            return new JobPosition[size];
        }
    }

    public JobPosition() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JobPosition(Parcel in2) {
        this.f74894id = in2.readLong();
        this.text = in2.readString();
    }

    public long getId() {
        return this.f74894id;
    }

    public String getText() {
        return this.text;
    }

    public void setId(long id2) {
        this.f74894id = id2;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.f74894id);
        dest.writeString(this.text);
    }
}
