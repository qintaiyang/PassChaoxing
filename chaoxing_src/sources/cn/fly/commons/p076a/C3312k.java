package cn.fly.commons.p076a;

import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3387n;
import cn.fly.tools.C3463c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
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
public class C3312k extends AbstractRunnableC3304c {

    /* renamed from: c */
    private String f4733c;

    /* renamed from: d */
    private long f4734d;

    /* renamed from: e */
    private ArrayList<HashMap<String, String>> f4735e;

    public C3312k() {
        super(C3313l.m6341a("002ke"), 0L, C3313l.m6341a("004keEgjek"), 300L, AbstractRunnableC3304c.m6265a(C3313l.m6341a("002ke"), (Long) 0L));
        this.f4733c = null;
        this.f4734d = 0L;
        this.f4735e = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), C3387n.f5116c, true);
            if (!dataCacheFile.getParentFile().exists()) {
                dataCacheFile.getParentFile().mkdirs();
            }
            if (!dataCacheFile.exists()) {
                dataCacheFile.createNewFile();
            }
            this.f4733c = dataCacheFile.getAbsolutePath();
            this.f4734d = C3322ae.m6432b().m6450b(C3322ae.f4807b, -1L);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: n */
    private boolean m6338n() {
        try {
            File file = new File(this.f4733c);
            file.delete();
            file.createNewFile();
            return true;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return false;
        }
    }

    /* renamed from: b */
    private HashMap<String, String> m6335b(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, String> next = it.next();
            if (str.equals(next.get(C3313l.m6341a("003kTfifk")))) {
                return next;
            }
        }
        return new HashMap<>();
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        C3479DH.requester(FlySDK.getContext()).getIAForce(false, false).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.k.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                ArrayList arrayListM6327a = C3312k.this.m6327a(dHResponse.getIAForce(new int[0]));
                if (!TextUtils.isEmpty(C3312k.this.f4733c)) {
                    C3312k c3312k = C3312k.this;
                    c3312k.m6329a((ArrayList<HashMap<String, String>>) arrayListM6327a, c3312k.f4733c, Data.MD5(C3479DH.SyncMtd.getModelForFly()));
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - C3312k.this.f4734d < ((Long) C3312k.this.m6270a(C3313l.m6341a("005ke[fk-ek"), (String) 3600L)).longValue() * 1000 || !C3312k.this.m6337b((ArrayList<HashMap<String, String>>) arrayListM6327a)) {
                    return;
                }
                C3312k.this.f4734d = C3322ae.m6432b().m6450b(C3322ae.f4807b, -1L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m6327a(ArrayList<HashMap<String, String>> arrayList) throws Throwable {
        ArrayList<HashMap<String, String>> arrayListM6325a = !TextUtils.isEmpty(this.f4733c) ? m6325a(this.f4733c, Data.MD5(C3479DH.SyncMtd.getModelForFly())) : null;
        if (arrayListM6325a == null) {
            arrayListM6325a = new ArrayList<>();
        }
        if (arrayListM6325a.isEmpty()) {
            C3322ae.m6432b().m6442a("key_rcdat", System.currentTimeMillis());
        }
        ArrayList<HashMap<String, String>> arrayList2 = this.f4735e;
        if (arrayList2 == null || arrayList2.isEmpty() || C3327c.f4846a) {
            C3327c.f4846a = false;
            this.f4735e = arrayList;
        }
        ArrayList<HashMap<String, String>> arrayList3 = this.f4735e;
        if (arrayList3 != null) {
            for (int i11 = 0; i11 < arrayList3.size(); i11++) {
                HashMap<String, String> map = arrayList3.get(i11);
                String str = map != null ? map.get(C3313l.m6341a("003k=fifk")) : null;
                if (!TextUtils.isEmpty(str) && m6330a(str)) {
                    HashMap<String, String> mapM6335b = m6335b(arrayListM6325a, str);
                    mapM6335b.put(C3313l.m6341a("003k0fifk"), str);
                    mapM6335b.put(C3313l.m6341a("004feTegUg"), map.get(C3313l.m6341a("004feTegUg")));
                    mapM6335b.put(C3313l.m6341a("007.ee;g.ekgjejel@f"), map.get(C3313l.m6341a("007.ee;g.ekgjejel@f")));
                    int i12 = mapM6335b.get(C3313l.m6341a("008Tekeh2fj+ejegNg)gj")) == null ? 0 : Integer.parseInt(String.valueOf(mapM6335b.get(C3313l.m6341a("008Tekeh2fj+ejegNg)gj"))));
                    mapM6335b.put(C3313l.m6341a("008:ekehEfj6ejeg2gZgj"), (i12 + mo6291m()) + "");
                    if (!m6331a(arrayListM6325a, str)) {
                        arrayListM6325a.add(mapM6335b);
                    }
                }
            }
        }
        return arrayListM6325a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m6337b(ArrayList<HashMap<String, String>> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return false;
        }
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put(C3313l.m6341a("008Yek[gdSeleked)ej"), Long.valueOf(C3322ae.m6432b().m6450b("key_rcdat", -1L)));
            m6274a(0L, "PRTMT", arrayList, map, false);
        } catch (Throwable unused) {
        }
        C3322ae.m6432b().m6442a(C3322ae.f4807b, System.currentTimeMillis());
        return m6338n();
    }

    /* renamed from: b */
    private static ArrayList<HashMap<String, String>> m6334b(String str) {
        try {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    arrayList.add(HashonHelper.fromJson(jSONArray.getJSONObject(i11).toString()));
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return new ArrayList<>();
        }
    }

    /* renamed from: a */
    private boolean m6330a(final String str) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C3479DH.requester(FlySDK.getContext()).getMpfof(true, str, 0).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.a.k.2
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                boolean z11 = false;
                Object mpfof = dHResponse.getMpfof(new int[0]);
                if (mpfof == null) {
                    atomicBoolean.set(false);
                    return;
                }
                ApplicationInfo applicationInfoM7896a = C3463c.m7896a(mpfof, str);
                if (applicationInfoM7896a != null) {
                    int i11 = applicationInfoM7896a.flags;
                    boolean z12 = (i11 & 1) == 0 && (i11 & 128) == 0;
                    boolean z13 = (i11 & 2097152) == 0;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if (z12 && z13) {
                        z11 = true;
                    }
                    atomicBoolean2.set(z11);
                }
            }
        });
        return atomicBoolean.get();
    }

    /* renamed from: a */
    private boolean m6331a(ArrayList<HashMap<String, String>> arrayList, String str) {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().get(C3313l.m6341a("003k,fifk")))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6329a(ArrayList<HashMap<String, String>> arrayList, String str, String str2) throws IOException {
        ResHelper.writeToFileNoCompress(new File(str), m6332a(str2, arrayList));
    }

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> m6325a(String str, String str2) {
        return m6326a(str2, ResHelper.readFromFileNoCompress(new File(str)));
    }

    /* renamed from: a */
    private static byte[] m6332a(String str, ArrayList<HashMap<String, String>> arrayList) {
        new HashonHelper();
        String strFromObject = HashonHelper.fromObject(arrayList);
        try {
            return Data.AES128Encode(str, strFromObject);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return strFromObject.getBytes();
        }
    }

    /* renamed from: a */
    private static ArrayList<HashMap<String, String>> m6326a(String str, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    return m6334b(Data.AES128PaddingDecode(str.getBytes("UTF-8"), bArr));
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
                return new ArrayList<>();
            }
        }
        return new ArrayList<>();
    }
}
