package com.chaoxing.android.cxscan;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxscan.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC6298b {

    /* renamed from: c */
    public boolean f19365c;

    /* renamed from: a */
    public final ExecutorService f19363a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public String f19364b = UUID.randomUUID().toString();

    /* renamed from: d */
    public final AtomicBoolean f19366d = new AtomicBoolean(false);

    /* renamed from: e */
    public final Handler f19367e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public final MediatorLiveData<C6306h> f19368f = new MediatorLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.cxscan.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final C6302f previewData;
        private final String tag;

        public a(String str, C6302f c6302f) {
            this.tag = str;
            this.previewData = c6302f;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                try {
                    AbstractC6298b.this.m22790h(this.tag, AbstractC6298b.this.mo22793k(this.previewData));
                } catch (Exception e11) {
                    e11.printStackTrace();
                    AbstractC6298b.this.m22790h(this.tag, C6306h.m22822a(e11));
                }
                AbstractC6298b.this.f19366d.set(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                AbstractC6298b.this.f19366d.set(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m22786d() {
        this.f19365c = false;
    }

    /* renamed from: k */
    public abstract C6306h mo22793k(@NonNull C6302f c6302f) throws Exception;

    /* renamed from: e */
    public LiveData<C6306h> m22787e() {
        return this.f19368f;
    }

    /* renamed from: f */
    public boolean m22788f() {
        return this.f19365c;
    }

    /* renamed from: h */
    public final void m22790h(final String str, final C6306h c6306h) {
        this.f19367e.post(new Runnable() { // from class: com.chaoxing.android.cxscan.a
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC6298b.m22783a(this.f19360a, str, c6306h);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m22783a(AbstractC6298b abstractC6298b, String str, C6306h c6306h) {
        if (!abstractC6298b.m22788f() && Objects.equals(str, abstractC6298b.f19364b)) {
            abstractC6298b.f19368f.postValue(c6306h);
        }
    }

    /* renamed from: g */
    public void m22789g() {
        this.f19364b = UUID.randomUUID().toString();
        this.f19365c = true;
    }

    /* renamed from: i */
    public void mo22791i() {
        m22789g();
    }

    /* renamed from: j */
    public void m22792j(@NonNull C6302f c6302f) {
        if (!m22788f() && this.f19366d.compareAndSet(false, true)) {
            this.f19363a.execute(new a(this.f19364b, c6302f));
        }
    }
}
