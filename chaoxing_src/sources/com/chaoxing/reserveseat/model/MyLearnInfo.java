package com.chaoxing.reserveseat.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyLearnInfo implements Parcelable {
    public static final Parcelable.Creator<MyLearnInfo> CREATOR = new C23988a();
    private ReserveInfo apm;
    private int haveAppointmentAtThisMonth;
    private int readerCountBeyondByMe;
    private int readerCountBeyondMe;
    private int totalLearningMinutes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reserveseat.model.MyLearnInfo$a */
    public class C23988a implements Parcelable.Creator<MyLearnInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MyLearnInfo createFromParcel(Parcel parcel) {
            return new MyLearnInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MyLearnInfo[] newArray(int i11) {
            return new MyLearnInfo[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReserveInfo getApm() {
        return this.apm;
    }

    public int getHaveAppointmentAtThisMonth() {
        return this.haveAppointmentAtThisMonth;
    }

    public int getReaderCountBeyondByMe() {
        return this.readerCountBeyondByMe;
    }

    public int getReaderCountBeyondMe() {
        return this.readerCountBeyondMe;
    }

    public int getTotalLearningMinutes() {
        return this.totalLearningMinutes;
    }

    public void setApm(ReserveInfo reserveInfo) {
        this.apm = reserveInfo;
    }

    public void setHaveAppointmentAtThisMonth(int i11) {
        this.haveAppointmentAtThisMonth = i11;
    }

    public void setReaderCountBeyondByMe(int i11) {
        this.readerCountBeyondByMe = i11;
    }

    public void setReaderCountBeyondMe(int i11) {
        this.readerCountBeyondMe = i11;
    }

    public void setTotalLearningMinutes(int i11) {
        this.totalLearningMinutes = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.readerCountBeyondByMe);
        parcel.writeInt(this.readerCountBeyondMe);
        parcel.writeInt(this.haveAppointmentAtThisMonth);
        parcel.writeInt(this.totalLearningMinutes);
        parcel.writeParcelable(this.apm, i11);
    }

    public MyLearnInfo(Parcel parcel) {
        this.readerCountBeyondByMe = parcel.readInt();
        this.readerCountBeyondMe = parcel.readInt();
        this.haveAppointmentAtThisMonth = parcel.readInt();
        this.totalLearningMinutes = parcel.readInt();
        this.apm = (ReserveInfo) parcel.readParcelable(ReserveInfo.class.getClassLoader());
    }
}
