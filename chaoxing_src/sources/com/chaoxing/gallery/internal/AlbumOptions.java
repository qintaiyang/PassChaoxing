package com.chaoxing.gallery.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.gallery.VideoConfig;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumOptions implements Parcelable {
    public static final Parcelable.Creator<AlbumOptions> CREATOR = new C7480a();
    public CropConfig cropConfig;
    public List<String> imageTypes;
    public int selectMode;
    public int selectedImageMaxCount;
    public int selectedMaxCount;
    public boolean supportChooseOriginal;
    public int uriMode;
    public boolean useCamera;
    public VideoConfig videoConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.internal.AlbumOptions$a */
    public class C7480a implements Parcelable.Creator<AlbumOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlbumOptions createFromParcel(Parcel parcel) {
            return new AlbumOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlbumOptions[] newArray(int i11) {
            return new AlbumOptions[i11];
        }
    }

    public AlbumOptions() {
        this.selectedImageMaxCount = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.selectMode);
        parcel.writeByte(this.useCamera ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.selectedMaxCount);
        parcel.writeInt(this.selectedImageMaxCount);
        parcel.writeByte(this.supportChooseOriginal ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.imageTypes);
        parcel.writeParcelable(this.cropConfig, i11);
        parcel.writeParcelable(this.videoConfig, i11);
        parcel.writeInt(this.uriMode);
    }

    public AlbumOptions(Parcel parcel) {
        this.selectedImageMaxCount = -1;
        this.selectMode = parcel.readInt();
        this.useCamera = parcel.readByte() != 0;
        this.selectedMaxCount = parcel.readInt();
        this.selectedImageMaxCount = parcel.readInt();
        this.supportChooseOriginal = parcel.readByte() != 0;
        this.imageTypes = parcel.createStringArrayList();
        this.cropConfig = (CropConfig) parcel.readParcelable(CropConfig.class.getClassLoader());
        this.videoConfig = (VideoConfig) parcel.readParcelable(VideoConfig.class.getClassLoader());
        this.uriMode = parcel.readInt();
    }
}
