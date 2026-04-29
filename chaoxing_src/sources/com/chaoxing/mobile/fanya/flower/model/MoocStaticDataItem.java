package com.chaoxing.mobile.fanya.flower.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MoocStaticDataItem implements Parcelable {
    public static final Parcelable.Creator<MoocStaticDataItem> CREATOR = new C12272a();
    private int addScore;
    private String classId;

    /* renamed from: id */
    private int f42191id;
    private int score;
    private int type;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.flower.model.MoocStaticDataItem$a */
    public class C12272a implements Parcelable.Creator<MoocStaticDataItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoocStaticDataItem createFromParcel(Parcel in2) {
            return new MoocStaticDataItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MoocStaticDataItem[] newArray(int size) {
            return new MoocStaticDataItem[size];
        }
    }

    public MoocStaticDataItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MoocStaticDataItem(Parcel in2) {
        this.addScore = in2.readInt();
        this.score = in2.readInt();
        this.type = in2.readInt();
        this.uid = in2.readString();
        this.classId = in2.readString();
    }

    public int getAddScore() {
        return this.addScore;
    }

    public String getClassId() {
        return this.classId;
    }

    public int getId() {
        return this.f42191id;
    }

    public int getScore() {
        return this.score;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public void setAddScore(int addScore) {
        this.addScore = addScore;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setId(int id2) {
        this.f42191id = id2;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.addScore);
        dest.writeInt(this.score);
        dest.writeInt(this.type);
        dest.writeString(this.uid);
        dest.writeString(this.classId);
    }
}
