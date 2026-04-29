package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.C25653da;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25632cg {

    /* renamed from: a */
    final C25653da f97944a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cg$a */
    public static final class a implements C25653da.a {

        /* renamed from: b */
        final /* synthetic */ Map f97946b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC39210l f97947c;

        public a(Map map, InterfaceC39210l interfaceC39210l) {
            this.f97946b = map;
            this.f97947c = interfaceC39210l;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.C25653da.a
        /* renamed from: a */
        public void mo104786a(long j11, long j12) {
            int iIntValue;
            Pair pair = (Pair) this.f97946b.get(Long.valueOf(j11));
            if (pair != null) {
                int iIntValue2 = ((Number) pair.component1()).intValue();
                int iIntValue3 = ((Number) pair.component2()).intValue();
                iIntValue = ((Number) this.f97947c.invoke(Long.valueOf(j11))).intValue();
                this.f97946b.put(Long.valueOf(j11), C35632j1.m144207a(Integer.valueOf(iIntValue2 + iIntValue), Integer.valueOf(iIntValue3 + 1)));
            } else {
                iIntValue = -1;
            }
            if (j12 != 0) {
                List listM142546U = C35381h0.m142546U(Long.valueOf(j11));
                while (j12 != 0) {
                    if (this.f97946b.containsKey(Long.valueOf(j12))) {
                        Iterator it = listM142546U.iterator();
                        while (it.hasNext()) {
                            C25632cg.this.f97944a.m104912a(((Number) it.next()).longValue(), j12);
                        }
                        if (iIntValue == -1) {
                            iIntValue = ((Number) this.f97947c.invoke(Long.valueOf(j11))).intValue();
                        }
                        Pair pair2 = (Pair) C35391k1.m142618K(this.f97946b, Long.valueOf(j12));
                        this.f97946b.put(Long.valueOf(j12), C35632j1.m144207a(Integer.valueOf(((Number) pair2.component1()).intValue() + iIntValue), Integer.valueOf(((Number) pair2.component2()).intValue() + 1)));
                        listM142546U.clear();
                    } else {
                        listM142546U.add(Long.valueOf(j12));
                    }
                    j12 = C25632cg.this.f97944a.m104916b(j12);
                }
                Iterator it2 = listM142546U.iterator();
                while (it2.hasNext()) {
                    C25632cg.this.f97944a.m104912a(((Number) it2.next()).longValue(), 0L);
                }
            }
        }
    }

    public C25632cg() {
        this(0, 1);
    }

    /* renamed from: a */
    public final boolean m104785a(long j11, long j12) {
        int iM104911a = this.f97944a.m104911a(j11);
        boolean z11 = iM104911a != -1;
        if (z11) {
            long j13 = 0;
            if (j12 != 0) {
                long j14 = this.f97944a.f98123b[iM104911a];
                if (j14 != 0) {
                    C25656dd c25656dd = new C25656dd(0, 1);
                    long j15 = j14;
                    while (j15 != j13) {
                        c25656dd.m104937a(j15);
                        long j16 = j13;
                        int iM104911a2 = this.f97944a.m104911a(j15);
                        if (iM104911a2 == -1) {
                            throw new IllegalStateException("Did not find dominator for " + j15 + " when going through the dominator chain for " + j14 + ": " + c25656dd);
                        }
                        j15 = this.f97944a.f98123b[iM104911a2];
                        j13 = j16;
                    }
                    long j17 = j13;
                    long j18 = j12;
                    while (j18 != j17 && !c25656dd.m104938b(j18)) {
                        int iM104911a3 = this.f97944a.m104911a(j18);
                        if (iM104911a3 == -1) {
                            throw new IllegalStateException("Did not find dominator for " + j18 + " when going through the dominator chain for " + j12);
                        }
                        j18 = this.f97944a.f98123b[iM104911a3];
                    }
                    this.f97944a.m104912a(j11, j18);
                }
                return z11;
            }
        }
        this.f97944a.m104912a(j11, j12);
        return z11;
    }

    public C25632cg(int i11) {
        this.f97944a = new C25653da(i11);
    }

    public /* synthetic */ C25632cg(int i11, int i12) {
        this((i12 & 1) != 0 ? 4 : i11);
    }

    @NotNull
    /* renamed from: a */
    public final Map<Long, Pair<Integer, Integer>> m104784a(@NotNull Set<Long> retainedObjectIds, @NotNull InterfaceC39210l<? super Long, Integer> computeSize) {
        C35645f0.m144276p(retainedObjectIds, "retainedObjectIds");
        C35645f0.m144276p(computeSize, "computeSize");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = retainedObjectIds.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Long.valueOf(((Number) it.next()).longValue()), C35632j1.m144207a(0, 0));
        }
        this.f97944a.m104914a(new a(linkedHashMap, computeSize));
        this.f97944a.m104918c();
        return linkedHashMap;
    }
}
