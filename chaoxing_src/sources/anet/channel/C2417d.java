package anet.channel;

import anet.channel.security.ISecurity;
import anet.channel.strategy.dispatch.IAmdcSign;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2417d implements IAmdcSign {

    /* renamed from: a */
    final /* synthetic */ String f1310a;

    /* renamed from: b */
    final /* synthetic */ ISecurity f1311b;

    /* renamed from: c */
    final /* synthetic */ SessionCenter f1312c;

    public C2417d(SessionCenter sessionCenter, String str, ISecurity iSecurity) {
        this.f1312c = sessionCenter;
        this.f1310a = str;
        this.f1311b = iSecurity;
    }

    @Override // anet.channel.strategy.dispatch.IAmdcSign
    public String getAppkey() {
        return this.f1310a;
    }

    @Override // anet.channel.strategy.dispatch.IAmdcSign
    public String sign(String str) {
        return this.f1311b.sign(this.f1312c.f1251b, ISecurity.SIGN_ALGORITHM_HMAC_SHA1, getAppkey(), str);
    }

    @Override // anet.channel.strategy.dispatch.IAmdcSign
    public boolean useSecurityGuard() {
        return !this.f1311b.isSecOff();
    }
}
