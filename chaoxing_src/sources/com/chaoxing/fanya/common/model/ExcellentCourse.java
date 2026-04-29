package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ExcellentCourse implements Parcelable {
    public static final Parcelable.Creator<ExcellentCourse> CREATOR = new C7410a();
    private int courseId;
    private String imageurl;
    private String name;
    private String teacherfactor;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.ExcellentCourse$a */
    public class C7410a implements Parcelable.Creator<ExcellentCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ExcellentCourse createFromParcel(Parcel source) {
            return new ExcellentCourse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ExcellentCourse[] newArray(int size) {
            return new ExcellentCourse[size];
        }
    }

    public ExcellentCourse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ExcellentCourse(Parcel in2) {
        this.teacherfactor = in2.readString();
        this.imageurl = in2.readString();
        this.name = in2.readString();
        this.courseId = in2.readInt();
        this.url = in2.readString();
    }

    public int getCourseId() {
        return this.courseId;
    }

    public String getImageurl() {
        return this.imageurl;
    }

    public String getName() {
        return this.name;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public String getUrl() {
        return this.url;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTeacherfactor(String teacherfactor) {
        this.teacherfactor = teacherfactor;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.teacherfactor);
        dest.writeString(this.imageurl);
        dest.writeString(this.name);
        dest.writeInt(this.courseId);
        dest.writeString(this.url);
    }
}
