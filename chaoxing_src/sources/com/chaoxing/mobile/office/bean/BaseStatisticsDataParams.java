package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BaseStatisticsDataParams implements Parcelable {
    public static final Parcelable.Creator<BaseStatisticsDataParams> CREATOR = new C19935a();
    private int cpage;
    private float duration;
    private int pageSize;
    private int total;
    private int userCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.BaseStatisticsDataParams$a */
    public class C19935a implements Parcelable.Creator<BaseStatisticsDataParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseStatisticsDataParams createFromParcel(Parcel source) {
            return new BaseStatisticsDataParams(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseStatisticsDataParams[] newArray(int size) {
            return new BaseStatisticsDataParams[size];
        }
    }

    public BaseStatisticsDataParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseStatisticsDataParams(Parcel in2) {
        this.total = in2.readInt();
        this.cpage = in2.readInt();
        this.pageSize = in2.readInt();
        this.userCount = in2.readInt();
        this.duration = in2.readFloat();
    }

    public int getCpage() {
        return this.cpage;
    }

    public float getDuration() {
        return this.duration;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public int getTotal() {
        return this.total;
    }

    public int getUserCount() {
        return this.userCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.total);
        dest.writeInt(this.cpage);
        dest.writeInt(this.pageSize);
        dest.writeInt(this.userCount);
        dest.writeFloat(this.duration);
    }
}
