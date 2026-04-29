package com.chaoxing.mobile.fanya.flower.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MoocParam implements Parcelable {
    public static final Parcelable.Creator<MoocParam> CREATOR = new C12270a();
    private List<MoocMemberItem> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.flower.model.MoocParam$a */
    public class C12270a implements Parcelable.Creator<MoocParam> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocParam createFromParcel(Parcel in2) {
            return new MoocParam(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocParam[] newArray(int size) {
            return new MoocParam[size];
        }
    }

    public MoocParam() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MoocParam(Parcel in2) {
        this.data = in2.createTypedArrayList(MoocMemberItem.CREATOR);
    }

    public List<MoocMemberItem> getData() {
        return this.data;
    }

    public void setData(List<MoocMemberItem> data) {
        this.data = data;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
    }
}
