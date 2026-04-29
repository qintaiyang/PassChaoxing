package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScoreItem implements Parcelable {
    public static final Parcelable.Creator<ScoreItem> CREATOR = new C13721a();
    private double avg_score;
    private float my_score;
    private ScoreRange scoreRange;
    private int total_num;
    private float total_score;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ScoreRange implements Parcelable {
        public static final Parcelable.Creator<ScoreRange> CREATOR = new C13720a();
        private float maxscore;
        private float minscore;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.bean.ScoreItem$ScoreRange$a */
        public class C13720a implements Parcelable.Creator<ScoreRange> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ScoreRange createFromParcel(Parcel in2) {
                return new ScoreRange(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ScoreRange[] newArray(int size) {
                return new ScoreRange[size];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float getMaxscore() {
            return this.maxscore;
        }

        public float getMinscore() {
            return this.minscore;
        }

        public void setMaxscore(float maxscore) {
            this.maxscore = maxscore;
        }

        public void setMinscore(float minscore) {
            this.minscore = minscore;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeFloat(this.minscore);
            dest.writeFloat(this.maxscore);
        }

        public ScoreRange(Parcel in2) {
            this.minscore = in2.readFloat();
            this.maxscore = in2.readFloat();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.ScoreItem$a */
    public class C13721a implements Parcelable.Creator<ScoreItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScoreItem createFromParcel(Parcel in2) {
            return new ScoreItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScoreItem[] newArray(int size) {
            return new ScoreItem[size];
        }
    }

    public ScoreItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ScoreItem(Parcel in2) {
        this.total_num = in2.readInt();
        this.total_score = in2.readFloat();
        this.my_score = in2.readFloat();
        this.avg_score = in2.readDouble();
        this.scoreRange = (ScoreRange) in2.readParcelable(ScoreRange.class.getClassLoader());
    }

    public double getAvg_score() {
        return this.avg_score;
    }

    public float getMy_score() {
        return this.my_score;
    }

    public ScoreRange getScoreRange() {
        return this.scoreRange;
    }

    public int getTotal_num() {
        return this.total_num;
    }

    public float getTotal_score() {
        return this.total_score;
    }

    public void setAvg_score(double avg_score) {
        this.avg_score = avg_score;
    }

    public void setMy_score(float my_score) {
        this.my_score = my_score;
    }

    public void setScoreRange(ScoreRange scoreRange) {
        this.scoreRange = scoreRange;
    }

    public void setTotal_num(int total_num) {
        this.total_num = total_num;
    }

    public void setTotal_score(float total_score) {
        this.total_score = total_score;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.total_num);
        dest.writeFloat(this.total_score);
        dest.writeFloat(this.my_score);
        dest.writeDouble(this.avg_score);
        dest.writeParcelable(this.scoreRange, flags);
    }
}
