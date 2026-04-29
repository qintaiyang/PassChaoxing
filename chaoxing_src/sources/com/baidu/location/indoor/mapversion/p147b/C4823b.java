package com.baidu.location.indoor.mapversion.p147b;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.C37120q0;

/* renamed from: com.baidu.location.indoor.mapversion.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4823b {

    /* renamed from: a */
    private static C4823b f12283a;

    /* renamed from: f */
    private String f12288f;

    /* renamed from: b */
    private a f12284b = null;

    /* renamed from: c */
    private String f12285c = null;

    /* renamed from: d */
    private boolean f12286d = false;

    /* renamed from: e */
    private boolean f12287e = false;

    /* renamed from: g */
    private String f12289g = "";

    /* renamed from: h */
    private double f12290h = 7.0d;

    /* renamed from: i */
    private Map<String, b> f12291i = Collections.synchronizedMap(new HashMap());

    /* renamed from: com.baidu.location.indoor.mapversion.b.b$a */
    public interface a {
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.b$b */
    public static class b implements Serializable {

        /* renamed from: a */
        public String f12292a;

        /* renamed from: b */
        public String f12293b;

        /* renamed from: c */
        public double f12294c;

        /* renamed from: d */
        public double f12295d;

        /* renamed from: e */
        public double f12296e;

        /* renamed from: f */
        public double f12297f;

        /* renamed from: g */
        public String f12298g;
    }

    /* renamed from: a */
    public static synchronized C4823b m14209a() {
        return f12283a;
    }

    /* renamed from: a */
    public static C4823b m14210a(Context context) {
        if (f12283a == null) {
            f12283a = new C4823b(context);
        }
        return f12283a;
    }

    /* renamed from: b */
    public boolean m14211b() {
        return this.f12287e;
    }

    /* renamed from: c */
    public boolean m14212c() {
        return this.f12289g.equals(C37120q0.f137321d);
    }

    /* renamed from: d */
    public Map<String, b> m14213d() {
        return this.f12291i;
    }

    private C4823b(Context context) {
        this.f12288f = "slr";
        this.f12288f = new File(context.getCacheDir(), this.f12288f).getAbsolutePath();
    }
}
