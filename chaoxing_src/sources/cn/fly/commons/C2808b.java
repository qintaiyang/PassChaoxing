package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: cn.fly.commons.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2808b {

    /* renamed from: c */
    private static volatile C2808b f3130c;

    /* renamed from: a */
    private final File f3131a;

    /* renamed from: b */
    private byte[] f3132b;

    /* renamed from: d */
    private final HashMap<String, Object> f3133d;

    /* renamed from: a */
    public static C2808b m3207a() {
        if (f3130c == null) {
            synchronized (C2808b.class) {
                try {
                    if (f3130c == null) {
                        f3130c = new C2808b();
                    }
                } finally {
                }
            }
        }
        return f3130c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public byte[] m3210b() {
        if (this.f3132b == null) {
            try {
                this.f3132b = Arrays.copyOf(C2872o.m3608a("012_diflBfFfgdgicjfhjhcdkijdf").getBytes("UTF-8"), 16);
            } catch (Throwable unused) {
            }
        }
        return this.f3132b;
    }

    /* renamed from: c */
    private void m3211c() {
        synchronized (this) {
            this.f3133d.clear();
            C2875r.m3632a(this.f3131a, m3210b(), this.f3133d);
        }
    }

    private C2808b() {
        HashMap<String, Object> map = new HashMap<>();
        this.f3133d = map;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C2872o.m3608a("005ZdlGccEdchf"));
        this.f3131a = dataCacheFile;
        if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
            try {
                Map<? extends String, ? extends Object> map2 = (Map) C2875r.m3623a(dataCacheFile, m3210b());
                if (map2 != null && !map2.isEmpty()) {
                    map.putAll(map2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m3213a(final String str, final Object obj) {
        C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.b.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3008i
            /* renamed from: a */
            public void mo2871a() throws Throwable {
                synchronized (this) {
                    C2808b.this.f3133d.put(str, obj);
                    C2875r.m3632a(C2808b.this.f3131a, C2808b.this.m3210b(), C2808b.this.f3133d);
                }
            }
        });
    }

    /* renamed from: a */
    public void m3214a(String str, String str2) {
        if (this.f3133d.isEmpty()) {
            return;
        }
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2872o.m3608a("004jgdi"), Integer.valueOf(C2963DH.SyncMtd.getPlatformCode()));
            map.put(C2872o.m3608a("0053dfdkdc[fg"), C2963DH.SyncMtd.getModel());
            if (!TextUtils.isEmpty(str2)) {
                map.put(C2872o.m3608a("004<dcdgdidc"), str2);
            }
            map.put("usridt", C2805ad.m3137i());
            map.put(C2872o.m3608a("004Qdfdkdidc"), str);
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = this.f3133d.values().iterator();
            while (it.hasNext()) {
                arrayList.add((HashMap) it.next());
            }
            map.put(C2872o.m3608a("005HdcOdid%fi"), arrayList);
            map.put(C2872o.m3608a("005i<dkehDfe"), null);
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 15000;
            if ("200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, null, map, C2867j.m3556a().m3564a("gclg") + "/v6/gcl", false)).get(C2872o.m3608a("0063fiPidi1dgfi"))))) {
                m3211c();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }
}
