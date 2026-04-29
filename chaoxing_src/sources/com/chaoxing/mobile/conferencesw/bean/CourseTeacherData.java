package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTeacherData implements Parcelable {
    public static final Parcelable.Creator<CourseTeacherData> CREATOR = new C11249a();
    public int count;
    public List<CourseTeacher> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.CourseTeacherData$a */
    public class C11249a implements Parcelable.Creator<CourseTeacherData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseTeacherData createFromParcel(Parcel in2) {
            return new CourseTeacherData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseTeacherData[] newArray(int size) {
            return new CourseTeacherData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
        dest.writeInt(this.count);
    }

    public CourseTeacherData(Parcel in2) {
        this.data = in2.createTypedArrayList(CourseTeacher.CREATOR);
        this.count = in2.readInt();
    }
}
