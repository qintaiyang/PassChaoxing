package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseList implements Parcelable {
    public static final Parcelable.Creator<CourseList> CREATOR = new C8290a();
    private List<ForwardCourse> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.CourseList$a */
    public class C8290a implements Parcelable.Creator<CourseList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseList createFromParcel(Parcel parcel) {
            return new CourseList(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseList[] newArray(int i11) {
            return new CourseList[i11];
        }
    }

    public CourseList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseList(Parcel parcel) {
        this.data = parcel.createTypedArrayList(ForwardCourse.CREATOR);
    }

    public List<ForwardCourse> getData() {
        return this.data;
    }

    public void setData(List<ForwardCourse> list) {
        this.data = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.data);
    }
}
