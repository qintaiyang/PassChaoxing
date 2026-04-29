package com.chaoxing.gallery;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumResult implements Parcelable {
    public static final Parcelable.Creator<AlbumResult> CREATOR = new C7436a();
    private boolean isChooseOriginal;
    private List<Uri> selectedList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.AlbumResult$a */
    public class C7436a implements Parcelable.Creator<AlbumResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlbumResult createFromParcel(Parcel parcel) {
            return new AlbumResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlbumResult[] newArray(int i11) {
            return new AlbumResult[i11];
        }
    }

    public AlbumResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AlbumResult(Parcel parcel) {
        this.selectedList = parcel.createTypedArrayList(Uri.CREATOR);
        this.isChooseOriginal = parcel.readByte() != 0;
    }

    public List<Uri> getSelectedList() {
        return this.selectedList;
    }

    public boolean isChooseOriginal() {
        return this.isChooseOriginal;
    }

    public void setChooseOriginal(boolean z11) {
        this.isChooseOriginal = z11;
    }

    public void setSelectedList(List<Uri> list) {
        this.selectedList = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeTypedList(this.selectedList);
        parcel.writeByte(this.isChooseOriginal ? (byte) 1 : (byte) 0);
    }
}
