package cn.fly.commons.p043a;

import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2875r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2793h extends AbstractRunnableC2788c {
    public C2793h() {
        super(null, null, AbstractRunnableC2788c.m2974a(C2870m.m3590a("003fii"), (Long) 0L));
    }

    /* renamed from: n */
    private boolean m3027n() {
        return C2811c.m3254a(C2870m.m3590a("003fii"));
    }

    /* renamed from: o */
    private boolean m3028o() {
        return C2811c.m3254a(C2870m.m3590a("002*fkUg"));
    }

    /* renamed from: p */
    private boolean m3029p() {
        return C2811c.m3254a(C2870m.m3590a("002_fiJg"));
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        if (m3027n()) {
            if (!m3028o()) {
                m3029p();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = ((Long) m2979a(C2870m.m3590a("004fShk8lf"), (String) 2592000L)).longValue() * 1000;
            long jM3159b = C2806ae.m3141b().m3159b(C2806ae.f3101c, 0L);
            boolean zM3634a = C2875r.m3634a(jCurrentTimeMillis, jM3159b);
            Object obj = this.f2980b;
            final boolean z9 = true;
            boolean z10 = obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            if (jCurrentTimeMillis - jLongValue < jM3159b && zM3634a) {
                z9 = false;
            }
            if (z9 || z10) {
                C2963DH.requester(FlySDK.getContext()).getIAForce(false, z10).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.h.1
                    @Override // cn.fly.tools.utils.C2963DH.DHResponder
                    public void onResponse(C2963DH.DHResponse dHResponse) {
                        ArrayList<HashMap<String, String>> iAForce = dHResponse.getIAForce(new int[0]);
                        if (iAForce == null || iAForce.isEmpty() || !z9) {
                            return;
                        }
                        C2793h.this.m3026a(iAForce);
                    }
                });
            }
        }
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: m */
    public long mo3000m() {
        try {
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(new Date())));
            calendar.add(5, 1);
            long timeInMillis2 = (calendar.getTimeInMillis() - timeInMillis) + new SecureRandom().nextInt(240000);
            return (timeInMillis2 / 1000) + (timeInMillis2 % 1000 == 0 ? 0 : 1);
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return 0L;
        }
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: f */
    public boolean mo2993f() {
        if (m3027n() && m2994g()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3026a(ArrayList<HashMap<String, String>> arrayList) {
        m2982a(((Long) m2979a(C2870m.m3590a("004f fe(ih"), (String) 0L)).longValue(), "ALSAMT", arrayList);
        C2806ae.m3141b().m3151a(C2806ae.f3101c, System.currentTimeMillis());
    }
}
