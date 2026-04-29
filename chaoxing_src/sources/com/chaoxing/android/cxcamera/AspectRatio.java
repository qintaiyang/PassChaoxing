package com.chaoxing.android.cxcamera;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AspectRatio implements Parcelable {
    public static final Parcelable.Creator<AspectRatio> CREATOR = new C6157a();
    public final float ratio;
    public final int ratioHeight;
    public final int ratioWidth;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.AspectRatio$a */
    public class C6157a implements Parcelable.Creator<AspectRatio> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AspectRatio createFromParcel(Parcel parcel) {
            return new AspectRatio(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AspectRatio[] newArray(int i11) {
            return new AspectRatio[i11];
        }
    }

    public AspectRatio(int i11, int i12) {
        int iGcd = gcd(i11, i12);
        this.ratioWidth = i11 / iGcd;
        this.ratioHeight = i12 / iGcd;
        this.ratio = i11 / i12;
    }

    private int gcd(int i11, int i12) {
        while (true) {
            int i13 = i12;
            int i14 = i11;
            i11 = i13;
            if (i11 == 0) {
                return i14;
            }
            i12 = i14 % i11;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AspectRatio aspectRatio = (AspectRatio) obj;
            if (this.ratioWidth == aspectRatio.ratioWidth && this.ratioHeight == aspectRatio.ratioHeight && Float.compare(aspectRatio.ratio, this.ratio) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.ratioWidth), Integer.valueOf(this.ratioHeight), Float.valueOf(this.ratio));
    }

    @NonNull
    public String toString() {
        return this.ratioWidth + Constants.COLON_SEPARATOR + this.ratioHeight + ", " + this.ratio;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.ratioWidth);
        parcel.writeInt(this.ratioHeight);
        parcel.writeFloat(this.ratio);
    }

    public AspectRatio(@NonNull AspectRatio aspectRatio) {
        this(aspectRatio.ratioWidth, aspectRatio.ratioHeight);
    }

    public AspectRatio(Parcel parcel) {
        this.ratioWidth = parcel.readInt();
        this.ratioHeight = parcel.readInt();
        this.ratio = parcel.readFloat();
    }
}
