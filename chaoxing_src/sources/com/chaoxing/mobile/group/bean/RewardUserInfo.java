package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RewardUserInfo implements Parcelable {
    public static final Parcelable.Creator<RewardUserInfo> CREATOR = new C13719a();
    private int rewardCount;
    private List<RewardListUserBean> rewardLists;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.RewardUserInfo$a */
    public class C13719a implements Parcelable.Creator<RewardUserInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RewardUserInfo createFromParcel(Parcel in2) {
            return new RewardUserInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RewardUserInfo[] newArray(int size) {
            return new RewardUserInfo[size];
        }
    }

    public RewardUserInfo() {
        this.rewardLists = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRewardCount() {
        return this.rewardCount;
    }

    public List<RewardListUserBean> getRewardLists() {
        return this.rewardLists;
    }

    public void setRewardCount(int rewardCount) {
        this.rewardCount = rewardCount;
    }

    public void setRewardLists(List<RewardListUserBean> rewardLists) {
        this.rewardLists = rewardLists;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.rewardLists);
        dest.writeInt(this.rewardCount);
    }

    public RewardUserInfo(Parcel in2) {
        this.rewardLists = new ArrayList();
        this.rewardLists = in2.createTypedArrayList(RewardListUserBean.CREATOR);
        this.rewardCount = in2.readInt();
    }
}
