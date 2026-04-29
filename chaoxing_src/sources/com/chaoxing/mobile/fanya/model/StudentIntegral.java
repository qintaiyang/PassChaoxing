package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentIntegral implements Parcelable {
    public static final Parcelable.Creator<StudentIntegral> CREATOR = new C12296a();
    private float score;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.StudentIntegral$a */
    public class C12296a implements Parcelable.Creator<StudentIntegral> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentIntegral createFromParcel(Parcel in2) {
            return new StudentIntegral(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentIntegral[] newArray(int size) {
            return new StudentIntegral[size];
        }
    }

    public StudentIntegral() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentIntegral(Parcel in2) {
        this.uid = in2.readString();
        this.score = in2.readFloat();
    }

    public float getScore() {
        return this.score;
    }

    public String getUid() {
        return this.uid;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeFloat(this.score);
    }
}
