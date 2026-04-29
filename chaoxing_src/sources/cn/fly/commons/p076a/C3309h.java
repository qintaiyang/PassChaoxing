package cn.fly.commons.p076a;

import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import l30.C37317b;

/* renamed from: cn.fly.commons.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3309h extends AbstractRunnableC3304c {
    public C3309h() {
        super(null, null, AbstractRunnableC3304c.m6265a(C3386m.m6881a("003fii"), (Long) 0L));
    }

    /* renamed from: n */
    private boolean m6318n() {
        return C3327c.m6545a(C3386m.m6881a("003fii"));
    }

    /* renamed from: o */
    private boolean m6319o() {
        return C3327c.m6545a(C3386m.m6881a("002*fkUg"));
    }

    /* renamed from: p */
    private boolean m6320p() {
        return C3327c.m6545a(C3386m.m6881a("002_fiJg"));
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        if (m6318n()) {
            if (!m6319o()) {
                m6320p();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = ((Long) m6270a(C3386m.m6881a("004fShk8lf"), (String) 2592000L)).longValue() * 1000;
            long jM6450b = C3322ae.m6432b().m6450b(C3322ae.f4808c, 0L);
            boolean zM6925a = C3391r.m6925a(jCurrentTimeMillis, jM6450b);
            Object obj = this.f4687b;
            final boolean z11 = true;
            boolean z12 = obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            if (jCurrentTimeMillis - jLongValue < jM6450b && zM6925a) {
                z11 = false;
            }
            if (z11 || z12) {
                C3479DH.requester(FlySDK.getContext()).getIAForce(false, z12).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.h.1
                    @Override // cn.fly.tools.utils.C3479DH.DHResponder
                    public void onResponse(C3479DH.DHResponse dHResponse) {
                        ArrayList<HashMap<String, String>> iAForce = dHResponse.getIAForce(new int[0]);
                        if (iAForce == null || iAForce.isEmpty() || !z11) {
                            return;
                        }
                        C3309h.this.m6317a(iAForce);
                    }
                });
            }
        }
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: m */
    public long mo6291m() {
        try {
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(new Date())));
            calendar.add(5, 1);
            long timeInMillis2 = (calendar.getTimeInMillis() - timeInMillis) + new SecureRandom().nextInt(240000);
            return (timeInMillis2 / 1000) + (timeInMillis2 % 1000 == 0 ? 0 : 1);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return 0L;
        }
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: f */
    public boolean mo6284f() {
        if (m6318n() && m6285g()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6317a(ArrayList<HashMap<String, String>> arrayList) {
        m6273a(((Long) m6270a(C3386m.m6881a("004f fe(ih"), (String) 0L)).longValue(), "ALSAMT", arrayList);
        C3322ae.m6432b().m6442a(C3322ae.f4808c, System.currentTimeMillis());
    }
}
