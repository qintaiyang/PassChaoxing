package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SyncClazzRoom implements Parcelable {
    public static final Parcelable.Creator<SyncClazzRoom> CREATOR = new C12297a();
    private int hasPermission;
    private int show;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.SyncClazzRoom$a */
    public class C12297a implements Parcelable.Creator<SyncClazzRoom> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SyncClazzRoom createFromParcel(Parcel source) {
            return new SyncClazzRoom(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SyncClazzRoom[] newArray(int size) {
            return new SyncClazzRoom[size];
        }
    }

    public SyncClazzRoom() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SyncClazzRoom(Parcel in2) {
        this.hasPermission = in2.readInt();
        this.show = in2.readInt();
    }

    public int getHasPermission() {
        return this.hasPermission;
    }

    public int getShow() {
        return this.show;
    }

    public void setHasPermission(int hasPermission) {
        this.hasPermission = hasPermission;
    }

    public void setShow(int show) {
        this.show = show;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.hasPermission);
        dest.writeInt(this.show);
    }
}
