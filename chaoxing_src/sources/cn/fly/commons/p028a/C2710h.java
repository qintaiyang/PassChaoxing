package cn.fly.commons.p028a;

import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2787m;
import cn.fly.commons.C2792r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2710h extends AbstractRunnableC2705c {
    public C2710h() {
        super(null, null, AbstractRunnableC2705c.m2669a(C2787m.m3318a("003fii"), (Long) 0L));
    }

    /* renamed from: n */
    private boolean m2727n() {
        return C2728c.m2966a(C2787m.m3318a("003fii"));
    }

    /* renamed from: o */
    private boolean m2728o() {
        return C2728c.m2966a(C2787m.m3318a("002*fkUg"));
    }

    /* renamed from: p */
    private boolean m2729p() {
        return C2728c.m2966a(C2787m.m3318a("002_fiJg"));
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        if (m2727n()) {
            if (!m2728o()) {
                m2729p();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = ((Long) m2674a(C2787m.m3318a("004fShk8lf"), (String) 2592000L)).longValue() * 1000;
            long jM2865b = C2723ae.m2847b().m2865b(C2723ae.f2859c, 0L);
            boolean zM3362a = C2792r.m3362a(jCurrentTimeMillis, jM2865b);
            Object obj = this.f2738b;
            final boolean z = true;
            boolean z2 = obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
            if (jCurrentTimeMillis - jLongValue < jM2865b && zM3362a) {
                z = false;
            }
            if (z || z2) {
                DH.requester(FlySDK.getContext()).getIAForce(false, z2).request(new DH.DHResponder() { // from class: cn.fly.commons.a.h.1
                    public void onResponse(DH.DHResponse dHResponse) {
                        ArrayList iAForce = dHResponse.getIAForce(new int[0]);
                        if (iAForce == null || iAForce.isEmpty() || !z) {
                            return;
                        }
                        C2710h.this.m2726a((ArrayList<HashMap<String, String>>) iAForce);
                    }
                });
            }
        }
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: m */
    public long mo2695m() {
        try {
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            calendar.setTime(simpleDateFormat.parse(simpleDateFormat.format(new Date())));
            calendar.add(5, 1);
            long timeInMillis2 = (calendar.getTimeInMillis() - timeInMillis) + new SecureRandom().nextInt(240000);
            return (timeInMillis2 / 1000) + (timeInMillis2 % 1000 == 0 ? 0 : 1);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return 0L;
        }
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: f */
    public boolean mo2688f() {
        if (m2727n() && m2689g()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2726a(ArrayList<HashMap<String, String>> arrayList) {
        m2677a(((Long) m2674a(C2787m.m3318a("004f fe(ih"), (String) 0L)).longValue(), "ALSAMT", arrayList);
        C2723ae.m2847b().m2857a(C2723ae.f2859c, System.currentTimeMillis());
    }
}
