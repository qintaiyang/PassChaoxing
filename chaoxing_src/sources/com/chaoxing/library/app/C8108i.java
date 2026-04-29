package com.chaoxing.library.app;

import android.app.Activity;
import androidx.annotation.MainThread;
import com.chaoxing.library.helper.C8162a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8108i {

    /* renamed from: a */
    public CopyOnWriteArrayList<C8162a.d> f26382a;

    /* renamed from: b */
    public C8162a.d f26383b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.i$a */
    public class a implements C8162a.d {
        public a() {
        }

        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean isVisible, int heightDiff) {
            C8108i.this.m31057f(activity, isVisible, heightDiff);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.i$b */
    public static class b {

        /* renamed from: a */
        public static final C8108i f26385a = new C8108i(null);
    }

    public /* synthetic */ C8108i(a aVar) {
        this();
    }

    public C8108i() {
        this.f26382a = new CopyOnWriteArrayList<>();
        this.f26383b = new a();
    }

    /* renamed from: c */
    public static C8108i m31053c() {
        return b.f26385a;
    }

    @MainThread
    /* renamed from: b */
    public void m31054b(C8162a.d listener) {
        this.f26382a.add(listener);
    }

    /* renamed from: d */
    public C8162a.d m31055d() {
        return this.f26383b;
    }

    /* renamed from: e */
    public boolean m31056e() {
        return this.f26382a.isEmpty();
    }

    /* renamed from: f */
    public final void m31057f(Activity activity, boolean isVisible, int heightDiff) {
        Iterator<C8162a.d> it = this.f26382a.iterator();
        while (it.hasNext()) {
            C8162a.d next = it.next();
            if (next != null) {
                try {
                    next.mo31060Y0(activity, isVisible, heightDiff);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    @MainThread
    /* renamed from: g */
    public void m31058g() {
        this.f26382a.clear();
    }

    @MainThread
    /* renamed from: h */
    public void m31059h(C8162a.d listener) {
        this.f26382a.remove(listener);
    }
}
