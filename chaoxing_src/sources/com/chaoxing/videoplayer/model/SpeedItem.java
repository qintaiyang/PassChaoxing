package com.chaoxing.videoplayer.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SpeedItem implements Parcelable {
    public static final Parcelable.Creator<SpeedItem> CREATOR = new C24985a();
    private String name;
    private float speed;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.videoplayer.model.SpeedItem$a */
    public class C24985a implements Parcelable.Creator<SpeedItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpeedItem createFromParcel(Parcel in2) {
            return new SpeedItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpeedItem[] newArray(int size) {
            return new SpeedItem[size];
        }
    }

    public SpeedItem(String name, float speed) {
        this.name = name;
        this.speed = speed;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public float getSpeed() {
        return this.speed;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpeed(float speed) {
        this.speed = speed;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.name);
        dest.writeFloat(this.speed);
    }

    public SpeedItem(Parcel in2) {
        this.name = in2.readString();
        this.speed = in2.readFloat();
    }
}
