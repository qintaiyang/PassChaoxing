package com.meizu.p342f0;

import android.content.Context;
import com.meizu.p344g0.C28935a;
import com.meizu.p344g0.C28936b;
import com.meizu.p344g0.C28938d;
import com.meizu.p344g0.C28939e;
import com.meizu.p344g0.C28940f;
import com.meizu.p344g0.C28941g;
import com.meizu.p352k0.C28967b;
import com.meizu.p365r.C29015c;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.f0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28928b {

    /* renamed from: j */
    private static C28928b f108851j;

    /* renamed from: a */
    private ScheduledExecutorService f108852a;

    /* renamed from: b */
    private final Context f108853b;

    /* renamed from: c */
    private final C28927a f108854c;

    /* renamed from: d */
    private final C28936b f108855d;

    /* renamed from: e */
    private final C28941g f108856e;

    /* renamed from: f */
    private final C28940f f108857f;

    /* renamed from: g */
    private final C28939e f108858g;

    /* renamed from: h */
    private final C28938d f108859h;

    /* renamed from: i */
    private final boolean f108860i;

    public C28928b(Context context, boolean z11) {
        this(context, z11, true);
    }

    /* renamed from: a */
    public static C28928b m115643a(Context context) {
        if (f108851j == null) {
            synchronized (C28928b.class) {
                try {
                    if (f108851j == null) {
                        f108851j = new C28928b(context, true);
                    }
                } finally {
                }
            }
        }
        return f108851j;
    }

    /* renamed from: b */
    public boolean m115653b(String str, String str2, String str3) {
        this.f108856e.m115703a(str);
        this.f108856e.m115704b(str2);
        this.f108856e.m115706c(str3);
        return this.f108856e.m115707f();
    }

    /* renamed from: c */
    public boolean m115656c(String str, String str2, String str3, String str4) {
        this.f108858g.m115703a(str);
        this.f108858g.m115704b(str2);
        this.f108858g.m115706c(str3);
        this.f108858g.m115722d(str4);
        this.f108858g.m115721b(3);
        return this.f108858g.m115707f();
    }

    /* renamed from: d */
    public boolean m115658d(String str, String str2, String str3, String str4) {
        this.f108858g.m115703a(str);
        this.f108858g.m115704b(str2);
        this.f108858g.m115706c(str3);
        this.f108858g.m115722d(str4);
        this.f108858g.m115721b(2);
        return this.f108858g.m115707f();
    }

    public C28928b(Context context, boolean z11, boolean z12) {
        Context applicationContext = context.getApplicationContext();
        this.f108853b = applicationContext;
        C28927a c28927a = new C28927a(applicationContext);
        this.f108854c = c28927a;
        if (z11) {
            this.f108852a = (ScheduledExecutorService) C28967b.m115880a();
        }
        this.f108860i = z12;
        this.f108855d = new C28936b(applicationContext, c28927a, this.f108852a, z12);
        this.f108856e = new C28941g(applicationContext, c28927a, this.f108852a, z12);
        this.f108857f = new C28940f(applicationContext, c28927a, this.f108852a, z12);
        this.f108858g = new C28939e(applicationContext, c28927a, this.f108852a, z12);
        this.f108859h = new C28938d(applicationContext, c28927a, this.f108852a, z12);
    }

    /* renamed from: a */
    public C29015c<String> m115644a(String str, String str2, String str3, String str4, File file) {
        return this.f108854c.m115634a(str, str2, str3, str4, file);
    }

    /* renamed from: b */
    public boolean m115654b(String str, String str2, String str3, String str4) {
        this.f108859h.m115703a(str);
        this.f108859h.m115704b(str2);
        this.f108859h.m115706c(str3);
        this.f108859h.m115716e(str4);
        this.f108859h.m115714b(2);
        return this.f108859h.m115707f();
    }

    /* renamed from: c */
    public boolean m115657c(String str, String str2, String str3, String str4, String str5) {
        this.f108859h.m115703a(str);
        this.f108859h.m115704b(str2);
        this.f108859h.m115706c(str3);
        this.f108859h.m115716e(str4);
        this.f108859h.m115714b(1);
        this.f108859h.m115715d(str5);
        return this.f108859h.m115707f();
    }

    /* renamed from: d */
    public boolean m115659d(String str, String str2, String str3, String str4, String str5) {
        this.f108858g.m115703a(str);
        this.f108858g.m115704b(str2);
        this.f108858g.m115706c(str3);
        this.f108858g.m115722d(str4);
        this.f108858g.m115721b(1);
        this.f108858g.m115723e(str5);
        return this.f108858g.m115707f();
    }

    /* renamed from: a */
    public boolean m115645a(String str) {
        C28935a c28935a = new C28935a(this.f108853b, this.f108852a, this.f108860i);
        c28935a.m115683b(0);
        c28935a.m115706c(str);
        return c28935a.m115707f();
    }

    /* renamed from: b */
    public boolean m115655b(String str, String str2, String str3, String str4, String str5) {
        this.f108858g.m115703a(str);
        this.f108858g.m115704b(str2);
        this.f108858g.m115706c(str3);
        this.f108858g.m115722d(str4);
        this.f108858g.m115721b(0);
        this.f108858g.m115723e(str5);
        return this.f108858g.m115707f();
    }

    /* renamed from: a */
    public boolean m115646a(String str, String str2) {
        C28935a c28935a = new C28935a(this.f108853b, this.f108852a, this.f108860i);
        c28935a.m115683b(2);
        c28935a.m115686d(str2);
        c28935a.m115706c(str);
        return c28935a.m115707f();
    }

    /* renamed from: a */
    public boolean m115647a(String str, String str2, String str3) {
        this.f108855d.m115703a(str);
        this.f108855d.m115704b(str2);
        this.f108855d.m115706c(str3);
        return this.f108855d.m115707f();
    }

    /* renamed from: a */
    public boolean m115648a(String str, String str2, String str3, String str4) {
        this.f108857f.m115703a(str);
        this.f108857f.m115704b(str2);
        this.f108857f.m115706c(str3);
        this.f108857f.m115740d(str4);
        this.f108857f.m115737b(2);
        return this.f108857f.m115707f();
    }

    /* renamed from: a */
    public boolean m115649a(String str, String str2, String str3, String str4, int i11, boolean z11) {
        this.f108857f.m115703a(str);
        this.f108857f.m115704b(str2);
        this.f108857f.m115706c(str3);
        this.f108857f.m115740d(str4);
        this.f108857f.m115737b(i11);
        this.f108857f.m115739b(z11);
        return this.f108857f.m115707f();
    }

    /* renamed from: a */
    public boolean m115650a(String str, String str2, String str3, String str4, String str5) {
        this.f108859h.m115703a(str);
        this.f108859h.m115704b(str2);
        this.f108859h.m115706c(str3);
        this.f108859h.m115716e(str4);
        this.f108859h.m115714b(0);
        this.f108859h.m115715d(str5);
        return this.f108859h.m115707f();
    }

    /* renamed from: a */
    public boolean m115651a(String str, String str2, String str3, String str4, boolean z11) {
        this.f108857f.m115703a(str);
        this.f108857f.m115704b(str2);
        this.f108857f.m115706c(str3);
        this.f108857f.m115740d(str4);
        this.f108857f.m115737b(3);
        this.f108857f.m115739b(z11);
        return this.f108857f.m115707f();
    }

    /* renamed from: a */
    public boolean m115652a(String str, int... iArr) {
        C28935a c28935a = new C28935a(this.f108853b, this.f108852a, this.f108860i);
        c28935a.m115682a(iArr);
        c28935a.m115706c(str);
        c28935a.m115683b(1);
        return c28935a.m115707f();
    }
}
