package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseCloneJson implements Parcelable {
    public static final Parcelable.Creator<CourseCloneJson> CREATOR = new C8289a();
    private String cloneCourseUrl;
    private String verificationUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.CourseCloneJson$a */
    public class C8289a implements Parcelable.Creator<CourseCloneJson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseCloneJson createFromParcel(Parcel parcel) {
            return new CourseCloneJson(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseCloneJson[] newArray(int i11) {
            return new CourseCloneJson[i11];
        }
    }

    public CourseCloneJson() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseCloneJson(Parcel parcel) {
        this.cloneCourseUrl = parcel.readString();
        this.verificationUrl = parcel.readString();
    }

    public String getCloneCourseUrl() {
        return this.cloneCourseUrl;
    }

    public String getVerificationUrl() {
        return this.verificationUrl;
    }

    public void setCloneCourseUrl(String str) {
        this.cloneCourseUrl = str;
    }

    public void setVerificationUrl(String str) {
        this.verificationUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.cloneCourseUrl);
        parcel.writeString(this.verificationUrl);
    }
}
