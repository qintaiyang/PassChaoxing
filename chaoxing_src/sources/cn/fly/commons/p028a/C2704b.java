package cn.fly.commons.p028a;

import cn.fly.FlySDK;
import cn.fly.commons.C2798x;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: cn.fly.commons.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2704b extends AbstractRunnableC2705c {
    public C2704b() {
        super(C2798x.m3412b("002(eeeh"), 0L, C2798x.m3412b("005@eeehdi^ci"), 86400L, AbstractRunnableC2705c.m2669a(C2798x.m3412b("002(eeeh"), (Long) 0L));
    }

    /* renamed from: n */
    private void m2662n() {
        DH.RequestBuilder cLoc;
        DH.RequestBuilder mnbclfo = DH.requester(FlySDK.getContext()).getCarrierStrict(false).getCarrierNameStrict(false).getMnbclfo();
        final int oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
        if (oSVersionIntForFly >= 17) {
            cLoc = mnbclfo.getACIfo();
        } else {
            cLoc = mnbclfo.getCLoc();
        }
        cLoc.request(new DH.DHResponder() { // from class: cn.fly.commons.a.b.1
            public void onResponse(DH.DHResponse dHResponse) {
                int i2;
                long j2;
                HashMap<String, Object> map;
                HashMap map2;
                int iIntValue;
                int iIntValue2;
                long jLongValue;
                long jLongValue2;
                int i3;
                int iIntValue3;
                int i4;
                HashMap<String, Object> map3;
                int iIntValue4;
                HashMap<String, Object> map4;
                try {
                    i2 = Integer.parseInt(dHResponse.getCarrierStrict(new int[0]));
                } catch (Throwable unused) {
                    i2 = -1;
                }
                if (oSVersionIntForFly < 17 || dHResponse.getACIfo() == null || dHResponse.getACIfo().isEmpty()) {
                    j2 = -1;
                    map = null;
                    if (dHResponse.getCLoc() != null) {
                        map2 = (HashMap) dHResponse.getCLoc();
                        map2.put("dbm", -1);
                    } else {
                        map2 = null;
                    }
                } else {
                    ArrayList aCIfo = dHResponse.getACIfo();
                    map = new HashMap<>();
                    j2 = -1;
                    map.put("bsd", aCIfo);
                    HashMap map5 = (HashMap) aCIfo.get(0);
                    map2 = new HashMap();
                    if (((Integer) map5.get(C2798x.m3412b("004h9db]ie"))).intValue() == 2) {
                        map2.put(C2798x.m3412b("016Adccbce?c^dcXeff?edcj)bch%chcjCd"), 1);
                        map2.put(C2798x.m3412b("003Peechcb"), map5.get(C2798x.m3412b("004beff")));
                        map2.put(C2798x.m3412b("0036ehchcb"), map5.get(C2798x.m3412b("0036ehchcb")));
                        map2.put(C2798x.m3412b("003dPchcb"), map5.get(C2798x.m3412b("003dPchcb")));
                        map2.put(C2798x.m3412b("003fch"), map5.get(C2798x.m3412b("003fch")));
                        map2.put(C2798x.m3412b("003f,cjWd"), map5.get(C2798x.m3412b("003f,cjWd")));
                    } else {
                        map2.put(C2798x.m3412b("016UdccbceVc0dc?eff7edcj!bch;chcj4d"), -1);
                        map2.put(C2798x.m3412b("003iPeh?b"), map5.get(C2798x.m3412b("003iPeh?b")));
                        map2.put(C2798x.m3412b("003fcb"), map5.get(C2798x.m3412b("003fcb")));
                        map2.put(C2798x.m3412b("004beff"), map5.get(C2798x.m3412b("004beff")));
                    }
                    map2.put("dbm", map5.get("dbm"));
                }
                if (map2 != null) {
                    if (((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("016Fdccbce]c;dcGeff$edcjJbchHchcj7d")), -1)).intValue() == 1) {
                        int iIntValue5 = ((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("003fch")), -1)).intValue();
                        int iIntValue6 = ((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("003fMcjWd")), -1)).intValue();
                        i4 = iIntValue6;
                        jLongValue2 = j2;
                        jLongValue = ((Long) ResHelper.forceCast(map2.get(C2798x.m3412b("003(eechcb")), -1L)).longValue();
                        iIntValue3 = ((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("003Zehchcb")), -1)).intValue();
                        map3 = map;
                        i3 = iIntValue5;
                        iIntValue4 = ((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("003d,chcb")), -1)).intValue();
                        iIntValue = -1;
                        iIntValue2 = -1;
                    } else {
                        iIntValue = ((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("003i*ehVb")), -1)).intValue();
                        iIntValue2 = ((Integer) ResHelper.forceCast(map2.get(C2798x.m3412b("003fcb")), -1)).intValue();
                        jLongValue = j2;
                        jLongValue2 = ((Long) ResHelper.forceCast(map2.get(C2798x.m3412b("004beff")), -1L)).longValue();
                        i3 = -1;
                        iIntValue3 = -1;
                        i4 = -1;
                        map3 = map;
                        iIntValue4 = -1;
                    }
                    if (i2 != -1 && iIntValue2 != -1 && jLongValue2 != j2) {
                        if (map3 == null) {
                            map3 = new HashMap<>();
                        }
                        HashMap<String, Object> map6 = map3;
                        map6.put(C2798x.m3412b("003fcb"), Integer.valueOf(iIntValue2));
                        map6.put(C2798x.m3412b("004beff"), Long.valueOf(jLongValue2));
                        if (iIntValue != -1) {
                            map6.put(C2798x.m3412b("003i-ehXb"), Integer.valueOf(iIntValue));
                        }
                        map3 = map6;
                    }
                    if (i2 == -1 || jLongValue == j2 || iIntValue3 == -1 || iIntValue4 == -1) {
                        map4 = map3;
                    } else {
                        if (map3 == null) {
                            map3 = new HashMap<>();
                        }
                        map4 = map3;
                        map4.put(C2798x.m3412b("003)eechcb"), Long.valueOf(jLongValue));
                        map4.put(C2798x.m3412b("003)ehchcb"), Integer.valueOf(iIntValue3));
                        map4.put(C2798x.m3412b("003dJchcb"), Integer.valueOf(iIntValue4));
                        if (i3 != -1) {
                            map4.put(C2798x.m3412b("003fch"), Integer.valueOf(i3));
                        }
                        if (i4 != -1) {
                            map4.put(C2798x.m3412b("003fDcj4d"), Integer.valueOf(i4));
                        }
                    }
                    Integer num = (Integer) ResHelper.forceCast(map2.get("dbm"), -1);
                    num.intValue();
                    map4.put("dbm", num);
                    map4.put(C2798x.m3412b("007bc*cicichAe6ci"), Integer.valueOf(i2));
                    map4.put(C2798x.m3412b("009Fehchcecj.idc4ce e"), dHResponse.getCarrierNameStrict(new int[0]));
                    ArrayList mnbclfo2 = dHResponse.getMnbclfo();
                    if (mnbclfo2 != null && mnbclfo2.size() > 0) {
                        map4.put(C2798x.m3412b("006decVcieedb"), mnbclfo2);
                    }
                    C2704b.this.m2682a("BSIOMT", map4, true);
                }
            }
        });
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        m2662n();
    }
}
