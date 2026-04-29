package com.baidu.location.indoor.mapversion.p114b;

import android.content.Context;
import java.io.File;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.baidu.location.indoor.mapversion.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4297b {

    /* renamed from: a */
    private static C4297b f10556a;

    /* renamed from: f */
    private String f10561f;

    /* renamed from: b */
    private a f10557b = null;

    /* renamed from: c */
    private String f10558c = null;

    /* renamed from: d */
    private boolean f10559d = false;

    /* renamed from: e */
    private boolean f10560e = false;

    /* renamed from: g */
    private String f10562g = "";

    /* renamed from: h */
    private double f10563h = 7.0d;

    /* renamed from: i */
    private Map<String, b> f10564i = Collections.synchronizedMap(new HashMap());

    /* renamed from: com.baidu.location.indoor.mapversion.b.b$a */
    public interface a {
    }

    /* renamed from: com.baidu.location.indoor.mapversion.b.b$b */
    public static class b implements Serializable {

        /* renamed from: a */
        public String f10565a;

        /* renamed from: b */
        public String f10566b;

        /* renamed from: c */
        public double f10567c;

        /* renamed from: d */
        public double f10568d;

        /* renamed from: e */
        public double f10569e;

        /* renamed from: f */
        public double f10570f;

        /* renamed from: g */
        public String f10571g;
    }

    /* renamed from: a */
    public static synchronized C4297b m10928a() {
        return f10556a;
    }

    /* renamed from: a */
    public static C4297b m10929a(Context context) {
        if (f10556a == null) {
            f10556a = new C4297b(context);
        }
        return f10556a;
    }

    /* renamed from: b */
    public boolean m10930b() {
        return this.f10560e;
    }

    /* renamed from: c */
    public boolean m10931c() {
        return this.f10562g.equals("on");
    }

    /* renamed from: d */
    public Map<String, b> m10932d() {
        return this.f10564i;
    }

    private C4297b(Context context) {
        this.f10561f = "slr";
        this.f10561f = new File(context.getCacheDir(), this.f10561f).getAbsolutePath();
    }
}
