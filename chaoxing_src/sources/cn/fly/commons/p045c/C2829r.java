package cn.fly.commons.p045c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2871n;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.c.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2829r extends AbstractC2819h {
    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public Intent mo3304a() {
        m3347e();
        Intent intent = new Intent();
        intent.setClassName(C2871n.m3606a("012aWbibdbjbdbabgbabjbddg2b"), C2871n.m3606a("033aVbibdbjbdbabgbabjbddg1bSbjdgAdMbhbbbg)adSbjfadg]b ccbacj%dJbhbbbg<ad"));
        intent.setAction(C2871n.m3606a("033a*bibdbjddbe^c8bjbddg[b5bj+bag;bgbi5cGbjddbg4c)ba%g+bibjdgNd0bhbbbg[ad"));
        intent.putExtra(C2871n.m3606a("025aDbibdbjddbeNcZbjbddgRb)bj'hb:bhYb0bdbj@hIcfchBcb(bd5d"), this.f3211b);
        return intent;
    }

    /* renamed from: e */
    private void m3347e() {
        try {
            Intent intent = new Intent();
            intent.setClassName(C2871n.m3606a("012a+bibdbjbdbabgbabjbddgMb"), C2871n.m3606a("033a>bibdbjbdbabgbabjbddg[b5bjdg'd=bhbbbgJadHbjfadg^bEga eZcjHd.bhbbbgYad"));
            intent.setAction(C2871n.m3606a("032aFbibdbjddbeLcRbjbddg5b+bj4bagZbgbiHc]bjdg5gbZbh:gYbjdgMd0bhbbbgNad"));
            intent.putExtra(C2871n.m3606a("025aHbibdbjddbeQc:bjbddgFb+bjKhbUbh2b8bdbj hRcfch]cb<bdDd"), this.f3211b);
            intent.putExtra(C2871n.m3606a("026aDbibdbjddbeVcDbjbddg3bKbj_hbObh.b1bdbjbhbeSc6bgKc:dgTdg"), true);
            this.f3210a.startService(intent);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    public C2829r(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: a */
    public AbstractC2819h.b mo3305a(IBinder iBinder) {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3324a(C2871n.m3606a("004-biVbDbgba"), iBinder, C2871n.m3606a("026aYbibdbjddbePc7bjVePbgddbjfadgPbLccbacc=cgdBbhcdRbad"), 3, new String[0]);
        return bVar;
    }
}
