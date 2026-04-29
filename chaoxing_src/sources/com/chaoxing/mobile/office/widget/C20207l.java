package com.chaoxing.mobile.office.widget;

import android.graphics.Color;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public final class C20207l {

    /* renamed from: a */
    public static final int f74475a = 5;

    /* renamed from: b */
    public static final float f74476b = 15.0f;

    /* renamed from: c */
    public static final float f74477c = 17.0f;

    /* renamed from: d */
    public static final float f74478d = 19.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.l$a */
    public static final class a {

        /* renamed from: a */
        public static final int f74479a = Color.parseColor("#ff006CE2");

        /* renamed from: b */
        public static final int f74480b = 7;

        /* renamed from: c */
        public static final int f74481c = 4;

        /* renamed from: d */
        public static final int f74482d = 2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.l$b */
    public static final class b {

        /* renamed from: a */
        public static final int f74483a = 13;

        /* renamed from: b */
        public static final int f74484b = 5;

        /* renamed from: c */
        public static final int f74485c = 5;

        /* renamed from: d */
        public static final float f74486d = 0.5f;

        /* renamed from: e */
        public static final int f74487e = Color.parseColor("#502EBCBF");

        /* renamed from: f */
        public static final int f74488f = Color.parseColor("#898989");

        /* renamed from: g */
        public static final int f74489g = 12;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.l$c */
    public static final class c {

        /* renamed from: a */
        public static final float f74490a = 17.0f;

        /* renamed from: b */
        public static final float f74491b = 14.0f;

        /* renamed from: c */
        public static final int f74492c = 46;

        /* renamed from: d */
        public static final int f74493d = 12;

        /* renamed from: e */
        public static final int f74494e = 10;

        /* renamed from: h */
        public static final int f74497h = 10;

        /* renamed from: m */
        public static final int f74502m = 4;

        /* renamed from: n */
        public static final int f74503n = 8;

        /* renamed from: o */
        public static final int f74504o = 15;

        /* renamed from: f */
        public static final int f74495f = Color.parseColor("#ff898989");

        /* renamed from: g */
        public static final int f74496g = Color.parseColor("#ff4d4d4d");

        /* renamed from: i */
        public static final int f74498i = Color.parseColor("#006CE2");

        /* renamed from: j */
        public static final int f74499j = Color.parseColor("#ffF5F5F5");

        /* renamed from: k */
        public static final int f74500k = Color.parseColor("#ffFF8126");

        /* renamed from: l */
        public static final int f74501l = Color.parseColor("#ff2EBCBF");
    }

    /* renamed from: a */
    public static int m80045a(float maxWorkHours) {
        return (int) (maxWorkHours * 5.0f);
    }

    /* renamed from: b */
    public static float m80046b(float density, float workHours) {
        return workHours * 25.0f * density;
    }

    /* renamed from: c */
    public static float m80047c(float density, float maxWorkHours) {
        return ((maxWorkHours * 25.0f) + 17.0f + 14.0f + 10.0f + 15.0f + 19.0f) * density;
    }
}
