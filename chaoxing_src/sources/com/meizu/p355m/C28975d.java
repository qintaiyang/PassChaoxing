package com.meizu.p355m;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.p348i0.C28955c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.m.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28975d {

    /* renamed from: a */
    private String f109027a;

    /* renamed from: b */
    private String f109028b;

    /* renamed from: c */
    private String f109029c;

    /* renamed from: d */
    private String f109030d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.m.d$a */
    public static class a {

        /* renamed from: a */
        private String f109031a;

        /* renamed from: b */
        private String f109032b;

        /* renamed from: c */
        private String f109033c;

        /* renamed from: d */
        private String f109034d;

        /* renamed from: a */
        public a m115954a(String str) {
            this.f109034d = str;
            return this;
        }

        /* renamed from: b */
        public a m115956b(String str) {
            this.f109033c = str;
            return this;
        }

        /* renamed from: c */
        public a m115957c(String str) {
            this.f109032b = str;
            return this;
        }

        /* renamed from: d */
        public a m115958d(String str) {
            this.f109031a = str;
            return this;
        }

        /* renamed from: a */
        public C28975d m115955a() {
            return new C28975d(this);
        }
    }

    public C28975d() {
    }

    public C28975d(a aVar) {
        this.f109027a = !TextUtils.isEmpty(aVar.f109031a) ? aVar.f109031a : "";
        this.f109028b = !TextUtils.isEmpty(aVar.f109032b) ? aVar.f109032b : "";
        this.f109029c = !TextUtils.isEmpty(aVar.f109033c) ? aVar.f109033c : "";
        this.f109030d = TextUtils.isEmpty(aVar.f109034d) ? "" : aVar.f109034d;
    }

    /* renamed from: a */
    public static a m115944a() {
        return new a();
    }

    /* renamed from: b */
    public String m115945b() {
        return this.f109030d;
    }

    /* renamed from: c */
    public String m115946c() {
        return this.f109029c;
    }

    /* renamed from: d */
    public String m115947d() {
        return this.f109028b;
    }

    /* renamed from: e */
    public String m115948e() {
        return this.f109027a;
    }

    /* renamed from: f */
    public String m115949f() {
        C28955c c28955c = new C28955c();
        c28955c.mo115806a("task_id", this.f109027a);
        c28955c.mo115806a(PushConstants.SEQ_ID, this.f109028b);
        c28955c.mo115806a(PushConstants.PUSH_TIMESTAMP, this.f109029c);
        c28955c.mo115806a("device_id", this.f109030d);
        return c28955c.toString();
    }
}
