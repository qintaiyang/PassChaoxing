package p793nw;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.Property;
import android.view.animation.Interpolator;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import p841ow.InterpolatorC38840b;
import pw.AbstractC39145f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nw.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C38025d {

    /* renamed from: g */
    public static final String f140424g = "SpriteAnimatorBuilder";

    /* renamed from: a */
    public AbstractC39145f f140425a;

    /* renamed from: b */
    public Interpolator f140426b;

    /* renamed from: c */
    public int f140427c = -1;

    /* renamed from: d */
    public long f140428d = C23470c.f86893b;

    /* renamed from: e */
    public int f140429e = 0;

    /* renamed from: f */
    public Map<String, b> f140430f = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nw.d$a */
    public class a extends b<Float> {
        public a(float[] fractions, Property property, Float[] values) {
            super(fractions, property, values);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nw.d$b */
    public class b<T> {

        /* renamed from: a */
        public float[] f140432a;

        /* renamed from: b */
        public Property f140433b;

        /* renamed from: c */
        public T[] f140434c;

        public b(float[] fractions, Property property, T[] values) {
            this.f140432a = fractions;
            this.f140433b = property;
            this.f140434c = values;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: nw.d$c */
    public class c extends b<Integer> {
        public c(float[] fractions, Property property, Integer[] values) {
            super(fractions, property, values);
        }
    }

    /* renamed from: f */
    public final void m156624f(float[] fractions, Property property, Float[] values) {
        m156623e(fractions.length, values.length);
        this.f140430f.put(property.getName(), new a(fractions, property, values));
    }

    /* renamed from: g */
    public final void m156625g(float[] fractions, Property property, Integer[] values) {
        m156623e(fractions.length, values.length);
        this.f140430f.put(property.getName(), new c(fractions, property, values));
    }

    /* renamed from: a */
    public C38025d m156619a(float[] fractions, Integer... alpha) {
        m156625g(fractions, AbstractC39145f.f142311D, alpha);
        return this;
    }

    /* renamed from: b */
    public ObjectAnimator m156620b() {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[this.f140430f.size()];
        Iterator<Map.Entry<String, b>> it = this.f140430f.entrySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            b value = it.next().getValue();
            float[] fArr = value.f140432a;
            Keyframe[] keyframeArr = new Keyframe[fArr.length];
            int i12 = this.f140429e;
            float f11 = fArr[i12];
            while (true) {
                int i13 = this.f140429e;
                Object[] objArr = value.f140434c;
                if (i12 < objArr.length + i13) {
                    int i14 = i12 - i13;
                    int length = i12 % objArr.length;
                    float f12 = fArr[length] - f11;
                    if (f12 < 0.0f) {
                        f12 += fArr[fArr.length - 1];
                    }
                    if (value instanceof c) {
                        keyframeArr[i14] = Keyframe.ofInt(f12, ((Integer) objArr[length]).intValue());
                    } else if (value instanceof a) {
                        keyframeArr[i14] = Keyframe.ofFloat(f12, ((Float) objArr[length]).floatValue());
                    } else {
                        keyframeArr[i14] = Keyframe.ofObject(f12, objArr[length]);
                    }
                    i12++;
                }
            }
            propertyValuesHolderArr[i11] = PropertyValuesHolder.ofKeyframe(value.f140433b, keyframeArr);
            i11++;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.f140425a, propertyValuesHolderArr);
        objectAnimatorOfPropertyValuesHolder.setDuration(this.f140428d);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(this.f140427c);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(this.f140426b);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* renamed from: c */
    public C38025d m156621c(long duration) {
        this.f140428d = duration;
        return this;
    }

    /* renamed from: e */
    public final void m156623e(int fractionsLength, int valuesLength) {
        if (fractionsLength != valuesLength) {
            throw new IllegalStateException(String.format(Locale.getDefault(), "The fractions.length must equal values.length, fraction.length[%d], values.length[%d]", Integer.valueOf(fractionsLength), Integer.valueOf(valuesLength)));
        }
    }

    /* renamed from: h */
    public C38025d m156626h(Interpolator interpolator) {
        this.f140426b = interpolator;
        return this;
    }

    /* renamed from: i */
    public C38025d m156627i(int repeatCount) {
        this.f140427c = repeatCount;
        return this;
    }

    /* renamed from: j */
    public C38025d m156628j(float[] fractions, Integer... rotate) {
        m156625g(fractions, AbstractC39145f.f142314u, rotate);
        return this;
    }

    /* renamed from: k */
    public C38025d m156629k(float[] fractions, Integer... rotateX) {
        m156625g(fractions, AbstractC39145f.f142313t, rotateX);
        return this;
    }

    /* renamed from: l */
    public C38025d m156630l(float[] fractions, Integer... rotateY) {
        m156625g(fractions, AbstractC39145f.f142315v, rotateY);
        return this;
    }

    /* renamed from: m */
    public C38025d m156631m(float[] fractions, Float... scale) {
        m156624f(fractions, AbstractC39145f.f142310C, scale);
        return this;
    }

    /* renamed from: n */
    public C38025d m156632n(float[] fractions, Float... scaleX) {
        m156624f(fractions, AbstractC39145f.f142310C, scaleX);
        return this;
    }

    /* renamed from: o */
    public C38025d m156633o(float[] fractions, Float... scaleY) {
        m156624f(fractions, AbstractC39145f.f142309B, scaleY);
        return this;
    }

    /* renamed from: p */
    public C38025d m156634p(int startFrame) {
        if (startFrame < 0) {
            C6335d.m22919d().mo22911w(f140424g, "startFrame should always be non-negative");
            startFrame = 0;
        }
        this.f140429e = startFrame;
        return this;
    }

    /* renamed from: q */
    public C38025d m156635q(float[] fractions, Integer... translateX) {
        m156625g(fractions, AbstractC39145f.f142316w, translateX);
        return this;
    }

    /* renamed from: r */
    public C38025d m156636r(float[] fractions, Float... translateXPercentage) {
        m156624f(fractions, AbstractC39145f.f142318y, translateXPercentage);
        return this;
    }

    /* renamed from: s */
    public C38025d m156637s(float[] fractions, Integer... translateY) {
        m156625g(fractions, AbstractC39145f.f142317x, translateY);
        return this;
    }

    /* renamed from: t */
    public C38025d m156638t(float[] fractions, Float... translateYPercentage) {
        m156624f(fractions, AbstractC39145f.f142319z, translateYPercentage);
        return this;
    }

    public C38025d(AbstractC39145f sprite) {
        this.f140425a = sprite;
    }

    /* renamed from: d */
    public C38025d m156622d(float... fractions) {
        m156626h(InterpolatorC38840b.m158624a(fractions));
        return this;
    }
}
