package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.Clazz;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ManageClazzDataResp implements Parcelable {
    public static final Parcelable.Creator<ManageClazzDataResp> CREATOR = new C12294a();
    public ArrayList<Clazz> clazzData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.ManageClazzDataResp$a */
    public class C12294a implements Parcelable.Creator<ManageClazzDataResp> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ManageClazzDataResp createFromParcel(Parcel in2) {
            return new ManageClazzDataResp(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ManageClazzDataResp[] newArray(int size) {
            return new ManageClazzDataResp[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<Clazz> getClazzData() {
        return this.clazzData;
    }

    public void setClazzData(ArrayList<Clazz> clazzData) {
        this.clazzData = clazzData;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.clazzData);
    }

    public ManageClazzDataResp(Parcel in2) {
        this.clazzData = new ArrayList<>();
        this.clazzData = in2.createTypedArrayList(Clazz.CREATOR);
    }
}
