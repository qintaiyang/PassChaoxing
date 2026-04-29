package cn.fly.commons.p043a;

import cn.fly.FlySDK;
import cn.fly.commons.C2881x;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2787b extends AbstractRunnableC2788c {
    public C2787b() {
        super(C2881x.m3681b("002(eeeh"), 0L, C2881x.m3681b("005@eeehdi^ci"), 86400L, AbstractRunnableC2788c.m2974a(C2881x.m3681b("002(eeeh"), (Long) 0L));
    }

    /* renamed from: n */
    private void m2967n() {
        C2963DH.RequestBuilder cLoc;
        C2963DH.RequestBuilder mnbclfo = C2963DH.requester(FlySDK.getContext()).getCarrierStrict(false).getCarrierNameStrict(false).getMnbclfo();
        final int oSVersionIntForFly = C2963DH.SyncMtd.getOSVersionIntForFly();
        if (oSVersionIntForFly >= 17) {
            cLoc = mnbclfo.getACIfo();
        } else {
            cLoc = mnbclfo.getCLoc();
        }
        cLoc.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.b.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                int i9;
                long j9;
                HashMap<String, Object> map;
                HashMap map2;
                int iIntValue;
                int iIntValue2;
                long jLongValue;
                long jLongValue2;
                int i10;
                int iIntValue3;
                int i11;
                HashMap<String, Object> map3;
                int iIntValue4;
                HashMap<String, Object> map4;
                try {
                    i9 = Integer.parseInt(dHResponse.getCarrierStrict(new int[0]));
                } catch (Throwable unused) {
                    i9 = -1;
                }
                if (oSVersionIntForFly < 17 || dHResponse.getACIfo() == null || dHResponse.getACIfo().isEmpty()) {
                    j9 = -1;
                    map = null;
                    if (dHResponse.getCLoc() != null) {
                        map2 = (HashMap) dHResponse.getCLoc();
                        map2.put("dbm", -1);
                    } else {
                        map2 = null;
                    }
                } else {
                    ArrayList<HashMap<String, Object>> aCIfo = dHResponse.getACIfo();
                    map = new HashMap<>();
                    j9 = -1;
                    map.put("bsd", aCIfo);
                    HashMap<String, Object> map5 = aCIfo.get(0);
                    map2 = new HashMap();
                    if (((Integer) map5.get(C2881x.m3681b("004h9db]ie"))).intValue() == 2) {
                        map2.put(C2881x.m3681b("016Adccbce?c^dcXeff?edcj)bch%chcjCd"), 1);
                        map2.put(C2881x.m3681b("003Peechcb"), map5.get(C2881x.m3681b("004beff")));
                        map2.put(C2881x.m3681b("0036ehchcb"), map5.get(C2881x.m3681b("0036ehchcb")));
                        map2.put(C2881x.m3681b("003dPchcb"), map5.get(C2881x.m3681b("003dPchcb")));
                        map2.put(C2881x.m3681b("003fch"), map5.get(C2881x.m3681b("003fch")));
                        map2.put(C2881x.m3681b("003f,cjWd"), map5.get(C2881x.m3681b("003f,cjWd")));
                    } else {
                        map2.put(C2881x.m3681b("016UdccbceVc0dc?eff7edcj!bch;chcj4d"), -1);
                        map2.put(C2881x.m3681b("003iPeh?b"), map5.get(C2881x.m3681b("003iPeh?b")));
                        map2.put(C2881x.m3681b("003fcb"), map5.get(C2881x.m3681b("003fcb")));
                        map2.put(C2881x.m3681b("004beff"), map5.get(C2881x.m3681b("004beff")));
                    }
                    map2.put("dbm", map5.get("dbm"));
                }
                if (map2 != null) {
                    if (((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("016Fdccbce]c;dcGeff$edcjJbchHchcj7d")), -1)).intValue() == 1) {
                        int iIntValue5 = ((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("003fch")), -1)).intValue();
                        int iIntValue6 = ((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("003fMcjWd")), -1)).intValue();
                        i11 = iIntValue6;
                        jLongValue2 = j9;
                        jLongValue = ((Long) ResHelper.forceCast(map2.get(C2881x.m3681b("003(eechcb")), -1L)).longValue();
                        iIntValue3 = ((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("003Zehchcb")), -1)).intValue();
                        map3 = map;
                        i10 = iIntValue5;
                        iIntValue4 = ((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("003d,chcb")), -1)).intValue();
                        iIntValue = -1;
                        iIntValue2 = -1;
                    } else {
                        iIntValue = ((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("003i*ehVb")), -1)).intValue();
                        iIntValue2 = ((Integer) ResHelper.forceCast(map2.get(C2881x.m3681b("003fcb")), -1)).intValue();
                        jLongValue = j9;
                        jLongValue2 = ((Long) ResHelper.forceCast(map2.get(C2881x.m3681b("004beff")), -1L)).longValue();
                        i10 = -1;
                        iIntValue3 = -1;
                        i11 = -1;
                        map3 = map;
                        iIntValue4 = -1;
                    }
                    if (i9 != -1 && iIntValue2 != -1 && jLongValue2 != j9) {
                        if (map3 == null) {
                            map3 = new HashMap<>();
                        }
                        HashMap<String, Object> map6 = map3;
                        map6.put(C2881x.m3681b("003fcb"), Integer.valueOf(iIntValue2));
                        map6.put(C2881x.m3681b("004beff"), Long.valueOf(jLongValue2));
                        if (iIntValue != -1) {
                            map6.put(C2881x.m3681b("003i-ehXb"), Integer.valueOf(iIntValue));
                        }
                        map3 = map6;
                    }
                    if (i9 == -1 || jLongValue == j9 || iIntValue3 == -1 || iIntValue4 == -1) {
                        map4 = map3;
                    } else {
                        if (map3 == null) {
                            map3 = new HashMap<>();
                        }
                        map4 = map3;
                        map4.put(C2881x.m3681b("003)eechcb"), Long.valueOf(jLongValue));
                        map4.put(C2881x.m3681b("003)ehchcb"), Integer.valueOf(iIntValue3));
                        map4.put(C2881x.m3681b("003dJchcb"), Integer.valueOf(iIntValue4));
                        if (i10 != -1) {
                            map4.put(C2881x.m3681b("003fch"), Integer.valueOf(i10));
                        }
                        if (i11 != -1) {
                            map4.put(C2881x.m3681b("003fDcj4d"), Integer.valueOf(i11));
                        }
                    }
                    Integer num = (Integer) ResHelper.forceCast(map2.get("dbm"), -1);
                    num.intValue();
                    map4.put("dbm", num);
                    map4.put(C2881x.m3681b("007bc*cicichAe6ci"), Integer.valueOf(i9));
                    map4.put(C2881x.m3681b("009Fehchcecj.idc4ce e"), dHResponse.getCarrierNameStrict(new int[0]));
                    ArrayList<HashMap<String, Object>> mnbclfo2 = dHResponse.getMnbclfo();
                    if (mnbclfo2 != null && mnbclfo2.size() > 0) {
                        map4.put(C2881x.m3681b("006decVcieedb"), mnbclfo2);
                    }
                    C2787b.this.m2987a("BSIOMT", map4, true);
                }
            }
        });
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        m2967n();
    }
}
