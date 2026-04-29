package com.vivo.push;

import android.os.Handler;
import android.os.Message;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31712j implements Handler.Callback {

    /* renamed from: a */
    final /* synthetic */ ServiceConnectionC31711i f121477a;

    public C31712j(ServiceConnectionC31711i serviceConnectionC31711i) {
        this.f121477a = serviceConnectionC31711i;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message == null) {
            C31802u.m128134a("AidlManager", "handleMessage error : msg is null");
            return false;
        }
        int i11 = message.what;
        if (i11 == 1) {
            C31802u.m128134a("AidlManager", "In connect, bind core service time out");
            if (this.f121477a.f121472f.get() == 2) {
                this.f121477a.m127838a(1);
            }
        } else if (i11 != 2) {
            C31802u.m128143b("AidlManager", "unknow msg what [" + message.what + "]");
        } else {
            if (this.f121477a.f121472f.get() == 4) {
                this.f121477a.m127845f();
            }
            this.f121477a.m127838a(1);
        }
        return true;
    }
}
