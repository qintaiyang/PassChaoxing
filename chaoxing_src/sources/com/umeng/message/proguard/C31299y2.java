package com.umeng.message.proguard;

import android.text.TextUtils;
import com.umeng.message.entity.UMessage;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31299y2 {

    /* renamed from: b */
    public static volatile C31299y2 f120376b;

    /* renamed from: a */
    public final LinkedList f120377a = new LinkedList();

    /* renamed from: a */
    public static C31299y2 m126898a() {
        if (f120376b == null) {
            synchronized (C31299y2.class) {
                try {
                    if (f120376b == null) {
                        f120376b = new C31299y2();
                    }
                } finally {
                }
            }
        }
        return f120376b;
    }

    /* renamed from: b */
    public final C31259u6 m126901b() {
        C31259u6 c31259u6;
        synchronized (this.f120377a) {
            c31259u6 = (C31259u6) this.f120377a.pollFirst();
        }
        return c31259u6;
    }

    /* renamed from: b */
    public final void m126902b(C31259u6 c31259u6) {
        synchronized (this.f120377a) {
            this.f120377a.remove(c31259u6);
        }
    }

    /* renamed from: a */
    public final void m126900a(C31259u6 c31259u6) {
        synchronized (this.f120377a) {
            this.f120377a.addLast(c31259u6);
        }
    }

    /* renamed from: a */
    public final C31259u6 m126899a(String str) {
        synchronized (this.f120377a) {
            try {
                Iterator it = this.f120377a.iterator();
                while (it.hasNext()) {
                    C31259u6 c31259u6 = (C31259u6) it.next();
                    UMessage uMessage = c31259u6.f120273a;
                    if (uMessage != null && TextUtils.equals(str, uMessage.getMsgId())) {
                        return c31259u6;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
