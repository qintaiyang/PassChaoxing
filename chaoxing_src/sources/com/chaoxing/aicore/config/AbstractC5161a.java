package com.chaoxing.aicore.config;

import android.content.Context;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.C5162b;
import com.chaoxing.aicore.config.C5163c;
import com.chaoxing.aicore.config.C5164d;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import p206f5.C5843a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.config.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5161a {

    /* renamed from: a */
    public C5163c f15168a = new C5163c.b().m15786k();

    /* renamed from: b */
    public C5162b f15169b = new C5162b.b().m15760f();

    /* renamed from: c */
    public AiRobotConfig f15170c = new AiRobotConfig.C5160b().m15732g();

    /* renamed from: d */
    public AiRobotConfig f15171d = new AiRobotConfig.C5160b().m15732g();

    /* renamed from: e */
    public C5843a f15172e = new C5843a();

    /* renamed from: f */
    public C5843a f15173f = new C5843a();

    /* renamed from: g */
    public C5843a f15174g = new C5843a();

    /* renamed from: h */
    public C5164d f15175h = new C5164d.b().m15809g();

    /* renamed from: i */
    public boolean f15176i = true;

    /* renamed from: a */
    public abstract boolean mo15739a(Context context);

    /* renamed from: j */
    public abstract void mo15748j(Context context);

    /* renamed from: c */
    public C5162b m15741c() {
        return this.f15169b;
    }

    /* renamed from: d */
    public C5843a m15742d(AiPlatform platform) {
        return platform == AiPlatform.coze ? this.f15173f : platform == AiPlatform.learning ? this.f15174g : this.f15172e;
    }

    /* renamed from: e */
    public C5843a m15743e() {
        return this.f15173f;
    }

    /* renamed from: f */
    public C5843a m15744f() {
        return this.f15174g;
    }

    /* renamed from: g */
    public C5163c m15745g() {
        return this.f15168a;
    }

    /* renamed from: h */
    public C5843a m15746h() {
        return this.f15172e;
    }

    /* renamed from: i */
    public boolean m15747i() {
        return this.f15176i;
    }

    /* renamed from: k */
    public C5164d m15749k() {
        return this.f15175h;
    }

    /* renamed from: b */
    public void m15740b(AbstractC5161a configuration) {
        this.f15168a = configuration.m15745g();
        this.f15169b = configuration.m15741c();
        this.f15170c = configuration.f15170c;
        this.f15171d = configuration.f15171d;
        this.f15172e = configuration.m15746h();
        this.f15173f = configuration.m15743e();
        this.f15174g = configuration.m15744f();
        this.f15175h = configuration.f15175h;
        this.f15176i = configuration.m15747i();
    }
}
