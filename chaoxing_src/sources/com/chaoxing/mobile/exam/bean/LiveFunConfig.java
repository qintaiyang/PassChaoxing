package com.chaoxing.mobile.exam.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LiveFunConfig implements Parcelable {
    public static final Parcelable.Creator<LiveFunConfig> CREATOR = new C12158a();
    private int camera;
    private int closeLive;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.bean.LiveFunConfig$a */
    public class C12158a implements Parcelable.Creator<LiveFunConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveFunConfig createFromParcel(Parcel source) {
            return new LiveFunConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveFunConfig[] newArray(int size) {
            return new LiveFunConfig[size];
        }
    }

    public LiveFunConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveFunConfig(Parcel in2) {
        this.camera = in2.readInt();
        this.closeLive = in2.readInt();
    }

    public int getCamera() {
        return this.camera;
    }

    public int getCloseLive() {
        return this.closeLive;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.camera);
        dest.writeInt(this.closeLive);
    }
}
