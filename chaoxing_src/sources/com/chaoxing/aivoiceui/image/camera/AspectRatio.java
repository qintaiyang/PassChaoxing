package com.chaoxing.aivoiceui.image.camera;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.collection.SparseArrayCompat;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AspectRatio implements Comparable<AspectRatio>, Parcelable {

    /* renamed from: mX */
    private final int f17519mX;

    /* renamed from: mY */
    private final int f17520mY;
    private static final SparseArrayCompat<SparseArrayCompat<AspectRatio>> sCache = new SparseArrayCompat<>(16);
    public static final Parcelable.Creator<AspectRatio> CREATOR = new C5957a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.AspectRatio$a */
    public class C5957a implements Parcelable.Creator<AspectRatio> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AspectRatio[] newArray(int i11) {
            return new AspectRatio[i11];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AspectRatio createFromParcel(Parcel parcel) {
            return AspectRatio.m20333of(parcel.readInt(), parcel.readInt());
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
            if (this.f17519mX == aspectRatio.f17519mX && this.f17520mY == aspectRatio.f17520mY) {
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
            return m20333of(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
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
        return this.f17519mX;
    }

    public int getY() {
        return this.f17520mY;
    }

    public int hashCode() {
        int i11 = this.f17520mY;
        int i12 = this.f17519mX;
        return i11 ^ ((i12 >>> 16) | (i12 << 16));
    }

    public AspectRatio inverse() {
        return m20333of(this.f17520mY, this.f17519mX);
    }

    public float toFloat() {
        return this.f17519mX / this.f17520mY;
    }

    public String toString() {
        return this.f17519mX + Constants.COLON_SEPARATOR + this.f17520mY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f17519mX);
        parcel.writeInt(this.f17520mY);
    }

    private AspectRatio(int i11, int i12) {
        this.f17519mX = i11;
        this.f17520mY = i12;
    }

    /* renamed from: of */
    public static AspectRatio m20333of(int i11, int i12) {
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

    public boolean matches(C5970g c5970g) {
        int iGcd = gcd(c5970g.m20436c(), c5970g.m20435b());
        int iM20436c = c5970g.m20436c() / iGcd;
        int iM20435b = c5970g.m20435b() / iGcd;
        if (this.f17519mX == iM20436c && this.f17520mY == iM20435b) {
            return true;
        }
        return false;
    }
}
