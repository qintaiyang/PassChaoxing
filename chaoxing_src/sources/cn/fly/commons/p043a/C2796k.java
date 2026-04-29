package cn.fly.commons.p043a;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2871n;
import cn.fly.tools.C2947c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* renamed from: cn.fly.commons.a.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2796k extends AbstractRunnableC2788c {

    /* renamed from: c */
    private String f3026c;

    /* renamed from: d */
    private long f3027d;

    /* renamed from: e */
    private ArrayList<HashMap<String, String>> f3028e;

    public C2796k() {
        super(C2797l.m3050a("002ke"), 0L, C2797l.m3050a("004keEgjek"), 300L, AbstractRunnableC2788c.m2974a(C2797l.m3050a("002ke"), (Long) 0L));
        this.f3026c = null;
        this.f3027d = 0L;
        this.f3028e = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C2871n.f3409c, true);
            if (!dataCacheFile.getParentFile().exists()) {
                dataCacheFile.getParentFile().mkdirs();
            }
            if (!dataCacheFile.exists()) {
                dataCacheFile.createNewFile();
            }
            this.f3026c = dataCacheFile.getAbsolutePath();
            this.f3027d = C2806ae.m3141b().m3159b(C2806ae.f3100b, -1L);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: n */
    private boolean m3047n() {
        try {
            File file = new File(this.f3026c);
            file.delete();
            file.createNewFile();
            return true;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return false;
        }
    }

    /* renamed from: b */
    private HashMap<String, String> m3044b(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, String> next = it.next();
            if (str.equals(next.get(C2797l.m3050a("003kTfifk")))) {
                return next;
            }
        }
        return new HashMap<>();
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        C2963DH.requester(FlySDK.getContext()).getIAForce(false, false).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.k.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                ArrayList arrayListM3036a = C2796k.this.m3036a(dHResponse.getIAForce(new int[0]));
                if (!TextUtils.isEmpty(C2796k.this.f3026c)) {
                    C2796k c2796k = C2796k.this;
                    c2796k.m3038a((ArrayList<HashMap<String, String>>) arrayListM3036a, c2796k.f3026c, Data.MD5(C2963DH.SyncMtd.getModelForFly()));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - C2796k.this.f3027d < ((Long) C2796k.this.m2979a(C2797l.m3050a("005ke[fk-ek"), (String) 3600L)).longValue() * 1000 || !C2796k.this.m3046b((ArrayList<HashMap<String, String>>) arrayListM3036a)) {
                    return;
                }
                C2796k.this.f3027d = C2806ae.m3141b().m3159b(C2806ae.f3100b, -1L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m3036a(ArrayList<HashMap<String, String>> arrayList) throws Throwable {
        ArrayList<HashMap<String, String>> arrayListM3034a = !TextUtils.isEmpty(this.f3026c) ? m3034a(this.f3026c, Data.MD5(C2963DH.SyncMtd.getModelForFly())) : null;
        if (arrayListM3034a == null) {
            arrayListM3034a = new ArrayList<>();
        }
        if (arrayListM3034a.isEmpty()) {
            C2806ae.m3141b().m3151a("key_rcdat", System.currentTimeMillis());
        }
        ArrayList<HashMap<String, String>> arrayList2 = this.f3028e;
        if (arrayList2 == null || arrayList2.isEmpty() || C2811c.f3139a) {
            C2811c.f3139a = false;
            this.f3028e = arrayList;
        }
        ArrayList<HashMap<String, String>> arrayList3 = this.f3028e;
        if (arrayList3 != null) {
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                HashMap<String, String> map = arrayList3.get(i9);
                String str = map != null ? map.get(C2797l.m3050a("003k=fifk")) : null;
                if (!TextUtils.isEmpty(str) && m3039a(str)) {
                    HashMap<String, String> mapM3044b = m3044b(arrayListM3034a, str);
                    mapM3044b.put(C2797l.m3050a("003k0fifk"), str);
                    mapM3044b.put(C2797l.m3050a("004feTegUg"), map.get(C2797l.m3050a("004feTegUg")));
                    mapM3044b.put(C2797l.m3050a("007.ee;g.ekgjejel@f"), map.get(C2797l.m3050a("007.ee;g.ekgjejel@f")));
                    int i10 = mapM3044b.get(C2797l.m3050a("008Tekeh2fj+ejegNg)gj")) == null ? 0 : Integer.parseInt(String.valueOf(mapM3044b.get(C2797l.m3050a("008Tekeh2fj+ejegNg)gj"))));
                    mapM3044b.put(C2797l.m3050a("008:ekehEfj6ejeg2gZgj"), (i10 + mo3000m()) + "");
                    if (!m3040a(arrayListM3034a, str)) {
                        arrayListM3034a.add(mapM3044b);
                    }
                }
            }
        }
        return arrayListM3034a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m3046b(ArrayList<HashMap<String, String>> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C2797l.m3050a("008Yek[gdSeleked)ej"), Long.valueOf(C2806ae.m3141b().m3159b("key_rcdat", -1L)));
            m2983a(0L, "PRTMT", arrayList, map, false);
        } catch (Throwable unused) {
        }
        C2806ae.m3141b().m3151a(C2806ae.f3100b, System.currentTimeMillis());
        return m3047n();
    }

    /* renamed from: b */
    private static ArrayList<HashMap<String, String>> m3043b(String str) {
        try {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                    arrayList.add(HashonHelper.fromJson(jSONArray.getJSONObject(i9).toString()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return new ArrayList<>();
        }
    }

    /* renamed from: a */
    private boolean m3039a(final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C2963DH.requester(FlySDK.getContext()).getMpfof(true, str, 0).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.a.k.2
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                boolean z9 = false;
                Object mpfof = dHResponse.getMpfof(new int[0]);
                if (mpfof == null) {
                    atomicBoolean.set(false);
                    return;
                }
                ApplicationInfo applicationInfoM4605a = C2947c.m4605a(mpfof, str);
                if (applicationInfoM4605a != null) {
                    int i9 = applicationInfoM4605a.flags;
                    boolean z10 = (i9 & 1) == 0 && (i9 & 128) == 0;
                    boolean z11 = (i9 & 2097152) == 0;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (z10 && z11) {
                        z9 = true;
                    }
                    atomicBoolean2.set(z9);
                }
            }
        });
        return atomicBoolean.get();
    }

    /* renamed from: a */
    private boolean m3040a(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().get(C2797l.m3050a("003k,fifk")))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3038a(ArrayList<HashMap<String, String>> arrayList, String str, String str2) throws IOException {
        ResHelper.writeToFileNoCompress(new File(str), m3041a(str2, arrayList));
    }

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> m3034a(String str, String str2) {
        return m3035a(str2, ResHelper.readFromFileNoCompress(new File(str)));
    }

    /* renamed from: a */
    private static byte[] m3041a(String str, ArrayList<HashMap<String, String>> arrayList) {
        new HashonHelper();
        String strFromObject = HashonHelper.fromObject(arrayList);
        try {
            return Data.AES128Encode(str, strFromObject);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return strFromObject.getBytes();
        }
    }

    /* renamed from: a */
    private static ArrayList<HashMap<String, String>> m3035a(String str, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return m3043b(Data.AES128PaddingDecode(str.getBytes("UTF-8"), bArr));
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4645w(th);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }
}
