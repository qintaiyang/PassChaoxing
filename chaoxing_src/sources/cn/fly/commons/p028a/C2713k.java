package cn.fly.commons.p028a;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import anet.channel.request.Request;
import cn.fly.FlySDK;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2788n;
import cn.fly.tools.C2848c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* renamed from: cn.fly.commons.a.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2713k extends AbstractRunnableC2705c {

    /* renamed from: c */
    private String f2784c;

    /* renamed from: d */
    private long f2785d;

    /* renamed from: e */
    private ArrayList<HashMap<String, String>> f2786e;

    public C2713k() {
        super(C2714l.m2750a("002ke"), 0L, C2714l.m2750a("004keEgjek"), 300L, AbstractRunnableC2705c.m2669a(C2714l.m2750a("002ke"), (Long) 0L));
        this.f2784c = null;
        this.f2785d = 0L;
        this.f2786e = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C2788n.f3167c, true);
            if (!dataCacheFile.getParentFile().exists()) {
                dataCacheFile.getParentFile().mkdirs();
            }
            if (!dataCacheFile.exists()) {
                dataCacheFile.createNewFile();
            }
            this.f2784c = dataCacheFile.getAbsolutePath();
            this.f2785d = C2723ae.m2847b().m2865b(C2723ae.f2858b, -1L);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: n */
    private boolean m2747n() {
        try {
            File file = new File(this.f2784c);
            file.delete();
            file.createNewFile();
            return true;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    /* renamed from: b */
    private HashMap<String, String> m2744b(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, String> next = it.next();
            if (str.equals(next.get(C2714l.m2750a("003kTfifk")))) {
                return next;
            }
        }
        return new HashMap<>();
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        DH.requester(FlySDK.getContext()).getIAForce(false, false).request(new DH.DHResponder() { // from class: cn.fly.commons.a.k.1
            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                ArrayList arrayListM2736a = C2713k.this.m2736a((ArrayList<HashMap<String, String>>) dHResponse.getIAForce(new int[0]));
                if (!TextUtils.isEmpty(C2713k.this.f2784c)) {
                    C2713k c2713k = C2713k.this;
                    c2713k.m2738a((ArrayList<HashMap<String, String>>) arrayListM2736a, c2713k.f2784c, Data.MD5(DH.SyncMtd.getModelForFly()));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - C2713k.this.f2785d < ((Long) C2713k.this.m2674a(C2714l.m2750a("005ke[fk-ek"), (String) 3600L)).longValue() * 1000 || !C2713k.this.m2746b((ArrayList<HashMap<String, String>>) arrayListM2736a)) {
                    return;
                }
                C2713k.this.f2785d = C2723ae.m2847b().m2865b(C2723ae.f2858b, -1L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m2736a(ArrayList<HashMap<String, String>> arrayList) throws Throwable {
        ArrayList<HashMap<String, String>> arrayListM2734a = !TextUtils.isEmpty(this.f2784c) ? m2734a(this.f2784c, Data.MD5(DH.SyncMtd.getModelForFly())) : null;
        if (arrayListM2734a == null) {
            arrayListM2734a = new ArrayList<>();
        }
        if (arrayListM2734a.isEmpty()) {
            C2723ae.m2847b().m2857a("key_rcdat", System.currentTimeMillis());
        }
        ArrayList<HashMap<String, String>> arrayList2 = this.f2786e;
        if (arrayList2 == null || arrayList2.isEmpty() || C2728c.f2897a) {
            C2728c.f2897a = false;
            this.f2786e = arrayList;
        }
        ArrayList<HashMap<String, String>> arrayList3 = this.f2786e;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                HashMap<String, String> map = arrayList3.get(i2);
                String str = map != null ? map.get(C2714l.m2750a("003k=fifk")) : null;
                if (!TextUtils.isEmpty(str) && m2739a(str)) {
                    HashMap<String, String> mapM2744b = m2744b(arrayListM2734a, str);
                    mapM2744b.put(C2714l.m2750a("003k0fifk"), str);
                    mapM2744b.put(C2714l.m2750a("004feTegUg"), map.get(C2714l.m2750a("004feTegUg")));
                    mapM2744b.put(C2714l.m2750a("007.ee;g.ekgjejel@f"), map.get(C2714l.m2750a("007.ee;g.ekgjejel@f")));
                    int i3 = mapM2744b.get(C2714l.m2750a("008Tekeh2fj+ejegNg)gj")) == null ? 0 : Integer.parseInt(String.valueOf(mapM2744b.get(C2714l.m2750a("008Tekeh2fj+ejegNg)gj"))));
                    mapM2744b.put(C2714l.m2750a("008:ekehEfj6ejeg2gZgj"), (i3 + mo2695m()) + "");
                    if (!m2740a(arrayListM2734a, str)) {
                        arrayListM2734a.add(mapM2744b);
                    }
                }
            }
        }
        return arrayListM2734a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m2746b(ArrayList<HashMap<String, String>> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2714l.m2750a("008Yek[gdSeleked)ej"), Long.valueOf(C2723ae.m2847b().m2865b("key_rcdat", -1L)));
            m2678a(0L, "PRTMT", arrayList, map, false);
        } catch (Throwable unused) {
        }
        C2723ae.m2847b().m2857a(C2723ae.f2858b, System.currentTimeMillis());
        return m2747n();
    }

    /* renamed from: b */
    private static ArrayList<HashMap<String, String>> m2743b(String str) {
        try {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(HashonHelper.fromJson(jSONArray.getJSONObject(i2).toString()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return new ArrayList<>();
        }
    }

    /* renamed from: a */
    private boolean m2739a(final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        DH.requester(FlySDK.getContext()).getMpfof(true, str, 0).request(new DH.DHResponder() { // from class: cn.fly.commons.a.k.2
            public void onResponse(DH.DHResponse dHResponse) {
                boolean z = false;
                Object mpfof = dHResponse.getMpfof(new int[0]);
                if (mpfof == null) {
                    atomicBoolean.set(false);
                    return;
                }
                ApplicationInfo applicationInfoM4007a = C2848c.m4007a(mpfof, str);
                if (applicationInfoM4007a != null) {
                    int i2 = applicationInfoM4007a.flags;
                    boolean z2 = (i2 & 1) == 0 && (i2 & 128) == 0;
                    boolean z3 = (i2 & 2097152) == 0;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (z2 && z3) {
                        z = true;
                    }
                    atomicBoolean2.set(z);
                }
            }
        });
        return atomicBoolean.get();
    }

    /* renamed from: a */
    private boolean m2740a(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().get(C2714l.m2750a("003k,fifk")))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2738a(ArrayList<HashMap<String, String>> arrayList, String str, String str2) {
        ResHelper.writeToFileNoCompress(new File(str), m2741a(str2, arrayList));
    }

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> m2734a(String str, String str2) {
        return m2735a(str2, ResHelper.readFromFileNoCompress(new File(str)));
    }

    /* renamed from: a */
    private static byte[] m2741a(String str, ArrayList<HashMap<String, String>> arrayList) {
        new HashonHelper();
        String strFromObject = HashonHelper.fromObject(arrayList);
        try {
            return Data.AES128Encode(str, strFromObject);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return strFromObject.getBytes();
        }
    }

    /* renamed from: a */
    private static ArrayList<HashMap<String, String>> m2735a(String str, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return m2743b(Data.AES128PaddingDecode(str.getBytes(Request.DEFAULT_CHARSET), bArr));
                }
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }
}
