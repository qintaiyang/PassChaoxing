package com.chaoxing.android.scan;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ScanResult implements Parcelable {
    public static final Parcelable.Creator<ScanResult> CREATOR = new C6455a();
    public final int imageHeight;
    public final int imageWidth;
    private final boolean input;
    public final Scan[] scans;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Scan implements Parcelable {
        public static final Parcelable.Creator<Scan> CREATOR = new C6454a();
        public final String content;
        public final Point[] cornerPoints;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.scan.ScanResult$Scan$a */
        public class C6454a implements Parcelable.Creator<Scan> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Scan createFromParcel(Parcel parcel) {
                return new Scan(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Scan[] newArray(int i11) {
                return new Scan[i11];
            }
        }

        public Scan(String str, Point[] pointArr) {
            this.content = str;
            this.cornerPoints = pointArr;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.content);
            parcel.writeTypedArray(this.cornerPoints, i11);
        }

        public Scan(Parcel parcel) {
            this.content = parcel.readString();
            this.cornerPoints = (Point[]) parcel.createTypedArray(Point.CREATOR);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.scan.ScanResult$a */
    public class C6455a implements Parcelable.Creator<ScanResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScanResult createFromParcel(Parcel parcel) {
            return new ScanResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScanResult[] newArray(int i11) {
            return new ScanResult[i11];
        }
    }

    public ScanResult(int i11, int i12, Scan[] scanArr) {
        this.imageWidth = i11;
        this.imageHeight = i12;
        this.scans = scanArr;
        this.input = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("image size: ");
        sb2.append(this.imageWidth);
        sb2.append("x");
        sb2.append(this.imageHeight);
        sb2.append("\ninput: ");
        sb2.append(this.input);
        sb2.append("\nscans: ");
        if (this.scans != null) {
            int i11 = 0;
            while (true) {
                Scan[] scanArr = this.scans;
                if (i11 >= scanArr.length) {
                    break;
                }
                Scan scan = scanArr[i11];
                sb2.append("\n");
                sb2.append(scan.content);
                sb2.append("\n");
                sb2.append("[(");
                sb2.append(scan.cornerPoints[0].x);
                sb2.append(", ");
                sb2.append(scan.cornerPoints[0].y);
                sb2.append("), ");
                sb2.append("(");
                sb2.append(scan.cornerPoints[1].x);
                sb2.append(", ");
                sb2.append(scan.cornerPoints[1].y);
                sb2.append("), ");
                sb2.append("(");
                sb2.append(scan.cornerPoints[2].x);
                sb2.append(", ");
                sb2.append(scan.cornerPoints[2].y);
                sb2.append("), ");
                sb2.append("(");
                sb2.append(scan.cornerPoints[3].x);
                sb2.append(", ");
                sb2.append(scan.cornerPoints[3].y);
                sb2.append(")]");
                i11++;
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.imageWidth);
        parcel.writeInt(this.imageHeight);
        parcel.writeTypedArray(this.scans, i11);
        parcel.writeByte(this.input ? (byte) 1 : (byte) 0);
    }

    public ScanResult(String str, boolean z11) {
        this.imageWidth = 0;
        this.imageHeight = 0;
        this.scans = new Scan[]{new Scan(str, new Point[]{new Point(), new Point(), new Point(), new Point()})};
        this.input = z11;
    }

    public ScanResult(Parcel parcel) {
        this.imageWidth = parcel.readInt();
        this.imageHeight = parcel.readInt();
        this.scans = (Scan[]) parcel.createTypedArray(Scan.CREATOR);
        this.input = parcel.readByte() != 0;
    }
}
