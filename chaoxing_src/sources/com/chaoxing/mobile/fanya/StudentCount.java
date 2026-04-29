package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentCount implements Parcelable {
    public static final Parcelable.Creator<StudentCount> CREATOR = new C12255a();
    private int pcount;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.StudentCount$a */
    public class C12255a implements Parcelable.Creator<StudentCount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentCount createFromParcel(Parcel in2) {
            return new StudentCount(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentCount[] newArray(int size) {
            return new StudentCount[size];
        }
    }

    public StudentCount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentCount(Parcel in2) {
        this.pcount = in2.readInt();
        this.url = in2.readString();
    }

    public int getPcount() {
        return this.pcount;
    }

    public String getUrl() {
        return this.url;
    }

    public void setPcount(int pcount) {
        this.pcount = pcount;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.pcount);
        dest.writeString(this.url);
    }
}
