package com.googlecode.mp4parser.util;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Matrix {

    /* renamed from: a */
    double f101983a;

    /* renamed from: b */
    double f101984b;

    /* renamed from: c */
    double f101985c;

    /* renamed from: d */
    double f101986d;

    /* renamed from: tx */
    double f101987tx;

    /* renamed from: ty */
    double f101988ty;

    /* renamed from: u */
    double f101989u;

    /* renamed from: v */
    double f101990v;

    /* renamed from: w */
    double f101991w;
    public static final Matrix ROTATE_0 = new Matrix(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_90 = new Matrix(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_180 = new Matrix(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_270 = new Matrix(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Matrix matrix = (Matrix) obj;
        return Double.compare(matrix.f101983a, this.f101983a) == 0 && Double.compare(matrix.f101984b, this.f101984b) == 0 && Double.compare(matrix.f101985c, this.f101985c) == 0 && Double.compare(matrix.f101986d, this.f101986d) == 0 && Double.compare(matrix.f101987tx, this.f101987tx) == 0 && Double.compare(matrix.f101988ty, this.f101988ty) == 0 && Double.compare(matrix.f101989u, this.f101989u) == 0 && Double.compare(matrix.f101990v, this.f101990v) == 0 && Double.compare(matrix.f101991w, this.f101991w) == 0;
    }

    public static Matrix fromFileOrder(double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
        return new Matrix(d11, d12, d14, d15, d13, d16, d19, d17, d18);
    }

    public void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f101983a);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f101984b);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f101989u);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f101985c);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f101986d);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f101990v);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f101987tx);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f101988ty);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f101991w);
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f101989u);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f101990v);
        int i11 = (((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.f101991w);
        int i12 = (i11 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.f101983a);
        int i13 = (i12 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)));
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.f101984b);
        int i14 = (i13 * 31) + ((int) (jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32)));
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.f101985c);
        int i15 = (i14 * 31) + ((int) (jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32)));
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.f101986d);
        int i16 = (i15 * 31) + ((int) (jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32)));
        long jDoubleToLongBits8 = Double.doubleToLongBits(this.f101987tx);
        int i17 = (i16 * 31) + ((int) (jDoubleToLongBits8 ^ (jDoubleToLongBits8 >>> 32)));
        long jDoubleToLongBits9 = Double.doubleToLongBits(this.f101988ty);
        return (i17 * 31) + ((int) (jDoubleToLongBits9 ^ (jDoubleToLongBits9 >>> 32)));
    }

    public String toString() {
        if (equals(ROTATE_0)) {
            return "Rotate 0°";
        }
        if (equals(ROTATE_90)) {
            return "Rotate 90°";
        }
        if (equals(ROTATE_180)) {
            return "Rotate 180°";
        }
        if (equals(ROTATE_270)) {
            return "Rotate 270°";
        }
        return "Matrix{u=" + this.f101989u + ", v=" + this.f101990v + ", w=" + this.f101991w + ", a=" + this.f101983a + ", b=" + this.f101984b + ", c=" + this.f101985c + ", d=" + this.f101986d + ", tx=" + this.f101987tx + ", ty=" + this.f101988ty + '}';
    }

    public Matrix(double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18, double d19) {
        this.f101989u = d15;
        this.f101990v = d16;
        this.f101991w = d17;
        this.f101983a = d11;
        this.f101984b = d12;
        this.f101985c = d13;
        this.f101986d = d14;
        this.f101987tx = d18;
        this.f101988ty = d19;
    }

    public static Matrix fromByteBuffer(ByteBuffer byteBuffer) {
        return fromFileOrder(IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer));
    }
}
