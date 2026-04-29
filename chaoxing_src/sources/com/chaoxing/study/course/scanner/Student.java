package com.chaoxing.study.course.scanner;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Student implements Cardholder {
    public static final Parcelable.Creator<Student> CREATOR = new C24564a();
    private String codeNum;
    private String name;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.Student$a */
    public class C24564a implements Parcelable.Creator<Student> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Student createFromParcel(Parcel parcel) {
            return new Student(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Student[] newArray(int i11) {
            return new Student[i11];
        }
    }

    public Student() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Student(Parcel parcel) {
        this.uid = parcel.readString();
        this.codeNum = parcel.readString();
        this.name = parcel.readString();
    }

    public String getCodeNum() {
        return this.codeNum;
    }

    public String getName() {
        return this.name;
    }

    public String getUid() {
        return this.uid;
    }

    public void setCodeNum(String str) {
        this.codeNum = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeString(this.codeNum);
        parcel.writeString(this.name);
    }
}
