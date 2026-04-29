package com.baidu.mshield.utility;

import android.content.Context;
import android.os.Message;
import com.baidu.mshield.p129rp.p130b.C4529a;
import com.baidu.mshield.p129rp.p132d.C4531a;
import com.baidu.mshield.p129rp.p135f.C4534a;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4539b {

    /* renamed from: a */
    public static Lock f12631a = new ReentrantLock();

    /* renamed from: b */
    public static C4539b f12632b = null;

    /* renamed from: c */
    public C4534a f12633c;

    /* renamed from: a */
    public static C4539b m12239a(Context context) {
        C4539b c4539b = f12632b;
        if (c4539b != null) {
            return c4539b;
        }
        try {
            f12631a.lock();
            if (f12632b == null) {
                f12632b = new C4539b(context);
            }
            return f12632b;
        } finally {
            f12631a.unlock();
        }
    }

    /* renamed from: b */
    public void m12245b() {
        this.f12633c.m12130e();
    }

    /* renamed from: c */
    public void m12246c() {
        Message message = new Message();
        message.what = 6;
        this.f12633c.m12121a(message);
    }

    /* renamed from: d */
    public void m12247d() {
        Message message = new Message();
        message.what = 2;
        this.f12633c.m12121a(message);
    }

    /* renamed from: e */
    public void m12248e() {
        Message message = new Message();
        message.what = 8;
        this.f12633c.m12121a(message);
    }

    public C4539b(Context context) {
        this.f12633c = new C4534a(context);
    }

    /* renamed from: a */
    public void m12244a(boolean z9) {
        this.f12633c.m12124a(z9);
    }

    /* renamed from: a */
    public void m12242a(C4531a c4531a) {
        Message message = new Message();
        message.what = 1;
        message.obj = c4531a;
        this.f12633c.m12121a(message);
    }

    /* renamed from: a */
    public void m12241a(C4529a c4529a) {
        Message message = new Message();
        message.what = 3;
        message.obj = c4529a;
        this.f12633c.m12121a(message);
    }

    /* renamed from: a */
    public void m12243a(String str) {
        Message message = new Message();
        message.what = 11;
        message.obj = str;
        this.f12633c.m12121a(message);
    }

    /* renamed from: a */
    public void m12240a() {
        Message message = new Message();
        message.what = 9;
        this.f12633c.m12121a(message);
    }
}
