package com.chaoxing.facedetection.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AspectRatio implements Comparable<AspectRatio>, Parcelable {

    /* renamed from: mX */
    private final int f21728mX;

    /* renamed from: mY */
    private final int f21729mY;
    private static final SparseArrayCompat<SparseArrayCompat<AspectRatio>> sCache = new SparseArrayCompat<>(16);
    public static final Parcelable.Creator<AspectRatio> CREATOR = new C6908a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.AspectRatio$a */
    public class C6908a implements Parcelable.Creator<AspectRatio> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AspectRatio[] newArray(int i11) {
            return new AspectRatio[i11];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AspectRatio createFromParcel(Parcel parcel) {
            return AspectRatio.m25479of(parcel.readInt(), parcel.readInt());
        }
    }

    private static int gcd(int i11, int i12) {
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
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof AspectRatio) {
            AspectRatio aspectRatio = (AspectRatio) obj;
            if (this.f21728mX == aspectRatio.f21728mX && this.f21729mY == aspectRatio.f21729mY) {
                return true;
            }
        }
        return false;
    }

    public static AspectRatio parse(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Malformed aspect ratio: " + str);
        }
        try {
            return m25479of(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException("Malformed aspect ratio: " + str, e11);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull AspectRatio aspectRatio) {
        if (equals(aspectRatio)) {
            return 0;
        }
        return toFloat() - aspectRatio.toFloat() > 0.0f ? 1 : -1;
    }

    public int getX() {
        return this.f21728mX;
    }

    public int getY() {
        return this.f21729mY;
    }

    public int hashCode() {
        int i11 = this.f21729mY;
        int i12 = this.f21728mX;
        return i11 ^ ((i12 >>> 16) | (i12 << 16));
    }

    public AspectRatio inverse() {
        return m25479of(this.f21729mY, this.f21728mX);
    }

    public float toFloat() {
        return this.f21728mX / this.f21729mY;
    }

    public String toString() {
        return this.f21728mX + Constants.COLON_SEPARATOR + this.f21729mY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f21728mX);
        parcel.writeInt(this.f21729mY);
    }

    private AspectRatio(int i11, int i12) {
        this.f21728mX = i11;
        this.f21729mY = i12;
    }

    /* renamed from: of */
    public static AspectRatio m25479of(int i11, int i12) {
        int iGcd = gcd(i11, i12);
        int i13 = i11 / iGcd;
        int i14 = i12 / iGcd;
        SparseArrayCompat<SparseArrayCompat<AspectRatio>> sparseArrayCompat = sCache;
        SparseArrayCompat<AspectRatio> sparseArrayCompat2 = sparseArrayCompat.get(i13);
        if (sparseArrayCompat2 == null) {
            AspectRatio aspectRatio = new AspectRatio(i13, i14);
            SparseArrayCompat<AspectRatio> sparseArrayCompat3 = new SparseArrayCompat<>();
            sparseArrayCompat3.put(i14, aspectRatio);
            sparseArrayCompat.put(i13, sparseArrayCompat3);
            return aspectRatio;
        }
        AspectRatio aspectRatio2 = sparseArrayCompat2.get(i14);
        if (aspectRatio2 == null) {
            AspectRatio aspectRatio3 = new AspectRatio(i13, i14);
            sparseArrayCompat2.put(i14, aspectRatio3);
            return aspectRatio3;
        }
        return aspectRatio2;
    }

    public boolean matches(C6921g c6921g) {
        int iGcd = gcd(c6921g.m25573c(), c6921g.m25572b());
        int iM25573c = c6921g.m25573c() / iGcd;
        int iM25572b = c6921g.m25572b() / iGcd;
        if (this.f21728mX == iM25573c && this.f21729mY == iM25572b) {
            return true;
        }
        return false;
    }
}
