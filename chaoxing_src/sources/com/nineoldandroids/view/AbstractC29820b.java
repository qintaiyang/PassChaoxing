package com.nineoldandroids.view;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.WeakHashMap;
import tz.AbstractC40389a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.nineoldandroids.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29820b {

    /* renamed from: a */
    public static final WeakHashMap<View, AbstractC29820b> f112985a = new WeakHashMap<>(0);

    /* renamed from: A */
    public abstract AbstractC29820b mo120696A(float f11);

    /* renamed from: B */
    public abstract AbstractC29820b mo120697B(float f11);

    /* renamed from: C */
    public abstract AbstractC29820b mo120698C(float f11);

    /* renamed from: a */
    public abstract AbstractC29820b mo120699a(float f11);

    /* renamed from: b */
    public abstract AbstractC29820b mo120700b(float f11);

    /* renamed from: d */
    public abstract void mo120701d();

    /* renamed from: e */
    public abstract long mo120702e();

    /* renamed from: f */
    public abstract long mo120703f();

    /* renamed from: g */
    public abstract AbstractC29820b mo120704g(float f11);

    /* renamed from: h */
    public abstract AbstractC29820b mo120705h(float f11);

    /* renamed from: i */
    public abstract AbstractC29820b mo120706i(float f11);

    /* renamed from: j */
    public abstract AbstractC29820b mo120707j(float f11);

    /* renamed from: k */
    public abstract AbstractC29820b mo120708k(float f11);

    /* renamed from: l */
    public abstract AbstractC29820b mo120709l(float f11);

    /* renamed from: m */
    public abstract AbstractC29820b mo120710m(float f11);

    /* renamed from: n */
    public abstract AbstractC29820b mo120711n(float f11);

    /* renamed from: o */
    public abstract AbstractC29820b mo120712o(float f11);

    /* renamed from: p */
    public abstract AbstractC29820b mo120713p(float f11);

    /* renamed from: q */
    public abstract AbstractC29820b mo120714q(long j11);

    /* renamed from: r */
    public abstract AbstractC29820b mo120715r(Interpolator interpolator);

    /* renamed from: s */
    public abstract AbstractC29820b mo120716s(AbstractC40389a.a aVar);

    /* renamed from: t */
    public abstract AbstractC29820b mo120717t(long j11);

    /* renamed from: u */
    public abstract void mo120718u();

    /* renamed from: v */
    public abstract AbstractC29820b mo120719v(float f11);

    /* renamed from: w */
    public abstract AbstractC29820b mo120720w(float f11);

    /* renamed from: x */
    public abstract AbstractC29820b mo120721x(float f11);

    /* renamed from: y */
    public abstract AbstractC29820b mo120722y(float f11);

    /* renamed from: z */
    public abstract AbstractC29820b mo120723z(float f11);

    /* renamed from: c */
    public static AbstractC29820b m120695c(View view) {
        WeakHashMap<View, AbstractC29820b> weakHashMap = f112985a;
        AbstractC29820b c29822d = weakHashMap.get(view);
        if (c29822d == null) {
            int iIntValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            c29822d = iIntValue >= 14 ? new C29822d(view) : iIntValue >= 11 ? new C29821c(view) : new C29823e(view);
            weakHashMap.put(view, c29822d);
        }
        return c29822d;
    }
}
