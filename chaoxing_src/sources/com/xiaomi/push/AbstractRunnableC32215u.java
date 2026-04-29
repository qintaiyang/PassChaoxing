package com.xiaomi.push;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.xiaomi.push.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractRunnableC32215u implements Runnable {

    /* renamed from: a */
    private Context f124251a;

    /* renamed from: a */
    private File f124252a;

    /* renamed from: a */
    private Runnable f124253a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* renamed from: a */
    public static void m131244a(Context context, File file, final Runnable runnable) throws IOException {
        new AbstractRunnableC32215u(context, file) { // from class: com.xiaomi.push.u.1
            @Override // com.xiaomi.push.AbstractRunnableC32215u
            /* renamed from: a */
            public void mo131245a(Context context2) {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        }.run();
    }

    /* renamed from: a */
    public abstract void mo131245a(Context context);

    private AbstractRunnableC32215u(Context context, File file) {
        this.f124251a = context;
        this.f124252a = file;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32214t c32214tM131242a = null;
        try {
            try {
                if (this.f124252a == null) {
                    this.f124252a = new File(this.f124251a.getFilesDir(), "default_locker");
                }
                c32214tM131242a = C32214t.m131242a(this.f124251a, this.f124252a);
                Runnable runnable = this.f124253a;
                if (runnable != null) {
                    runnable.run();
                }
                mo131245a(this.f124251a);
            } catch (IOException e11) {
                e11.printStackTrace();
                if (c32214tM131242a != null) {
                }
            }
            if (c32214tM131242a != null) {
                c32214tM131242a.m131243a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            if (c32214tM131242a != null) {
                c32214tM131242a.m131243a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw th2;
        }
    }
}
