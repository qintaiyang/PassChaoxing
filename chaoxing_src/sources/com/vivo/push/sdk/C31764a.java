package com.vivo.push.sdk;

import android.content.Intent;
import android.os.Message;
import com.vivo.push.AbstractC31618ab;
import com.vivo.push.restructure.p488a.C31740b;
import com.vivo.push.util.C31788g;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.sdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31764a extends AbstractC31618ab {

    /* renamed from: c */
    private static C31764a f121604c;

    /* renamed from: d */
    private String f121605d = "";

    /* renamed from: b */
    public final String m128007b() {
        return this.f121605d;
    }

    /* renamed from: a */
    public static synchronized C31764a m128004a() {
        try {
            if (f121604c == null) {
                f121604c = new C31764a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f121604c;
    }

    @Override // com.vivo.push.AbstractC31618ab
    /* renamed from: b */
    public final void mo127673b(Message message) {
        Intent intent = (Intent) message.obj;
        if (intent == null || this.f121310a == null) {
            C31802u.m128151d("CommandWorker", " handleMessage error: intent : " + intent + ", mContext: " + this.f121310a);
            return;
        }
        C31740b c31740b = new C31740b(intent);
        try {
            C31802u.m128151d("CommandWorker", "received msg : ".concat(String.valueOf(c31740b.mo127919a())));
            C31788g.m128092a().execute(new RunnableC31765b(this, c31740b));
        } catch (Exception e11) {
            C31802u.m128134a("CommandWorker", "handle message err : " + e11.getMessage());
        }
    }

    private C31764a() {
    }

    /* renamed from: a */
    public final void m128006a(String str) {
        this.f121605d = str;
    }

    /* renamed from: a */
    public final void m128005a(Intent intent) {
        if (intent != null && this.f121310a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            m127672a(messageObtain);
        } else {
            C31802u.m128151d("CommandWorker", " sendMessage error: intent : " + intent + ", mContext: " + this.f121310a);
        }
    }
}
