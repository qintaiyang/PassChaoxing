package com.vivo.push.p481b;

import com.baidu.speech.asr.SpeechConstant;
import com.vivo.push.C31653d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.b.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31633n extends C31638s {

    /* renamed from: a */
    private String f121342a;

    /* renamed from: b */
    private int f121343b;

    /* renamed from: c */
    private boolean f121344c;

    public C31633n() {
        super(7);
        this.f121343b = 0;
        this.f121344c = false;
    }

    /* renamed from: d */
    public final String m127696d() {
        return this.f121342a;
    }

    /* renamed from: g */
    public final void m127699g() {
        this.f121344c = false;
    }

    /* renamed from: a */
    public final void m127694a(int i11) {
        this.f121343b = i11;
    }

    /* renamed from: b */
    public final void m127695b(String str) {
        this.f121342a = str;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: d */
    public final void mo127675d(C31653d c31653d) {
        super.mo127675d(c31653d);
        this.f121342a = c31653d.m127754a("content");
        this.f121343b = c31653d.m127762b(SpeechConstant.LOG_LEVEL, 0);
        this.f121344c = c31653d.m127768e("is_server_log");
    }

    /* renamed from: e */
    public final int m127697e() {
        return this.f121343b;
    }

    /* renamed from: f */
    public final boolean m127698f() {
        return this.f121344c;
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    public final String toString() {
        return "OnLogCommand";
    }

    @Override // com.vivo.push.p481b.C31638s, com.vivo.push.AbstractC31808v
    /* renamed from: c */
    public final void mo127674c(C31653d c31653d) {
        super.mo127674c(c31653d);
        c31653d.m127758a("content", this.f121342a);
        c31653d.m127755a(SpeechConstant.LOG_LEVEL, this.f121343b);
        c31653d.m127760a("is_server_log", this.f121344c);
    }
}
