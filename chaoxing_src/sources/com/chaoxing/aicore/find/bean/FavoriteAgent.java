package com.chaoxing.aicore.find.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FavoriteAgent implements Parcelable {
    public static final Parcelable.Creator<FavoriteAgent> CREATOR = new C5752a();
    private FindAgent content;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.find.bean.FavoriteAgent$a */
    public class C5752a implements Parcelable.Creator<FavoriteAgent> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FavoriteAgent createFromParcel(Parcel in2) {
            return new FavoriteAgent(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FavoriteAgent[] newArray(int size) {
            return new FavoriteAgent[size];
        }
    }

    public FavoriteAgent() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FavoriteAgent(Parcel in2) {
        this.content = (FindAgent) in2.readParcelable(FindAgent.class.getClassLoader());
    }

    public FindAgent getContent() {
        return this.content;
    }

    public void setContent(FindAgent content) {
        this.content = content;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.content, flags);
    }
}
