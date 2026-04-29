package com.chaoxing.mobile.mobileoa.approval;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ApprovalSummaryTips implements Parcelable {
    public static final Parcelable.Creator<ApprovalSummaryTips> CREATOR = new C17190a();
    public String key;
    public String value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalSummaryTips$a */
    public class C17190a implements Parcelable.Creator<ApprovalSummaryTips> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApprovalSummaryTips createFromParcel(Parcel source) {
            return new ApprovalSummaryTips(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApprovalSummaryTips[] newArray(int size) {
            return new ApprovalSummaryTips[size];
        }
    }

    public ApprovalSummaryTips() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApprovalSummaryTips(Parcel in2) {
        this.key = in2.readString();
        this.value = in2.readString();
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.key);
        dest.writeString(this.value);
    }
}
