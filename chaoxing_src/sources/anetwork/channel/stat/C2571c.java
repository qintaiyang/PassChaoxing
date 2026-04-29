package anetwork.channel.stat;

import anet.channel.util.StringUtils;
import anetwork.channel.statist.StatisticData;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.stat.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2571c implements InterfaceC2569a {

    /* renamed from: b */
    public static final int f1918b = 100;

    /* renamed from: c */
    public static final String f1919c = "{\"oneWayTime\" : 0, \"totalSize\" : 0}";

    /* renamed from: a */
    public Map<String, String> f1920a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.stat.c$a */
    public static class a {

        /* renamed from: a */
        public static C2571c f1921a = new C2571c();
    }

    public C2571c() {
        this.f1920a = Collections.synchronizedMap(new LinkedHashMap<String, String>() { // from class: anetwork.channel.stat.NetworkStatCache$1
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
    public static C2571c m1890c() {
        return a.f1921a;
    }

    @Override // anetwork.channel.stat.InterfaceC2569a
    /* renamed from: a */
    public void mo1887a(String str) {
        if (this.f1920a.containsKey(str)) {
            this.f1920a.put(str, f1919c);
        }
    }

    @Override // anetwork.channel.stat.InterfaceC2569a
    public String get(String str) {
        return this.f1920a.get(str);
    }

    @Override // anetwork.channel.stat.InterfaceC2569a
    /* renamed from: b */
    public void mo1888b(String str, StatisticData statisticData) {
        if (StringUtils.isBlank(str)) {
            return;
        }
        StringBuilder sb = new StringBuilder(48);
        sb.append("{\"oneWayTime\" : ");
        sb.append(statisticData.oneWayTime_ANet);
        sb.append(", \"totalSize\" : ");
        sb.append(statisticData.totalSize);
        sb.append(C6273f.f19310d);
        this.f1920a.put(str, sb.toString());
    }
}
