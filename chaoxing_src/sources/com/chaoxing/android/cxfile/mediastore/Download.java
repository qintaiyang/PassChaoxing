package com.chaoxing.android.cxfile.mediastore;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 29)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Download extends Media {
    public static final Parcelable.Creator<Download> CREATOR = new C6291a();
    private String downloadUri;
    private String refererUri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.mediastore.Download$a */
    public class C6291a implements Parcelable.Creator<Download> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Download createFromParcel(Parcel parcel) {
            return new Download(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Download[] newArray(int i11) {
            return new Download[i11];
        }
    }

    public Download() {
    }

    public Download(Parcel parcel) {
        super(parcel);
        this.downloadUri = parcel.readString();
        this.refererUri = parcel.readString();
    }

    public String getDownloadUri() {
        return this.downloadUri;
    }

    public String getRefererUri() {
        return this.refererUri;
    }

    public void setDownloadUri(String str) {
        this.downloadUri = str;
    }

    public void setRefererUri(String str) {
        this.refererUri = str;
    }

    @Override // com.chaoxing.android.cxfile.mediastore.Media, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.downloadUri);
        parcel.writeString(this.refererUri);
    }
}
