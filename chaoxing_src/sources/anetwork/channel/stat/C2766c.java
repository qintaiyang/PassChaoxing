package anetwork.channel.stat;

import anet.channel.util.StringUtils;
import anetwork.channel.statist.StatisticData;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.stat.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2766c implements InterfaceC2764a {

    /* renamed from: b */
    public static final int f2648b = 100;

    /* renamed from: c */
    public static final String f2649c = "{\"oneWayTime\" : 0, \"totalSize\" : 0}";

    /* renamed from: a */
    public Map<String, String> f2650a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.stat.c$a */
    public static class a {

        /* renamed from: a */
        public static C2766c f2651a = new C2766c();
    }

    public C2766c() {
        this.f2650a = Collections.synchronizedMap(new LinkedHashMap<String, String>() { // from class: anetwork.channel.stat.NetworkStatCache$1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, String> entry) {
                if (size() > 100) {
                    return true;
                }
                return false;
            }
        });
    }

    /* renamed from: c */
    public static C2766c m2826c() {
        return a.f2651a;
    }

    @Override // anetwork.channel.stat.InterfaceC2764a
    /* renamed from: a */
    public void mo2823a(String str) {
        if (this.f2650a.containsKey(str)) {
            this.f2650a.put(str, f2649c);
        }
    }

    @Override // anetwork.channel.stat.InterfaceC2764a
    public String get(String str) {
        return this.f2650a.get(str);
    }

    @Override // anetwork.channel.stat.InterfaceC2764a
    /* renamed from: b */
    public void mo2824b(String str, StatisticData statisticData) {
        if (StringUtils.isBlank(str)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(48);
        sb2.append("{\"oneWayTime\" : ");
        sb2.append(statisticData.oneWayTime_ANet);
        sb2.append(", \"totalSize\" : ");
        sb2.append(statisticData.totalSize);
        sb2.append(C37850f.f139769d);
        this.f2650a.put(str, sb2.toString());
    }
}
