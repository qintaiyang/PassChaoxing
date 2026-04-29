package cn.fly.commons.p078c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C3387n;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.c.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3345r extends AbstractC3335h {
    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public Intent mo6595a() {
        m6638e();
        Intent intent = new Intent();
        intent.setClassName(C3387n.m6897a("012aWbibdbjbdbabgbabjbddg2b"), C3387n.m6897a("033aVbibdbjbdbabgbabjbddg1bSbjdgAdMbhbbbg)adSbjfadg]b ccbacj%dJbhbbbg<ad"));
        intent.setAction(C3387n.m6897a("033a*bibdbjddbe^c8bjbddg[b5bj+bag;bgbi5cGbjddbg4c)ba%g+bibjdgNd0bhbbbg[ad"));
        intent.putExtra(C3387n.m6897a("025aDbibdbjddbeNcZbjbddgRb)bj'hb:bhYb0bdbj@hIcfchBcb(bd5d"), this.f4918b);
        return intent;
    }

    /* renamed from: e */
    private void m6638e() {
        try {
            Intent intent = new Intent();
            intent.setClassName(C3387n.m6897a("012a+bibdbjbdbabgbabjbddgMb"), C3387n.m6897a("033a>bibdbjbdbabgbabjbddg[b5bjdg'd=bhbbbgJadHbjfadg^bEga eZcjHd.bhbbbgYad"));
            intent.setAction(C3387n.m6897a("032aFbibdbjddbeLcRbjbddg5b+bj4bagZbgbiHc]bjdg5gbZbh:gYbjdgMd0bhbbbgNad"));
            intent.putExtra(C3387n.m6897a("025aHbibdbjddbeQc:bjbddgFb+bjKhbUbh2b8bdbj hRcfch]cb<bdDd"), this.f4918b);
            intent.putExtra(C3387n.m6897a("026aDbibdbjddbeVcDbjbddg3bKbj_hbObh.b1bdbjbhbeSc6bgKc:dgTdg"), true);
            this.f4917a.startService(intent);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    public C3345r(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: a */
    public AbstractC3335h.b mo6596a(IBinder iBinder) {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6615a(C3387n.m6897a("004-biVbDbgba"), iBinder, C3387n.m6897a("026aYbibdbjddbePc7bjVePbgddbjfadgPbLccbacc=cgdBbhcdRbad"), 3, new String[0]);
        return bVar;
    }
}
