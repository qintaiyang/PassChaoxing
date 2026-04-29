package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4959v {

    /* renamed from: a */
    public boolean f14401a;

    /* renamed from: b */
    public final Handler f14402b = new Handler(Looper.getMainLooper(), new a());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.v$a */
    public static final class a implements Handler.Callback {

        /* renamed from: a */
        public static final int f14403a = 1;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((InterfaceC4956s) message.obj).recycle();
            return true;
        }
    }

    /* renamed from: a */
    public synchronized void m14645a(InterfaceC4956s<?> interfaceC4956s, boolean z9) {
        try {
            if (this.f14401a || z9) {
                this.f14402b.obtainMessage(1, interfaceC4956s).sendToTarget();
            } else {
                this.f14401a = true;
                interfaceC4956s.recycle();
                this.f14401a = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
