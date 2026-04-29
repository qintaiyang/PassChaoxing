package com.huawei.hms.scankit.p319p;

import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27746r3 {

    /* renamed from: a */
    public static boolean f104631a = true;

    /* renamed from: b */
    public static boolean f104632b = false;

    /* renamed from: c */
    public static boolean f104633c = false;

    /* renamed from: d */
    public static boolean f104634d = false;

    /* renamed from: e */
    public static boolean f104635e = false;

    /* renamed from: f */
    public static boolean f104636f = true;

    /* renamed from: g */
    public static boolean f104637g = false;

    /* renamed from: h */
    public static boolean f104638h = false;

    /* renamed from: i */
    public static float f104639i = -1.0f;

    /* renamed from: j */
    public static int f104640j;

    /* renamed from: k */
    public static int f104641k;

    /* renamed from: l */
    public static boolean f104642l;

    /* renamed from: m */
    public static boolean f104643m;

    /* renamed from: n */
    public static boolean f104644n;

    /* renamed from: o */
    public static boolean f104645o;

    /* renamed from: p */
    public static boolean f104646p;

    /* renamed from: q */
    public static boolean f104647q;

    /* renamed from: r */
    public static boolean f104648r;

    /* renamed from: s */
    public static boolean f104649s;

    /* renamed from: t */
    public static boolean f104650t;

    /* renamed from: u */
    public static boolean f104651u;

    /* renamed from: v */
    public static boolean[] f104652v = new boolean[8];

    /* renamed from: w */
    public static Stack<Integer> f104653w = new Stack<>();

    /* renamed from: x */
    public static boolean f104654x = true;

    /* renamed from: y */
    public static float[] f104655y = new float[4];

    /* renamed from: z */
    public static int f104656z = 0;

    /* renamed from: A */
    public static boolean f104630A = false;

    /* renamed from: a */
    public static void m111949a() {
        f104638h = false;
        f104639i = -1.0f;
        f104640j = 0;
        f104646p = false;
        f104647q = false;
        f104648r = false;
        f104650t = false;
        f104643m = false;
        f104644n = false;
        f104645o = false;
        f104649s = false;
        f104652v = new boolean[8];
        f104653w = new Stack<>();
        f104654x = true;
        f104635e = false;
        f104634d = false;
    }

    /* renamed from: a */
    public static void m111950a(int i11) {
        if (i11 % 2 == 1) {
            f104646p = true;
        }
        if (i11 % 3 == 2) {
            f104647q = true;
        }
        if (i11 % 5 == 4) {
            f104648r = true;
        }
    }

    /* renamed from: a */
    public static void m111951a(C27803x6 c27803x6) {
        m111949a();
        boolean z11 = c27803x6.f104911e;
        f104633c = z11;
        f104654x = c27803x6.f104913g;
        if (!z11) {
            m111950a(c27803x6.f104912f);
        } else {
            m111950a(1);
        }
    }
}
