package p201f0;

import a0.o;
import a0.q;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.C3197z0;
import com.airbnb.lottie.InterfaceC3183s0;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.AbstractC3160a;
import com.airbnb.lottie.model.layer.Layer;
import j0.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p024c0.C2636b;
import p024c0.C2637c;
import p024c0.C2641g;
import p178d0.C5655a;
import p178d0.C5656b;
import p178d0.C5665k;
import p190e0.C5788k;
import p232i0.C6006j;
import p407z.C7843d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5830f extends AbstractC3160a {

    /* renamed from: H */
    public final StringBuilder f18296H;

    /* renamed from: I */
    public final RectF f18297I;

    /* renamed from: J */
    public final Matrix f18298J;

    /* renamed from: K */
    public final Paint f18299K;

    /* renamed from: L */
    public final Paint f18300L;

    /* renamed from: M */
    public final Map<C2637c, List<C7843d>> f18301M;

    /* renamed from: N */
    public final LongSparseArray<String> f18302N;

    /* renamed from: O */
    public final o f18303O;

    /* renamed from: P */
    public final LottieDrawable f18304P;

    /* renamed from: Q */
    public final C3152k f18305Q;

    /* renamed from: R */
    @Nullable
    public a0.a<Integer, Integer> f18306R;

    /* renamed from: S */
    @Nullable
    public a0.a<Integer, Integer> f18307S;

    /* renamed from: T */
    @Nullable
    public a0.a<Integer, Integer> f18308T;

    /* renamed from: U */
    @Nullable
    public a0.a<Integer, Integer> f18309U;

    /* renamed from: V */
    @Nullable
    public a0.a<Float, Float> f18310V;

    /* renamed from: W */
    @Nullable
    public a0.a<Float, Float> f18311W;

    /* renamed from: X */
    @Nullable
    public a0.a<Float, Float> f18312X;

    /* renamed from: Y */
    @Nullable
    public a0.a<Float, Float> f18313Y;

    /* renamed from: Z */
    @Nullable
    public a0.a<Float, Float> f18314Z;

    /* renamed from: a0 */
    @Nullable
    public a0.a<Typeface, Typeface> f18315a0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f0.f$a */
    public class a extends Paint {
        public a(int i9) {
            super(i9);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f0.f$b */
    public class b extends Paint {
        public b(int i9) {
            super(i9);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* renamed from: S */
    public final void m19652S(String str, DocumentData documentData, Canvas canvas, float f10) {
        int length = 0;
        while (length < str.length()) {
            String strM19648O = m19648O(str, length);
            length += strM19648O.length();
            m19651R(strM19648O, documentData, canvas);
            canvas.translate(this.f18299K.measureText(strM19648O) + f10, 0.0f);
        }
    }

    /* renamed from: U */
    public final void m19654U(String str, DocumentData documentData, Matrix matrix, C2636b c2636b, Canvas canvas, float f10, float f11) {
        DocumentData documentData2;
        Matrix matrix2;
        Canvas canvas2;
        float f12;
        float fFloatValue;
        int i9 = 0;
        while (i9 < str.length()) {
            C2637c c2637c = this.f18305Q.m6081c().get(C2637c.m2035c(str.charAt(i9), c2636b.m2030b(), c2636b.m2032d()));
            if (c2637c == null) {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f12 = f11;
            } else {
                documentData2 = documentData;
                matrix2 = matrix;
                canvas2 = canvas;
                f12 = f11;
                m19650Q(c2637c, matrix2, f12, documentData2, canvas2);
                float fM2037b = ((float) c2637c.m2037b()) * f12 * C6006j.m20243e() * f10;
                float f13 = documentData2.f5320e / 10.0f;
                a0.a<Float, Float> aVar = this.f18313Y;
                if (aVar != null) {
                    fFloatValue = ((Float) aVar.h()).floatValue();
                } else {
                    a0.a<Float, Float> aVar2 = this.f18312X;
                    if (aVar2 != null) {
                        fFloatValue = ((Float) aVar2.h()).floatValue();
                    }
                    canvas2.translate(fM2037b + (f13 * f10), 0.0f);
                }
                f13 += fFloatValue;
                canvas2.translate(fM2037b + (f13 * f10), 0.0f);
            }
            i9++;
            matrix = matrix2;
            f11 = f12;
            documentData = documentData2;
            canvas = canvas2;
        }
    }

    /* renamed from: Y */
    public final float m19658Y(String str, C2636b c2636b, float f10, float f11) {
        float fM2037b = 0.0f;
        for (int i9 = 0; i9 < str.length(); i9++) {
            C2637c c2637c = this.f18305Q.m6081c().get(C2637c.m2035c(str.charAt(i9), c2636b.m2030b(), c2636b.m2032d()));
            if (c2637c != null) {
                fM2037b = (float) (fM2037b + (c2637c.m2037b() * f10 * C6006j.m20243e() * f11));
            }
        }
        return fM2037b;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: f0.f$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18318a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            f18318a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18318a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18318a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: N */
    public final void m19647N(DocumentData.Justification justification, Canvas canvas, float f10) {
        int i9 = c.f18318a[justification.ordinal()];
        if (i9 == 2) {
            canvas.translate(-f10, 0.0f);
        } else {
            if (i9 != 3) {
                return;
            }
            canvas.translate((-f10) / 2.0f, 0.0f);
        }
    }

    /* renamed from: R */
    public final void m19651R(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.f5326k) {
            m19649P(str, this.f18299K, canvas);
            m19649P(str, this.f18300L, canvas);
        } else {
            m19649P(str, this.f18300L, canvas);
            m19649P(str, this.f18299K, canvas);
        }
    }

    /* renamed from: V */
    public final void m19655V(DocumentData documentData, Matrix matrix, C2636b c2636b, Canvas canvas) {
        Canvas canvas2 = canvas;
        a0.a<Float, Float> aVar = this.f18314Z;
        float fFloatValue = (aVar != null ? ((Float) aVar.h()).floatValue() : documentData.f5318c) / 100.0f;
        float fM20245g = C6006j.m20245g(matrix);
        String str = documentData.f5316a;
        float fM20243e = documentData.f5321f * C6006j.m20243e();
        List<String> listM19659Z = m19659Z(str);
        int size = listM19659Z.size();
        int i9 = 0;
        while (i9 < size) {
            String str2 = listM19659Z.get(i9);
            float fM19658Y = m19658Y(str2, c2636b, fFloatValue, fM20245g);
            canvas2.save();
            m19647N(documentData.f5319d, canvas2, fM19658Y);
            canvas2.translate(0.0f, (i9 * fM20243e) - (((size - 1) * fM20243e) / 2.0f));
            m19654U(str2, documentData, matrix, c2636b, canvas2, fM20245g, fFloatValue);
            canvas.restore();
            i9++;
            canvas2 = canvas;
        }
    }

    /* renamed from: X */
    public final List<C7843d> m19657X(C2637c c2637c) {
        if (this.f18301M.containsKey(c2637c)) {
            return this.f18301M.get(c2637c);
        }
        List<C5788k> listM2036a = c2637c.m2036a();
        int size = listM2036a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(new C7843d(this.f18304P, this, listM2036a.get(i9)));
        }
        this.f18301M.put(c2637c, arrayList);
        return arrayList;
    }

    /* renamed from: Z */
    public final List<String> m19659Z(String str) {
        return Arrays.asList(str.replaceAll("\r\n", C2641g.f2054d).replaceAll("\n", C2641g.f2054d).split(C2641g.f2054d));
    }

    @Nullable
    /* renamed from: a0 */
    public final Typeface m19660a0(C2636b c2636b) {
        Typeface typeface;
        a0.a<Typeface, Typeface> aVar = this.f18315a0;
        if (aVar != null && (typeface = (Typeface) aVar.h()) != null) {
            return typeface;
        }
        Typeface typefaceM6035f0 = this.f18304P.m6035f0(c2636b.m2030b(), c2636b.m2032d());
        return typefaceM6035f0 != null ? typefaceM6035f0 : c2636b.m2033e();
    }

    public C5830f(LottieDrawable lottieDrawable, Layer layer) {
        C5656b c5656b;
        C5656b c5656b2;
        C5655a c5655a;
        C5655a c5655a2;
        super(lottieDrawable, layer);
        this.f18296H = new StringBuilder(2);
        this.f18297I = new RectF();
        this.f18298J = new Matrix();
        this.f18299K = new a(1);
        this.f18300L = new b(1);
        this.f18301M = new HashMap();
        this.f18302N = new LongSparseArray<>();
        this.f18304P = lottieDrawable;
        this.f18305Q = layer.m6167b();
        o oVarMo19064a = layer.m6184s().mo19064a();
        this.f18303O = oVarMo19064a;
        oVarMo19064a.a(this);
        m6210i(oVarMo19064a);
        C5665k c5665kM6185t = layer.m6185t();
        if (c5665kM6185t != null && (c5655a2 = c5665kM6185t.f17318a) != null) {
            a0.a<Integer, Integer> aVarMo19064a = c5655a2.mo19064a();
            this.f18306R = aVarMo19064a;
            aVarMo19064a.a(this);
            m6210i(this.f18306R);
        }
        if (c5665kM6185t != null && (c5655a = c5665kM6185t.f17319b) != null) {
            a0.a<Integer, Integer> aVarMo19064a2 = c5655a.mo19064a();
            this.f18308T = aVarMo19064a2;
            aVarMo19064a2.a(this);
            m6210i(this.f18308T);
        }
        if (c5665kM6185t != null && (c5656b2 = c5665kM6185t.f17320c) != null) {
            a0.a<Float, Float> aVarMo19064a3 = c5656b2.mo19064a();
            this.f18310V = aVarMo19064a3;
            aVarMo19064a3.a(this);
            m6210i(this.f18310V);
        }
        if (c5665kM6185t != null && (c5656b = c5665kM6185t.f17321d) != null) {
            a0.a<Float, Float> aVarMo19064a4 = c5656b.mo19064a();
            this.f18312X = aVarMo19064a4;
            aVarMo19064a4.a(this);
            m6210i(this.f18312X);
        }
    }

    /* renamed from: O */
    public final String m19648O(String str, int i9) {
        int iCodePointAt = str.codePointAt(i9);
        int iCharCount = Character.charCount(iCodePointAt) + i9;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m19661b0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j9 = iCodePointAt;
        if (this.f18302N.containsKey(j9)) {
            return this.f18302N.get(j9);
        }
        this.f18296H.setLength(0);
        while (i9 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i9);
            this.f18296H.appendCodePoint(iCodePointAt3);
            i9 += Character.charCount(iCodePointAt3);
        }
        String string = this.f18296H.toString();
        this.f18302N.put(j9, string);
        return string;
    }

    /* renamed from: P */
    public final void m19649P(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() != 0) {
            if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
                return;
            }
            canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
        }
    }

    /* renamed from: Q */
    public final void m19650Q(C2637c c2637c, Matrix matrix, float f10, DocumentData documentData, Canvas canvas) {
        List<C7843d> listM19657X = m19657X(c2637c);
        for (int i9 = 0; i9 < listM19657X.size(); i9++) {
            Path path = listM19657X.get(i9).getPath();
            path.computeBounds(this.f18297I, false);
            this.f18298J.set(matrix);
            this.f18298J.preTranslate(0.0f, (-documentData.f5322g) * C6006j.m20243e());
            this.f18298J.preScale(f10, f10);
            path.transform(this.f18298J);
            if (documentData.f5326k) {
                m19653T(path, this.f18299K, canvas);
                m19653T(path, this.f18300L, canvas);
            } else {
                m19653T(path, this.f18300L, canvas);
                m19653T(path, this.f18299K, canvas);
            }
        }
    }

    /* renamed from: T */
    public final void m19653T(Path path, Paint paint, Canvas canvas) {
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
    public final void m19656W(DocumentData documentData, C2636b c2636b, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        int size;
        int i9;
        Typeface typefaceM19660a0 = m19660a0(c2636b);
        if (typefaceM19660a0 != null) {
            String strM6358c = documentData.f5316a;
            C3197z0 c3197z0M6033e0 = this.f18304P.m6033e0();
            if (c3197z0M6033e0 != null) {
                strM6358c = c3197z0M6033e0.m6358c(getName(), strM6358c);
            }
            this.f18299K.setTypeface(typefaceM19660a0);
            a0.a<Float, Float> aVar = this.f18314Z;
            if (aVar != null) {
                fFloatValue = ((Float) aVar.h()).floatValue();
            } else {
                fFloatValue = documentData.f5318c;
            }
            this.f18299K.setTextSize(C6006j.m20243e() * fFloatValue);
            this.f18300L.setTypeface(this.f18299K.getTypeface());
            this.f18300L.setTextSize(this.f18299K.getTextSize());
            float fM20243e = documentData.f5321f * C6006j.m20243e();
            float f10 = documentData.f5320e / 10.0f;
            a0.a<Float, Float> aVar2 = this.f18313Y;
            if (aVar2 != null) {
                fFloatValue2 = ((Float) aVar2.h()).floatValue();
            } else {
                a0.a<Float, Float> aVar3 = this.f18312X;
                if (aVar3 != null) {
                    fFloatValue2 = ((Float) aVar3.h()).floatValue();
                }
                float fM20243e2 = ((f10 * C6006j.m20243e()) * fFloatValue) / 100.0f;
                List<String> listM19659Z = m19659Z(strM6358c);
                size = listM19659Z.size();
                for (i9 = 0; i9 < size; i9++) {
                    String str = listM19659Z.get(i9);
                    float fMeasureText = this.f18300L.measureText(str) + ((str.length() - 1) * fM20243e2);
                    canvas.save();
                    m19647N(documentData.f5319d, canvas, fMeasureText);
                    canvas.translate(0.0f, (i9 * fM20243e) - (((size - 1) * fM20243e) / 2.0f));
                    m19652S(str, documentData, canvas, fM20243e2);
                    canvas.restore();
                }
            }
            f10 += fFloatValue2;
            float fM20243e22 = ((f10 * C6006j.m20243e()) * fFloatValue) / 100.0f;
            List<String> listM19659Z2 = m19659Z(strM6358c);
            size = listM19659Z2.size();
            while (i9 < size) {
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p407z.InterfaceC7844e
    /* renamed from: a */
    public void mo6206a(RectF rectF, Matrix matrix, boolean z9) {
        super.mo6206a(rectF, matrix, z9);
        rectF.set(0.0f, 0.0f, this.f18305Q.m6080b().width(), this.f18305Q.m6080b().height());
    }

    /* renamed from: b0 */
    public final boolean m19661b0(int i9) {
        if (Character.getType(i9) != 16 && Character.getType(i9) != 27 && Character.getType(i9) != 6 && Character.getType(i9) != 28 && Character.getType(i9) != 8 && Character.getType(i9) != 19) {
            return false;
        }
        return true;
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a, p024c0.InterfaceC2639e
    /* renamed from: d */
    public <T> void mo2048d(T t9, @Nullable j<T> jVar) {
        super.mo2048d(t9, jVar);
        if (t9 == InterfaceC3183s0.f5556a) {
            a0.a<Integer, Integer> aVar = this.f18307S;
            if (aVar != null) {
                m6198F(aVar);
            }
            if (jVar == null) {
                this.f18307S = null;
                return;
            }
            q qVar = new q(jVar);
            this.f18307S = qVar;
            qVar.a(this);
            m6210i(this.f18307S);
            return;
        }
        if (t9 == InterfaceC3183s0.f5557b) {
            a0.a<Integer, Integer> aVar2 = this.f18309U;
            if (aVar2 != null) {
                m6198F(aVar2);
            }
            if (jVar == null) {
                this.f18309U = null;
                return;
            }
            q qVar2 = new q(jVar);
            this.f18309U = qVar2;
            qVar2.a(this);
            m6210i(this.f18309U);
            return;
        }
        if (t9 == InterfaceC3183s0.f5574s) {
            a0.a<Float, Float> aVar3 = this.f18311W;
            if (aVar3 != null) {
                m6198F(aVar3);
            }
            if (jVar == null) {
                this.f18311W = null;
                return;
            }
            q qVar3 = new q(jVar);
            this.f18311W = qVar3;
            qVar3.a(this);
            m6210i(this.f18311W);
            return;
        }
        if (t9 == InterfaceC3183s0.f5575t) {
            a0.a<Float, Float> aVar4 = this.f18313Y;
            if (aVar4 != null) {
                m6198F(aVar4);
            }
            if (jVar == null) {
                this.f18313Y = null;
                return;
            }
            q qVar4 = new q(jVar);
            this.f18313Y = qVar4;
            qVar4.a(this);
            m6210i(this.f18313Y);
            return;
        }
        if (t9 == InterfaceC3183s0.f5546F) {
            a0.a<Float, Float> aVar5 = this.f18314Z;
            if (aVar5 != null) {
                m6198F(aVar5);
            }
            if (jVar == null) {
                this.f18314Z = null;
                return;
            }
            q qVar5 = new q(jVar);
            this.f18314Z = qVar5;
            qVar5.a(this);
            m6210i(this.f18314Z);
            return;
        }
        if (t9 == InterfaceC3183s0.f5553M) {
            a0.a<Typeface, Typeface> aVar6 = this.f18315a0;
            if (aVar6 != null) {
                m6198F(aVar6);
            }
            if (jVar == null) {
                this.f18315a0 = null;
                return;
            }
            q qVar6 = new q(jVar);
            this.f18315a0 = qVar6;
            qVar6.a(this);
            m6210i(this.f18315a0);
            return;
        }
        if (t9 == InterfaceC3183s0.f5555O) {
            this.f18303O.q(jVar);
        }
    }

    @Override // com.airbnb.lottie.model.layer.AbstractC3160a
    /* renamed from: t */
    public void mo6221t(Canvas canvas, Matrix matrix, int i9) {
        int iIntValue;
        canvas.save();
        if (!this.f18304P.m6036f1()) {
            canvas.concat(matrix);
        }
        DocumentData documentData = (DocumentData) this.f18303O.h();
        C2636b c2636b = this.f18305Q.m6085g().get(documentData.f5317b);
        if (c2636b == null) {
            canvas.restore();
            return;
        }
        a0.a<Integer, Integer> aVar = this.f18307S;
        if (aVar != null) {
            this.f18299K.setColor(((Integer) aVar.h()).intValue());
        } else {
            a0.a<Integer, Integer> aVar2 = this.f18306R;
            if (aVar2 != null) {
                this.f18299K.setColor(((Integer) aVar2.h()).intValue());
            } else {
                this.f18299K.setColor(documentData.f5323h);
            }
        }
        a0.a<Integer, Integer> aVar3 = this.f18309U;
        if (aVar3 != null) {
            this.f18300L.setColor(((Integer) aVar3.h()).intValue());
        } else {
            a0.a<Integer, Integer> aVar4 = this.f18308T;
            if (aVar4 != null) {
                this.f18300L.setColor(((Integer) aVar4.h()).intValue());
            } else {
                this.f18300L.setColor(documentData.f5324i);
            }
        }
        if (this.f5430x.h() == null) {
            iIntValue = 100;
        } else {
            iIntValue = ((Integer) this.f5430x.h().h()).intValue();
        }
        int i10 = (iIntValue * 255) / 100;
        this.f18299K.setAlpha(i10);
        this.f18300L.setAlpha(i10);
        a0.a<Float, Float> aVar5 = this.f18311W;
        if (aVar5 != null) {
            this.f18300L.setStrokeWidth(((Float) aVar5.h()).floatValue());
        } else {
            a0.a<Float, Float> aVar6 = this.f18310V;
            if (aVar6 != null) {
                this.f18300L.setStrokeWidth(((Float) aVar6.h()).floatValue());
            } else {
                this.f18300L.setStrokeWidth(documentData.f5325j * C6006j.m20243e() * C6006j.m20245g(matrix));
            }
        }
        if (this.f18304P.m6036f1()) {
            m19655V(documentData, matrix, c2636b, canvas);
        } else {
            m19656W(documentData, c2636b, canvas);
        }
        canvas.restore();
    }
}
