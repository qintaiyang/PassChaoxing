package cn.fly.commons;

import android.text.TextUtils;
import anet.channel.request.Request;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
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
public class C2725b {

    /* renamed from: c */
    private static volatile C2725b f2888c;

    /* renamed from: a */
    private final File f2889a;

    /* renamed from: b */
    private byte[] f2890b;

    /* renamed from: d */
    private final HashMap<String, Object> f2891d;

    /* renamed from: a */
    public static C2725b m2917a() {
        if (f2888c == null) {
            synchronized (C2725b.class) {
                try {
                    if (f2888c == null) {
                        f2888c = new C2725b();
                    }
                } finally {
                }
            }
        }
        return f2888c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public byte[] m2920b() {
        if (this.f2890b == null) {
            try {
                this.f2890b = Arrays.copyOf(C2789o.m3336a("012_diflBfFfgdgicjfhjhcdkijdf").getBytes(Request.DEFAULT_CHARSET), 16);
            } catch (Throwable unused) {
            }
        }
        return this.f2890b;
    }

    /* renamed from: c */
    private void m2921c() {
        synchronized (this) {
            this.f2891d.clear();
            C2792r.m3360a(this.f2889a, m2920b(), this.f2891d);
        }
    }

    private C2725b() {
        HashMap<String, Object> map = new HashMap<>();
        this.f2891d = map;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C2789o.m3336a("005ZdlGccEdchf"));
        this.f2889a = dataCacheFile;
        if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
            try {
                Map<? extends String, ? extends Object> map2 = (Map) C2792r.m3351a(dataCacheFile, m2920b());
                if (map2 != null && !map2.isEmpty()) {
                    map.putAll(map2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m2923a(final String str, final Object obj) {
        C2721ac.f2838a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.b.1
            /* renamed from: a */
            public void m2925a() throws Throwable {
                synchronized (this) {
                    C2725b.this.f2891d.put(str, obj);
                    C2792r.m3360a(C2725b.this.f2889a, C2725b.this.m2920b(), C2725b.this.f2891d);
                }
            }
        });
    }

    /* renamed from: a */
    public void m2924a(String str, String str2) {
        if (this.f2891d.isEmpty()) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(C2789o.m3336a("004jgdi"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            map.put(C2789o.m3336a("0053dfdkdc[fg"), DH.SyncMtd.getModel());
            if (!TextUtils.isEmpty(str2)) {
                map.put(C2789o.m3336a("004<dcdgdidc"), str2);
            }
            map.put("usridt", C2722ad.m2842i());
            map.put(C2789o.m3336a("004Qdfdkdidc"), str);
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = this.f2891d.values().iterator();
            while (it.hasNext()) {
                arrayList.add((HashMap) it.next());
            }
            map.put(C2789o.m3336a("005HdcOdid%fi"), arrayList);
            map.put(C2789o.m3336a("005i<dkehDfe"), null);
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 15000;
            if ("200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, (HashMap) null, map, C2784j.m3284a().m3292a("gclg") + "/v6/gcl", false)).get(C2789o.m3336a("0063fiPidi1dgfi"))))) {
                m2921c();
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
