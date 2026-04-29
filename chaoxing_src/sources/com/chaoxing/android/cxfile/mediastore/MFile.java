package com.chaoxing.android.cxfile.mediastore;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MFile extends Media {
    public static final Parcelable.Creator<MFile> CREATOR = new C6293a();
    private int mediaType;
    private int parent;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.mediastore.MFile$a */
    public class C6293a implements Parcelable.Creator<MFile> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MFile createFromParcel(Parcel parcel) {
            return new MFile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MFile[] newArray(int i11) {
            return new MFile[i11];
        }
    }

    public MFile() {
    }

    public MFile(Parcel parcel) {
        super(parcel);
        this.parent = parcel.readInt();
        this.mediaType = parcel.readInt();
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public int getParent() {
        return this.parent;
    }

    public void setMediaType(int i11) {
        this.mediaType = i11;
    }

    public void setParent(int i11) {
        this.parent = i11;
    }

    @Override // com.chaoxing.android.cxfile.mediastore.Media, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.parent);
        parcel.writeInt(this.mediaType);
    }
}
