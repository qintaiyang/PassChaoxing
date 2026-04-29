package com.chaoxing.study.mine;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserStatistic implements Parcelable {
    public static final Parcelable.Creator<UserStatistic> CREATOR = new C24678a();
    private long num1;
    private long num16;
    private long num17;
    private long num2;
    private long num3;
    private long num4;
    private long num5;
    private long num6;
    private long puid;
    private long uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.UserStatistic$a */
    public class C24678a implements Parcelable.Creator<UserStatistic> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserStatistic createFromParcel(Parcel in2) {
            return new UserStatistic(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserStatistic[] newArray(int size) {
            return new UserStatistic[size];
        }
    }

    public UserStatistic() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserStatistic(Parcel in2) {
        this.uid = in2.readLong();
        this.num6 = in2.readLong();
        this.puid = in2.readLong();
        this.num1 = in2.readLong();
        this.num17 = in2.readLong();
        this.num5 = in2.readLong();
        this.num4 = in2.readLong();
        this.num3 = in2.readLong();
        this.num2 = in2.readLong();
        this.num16 = in2.readLong();
    }

    public long getNum1() {
        return this.num1;
    }

    public long getNum16() {
        return this.num16;
    }

    public long getNum17() {
        return this.num17;
    }

    public long getNum2() {
        return this.num2;
    }

    public long getNum3() {
        return this.num3;
    }

    public long getNum4() {
        return this.num4;
    }

    public long getNum5() {
        return this.num5;
    }

    public long getNum6() {
        return this.num6;
    }

    public long getPuid() {
        return this.puid;
    }

    public long getUid() {
        return this.uid;
    }

    public void setNum1(long num1) {
        this.num1 = num1;
    }

    public void setNum16(long num16) {
        this.num16 = num16;
    }

    public void setNum17(long num17) {
        this.num17 = num17;
    }

    public void setNum2(long num2) {
        this.num2 = num2;
    }

    public void setNum3(long num3) {
        this.num3 = num3;
    }

    public void setNum4(long num4) {
        this.num4 = num4;
    }

    public void setNum5(long num5) {
        this.num5 = num5;
    }

    public void setNum6(long num6) {
        this.num6 = num6;
    }

    public void setPuid(long puid) {
        this.puid = puid;
    }

    public void setUid(long uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.uid);
        dest.writeLong(this.num6);
        dest.writeLong(this.puid);
        dest.writeLong(this.num1);
        dest.writeLong(this.num17);
        dest.writeLong(this.num5);
        dest.writeLong(this.num4);
        dest.writeLong(this.num3);
        dest.writeLong(this.num2);
        dest.writeLong(this.num16);
    }
}
