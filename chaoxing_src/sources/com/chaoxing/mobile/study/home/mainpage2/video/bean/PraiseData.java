package com.chaoxing.mobile.study.home.mainpage2.video.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PraiseData implements Parcelable {
    public static final Parcelable.Creator<PraiseData> CREATOR = new C22501a();
    private int praiseCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.video.bean.PraiseData$a */
    public class C22501a implements Parcelable.Creator<PraiseData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PraiseData createFromParcel(Parcel in2) {
            return new PraiseData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PraiseData[] newArray(int size) {
            return new PraiseData[size];
        }
    }

    public PraiseData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PraiseData(Parcel in2) {
        this.praiseCount = in2.readInt();
    }

    public int getPraiseCount() {
        return this.praiseCount;
    }

    public void setPraiseCount(int praiseCount) {
        this.praiseCount = praiseCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.praiseCount);
    }
}
