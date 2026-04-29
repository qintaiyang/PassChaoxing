package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VECItem implements Parcelable {
    public static final Parcelable.Creator<VECItem> CREATOR = new C11272a();
    public int bitrate;
    public int frameRate;
    public int height;
    public int level;
    public int videoStreamType;
    public int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.VECItem$a */
    public class C11272a implements Parcelable.Creator<VECItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VECItem createFromParcel(Parcel in2) {
            return new VECItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VECItem[] newArray(int size) {
            return new VECItem[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.frameRate);
        dest.writeInt(this.videoStreamType);
        dest.writeInt(this.level);
        dest.writeInt(this.width);
        dest.writeInt(this.bitrate);
        dest.writeInt(this.height);
    }

    public VECItem(Parcel in2) {
        this.frameRate = in2.readInt();
        this.videoStreamType = in2.readInt();
        this.level = in2.readInt();
        this.width = in2.readInt();
        this.bitrate = in2.readInt();
        this.height = in2.readInt();
    }
}
