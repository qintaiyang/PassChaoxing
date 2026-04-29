package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherPerson implements Parcelable {
    public static final Parcelable.Creator<TeacherPerson> CREATOR = new C11270a();
    private List<TeacherBean> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.TeacherPerson$a */
    public class C11270a implements Parcelable.Creator<TeacherPerson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeacherPerson createFromParcel(Parcel in2) {
            return new TeacherPerson(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeacherPerson[] newArray(int size) {
            return new TeacherPerson[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<TeacherBean> getData() {
        return this.data;
    }

    public void setData(List<TeacherBean> data) {
        this.data = data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
    }

    public TeacherPerson(Parcel in2) {
        this.data = in2.createTypedArrayList(TeacherBean.CREATOR);
    }
}
