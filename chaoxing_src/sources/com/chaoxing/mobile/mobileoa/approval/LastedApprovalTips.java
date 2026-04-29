package com.chaoxing.mobile.mobileoa.approval;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LastedApprovalTips implements Parcelable {
    public static final Parcelable.Creator<LastedApprovalTips> CREATOR = new C17192a();
    public LastedApprovalInfo lastedApproveItem;
    public int lastedUnReadCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.LastedApprovalTips$a */
    public class C17192a implements Parcelable.Creator<LastedApprovalTips> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LastedApprovalTips createFromParcel(Parcel source) {
            return new LastedApprovalTips(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LastedApprovalTips[] newArray(int size) {
            return new LastedApprovalTips[size];
        }
    }

    public LastedApprovalTips() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LastedApprovalTips(Parcel in2) {
        this.lastedUnReadCount = in2.readInt();
        this.lastedApproveItem = (LastedApprovalInfo) in2.readParcelable(LastedApprovalInfo.class.getClassLoader());
    }

    public LastedApprovalInfo getLastedApproveItem() {
        return this.lastedApproveItem;
    }

    public int getLastedUnReadCount() {
        return this.lastedUnReadCount;
    }

    public void setLastedApproveItem(LastedApprovalInfo lastedApproveItem) {
        this.lastedApproveItem = lastedApproveItem;
    }

    public void setLastedUnReadCount(int lastedUnReadCount) {
        this.lastedUnReadCount = lastedUnReadCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.lastedUnReadCount);
        dest.writeParcelable(this.lastedApproveItem, flags);
    }
}
