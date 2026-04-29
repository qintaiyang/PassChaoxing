package com.baidu.mshield.utility;

import android.content.Context;
import android.os.Message;
import com.baidu.mshield.p162rp.p163b.C5055a;
import com.baidu.mshield.p162rp.p165d.C5057a;
import com.baidu.mshield.p162rp.p168f.C5060a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5065b {

    /* renamed from: a */
    public static Lock f14358a = new ReentrantLock();

    /* renamed from: b */
    public static C5065b f14359b = null;

    /* renamed from: c */
    public C5060a f14360c;

    /* renamed from: a */
    public static C5065b m15520a(Context context) {
        C5065b c5065b = f14359b;
        if (c5065b != null) {
            return c5065b;
        }
        try {
            f14358a.lock();
            if (f14359b == null) {
                f14359b = new C5065b(context);
            }
            return f14359b;
        } finally {
            f14358a.unlock();
        }
    }

    /* renamed from: b */
    public void m15526b() {
        this.f14360c.m15411e();
    }

    /* renamed from: c */
    public void m15527c() {
        Message message = new Message();
        message.what = 6;
        this.f14360c.m15402a(message);
    }

    /* renamed from: d */
    public void m15528d() {
        Message message = new Message();
        message.what = 2;
        this.f14360c.m15402a(message);
    }

    /* renamed from: e */
    public void m15529e() {
        Message message = new Message();
        message.what = 8;
        this.f14360c.m15402a(message);
    }

    public C5065b(Context context) {
        this.f14360c = new C5060a(context);
    }

    /* renamed from: a */
    public void m15525a(boolean z11) {
        this.f14360c.m15405a(z11);
    }

    /* renamed from: a */
    public void m15523a(C5057a c5057a) {
        Message message = new Message();
        message.what = 1;
        message.obj = c5057a;
        this.f14360c.m15402a(message);
    }

    /* renamed from: a */
    public void m15522a(C5055a c5055a) {
        Message message = new Message();
        message.what = 3;
        message.obj = c5055a;
        this.f14360c.m15402a(message);
    }

    /* renamed from: a */
    public void m15524a(String str) {
        Message message = new Message();
        message.what = 11;
        message.obj = str;
        this.f14360c.m15402a(message);
    }

    /* renamed from: a */
    public void m15521a() {
        Message message = new Message();
        message.what = 9;
        this.f14360c.m15402a(message);
    }
}
