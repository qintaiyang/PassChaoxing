package p561f0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.C3722z0;
import com.airbnb.lottie.InterfaceC3708s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p001a0.AbstractC0000a;
import p001a0.C0014o;
import p001a0.C0016q;
import p054c0.C3041b;
import p054c0.C3042c;
import p054c0.C3046g;
import p1140z.C41799d;
import p500d0.C32329a;
import p500d0.C32330b;
import p500d0.C32339k;
import p531e0.C32680k;
import p641i0.C33739j;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32935f extends AbstractC3685a {

    /* renamed from: H */
    public final StringBuilder f126902H;

    /* renamed from: I */
    public final RectF f126903I;

    /* renamed from: J */
    public final Matrix f126904J;

    /* renamed from: K */
    public final Paint f126905K;

    /* renamed from: L */
    public final Paint f126906L;

    /* renamed from: M */
    public final Map<C3042c, List<C41799d>> f126907M;

    /* renamed from: N */
    public final LongSparseArray<String> f126908N;

    /* renamed from: O */
    public final C0014o f126909O;

    /* renamed from: P */
    public final LottieDrawable f126910P;

    /* renamed from: Q */
    public final C3677k f126911Q;

    /* renamed from: R */
    @Nullable
    public AbstractC0000a<Integer, Integer> f126912R;

    /* renamed from: S */
    @Nullable
    public AbstractC0000a<Integer, Integer> f126913S;

    /* renamed from: T */
    @Nullable
    public AbstractC0000a<Integer, Integer> f126914T;

    /* renamed from: U */
    @Nullable
    public AbstractC0000a<Integer, Integer> f126915U;

    /* renamed from: V */
    @Nullable
    public AbstractC0000a<Float, Float> f126916V;

    /* renamed from: W */
    @Nullable
    public AbstractC0000a<Float, Float> f126917W;

    /* renamed from: X */
    @Nullable
    public AbstractC0000a<Float, Float> f126918X;

    /* renamed from: Y */
    @Nullable
    public AbstractC0000a<Float, Float> f126919Y;

    /* renamed from: Z */
    @Nullable
    public AbstractC0000a<Float, Float> f126920Z;

    /* renamed from: a0 */
    @Nullable
    public AbstractC0000a<Typeface, Typeface> f126921a0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f0.f$a */
    public class a extends Paint {
        public a(int i11) {
            super(i11);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f0.f$b */
    public class b extends Paint {
        public b(int i11) {
            super(i11);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* renamed from: S */
    public final void m133947S(String str, DocumentData documentData, Canvas canvas, float f11) {
        int length = 0;
        while (length < str.length()) {
            String strM133943O = m133943O(str, length);
            length += strM133943O.length();
            m133946R(strM133943O, documentData, canvas);
            canvas.translate(this.f126905K.measureText(strM133943O) + f11, 0.0f);
        }
    }

    /* renamed from: U */
    public final void m133949U(String str, DocumentData documentData, Matrix matrix, C3041b c3041b, Canvas canvas, float f11, float f12) {
        DocumentData documentData2;
        Matrix matrix2;
        Canvas canvas2;
        float f13;
        float fFloatValue;
        int i11 = 0;
        while (i11 < str.length()) {
            C3042c c3042c = this.f126911Q.m9370c().get(C3042c.m4839c(str.charAt(i11), c3041b.m4834b(), c3041b.m4836d()));
            if (c3042c == null) {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f13 = f12;
            } else {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f13 = f12;
                m133945Q(c3042c, matrix2, f13, documentData2, canvas2);
                float fM4841b = ((float) c3042c.m4841b()) * f13 * C33739j.m136672e() * f11;
                float f14 = documentData2.f7047e / 10.0f;
                AbstractC0000a<Float, Float> abstractC0000a = this.f126919Y;
                if (abstractC0000a != null) {
                    fFloatValue = abstractC0000a.mo24h().floatValue();
                } else {
                    AbstractC0000a<Float, Float> abstractC0000a2 = this.f126918X;
                    if (abstractC0000a2 != null) {
                        fFloatValue = abstractC0000a2.mo24h().floatValue();
                    }
                    canvas2.translate(fM4841b + (f14 * f11), 0.0f);
                }
                f14 += fFloatValue;
                canvas2.translate(fM4841b + (f14 * f11), 0.0f);
            }
            i11++;
            matrix = matrix2;
            f12 = f13;
            documentData = documentData2;
            canvas = canvas2;
        }
    }

    /* renamed from: Y */
    public final float m133953Y(String str, C3041b c3041b, float f11, float f12) {
        float fM4841b = 0.0f;
        for (int i11 = 0; i11 < str.length(); i11++) {
            C3042c c3042c = this.f126911Q.m9370c().get(C3042c.m4839c(str.charAt(i11), c3041b.m4834b(), c3041b.m4836d()));
            if (c3042c != null) {
                fM4841b = (float) (fM4841b + (c3042c.m4841b() * f11 * C33739j.m136672e() * f12));
            }
        }
        return fM4841b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f0.f$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f126924a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f126924a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f126924a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f126924a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: N */
    public final void m133942N(DocumentData.Justification justification, Canvas canvas, float f11) {
        int i11 = c.f126924a[justification.ordinal()];
        if (i11 == 2) {
            canvas.translate(-f11, 0.0f);
        } else {
            if (i11 != 3) {
                return;
            }
            canvas.translate((-f11) / 2.0f, 0.0f);
        }
    }

    /* renamed from: R */
    public final void m133946R(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f7053k) {
            m133944P(str, this.f126905K, canvas);
            m133944P(str, this.f126906L, canvas);
        } else {
            m133944P(str, this.f126906L, canvas);
            m133944P(str, this.f126905K, canvas);
        }
    }

    /* renamed from: V */
    public final void m133950V(DocumentData documentData, Matrix matrix, C3041b c3041b, Canvas canvas) {
        Canvas canvas2 = canvas;
        AbstractC0000a<Float, Float> abstractC0000a = this.f126920Z;
        float fFloatValue = (abstractC0000a != null ? abstractC0000a.mo24h().floatValue() : documentData.f7045c) / 100.0f;
        float fM136674g = C33739j.m136674g(matrix);
        String str = documentData.f7043a;
        float fM136672e = documentData.f7048f * C33739j.m136672e();
        List<String> listM133954Z = m133954Z(str);
        int size = listM133954Z.size();
        int i11 = 0;
        while (i11 < size) {
            String str2 = listM133954Z.get(i11);
            float fM133953Y = m133953Y(str2, c3041b, fFloatValue, fM136674g);
            canvas2.save();
            m133942N(documentData.f7046d, canvas2, fM133953Y);
            canvas2.translate(0.0f, (i11 * fM136672e) - (((size - 1) * fM136672e) / 2.0f));
            m133949U(str2, documentData, matrix, c3041b, canvas2, fM136674g, fFloatValue);
            canvas.restore();
            i11++;
            canvas2 = canvas;
        }
    }

    /* renamed from: X */
    public final List<C41799d> m133952X(C3042c c3042c) {
        if (this.f126907M.containsKey(c3042c)) {
            return this.f126907M.get(c3042c);
        }
        List<C32680k> listM4840a = c3042c.m4840a();
        int size = listM4840a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C41799d(this.f126910P, this, listM4840a.get(i11)));
        }
        this.f126907M.put(c3042c, arrayList);
        return arrayList;
    }

    /* renamed from: Z */
    public final List<String> m133954Z(String str) {
        return Arrays.asList(str.replaceAll("\r\n", C3046g.f3414d).replaceAll("\n", C3046g.f3414d).split(C3046g.f3414d));
    }

    @Nullable
    /* renamed from: a0 */
    public final Typeface m133955a0(C3041b c3041b) {
        Typeface typefaceMo24h;
        AbstractC0000a<Typeface, Typeface> abstractC0000a = this.f126921a0;
        if (abstractC0000a != null && (typefaceMo24h = abstractC0000a.mo24h()) != null) {
            return typefaceMo24h;
        }
        Typeface typefaceM9325f0 = this.f126910P.m9325f0(c3041b.m4834b(), c3041b.m4836d());
        return typefaceM9325f0 != null ? typefaceM9325f0 : c3041b.m4837e();
    }

    public C32935f(LottieDrawable lottieDrawable, Layer layer) {
        C32330b c32330b;
        C32330b c32330b2;
        C32329a c32329a;
        C32329a c32329a2;
        super(lottieDrawable, layer);
        this.f126902H = new StringBuilder(2);
        this.f126903I = new RectF();
        this.f126904J = new Matrix();
        this.f126905K = new a(1);
        this.f126906L = new b(1);
        this.f126907M = new HashMap();
        this.f126908N = new LongSparseArray<>();
        this.f126910P = lottieDrawable;
        this.f126911Q = layer.m9456b();
        C0014o c0014oMo131785a = layer.m9473s().mo131785a();
        this.f126909O = c0014oMo131785a;
        c0014oMo131785a.m17a(this);
        m9498i(c0014oMo131785a);
        C32339k c32339kM9474t = layer.m9474t();
        if (c32339kM9474t != null && (c32329a2 = c32339kM9474t.f124958a) != null) {
            AbstractC0000a<Integer, Integer> abstractC0000aMo131785a = c32329a2.mo131785a();
            this.f126912R = abstractC0000aMo131785a;
            abstractC0000aMo131785a.m17a(this);
            m9498i(this.f126912R);
        }
        if (c32339kM9474t != null && (c32329a = c32339kM9474t.f124959b) != null) {
            AbstractC0000a<Integer, Integer> abstractC0000aMo131785a2 = c32329a.mo131785a();
            this.f126914T = abstractC0000aMo131785a2;
            abstractC0000aMo131785a2.m17a(this);
            m9498i(this.f126914T);
        }
        if (c32339kM9474t != null && (c32330b2 = c32339kM9474t.f124960c) != null) {
            AbstractC0000a<Float, Float> abstractC0000aMo131785a3 = c32330b2.mo131785a();
            this.f126916V = abstractC0000aMo131785a3;
            abstractC0000aMo131785a3.m17a(this);
            m9498i(this.f126916V);
        }
        if (c32339kM9474t != null && (c32330b = c32339kM9474t.f124961d) != null) {
            AbstractC0000a<Float, Float> abstractC0000aMo131785a4 = c32330b.mo131785a();
            this.f126918X = abstractC0000aMo131785a4;
            abstractC0000aMo131785a4.m17a(this);
            m9498i(this.f126918X);
        }
    }

    /* renamed from: O */
    public final String m133943O(String str, int i11) {
        int iCodePointAt = str.codePointAt(i11);
        int iCharCount = Character.charCount(iCodePointAt) + i11;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m133956b0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j11 = iCodePointAt;
        if (this.f126908N.containsKey(j11)) {
            return this.f126908N.get(j11);
        }
        this.f126902H.setLength(0);
        while (i11 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i11);
            this.f126902H.appendCodePoint(iCodePointAt3);
            i11 += Character.charCount(iCodePointAt3);
        }
        String string = this.f126902H.toString();
        this.f126908N.put(j11, string);
        return string;
    }

    /* renamed from: P */
    public final void m133944P(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
        }
    }

    /* renamed from: Q */
    public final void m133945Q(C3042c c3042c, Matrix matrix, float f11, DocumentData documentData, Canvas canvas) {
        List<C41799d> listM133952X = m133952X(c3042c);
        for (int i11 = 0; i11 < listM133952X.size(); i11++) {
            Path path = listM133952X.get(i11).getPath();
            path.computeBounds(this.f126903I, false);
            this.f126904J.set(matrix);
            this.f126904J.preTranslate(0.0f, (-documentData.f7049g) * C33739j.m136672e());
            this.f126904J.preScale(f11, f11);
            path.transform(this.f126904J);
            if (documentData.f7053k) {
                m133948T(path, this.f126905K, canvas);
                m133948T(path, this.f126906L, canvas);
            } else {
                m133948T(path, this.f126906L, canvas);
                m133948T(path, this.f126905K, canvas);
            }
        }
    }

    /* renamed from: T */
    public final void m133948T(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawPath(path, paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094 A[LOOP:0: B:20:0x0092->B:21:0x0094, LOOP_END] */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m133951W(DocumentData documentData, C3041b c3041b, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        int size;
        int i11;
        Typeface typefaceM133955a0 = m133955a0(c3041b);
        if (typefaceM133955a0 != null) {
            String strM9646c = documentData.f7043a;
            C3722z0 c3722z0M9323e0 = this.f126910P.m9323e0();
            if (c3722z0M9323e0 != null) {
                strM9646c = c3722z0M9323e0.m9646c(getName(), strM9646c);
            }
            this.f126905K.setTypeface(typefaceM133955a0);
            AbstractC0000a<Float, Float> abstractC0000a = this.f126920Z;
            if (abstractC0000a != null) {
                fFloatValue = abstractC0000a.mo24h().floatValue();
            } else {
                fFloatValue = documentData.f7045c;
            }
            this.f126905K.setTextSize(C33739j.m136672e() * fFloatValue);
            this.f126906L.setTypeface(this.f126905K.getTypeface());
            this.f126906L.setTextSize(this.f126905K.getTextSize());
            float fM136672e = documentData.f7048f * C33739j.m136672e();
            float f11 = documentData.f7047e / 10.0f;
            AbstractC0000a<Float, Float> abstractC0000a2 = this.f126919Y;
            if (abstractC0000a2 != null) {
                fFloatValue2 = abstractC0000a2.mo24h().floatValue();
            } else {
                AbstractC0000a<Float, Float> abstractC0000a3 = this.f126918X;
                if (abstractC0000a3 != null) {
                    fFloatValue2 = abstractC0000a3.mo24h().floatValue();
                }
                float fM136672e2 = ((f11 * C33739j.m136672e()) * fFloatValue) / 100.0f;
                List<String> listM133954Z = m133954Z(strM9646c);
                size = listM133954Z.size();
                for (i11 = 0; i11 < size; i11++) {
                    String str = listM133954Z.get(i11);
                    float fMeasureText = this.f126906L.measureText(str) + ((str.length() - 1) * fM136672e2);
                    canvas.save();
                    m133942N(documentData.f7046d, canvas, fMeasureText);
                    canvas.translate(0.0f, (i11 * fM136672e) - (((size - 1) * fM136672e) / 2.0f));
                    m133947S(str, documentData, canvas, fM136672e2);
                    canvas.restore();
                }
            }
            f11 += fFloatValue2;
            float fM136672e22 = ((f11 * C33739j.m136672e()) * fFloatValue) / 100.0f;
            List<String> listM133954Z2 = m133954Z(strM9646c);
            size = listM133954Z2.size();
            while (i11 < size) {
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p1140z.InterfaceC41800e
    /* renamed from: a */
    public void mo9495a(RectF rectF, Matrix matrix, boolean z11) {
        super.mo9495a(rectF, matrix, z11);
        rectF.set(0.0f, 0.0f, this.f126911Q.m9369b().width(), this.f126911Q.m9369b().height());
    }

    /* renamed from: b0 */
    public final boolean m133956b0(int i11) {
        if (Character.getType(i11) != 16 && Character.getType(i11) != 27 && Character.getType(i11) != 6 && Character.getType(i11) != 28 && Character.getType(i11) != 8 && Character.getType(i11) != 19) {
            return false;
        }
        return true;
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a, p054c0.InterfaceC3044e
    /* renamed from: d */
    public <T> void mo4852d(T t11, @Nullable C35007j<T> c35007j) {
        super.mo4852d(t11, c35007j);
        if (t11 == InterfaceC3708s0.f7283a) {
            AbstractC0000a<Integer, Integer> abstractC0000a = this.f126913S;
            if (abstractC0000a != null) {
                m9487F(abstractC0000a);
            }
            if (c35007j == null) {
                this.f126913S = null;
                return;
            }
            C0016q c0016q = new C0016q(c35007j);
            this.f126913S = c0016q;
            c0016q.m17a(this);
            m9498i(this.f126913S);
            return;
        }
        if (t11 == InterfaceC3708s0.f7284b) {
            AbstractC0000a<Integer, Integer> abstractC0000a2 = this.f126915U;
            if (abstractC0000a2 != null) {
                m9487F(abstractC0000a2);
            }
            if (c35007j == null) {
                this.f126915U = null;
                return;
            }
            C0016q c0016q2 = new C0016q(c35007j);
            this.f126915U = c0016q2;
            c0016q2.m17a(this);
            m9498i(this.f126915U);
            return;
        }
        if (t11 == InterfaceC3708s0.f7301s) {
            AbstractC0000a<Float, Float> abstractC0000a3 = this.f126917W;
            if (abstractC0000a3 != null) {
                m9487F(abstractC0000a3);
            }
            if (c35007j == null) {
                this.f126917W = null;
                return;
            }
            C0016q c0016q3 = new C0016q(c35007j);
            this.f126917W = c0016q3;
            c0016q3.m17a(this);
            m9498i(this.f126917W);
            return;
        }
        if (t11 == InterfaceC3708s0.f7302t) {
            AbstractC0000a<Float, Float> abstractC0000a4 = this.f126919Y;
            if (abstractC0000a4 != null) {
                m9487F(abstractC0000a4);
            }
            if (c35007j == null) {
                this.f126919Y = null;
                return;
            }
            C0016q c0016q4 = new C0016q(c35007j);
            this.f126919Y = c0016q4;
            c0016q4.m17a(this);
            m9498i(this.f126919Y);
            return;
        }
        if (t11 == InterfaceC3708s0.f7273F) {
            AbstractC0000a<Float, Float> abstractC0000a5 = this.f126920Z;
            if (abstractC0000a5 != null) {
                m9487F(abstractC0000a5);
            }
            if (c35007j == null) {
                this.f126920Z = null;
                return;
            }
            C0016q c0016q5 = new C0016q(c35007j);
            this.f126920Z = c0016q5;
            c0016q5.m17a(this);
            m9498i(this.f126920Z);
            return;
        }
        if (t11 == InterfaceC3708s0.f7280M) {
            AbstractC0000a<Typeface, Typeface> abstractC0000a6 = this.f126921a0;
            if (abstractC0000a6 != null) {
                m9487F(abstractC0000a6);
            }
            if (c35007j == null) {
                this.f126921a0 = null;
                return;
            }
            C0016q c0016q6 = new C0016q(c35007j);
            this.f126921a0 = c0016q6;
            c0016q6.m17a(this);
            m9498i(this.f126921a0);
            return;
        }
        if (t11 == InterfaceC3708s0.f7282O) {
            this.f126909O.m72q(c35007j);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3685a
    /* renamed from: t */
    public void mo9509t(Canvas canvas, Matrix matrix, int i11) {
        int iIntValue;
        canvas.save();
        if (!this.f126910P.m9326f1()) {
            canvas.concat(matrix);
        }
        DocumentData documentDataMo24h = this.f126909O.mo24h();
        C3041b c3041b = this.f126911Q.m9374g().get(documentDataMo24h.f7044b);
        if (c3041b == null) {
            canvas.restore();
            return;
        }
        AbstractC0000a<Integer, Integer> abstractC0000a = this.f126913S;
        if (abstractC0000a != null) {
            this.f126905K.setColor(abstractC0000a.mo24h().intValue());
        } else {
            AbstractC0000a<Integer, Integer> abstractC0000a2 = this.f126912R;
            if (abstractC0000a2 != null) {
                this.f126905K.setColor(abstractC0000a2.mo24h().intValue());
            } else {
                this.f126905K.setColor(documentDataMo24h.f7050h);
            }
        }
        AbstractC0000a<Integer, Integer> abstractC0000a3 = this.f126915U;
        if (abstractC0000a3 != null) {
            this.f126906L.setColor(abstractC0000a3.mo24h().intValue());
        } else {
            AbstractC0000a<Integer, Integer> abstractC0000a4 = this.f126914T;
            if (abstractC0000a4 != null) {
                this.f126906L.setColor(abstractC0000a4.mo24h().intValue());
            } else {
                this.f126906L.setColor(documentDataMo24h.f7051i);
            }
        }
        if (this.f7157x.m81h() == null) {
            iIntValue = 100;
        } else {
            iIntValue = this.f7157x.m81h().mo24h().intValue();
        }
        int i12 = (iIntValue * 255) / 100;
        this.f126905K.setAlpha(i12);
        this.f126906L.setAlpha(i12);
        AbstractC0000a<Float, Float> abstractC0000a5 = this.f126917W;
        if (abstractC0000a5 != null) {
            this.f126906L.setStrokeWidth(abstractC0000a5.mo24h().floatValue());
        } else {
            AbstractC0000a<Float, Float> abstractC0000a6 = this.f126916V;
            if (abstractC0000a6 != null) {
                this.f126906L.setStrokeWidth(abstractC0000a6.mo24h().floatValue());
            } else {
                this.f126906L.setStrokeWidth(documentDataMo24h.f7052j * C33739j.m136672e() * C33739j.m136674g(matrix));
            }
        }
        if (this.f126910P.m9326f1()) {
            m133950V(documentDataMo24h, matrix, c3041b, canvas);
        } else {
            m133951W(documentDataMo24h, c3041b, canvas);
        }
        canvas.restore();
    }
}
