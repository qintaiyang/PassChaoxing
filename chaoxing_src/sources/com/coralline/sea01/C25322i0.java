package com.coralline.sea01;

import com.bangcle.everisk.core.PrivacyPolic;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25322i0 {

    /* renamed from: f */
    public static HashMap<PrivacyPolic, List> f96393f = new a();

    /* renamed from: a */
    public boolean f96394a;

    /* renamed from: b */
    public boolean f96395b;

    /* renamed from: c */
    public boolean f96396c;

    /* renamed from: d */
    public boolean f96397d = true;

    /* renamed from: e */
    public List f96398e = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i0$a */
    public static class a extends HashMap<PrivacyPolic, List> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.i0$a$a, reason: collision with other inner class name */
        public class C42183a extends ArrayList {
            public C42183a(a aVar) {
                add("getProvider");
                add("addTestProvider");
                add("setTestProviderEnabled");
                add("setTestProviderStatus");
                add("getLastKnownLocation");
                add("getLongitude");
                add("getLatitude");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.coralline.sea01.i0$a$b */
        public class b extends ArrayList {
            public b(a aVar) {
                add("getInstalledPackages");
                add("getInstalledApplications");
                add("getPackageListByShell");
            }
        }

        public a() {
            put(PrivacyPolic.LOCATION, new C42183a(this));
            put(PrivacyPolic.INSTALLED_PACKAGES, new b(this));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.i0$b */
    public static class b {

        /* renamed from: a */
        public static C25322i0 f96399a = new C25322i0(null);
    }

    /* renamed from: a */
    public void m103539a(List<PrivacyPolic> list) {
        Iterator<PrivacyPolic> it = list.iterator();
        while (it.hasNext()) {
            List list2 = f96393f.get(it.next());
            if (list2 != null) {
                this.f96398e.addAll(list2);
            }
        }
    }

    /* renamed from: a */
    public static C25322i0 m103538a() {
        return b.f96399a;
    }

    public /* synthetic */ C25322i0(a aVar) {
    }
}
