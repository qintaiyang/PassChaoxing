package com.chaoxing.mobile.note.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.OperationAuth;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TeachPlanData implements Parcelable {
    public static final Parcelable.Creator<TeachPlanData> CREATOR = new C17322a();
    private OperationAuth operation;
    private TeachPlan plan;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.bean.TeachPlanData$a */
    public class C17322a implements Parcelable.Creator<TeachPlanData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeachPlanData createFromParcel(Parcel in2) {
            return new TeachPlanData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeachPlanData[] newArray(int size) {
            return new TeachPlanData[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public OperationAuth getOperation() {
        return this.operation;
    }

    public TeachPlan getPlan() {
        return this.plan;
    }

    public void setOperation(OperationAuth operation) {
        this.operation = operation;
    }

    public void setPlan(TeachPlan plan) {
        this.plan = plan;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.plan, flags);
        dest.writeParcelable(this.operation, flags);
    }

    public TeachPlanData(Parcel in2) {
        this.plan = (TeachPlan) in2.readParcelable(TeachPlan.class.getClassLoader());
        this.operation = (OperationAuth) in2.readParcelable(OperationAuth.class.getClassLoader());
    }
}
