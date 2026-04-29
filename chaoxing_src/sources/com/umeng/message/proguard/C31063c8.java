package com.umeng.message.proguard;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.c8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31063c8 {

    /* renamed from: g */
    public static final C31063c8 f119840g = new C31063c8();

    /* renamed from: a */
    public WeakReference f119841a;

    /* renamed from: b */
    public boolean f119842b;

    /* renamed from: c */
    public boolean f119843c;

    /* renamed from: d */
    public volatile C31061c6 f119844d;

    /* renamed from: e */
    public final ComponentCallbacks2C31059c4 f119845e = new ComponentCallbacks2C31059c4(this);

    /* renamed from: f */
    public final C31060c5 f119846f = new C31060c5(this);

    /* renamed from: a */
    public static void m126694a(Context context) {
        if (context != null) {
            C31063c8 c31063c8 = f119840g;
            Application application = (Application) context.getApplicationContext();
            synchronized (c31063c8) {
                if (application != null) {
                    try {
                        if (!c31063c8.f119843c) {
                            application.registerActivityLifecycleCallbacks(c31063c8.f119846f);
                            application.registerComponentCallbacks(c31063c8.f119845e);
                            c31063c8.f119843c = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final C31061c6 m126696b() {
        if (this.f119844d == null) {
            synchronized (C31061c6.class) {
                try {
                    if (this.f119844d == null) {
                        this.f119844d = new C31061c6();
                    }
                } finally {
                }
            }
        }
        return this.f119844d;
    }

    /* renamed from: a */
    public final Activity m126695a() {
        WeakReference weakReference = this.f119841a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }
}
