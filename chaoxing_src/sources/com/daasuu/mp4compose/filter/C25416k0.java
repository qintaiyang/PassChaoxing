package com.daasuu.mp4compose.filter;

import android.graphics.Point;
import android.graphics.PointF;
import android.opengl.GLES20;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.daasuu.mp4compose.filter.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25416k0 extends C25411i {

    /* renamed from: D */
    public static final String f96884D = "precision mediump float;\n varying highp vec2 vTextureCoord;\n uniform lowp sampler2D sTexture;\n uniform mediump sampler2D toneCurveTexture;\n\n void main()\n {\n     lowp vec4 textureColor = texture2D(sTexture, vTextureCoord);\n     lowp float redCurveValue = texture2D(toneCurveTexture, vec2(textureColor.r, 0.0)).r;\n     lowp float greenCurveValue = texture2D(toneCurveTexture, vec2(textureColor.g, 0.0)).g;\n     lowp float blueCurveValue = texture2D(toneCurveTexture, vec2(textureColor.b, 0.0)).b;\n\n     gl_FragColor = vec4(redCurveValue, greenCurveValue, blueCurveValue, textureColor.a);\n }";

    /* renamed from: A */
    public final LinkedList<Runnable> f96885A;

    /* renamed from: B */
    public int[] f96886B;

    /* renamed from: C */
    public byte[] f96887C;

    /* renamed from: s */
    public PointF[] f96888s;

    /* renamed from: t */
    public PointF[] f96889t;

    /* renamed from: u */
    public PointF[] f96890u;

    /* renamed from: v */
    public PointF[] f96891v;

    /* renamed from: w */
    public ArrayList<Float> f96892w;

    /* renamed from: x */
    public ArrayList<Float> f96893x;

    /* renamed from: y */
    public ArrayList<Float> f96894y;

    /* renamed from: z */
    public ArrayList<Float> f96895z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.daasuu.mp4compose.filter.k0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(3553, C25416k0.this.f96886B[0]);
            if (C25416k0.this.f96893x.size() >= 256 && C25416k0.this.f96894y.size() >= 256 && C25416k0.this.f96895z.size() >= 256 && C25416k0.this.f96892w.size() >= 256) {
                C25416k0.this.f96887C = new byte[1024];
                for (int i11 = 0; i11 < 256; i11++) {
                    int i12 = i11 * 4;
                    float f11 = i11;
                    C25416k0.this.f96887C[i12 + 2] = (byte) (((int) Math.min(Math.max(((Float) C25416k0.this.f96895z.get(i11)).floatValue() + f11 + ((Float) C25416k0.this.f96892w.get(i11)).floatValue(), 0.0f), 255.0f)) & 255);
                    C25416k0.this.f96887C[i12 + 1] = (byte) (((int) Math.min(Math.max(((Float) C25416k0.this.f96894y.get(i11)).floatValue() + f11 + ((Float) C25416k0.this.f96892w.get(i11)).floatValue(), 0.0f), 255.0f)) & 255);
                    C25416k0.this.f96887C[i12] = (byte) (((int) Math.min(Math.max(f11 + ((Float) C25416k0.this.f96893x.get(i11)).floatValue() + ((Float) C25416k0.this.f96892w.get(i11)).floatValue(), 0.0f), 255.0f)) & 255);
                    C25416k0.this.f96887C[i12 + 3] = -1;
                }
                GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(C25416k0.this.f96887C));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.filter.k0$b */
    public class b implements Comparator<PointF> {
        public b() {
        }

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
    }

    public C25416k0(InputStream inputStream) throws IOException {
        super(C25411i.f96855j, f96884D);
        this.f96886B = new int[1];
        PointF[] pointFArr = {new PointF(0.0f, 0.0f), new PointF(0.5f, 0.5f), new PointF(1.0f, 1.0f)};
        this.f96888s = pointFArr;
        this.f96889t = pointFArr;
        this.f96890u = pointFArr;
        this.f96891v = pointFArr;
        this.f96885A = new LinkedList<>();
        m103975y(inputStream);
        m103970B(this.f96888s);
        m103969A(this.f96889t);
        m103976z(this.f96890u);
        m103974x(this.f96891v);
    }

    /* renamed from: s */
    public static ArrayList<Double> m103966s(Point[] pointArr) {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0082 A[PHI: r10
  0x0082: PHI (r10v9 double) = (r10v6 double), (r10v7 double) binds: [B:16:0x0080, B:19:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<Point> m103967u(Point[] pointArr) {
        ArrayList<Double> arrayListM103966s = m103966s(pointArr);
        int size = arrayListM103966s.size();
        if (size < 1) {
            return null;
        }
        double[] dArr = new double[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            dArr[i12] = arrayListM103966s.get(i12).doubleValue();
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

    /* renamed from: A */
    public final void m103969A(PointF[] pointFArr) {
        this.f96889t = pointFArr;
        this.f96893x = m103972t(pointFArr);
        m103971C();
    }

    /* renamed from: B */
    public final void m103970B(PointF[] pointFArr) {
        this.f96888s = pointFArr;
        this.f96892w = m103972t(pointFArr);
        m103971C();
    }

    /* renamed from: C */
    public final void m103971C() {
        m103973w(new a());
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: e */
    public void mo103902e() {
        int iM103944c = m103944c("toneCurveTexture");
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.f96886B[0]);
        GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(this.f96887C));
        GLES20.glUniform1i(iM103944c, 3);
    }

    /* renamed from: t */
    public final ArrayList<Float> m103972t(PointF[] pointFArr) {
        if (pointFArr == null || pointFArr.length <= 0) {
            return null;
        }
        PointF[] pointFArr2 = (PointF[]) pointFArr.clone();
        Arrays.sort(pointFArr2, new b());
        Point[] pointArr = new Point[pointFArr2.length];
        for (int i11 = 0; i11 < pointFArr.length; i11++) {
            PointF pointF = pointFArr2[i11];
            pointArr[i11] = new Point((int) (pointF.x * 255.0f), (int) (pointF.y * 255.0f));
        }
        ArrayList<Point> arrayListM103967u = m103967u(pointArr);
        int i12 = arrayListM103967u.get(0).x;
        if (i12 > 0) {
            while (i12 >= 0) {
                arrayListM103967u.add(0, new Point(i12, 0));
                i12--;
            }
        }
        int i13 = arrayListM103967u.get(arrayListM103967u.size() - 1).x;
        if (i13 < 255) {
            while (true) {
                i13++;
                if (i13 > 255) {
                    break;
                }
                arrayListM103967u.add(new Point(i13, 255));
            }
        }
        ArrayList<Float> arrayList = new ArrayList<>(arrayListM103967u.size());
        Iterator<Point> it = arrayListM103967u.iterator();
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

    /* renamed from: w */
    public final void m103973w(Runnable runnable) {
        synchronized (this.f96885A) {
            this.f96885A.addLast(runnable);
        }
    }

    /* renamed from: x */
    public final void m103974x(PointF[] pointFArr) {
        this.f96891v = pointFArr;
        this.f96895z = m103972t(pointFArr);
        m103971C();
    }

    /* renamed from: z */
    public final void m103976z(PointF[] pointFArr) {
        this.f96890u = pointFArr;
        this.f96894y = m103972t(pointFArr);
        m103971C();
    }

    /* renamed from: v */
    public static short m103968v(InputStream inputStream) throws IOException {
        return (short) (inputStream.read() | (inputStream.read() << 8));
    }

    @Override // com.daasuu.mp4compose.filter.C25411i
    /* renamed from: j */
    public void mo103949j() {
        super.mo103949j();
        GLES20.glGenTextures(1, this.f96886B, 0);
        GLES20.glBindTexture(3553, this.f96886B[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        while (!this.f96885A.isEmpty()) {
            this.f96885A.removeFirst().run();
        }
    }

    /* renamed from: y */
    public final void m103975y(InputStream inputStream) throws IOException {
        try {
            m103968v(inputStream);
            short sM103968v = m103968v(inputStream);
            ArrayList arrayList = new ArrayList(sM103968v);
            for (int i11 = 0; i11 < sM103968v; i11++) {
                int iM103968v = m103968v(inputStream);
                PointF[] pointFArr = new PointF[iM103968v];
                for (int i12 = 0; i12 < iM103968v; i12++) {
                    pointFArr[i12] = new PointF(m103968v(inputStream) * 0.003921569f, m103968v(inputStream) * 0.003921569f);
                }
                arrayList.add(pointFArr);
            }
            inputStream.close();
            this.f96888s = (PointF[]) arrayList.get(0);
            this.f96889t = (PointF[]) arrayList.get(1);
            this.f96890u = (PointF[]) arrayList.get(2);
            this.f96891v = (PointF[]) arrayList.get(3);
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
