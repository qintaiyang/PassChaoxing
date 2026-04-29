package com.ksyun.media.streamer.filter.imgtex;

import android.graphics.Point;
import android.graphics.PointF;
import android.opengl.GLES20;
import com.ksyun.media.streamer.util.gles.GLRender;
import com.ksyun.media.streamer.util.gles.GlUtil;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautyToneCurveFilter extends ImgTexFilter {
    public static final String TONE_CURVE_FRAGMENT_SHADER = " varying highp vec2 vTextureCoord;\n uniform sampler2D toneCurveTexture;\n\n void main()\n {\n     lowp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n     lowp float redCurveValue = texture2D(toneCurveTexture, vec2(textureColor.r, 0.0)).r;\n     lowp float greenCurveValue = texture2D(toneCurveTexture, vec2(textureColor.g, 0.0)).g;\n     lowp float blueCurveValue = texture2D(toneCurveTexture, vec2(textureColor.b, 0.0)).b;\n\n     gl_FragColor = vec4(redCurveValue, greenCurveValue, blueCurveValue, textureColor.a);\n }";

    /* renamed from: a */
    private int[] f107685a;

    /* renamed from: b */
    private int f107686b;

    /* renamed from: c */
    private PointF[] f107687c;

    /* renamed from: d */
    private PointF[] f107688d;

    /* renamed from: e */
    private PointF[] f107689e;

    /* renamed from: f */
    private PointF[] f107690f;

    /* renamed from: g */
    private ArrayList<Float> f107691g;

    /* renamed from: h */
    private ArrayList<Float> f107692h;

    /* renamed from: i */
    private ArrayList<Float> f107693i;

    /* renamed from: j */
    private ArrayList<Float> f107694j;

    /* renamed from: k */
    private boolean f107695k;

    /* renamed from: a */
    private short m114255a(InputStream inputStream) {
        return (short) (inputStream.read() | (inputStream.read() << 8));
    }

    /* renamed from: b */
    private void m114260b(PointF[] pointFArr) {
        this.f107688d = pointFArr;
        this.f107692h = m114263e(pointFArr);
    }

    public ImgBeautyToneCurveFilter(GLRender gLRender) {
        super(gLRender, "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", TONE_CURVE_FRAGMENT_SHADER);
        this.f107685a = new int[]{-1};
        this.f107695k = false;
        PointF[] pointFArr = {new PointF(0.0f, 0.0f), new PointF(0.5f, 0.5f), new PointF(1.0f, 1.0f)};
        this.f107687c = pointFArr;
        this.f107688d = pointFArr;
        this.f107689e = pointFArr;
        this.f107690f = pointFArr;
    }

    /* renamed from: a */
    private void m114257a(PointF[] pointFArr) {
        this.f107687c = pointFArr;
        this.f107691g = m114263e(pointFArr);
    }

    /* renamed from: c */
    private void m114261c(PointF[] pointFArr) {
        this.f107689e = pointFArr;
        this.f107693i = m114263e(pointFArr);
    }

    /* renamed from: d */
    private void m114262d(PointF[] pointFArr) {
        this.f107690f = pointFArr;
        this.f107694j = m114263e(pointFArr);
    }

    /* renamed from: e */
    private ArrayList<Float> m114263e(PointF[] pointFArr) {
        if (pointFArr == null || pointFArr.length <= 0) {
            return null;
        }
        PointF[] pointFArr2 = (PointF[]) pointFArr.clone();
        Arrays.sort(pointFArr2, new Comparator<PointF>() { // from class: com.ksyun.media.streamer.filter.imgtex.ImgBeautyToneCurveFilter.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(PointF pointF, PointF pointF2) {
                float f11 = pointF.x;
                float f12 = pointF2.x;
                if (f11 < f12) {
                    return -1;
                }
                return f11 > f12 ? 1 : 0;
            }
        });
        Point[] pointArr = new Point[pointFArr2.length];
        for (int i11 = 0; i11 < pointFArr.length; i11++) {
            PointF pointF = pointFArr2[i11];
            pointArr[i11] = new Point((int) (pointF.x * 255.0f), (int) (pointF.y * 255.0f));
        }
        ArrayList<Point> arrayListM114254a = m114254a(pointArr);
        int i12 = arrayListM114254a.get(0).x;
        if (i12 > 0) {
            while (i12 >= 0) {
                arrayListM114254a.add(0, new Point(i12, 0));
                i12--;
            }
        }
        int i13 = arrayListM114254a.get(arrayListM114254a.size() - 1).x;
        if (i13 < 255) {
            while (true) {
                i13++;
                if (i13 > 255) {
                    break;
                }
                arrayListM114254a.add(new Point(i13, 255));
            }
        }
        ArrayList<Float> arrayList = new ArrayList<>(arrayListM114254a.size());
        Iterator<Point> it = arrayListM114254a.iterator();
        while (it.hasNext()) {
            Point next = it.next();
            int i14 = next.x;
            Point point = new Point(i14, i14);
            float fSqrt = (float) Math.sqrt(Math.pow(point.x - next.x, 2.0d) + Math.pow(point.y - next.y, 2.0d));
            if (point.y > next.y) {
                fSqrt = -fSqrt;
            }
            arrayList.add(Float.valueOf(fSqrt));
        }
        return arrayList;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysAfter() {
        if (this.f107685a[0] != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, 0);
            GLES20.glActiveTexture(33984);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onInitialized() {
        this.f107686b = GLES20.glGetUniformLocation(this.mProgramId, "toneCurveTexture");
        this.f107685a[0] = -1;
        m114256a();
    }

    /* renamed from: b */
    private void m114259b() {
        if (this.f107695k) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.f107685a[0]);
            if (this.f107692h.size() >= 256 && this.f107693i.size() >= 256 && this.f107694j.size() >= 256 && this.f107691g.size() >= 256) {
                byte[] bArr = new byte[1024];
                for (int i11 = 0; i11 < 256; i11++) {
                    int i12 = i11 * 4;
                    float f11 = i11;
                    bArr[i12 + 2] = (byte) (((int) Math.min(Math.max(this.f107694j.get(i11).floatValue() + f11 + this.f107691g.get(i11).floatValue(), 0.0f), 255.0f)) & 255);
                    bArr[i12 + 1] = (byte) (((int) Math.min(Math.max(this.f107693i.get(i11).floatValue() + f11 + this.f107691g.get(i11).floatValue(), 0.0f), 255.0f)) & 255);
                    bArr[i12] = (byte) (((int) Math.min(Math.max(f11 + this.f107692h.get(i11).floatValue() + this.f107691g.get(i11).floatValue(), 0.0f), 255.0f)) & 255);
                    bArr[i12 + 3] = -1;
                }
                this.f107685a[0] = GlUtil.loadTexture(ByteBuffer.wrap(bArr), 256, 1, this.f107685a[0]);
            }
            this.f107695k = false;
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter
    public void onDrawArraysPre() {
        m114259b();
        if (this.f107685a[0] != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.f107685a[0]);
            GLES20.glUniform1i(this.f107686b, 3);
        }
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        GLES20.glDeleteTextures(1, this.f107685a, 0);
        this.f107685a[0] = -1;
    }

    public void setFromCurveFileInputStream(InputStream inputStream) throws IOException {
        try {
            m114255a(inputStream);
            short sM114255a = m114255a(inputStream);
            ArrayList arrayList = new ArrayList(sM114255a);
            for (int i11 = 0; i11 < sM114255a; i11++) {
                int iM114255a = m114255a(inputStream);
                PointF[] pointFArr = new PointF[iM114255a];
                for (int i12 = 0; i12 < iM114255a; i12++) {
                    pointFArr[i12] = new PointF(m114255a(inputStream) * 0.003921569f, m114255a(inputStream) * 0.003921569f);
                }
                arrayList.add(pointFArr);
            }
            inputStream.close();
            this.f107687c = (PointF[]) arrayList.get(0);
            this.f107688d = (PointF[]) arrayList.get(1);
            this.f107689e = (PointF[]) arrayList.get(2);
            this.f107690f = (PointF[]) arrayList.get(3);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        m114256a();
    }

    /* renamed from: a */
    private void m114256a() {
        m114257a(this.f107687c);
        m114260b(this.f107688d);
        m114261c(this.f107689e);
        m114262d(this.f107690f);
        this.f107695k = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0082 A[PHI: r10
  0x0082: PHI (r10v9 double) = (r10v6 double), (r10v7 double) binds: [B:16:0x0080, B:19:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ArrayList<Point> m114254a(Point[] pointArr) {
        ArrayList<Double> arrayListM114258b = m114258b(pointArr);
        int size = arrayListM114258b.size();
        if (size < 1) {
            return null;
        }
        double[] dArr = new double[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            dArr[i12] = arrayListM114258b.get(i12).doubleValue();
        }
        ArrayList<Point> arrayList = new ArrayList<>(size + 1);
        while (i11 < size - 1) {
            Point point = pointArr[i11];
            int i13 = i11 + 1;
            Point point2 = pointArr[i13];
            int i14 = point.x;
            while (true) {
                int i15 = point2.x;
                if (i14 < i15) {
                    double d11 = (i14 - r11) / (i15 - r11);
                    double d12 = 1.0d - d11;
                    double d13 = i15 - point.x;
                    int i16 = size;
                    double d14 = (point.y * d12) + (point2.y * d11) + (((d13 * d13) / 6.0d) * (((((d12 * d12) * d12) - d12) * dArr[i11]) + ((((d11 * d11) * d11) - d11) * dArr[i13])));
                    double d15 = 255.0d;
                    if (d14 > 255.0d) {
                        d14 = d15;
                    } else {
                        d15 = 0.0d;
                        if (d14 < 0.0d) {
                        }
                    }
                    arrayList.add(new Point(i14, (int) Math.round(d14)));
                    i14++;
                    size = i16;
                }
            }
            i11 = i13;
        }
        if (arrayList.size() == 255) {
            arrayList.add(pointArr[pointArr.length - 1]);
        }
        return arrayList;
    }

    /* renamed from: b */
    private ArrayList<Double> m114258b(Point[] pointArr) {
        int i11;
        int length = pointArr.length;
        if (length <= 1) {
            return null;
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 3);
        double[] dArr2 = new double[length];
        double[] dArr3 = dArr[0];
        double d11 = 1.0d;
        dArr3[1] = 1.0d;
        double d12 = 0.0d;
        dArr3[0] = 0.0d;
        dArr3[2] = 0.0d;
        int i12 = 1;
        while (true) {
            i11 = length - 1;
            if (i12 >= i11) {
                break;
            }
            Point point = pointArr[i12 - 1];
            Point point2 = pointArr[i12];
            int i13 = i12 + 1;
            Point point3 = pointArr[i13];
            double[] dArr4 = dArr[i12];
            int i14 = point2.x;
            int i15 = point.x;
            double d13 = d11;
            dArr4[0] = (i14 - i15) / 6.0d;
            int i16 = point3.x;
            dArr4[1] = (i16 - i15) / 3.0d;
            dArr4[2] = (i16 - i14) / 6.0d;
            int i17 = point3.y;
            int i18 = point2.y;
            dArr2[i12] = ((i17 - i18) / (i16 - i14)) - ((i18 - point.y) / (i14 - i15));
            i12 = i13;
            d12 = d12;
            d11 = d13;
        }
        double d14 = d12;
        dArr2[0] = d14;
        dArr2[i11] = d14;
        double[] dArr5 = dArr[i11];
        dArr5[1] = d11;
        dArr5[0] = d14;
        dArr5[2] = d14;
        for (int i19 = 1; i19 < length; i19++) {
            double[] dArr6 = dArr[i19];
            double d15 = dArr6[0];
            int i21 = i19 - 1;
            double[] dArr7 = dArr[i21];
            double d16 = d15 / dArr7[1];
            dArr6[1] = dArr6[1] - (dArr7[2] * d16);
            dArr6[0] = d14;
            dArr2[i19] = dArr2[i19] - (d16 * dArr2[i21]);
        }
        for (int i22 = length - 2; i22 >= 0; i22--) {
            double[] dArr8 = dArr[i22];
            double d17 = dArr8[2];
            int i23 = i22 + 1;
            double[] dArr9 = dArr[i23];
            double d18 = d17 / dArr9[1];
            dArr8[1] = dArr8[1] - (dArr9[0] * d18);
            dArr8[2] = d14;
            dArr2[i22] = dArr2[i22] - (d18 * dArr2[i23]);
        }
        ArrayList<Double> arrayList = new ArrayList<>(length);
        for (int i24 = 0; i24 < length; i24++) {
            arrayList.add(Double.valueOf(dArr2[i24] / dArr[i24][1]));
        }
        return arrayList;
    }
}
