package cn.fly.commons;

import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: cn.fly.commons.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3324b {

    /* renamed from: c */
    private static volatile C3324b f4837c;

    /* renamed from: a */
    private final File f4838a;

    /* renamed from: b */
    private byte[] f4839b;

    /* renamed from: d */
    private final HashMap<String, Object> f4840d;

    /* renamed from: a */
    public static C3324b m6498a() {
        if (f4837c == null) {
            synchronized (C3324b.class) {
                try {
                    if (f4837c == null) {
                        f4837c = new C3324b();
                    }
                } finally {
                }
            }
        }
        return f4837c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public byte[] m6501b() {
        if (this.f4839b == null) {
            try {
                this.f4839b = Arrays.copyOf(C3388o.m6899a("012_diflBfFfgdgicjfhjhcdkijdf").getBytes("UTF-8"), 16);
            } catch (Throwable unused) {
            }
        }
        return this.f4839b;
    }

    /* renamed from: c */
    private void m6502c() {
        synchronized (this) {
            this.f4840d.clear();
            C3391r.m6923a(this.f4838a, m6501b(), this.f4840d);
        }
    }

    private C3324b() {
        HashMap<String, Object> map = new HashMap<>();
        this.f4840d = map;
        File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C3388o.m6899a("005ZdlGccEdchf"));
        this.f4838a = dataCacheFile;
        if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
            try {
                Map<? extends String, ? extends Object> map2 = (Map) C3391r.m6914a(dataCacheFile, m6501b());
                if (map2 != null && !map2.isEmpty()) {
                    map.putAll(map2);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public void m6504a(final String str, final Object obj) {
        C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.b.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() throws Throwable {
                synchronized (this) {
                    C3324b.this.f4840d.put(str, obj);
                    C3391r.m6923a(C3324b.this.f4838a, C3324b.this.m6501b(), C3324b.this.f4840d);
                }
            }
        });
    }

    /* renamed from: a */
    public void m6505a(String str, String str2) {
        if (this.f4840d.isEmpty()) {
            return;
        }
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3388o.m6899a("004jgdi"), Integer.valueOf(C3479DH.SyncMtd.getPlatformCode()));
            map.put(C3388o.m6899a("0053dfdkdc[fg"), C3479DH.SyncMtd.getModel());
            if (!TextUtils.isEmpty(str2)) {
                map.put(C3388o.m6899a("004<dcdgdidc"), str2);
            }
            map.put("usridt", C3321ad.m6428i());
            map.put(C3388o.m6899a("004Qdfdkdidc"), str);
            ArrayList arrayList = new ArrayList();
            Iterator<Object> it = this.f4840d.values().iterator();
            while (it.hasNext()) {
                arrayList.add((HashMap) it.next());
            }
            map.put(C3388o.m6899a("005HdcOdid%fi"), arrayList);
            map.put(C3388o.m6899a("005i<dkehDfe"), null);
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 15000;
            if (BasicPushStatus.SUCCESS_CODE.equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, null, map, C3383j.m6847a().m6855a("gclg") + "/v6/gcl", false)).get(C3388o.m6899a("0063fiPidi1dgfi"))))) {
                m6502c();
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }
}
