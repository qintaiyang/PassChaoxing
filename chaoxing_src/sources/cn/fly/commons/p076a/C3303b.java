package cn.fly.commons.p076a;

import cn.fly.FlySDK;
import cn.fly.commons.C3397x;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3303b extends AbstractRunnableC3304c {
    public C3303b() {
        super(C3397x.m6972b("002(eeeh"), 0L, C3397x.m6972b("005@eeehdi^ci"), 86400L, AbstractRunnableC3304c.m6265a(C3397x.m6972b("002(eeeh"), (Long) 0L));
    }

    /* renamed from: n */
    private void m6258n() {
        C3479DH.RequestBuilder cLoc;
        C3479DH.RequestBuilder mnbclfo = C3479DH.requester(FlySDK.getContext()).getCarrierStrict(false).getCarrierNameStrict(false).getMnbclfo();
        final int oSVersionIntForFly = C3479DH.SyncMtd.getOSVersionIntForFly();
        if (oSVersionIntForFly >= 17) {
            cLoc = mnbclfo.getACIfo();
        } else {
            cLoc = mnbclfo.getCLoc();
        }
        cLoc.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.b.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                int i11;
                long j11;
                HashMap<String, Object> map;
                HashMap map2;
                int iIntValue;
                int iIntValue2;
                long jLongValue;
                long jLongValue2;
                int i12;
                int iIntValue3;
                int i13;
                HashMap<String, Object> map3;
                int iIntValue4;
                HashMap<String, Object> map4;
                try {
                    i11 = Integer.parseInt(dHResponse.getCarrierStrict(new int[0]));
                } catch (Throwable unused) {
                    i11 = -1;
                }
                if (oSVersionIntForFly < 17 || dHResponse.getACIfo() == null || dHResponse.getACIfo().isEmpty()) {
                    j11 = -1;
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
                    j11 = -1;
                    map.put("bsd", aCIfo);
                    HashMap<String, Object> map5 = aCIfo.get(0);
                    map2 = new HashMap();
                    if (((Integer) map5.get(C3397x.m6972b("004h9db]ie"))).intValue() == 2) {
                        map2.put(C3397x.m6972b("016Adccbce?c^dcXeff?edcj)bch%chcjCd"), 1);
                        map2.put(C3397x.m6972b("003Peechcb"), map5.get(C3397x.m6972b("004beff")));
                        map2.put(C3397x.m6972b("0036ehchcb"), map5.get(C3397x.m6972b("0036ehchcb")));
                        map2.put(C3397x.m6972b("003dPchcb"), map5.get(C3397x.m6972b("003dPchcb")));
                        map2.put(C3397x.m6972b("003fch"), map5.get(C3397x.m6972b("003fch")));
                        map2.put(C3397x.m6972b("003f,cjWd"), map5.get(C3397x.m6972b("003f,cjWd")));
                    } else {
                        map2.put(C3397x.m6972b("016UdccbceVc0dc?eff7edcj!bch;chcj4d"), -1);
                        map2.put(C3397x.m6972b("003iPeh?b"), map5.get(C3397x.m6972b("003iPeh?b")));
                        map2.put(C3397x.m6972b("003fcb"), map5.get(C3397x.m6972b("003fcb")));
                        map2.put(C3397x.m6972b("004beff"), map5.get(C3397x.m6972b("004beff")));
                    }
                    map2.put("dbm", map5.get("dbm"));
                }
                if (map2 != null) {
                    if (((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("016Fdccbce]c;dcGeff$edcjJbchHchcj7d")), -1)).intValue() == 1) {
                        int iIntValue5 = ((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("003fch")), -1)).intValue();
                        int iIntValue6 = ((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("003fMcjWd")), -1)).intValue();
                        i13 = iIntValue6;
                        jLongValue2 = j11;
                        jLongValue = ((Long) ResHelper.forceCast(map2.get(C3397x.m6972b("003(eechcb")), -1L)).longValue();
                        iIntValue3 = ((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("003Zehchcb")), -1)).intValue();
                        map3 = map;
                        i12 = iIntValue5;
                        iIntValue4 = ((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("003d,chcb")), -1)).intValue();
                        iIntValue = -1;
                        iIntValue2 = -1;
                    } else {
                        iIntValue = ((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("003i*ehVb")), -1)).intValue();
                        iIntValue2 = ((Integer) ResHelper.forceCast(map2.get(C3397x.m6972b("003fcb")), -1)).intValue();
                        jLongValue = j11;
                        jLongValue2 = ((Long) ResHelper.forceCast(map2.get(C3397x.m6972b("004beff")), -1L)).longValue();
                        i12 = -1;
                        iIntValue3 = -1;
                        i13 = -1;
                        map3 = map;
                        iIntValue4 = -1;
                    }
                    if (i11 != -1 && iIntValue2 != -1 && jLongValue2 != j11) {
                        if (map3 == null) {
                            map3 = new HashMap<>();
                        }
                        HashMap<String, Object> map6 = map3;
                        map6.put(C3397x.m6972b("003fcb"), Integer.valueOf(iIntValue2));
                        map6.put(C3397x.m6972b("004beff"), Long.valueOf(jLongValue2));
                        if (iIntValue != -1) {
                            map6.put(C3397x.m6972b("003i-ehXb"), Integer.valueOf(iIntValue));
                        }
                        map3 = map6;
                    }
                    if (i11 == -1 || jLongValue == j11 || iIntValue3 == -1 || iIntValue4 == -1) {
                        map4 = map3;
                    } else {
                        if (map3 == null) {
                            map3 = new HashMap<>();
                        }
                        map4 = map3;
                        map4.put(C3397x.m6972b("003)eechcb"), Long.valueOf(jLongValue));
                        map4.put(C3397x.m6972b("003)ehchcb"), Integer.valueOf(iIntValue3));
                        map4.put(C3397x.m6972b("003dJchcb"), Integer.valueOf(iIntValue4));
                        if (i12 != -1) {
                            map4.put(C3397x.m6972b("003fch"), Integer.valueOf(i12));
                        }
                        if (i13 != -1) {
                            map4.put(C3397x.m6972b("003fDcj4d"), Integer.valueOf(i13));
                        }
                    }
                    Integer num = (Integer) ResHelper.forceCast(map2.get("dbm"), -1);
                    num.intValue();
                    map4.put("dbm", num);
                    map4.put(C3397x.m6972b("007bc*cicichAe6ci"), Integer.valueOf(i11));
                    map4.put(C3397x.m6972b("009Fehchcecj.idc4ce e"), dHResponse.getCarrierNameStrict(new int[0]));
                    ArrayList<HashMap<String, Object>> mnbclfo2 = dHResponse.getMnbclfo();
                    if (mnbclfo2 != null && mnbclfo2.size() > 0) {
                        map4.put(C3397x.m6972b("006decVcieedb"), mnbclfo2);
                    }
                    C3303b.this.m6278a("BSIOMT", map4, true);
                }
            }
        });
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        m6258n();
    }
}
