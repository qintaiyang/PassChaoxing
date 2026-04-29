package com.chaoxing.aicore.config;

import android.content.Context;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.C5688b;
import com.chaoxing.aicore.config.C5689c;
import com.chaoxing.aicore.config.C5690d;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import p566f5.C32965a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.config.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5687a {

    /* renamed from: a */
    public C5689c f16895a = new C5689c.b().m19046k();

    /* renamed from: b */
    public C5688b f16896b = new C5688b.b().m19020f();

    /* renamed from: c */
    public AiRobotConfig f16897c = new AiRobotConfig.C5686b().m18992g();

    /* renamed from: d */
    public AiRobotConfig f16898d = new AiRobotConfig.C5686b().m18992g();

    /* renamed from: e */
    public C32965a f16899e = new C32965a();

    /* renamed from: f */
    public C32965a f16900f = new C32965a();

    /* renamed from: g */
    public C32965a f16901g = new C32965a();

    /* renamed from: h */
    public C5690d f16902h = new C5690d.b().m19069g();

    /* renamed from: i */
    public boolean f16903i = true;

    /* renamed from: a */
    public abstract boolean mo18999a(Context context);

    /* renamed from: j */
    public abstract void mo19008j(Context context);

    /* renamed from: c */
    public C5688b m19001c() {
        return this.f16896b;
    }

    /* renamed from: d */
    public C32965a m19002d(AiPlatform platform) {
        return platform == AiPlatform.coze ? this.f16900f : platform == AiPlatform.learning ? this.f16901g : this.f16899e;
    }

    /* renamed from: e */
    public C32965a m19003e() {
        return this.f16900f;
    }

    /* renamed from: f */
    public C32965a m19004f() {
        return this.f16901g;
    }

    /* renamed from: g */
    public C5689c m19005g() {
        return this.f16895a;
    }

    /* renamed from: h */
    public C32965a m19006h() {
        return this.f16899e;
    }

    /* renamed from: i */
    public boolean m19007i() {
        return this.f16903i;
    }

    /* renamed from: k */
    public C5690d m19009k() {
        return this.f16902h;
    }

    /* renamed from: b */
    public void m19000b(AbstractC5687a configuration) {
        this.f16895a = configuration.m19005g();
        this.f16896b = configuration.m19001c();
        this.f16897c = configuration.f16897c;
        this.f16898d = configuration.f16898d;
        this.f16899e = configuration.m19006h();
        this.f16900f = configuration.m19003e();
        this.f16901g = configuration.m19004f();
        this.f16902h = configuration.f16902h;
        this.f16903i = configuration.m19007i();
    }
}
