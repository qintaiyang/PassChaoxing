package com.chaoxing.android.cxcamera;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Capture implements Parcelable {
    public static final Parcelable.Creator<Capture> CREATOR = new C6185a();
    public final CaptureType type;
    public final Uri uri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.Capture$a */
    public class C6185a implements Parcelable.Creator<Capture> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Capture createFromParcel(Parcel parcel) {
            return new Capture(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Capture[] newArray(int i11) {
            return new Capture[i11];
        }
    }

    public Capture(@NonNull CaptureType captureType, @NonNull Uri uri) {
        this.type = captureType;
        this.uri = uri;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.type.name());
        parcel.writeParcelable(this.uri, i11);
    }

    public Capture(Parcel parcel) {
        this.type = CaptureType.valueOf(parcel.readString());
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
