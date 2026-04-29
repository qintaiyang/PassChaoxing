package com.chaoxing.ocr.core.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageOcrData implements Parcelable {
    public static final Parcelable.Creator<ImageOcrData> CREATOR = new C23443a();
    private List<ImageOcrItem> itemList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.core.bean.ImageOcrData$a */
    public class C23443a implements Parcelable.Creator<ImageOcrData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageOcrData createFromParcel(Parcel parcel) {
            return new ImageOcrData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageOcrData[] newArray(int i11) {
            return new ImageOcrData[i11];
        }
    }

    public ImageOcrData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageOcrData(Parcel parcel) {
        this.itemList = parcel.createTypedArrayList(ImageOcrItem.CREATOR);
    }

    public List<ImageOcrItem> getItemList() {
        return this.itemList;
    }

    public void setItemList(List<ImageOcrItem> list) {
        this.itemList = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.itemList);
    }
}
