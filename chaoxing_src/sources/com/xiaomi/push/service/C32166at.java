package com.xiaomi.push.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.C31983eg;
import com.xiaomi.push.C31984eh;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.at */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32166at {

    /* renamed from: a */
    private final ConcurrentHashMap<String, c> f124066a = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.at$a */
    public static class a extends XMPushService.AbstractC32134j {
        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public void mo129525a() {
            C32166at.m130884a().m130886a();
        }

        public a() {
            super(17);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
        /* renamed from: a */
        public String mo129524a() {
            return "RecordTimeManager clear";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.at$b */
    public static class b {

        /* renamed from: a */
        private static final C32166at f124067a = new C32166at();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.at$c */
    public static class c {

        /* renamed from: a */
        long f124068a;

        /* renamed from: b */
        long f124069b;

        /* renamed from: c */
        long f124070c;

        /* renamed from: d */
        long f124071d;

        private c() {
        }

        /* renamed from: a */
        public long m130891a() {
            long j11 = this.f124070c;
            long j12 = this.f124069b;
            if (j11 > j12) {
                return j11 - j12;
            }
            return 0L;
        }

        /* renamed from: b */
        public long m130892b() {
            long j11 = this.f124071d;
            long j12 = this.f124070c;
            if (j11 > j12) {
                return j11 - j12;
            }
            return 0L;
        }
    }

    /* renamed from: a */
    public static C32166at m130884a() {
        return b.f124067a;
    }

    /* renamed from: a */
    public void m130886a() {
        if (this.f124066a.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, c>> it = this.f124066a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, c> next = it.next();
            if (next == null || next.getValue() == null) {
                it.remove();
            } else {
                c value = next.getValue();
                if (Math.abs(SystemClock.elapsedRealtime() - value.f124069b) > 10000) {
                    m130885a(next.getKey(), value);
                    it.remove();
                }
            }
        }
    }

    /* renamed from: b */
    public void m130889b(String str, long j11) {
        c cVarRemove = this.f124066a.remove(str);
        if (cVarRemove != null) {
            cVarRemove.f124071d = j11;
            m130885a(str, cVarRemove);
        }
    }

    /* renamed from: a */
    public void m130888a(String str, long j11, long j12) {
        c cVar = new c();
        cVar.f124068a = j12;
        cVar.f124069b = j11;
        this.f124066a.put(str, cVar);
    }

    /* renamed from: a */
    public void m130887a(String str, long j11) {
        c cVar = this.f124066a.get(str);
        if (cVar != null) {
            cVar.f124070c = j11;
        }
    }

    /* renamed from: a */
    private void m130885a(String str, c cVar) {
        if (TextUtils.isEmpty(str) || cVar == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("xmsfVC", Long.valueOf(cVar.f124068a));
        map.put("packetId", str);
        map.put("pTime", Long.valueOf(cVar.m130891a()));
        map.put("bTime", Long.valueOf(cVar.m130892b()));
        C31984eh.m129478a().mo129476a(new C31983eg("msg_process_time", map));
    }
}
