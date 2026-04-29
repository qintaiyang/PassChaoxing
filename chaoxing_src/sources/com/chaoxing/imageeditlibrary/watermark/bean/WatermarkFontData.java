package com.chaoxing.imageeditlibrary.watermark.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkFontData implements Parcelable {
    public static final Parcelable.Creator<WatermarkFontData> CREATOR = new C7582a();
    public List<WatermarkFont> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFontData$a */
    public class C7582a implements Parcelable.Creator<WatermarkFontData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatermarkFontData createFromParcel(Parcel parcel) {
            return new WatermarkFontData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WatermarkFontData[] newArray(int i11) {
            return new WatermarkFontData[i11];
        }
    }

    public WatermarkFontData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WatermarkFontData(Parcel parcel) {
        this.list = parcel.createTypedArrayList(WatermarkFont.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.list);
    }
}
