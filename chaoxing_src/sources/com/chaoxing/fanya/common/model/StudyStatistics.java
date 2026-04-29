package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudyStatistics implements Parcelable {
    public static final Parcelable.Creator<StudyStatistics> CREATOR = new C7425a();
    public static final String IMAGE = "image";
    public static final String LEFT = "left";
    public static final String RIGHT = "right";
    public static final String TYPE = "type";
    public static final String URL = "url";
    public String image;
    public String left;
    public String right;
    public String type;
    public String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.StudyStatistics$a */
    public class C7425a implements Parcelable.Creator<StudyStatistics> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudyStatistics createFromParcel(Parcel in2) {
            return new StudyStatistics(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudyStatistics[] newArray(int size) {
            return new StudyStatistics[size];
        }
    }

    public StudyStatistics(String left, String right, String image, String type, String url) {
        this.left = left;
        this.right = right;
        this.image = image;
        this.type = type;
        this.url = url;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImage() {
        return this.image;
    }

    public String getLeft() {
        return this.left;
    }

    public String getRight() {
        return this.right;
    }

    public String getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setLeft(String left) {
        this.left = left;
    }

    public void setRight(String right) {
        this.right = right;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.left);
        dest.writeString(this.right);
        dest.writeString(this.image);
        dest.writeString(this.type);
    }

    public StudyStatistics() {
    }

    public StudyStatistics(Parcel in2) {
        this.left = in2.readString();
        this.right = in2.readString();
        this.image = in2.readString();
        this.type = in2.readString();
    }
}
