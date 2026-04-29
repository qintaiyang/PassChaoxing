package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5485v {

    /* renamed from: a */
    public boolean f16128a;

    /* renamed from: b */
    public final Handler f16129b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.v$a */
    public static final class a implements Handler.Callback {

        /* renamed from: a */
        public static final int f16130a = 1;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC5482s) message.obj).recycle();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized void m17915a(InterfaceC5482s<?> interfaceC5482s, boolean z11) {
        try {
            if (this.f16128a || z11) {
                this.f16129b.obtainMessage(1, interfaceC5482s).sendToTarget();
            } else {
                this.f16128a = true;
                interfaceC5482s.recycle();
                this.f16128a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
