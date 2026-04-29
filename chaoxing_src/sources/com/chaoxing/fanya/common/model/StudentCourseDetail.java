package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentCourseDetail implements Parcelable {
    public static final Parcelable.Creator<StudentCourseDetail> CREATOR = new C7421a();
    private String right;
    private List<Content> subtitle;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.StudentCourseDetail$a */
    public class C7421a implements Parcelable.Creator<StudentCourseDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentCourseDetail createFromParcel(Parcel source) {
            return new StudentCourseDetail(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentCourseDetail[] newArray(int size) {
            return new StudentCourseDetail[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getRight() {
        return this.right;
    }

    public List<Content> getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public void setRight(String right) {
        this.right = right;
    }

    public void setSubtitle(List<Content> subtitle) {
        this.subtitle = subtitle;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.right);
        dest.writeString(this.title);
        dest.writeList(this.subtitle);
    }

    public StudentCourseDetail(Parcel in2) {
        this.right = in2.readString();
        this.title = in2.readString();
        ArrayList arrayList = new ArrayList();
        this.subtitle = arrayList;
        in2.readList(arrayList, Content.class.getClassLoader());
    }
}
