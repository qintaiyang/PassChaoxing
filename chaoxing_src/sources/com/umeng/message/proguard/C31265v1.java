package com.umeng.message.proguard;

import android.app.Application;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31265v1 {

    /* renamed from: h */
    public static final C31265v1 f120288h = new C31265v1();

    /* renamed from: a */
    public WeakReference f120289a;

    /* renamed from: b */
    public volatile boolean f120290b = false;

    /* renamed from: c */
    public volatile boolean f120291c = false;

    /* renamed from: d */
    public volatile boolean f120292d = false;

    /* renamed from: e */
    public volatile long f120293e = 0;

    /* renamed from: f */
    public final C31262u9 f120294f = new C31262u9(this);

    /* renamed from: g */
    public final ComponentCallbacks2C31264v0 f120295g = new ComponentCallbacks2C31264v0(this);

    /* renamed from: a */
    public static void m126841a() {
        C31265v1 c31265v1 = f120288h;
        if (c31265v1.f120291c) {
            return;
        }
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            if (applicationM126914a != null) {
                applicationM126914a.registerActivityLifecycleCallbacks(c31265v1.f120294f);
                applicationM126914a.registerComponentCallbacks(c31265v1.f120295g);
                c31265v1.f120291c = true;
            }
        } catch (Throwable unused) {
        }
    }
}
