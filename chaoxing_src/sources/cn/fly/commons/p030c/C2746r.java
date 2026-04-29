package cn.fly.commons.p030c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.commons.C2788n;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.c.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2746r extends AbstractC2736h {
    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public Intent mo3024a() {
        m3068e();
        Intent intent = new Intent();
        intent.setClassName(C2788n.m3334a("012aWbibdbjbdbabgbabjbddg2b"), C2788n.m3334a("033aVbibdbjbdbabgbabjbddg1bSbjdgAdMbhbbbg)adSbjfadg]b ccbacj%dJbhbbbg<ad"));
        intent.setAction(C2788n.m3334a("033a*bibdbjddbe^c8bjbddg[b5bj+bag;bgbi5cGbjddbg4c)ba%g+bibjdgNd0bhbbbg[ad"));
        intent.putExtra(C2788n.m3334a("025aDbibdbjddbeNcZbjbddgRb)bj'hb:bhYb0bdbj@hIcfchBcb(bd5d"), this.f2969b);
        return intent;
    }

    /* renamed from: e */
    private void m3068e() {
        try {
            Intent intent = new Intent();
            intent.setClassName(C2788n.m3334a("012a+bibdbjbdbabgbabjbddgMb"), C2788n.m3334a("033a>bibdbjbdbabgbabjbddg[b5bjdg'd=bhbbbgJadHbjfadg^bEga eZcjHd.bhbbbgYad"));
            intent.setAction(C2788n.m3334a("032aFbibdbjddbeLcRbjbddg5b+bj4bagZbgbiHc]bjdg5gbZbh:gYbjdgMd0bhbbbgNad"));
            intent.putExtra(C2788n.m3334a("025aHbibdbjddbeQc:bjbddgFb+bjKhbUbh2b8bdbj hRcfch]cb<bdDd"), this.f2969b);
            intent.putExtra(C2788n.m3334a("026aDbibdbjddbeVcDbjbddg3bKbj_hbObh.b1bdbjbhbeSc6bgKc:dgTdg"), true);
            this.f2968a.startService(intent);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public C2746r(Context context) {
        super(context);
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: a */
    public AbstractC2736h.b mo3025a(IBinder iBinder) {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3045a(C2788n.m3334a("004-biVbDbgba"), iBinder, C2788n.m3334a("026aYbibdbjddbePc7bjVePbgddbjfadgPbLccbacc=cgdBbhcdRbad"), 3, new String[0]);
        return bVar;
    }
}
