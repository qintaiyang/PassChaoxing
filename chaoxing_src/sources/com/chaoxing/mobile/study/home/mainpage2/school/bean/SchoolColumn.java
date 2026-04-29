package com.chaoxing.mobile.study.home.mainpage2.school.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SchoolColumn implements Parcelable {
    public static final Parcelable.Creator<SchoolColumn> CREATOR = new C22483a();

    /* renamed from: id */
    private String f82958id;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolColumn$a */
    public class C22483a implements Parcelable.Creator<SchoolColumn> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SchoolColumn createFromParcel(Parcel in2) {
            return new SchoolColumn(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SchoolColumn[] newArray(int size) {
            return new SchoolColumn[size];
        }
    }

    public SchoolColumn() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SchoolColumn(Parcel in2) {
        this.f82958id = in2.readString();
        this.title = in2.readString();
    }

    public boolean equals(Object o11) {
        if (o11 == null || getClass() != o11.getClass()) {
            return false;
        }
        return Objects.equals(this.f82958id, ((SchoolColumn) o11).f82958id);
    }

    public String getId() {
        return this.f82958id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(String id2) {
        this.f82958id = id2;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f82958id);
        dest.writeString(this.title);
    }
}
