package cn.fly.commons;

import android.content.pm.ApplicationInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import cn.fly.FlySDK;
import cn.fly.commons.C3301a;
import cn.fly.commons.C3327c;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.C3463c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p085a.C3440f;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.Data;
import com.chaoxing.mobile.office.utils.C20074a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.joda.time.DateTimeConstants;

/* renamed from: cn.fly.commons.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3319ab {

    /* renamed from: e */
    private static volatile C3319ab f4763e;

    /* renamed from: f */
    private HashMap<String, Integer> f4768f;

    /* renamed from: a */
    private volatile String f4764a = null;

    /* renamed from: b */
    private volatile String f4765b = null;

    /* renamed from: c */
    private volatile String f4766c = null;

    /* renamed from: d */
    private volatile String f4767d = null;

    /* renamed from: g */
    private final byte[] f4769g = new byte[0];

    /* renamed from: h */
    private final byte[] f4770h = new byte[0];

    /* renamed from: i */
    private AtomicBoolean f4771i = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public String m6403m() {
        long j11;
        final String[] strArr = new String[1];
        if (C3327c.m6545a(C3313l.m6341a("003ehh"))) {
            try {
                String strM6451b = C3322ae.m6432b().m6451b("key_pddt", (String) null);
                strArr[0] = strM6451b;
                if (!TextUtils.isEmpty(strM6451b)) {
                    long jM6450b = C3322ae.m6432b().m6450b("key_lgpdt", 0L);
                    try {
                        j11 = Long.parseLong(String.valueOf(C3327c.m6532a(C3313l.m6341a("006Sgjfdgjfk[ek"), Integer.valueOf(DateTimeConstants.SECONDS_PER_WEEK)))) * 1000;
                    } catch (Throwable unused) {
                        j11 = C20074a.f73703d;
                    }
                    if (System.currentTimeMillis() - jM6450b < j11) {
                        FlyLog.getInstance().m7919d("rddd che p useable", new Object[0]);
                        return strArr[0];
                    }
                }
                if ((C3313l.m6341a("004$eeejeeel").equalsIgnoreCase(C3479DH.SyncMtd.getManufacturerForFly()) && C3479DH.SyncMtd.getOSVersionIntForFly() <= 25) || (C3313l.m6341a("006iCeh0e'ghXg%ej").equalsIgnoreCase(C3479DH.SyncMtd.getManufacturerForFly()) && C3479DH.SyncMtd.getOSVersionIntForFly() <= 22)) {
                    return null;
                }
                final List<String> listM6404n = m6404n();
                if (!listM6404n.isEmpty()) {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final StringBuilder sb2 = new StringBuilder();
                    C3479DH.RequestBuilder requestBuilderRequester = C3479DH.requester(FlySDK.getContext());
                    Iterator<String> it = listM6404n.iterator();
                    while (it.hasNext()) {
                        requestBuilderRequester.getAInfoForPkg(it.next(), 1);
                    }
                    requestBuilderRequester.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.ab.6
                        @Override // cn.fly.tools.utils.C3479DH.DHResponder
                        public void onResponse(C3479DH.DHResponse dHResponse) {
                            int i11 = 0;
                            for (int i12 = 0; i12 < listM6404n.size(); i12++) {
                                try {
                                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(i12);
                                    if (aInfoForPkg != null) {
                                        sb2.append((String) listM6404n.get(i12));
                                        sb2.append(C3463c.m7895a(aInfoForPkg, (String) listM6404n.get(i12)));
                                        i11++;
                                    }
                                } catch (Throwable th2) {
                                    countDownLatch.countDown();
                                    throw th2;
                                }
                            }
                            if (i11 > 0) {
                                StringBuilder sb3 = sb2;
                                String str = Build.BRAND;
                                Locale locale = Locale.ROOT;
                                sb3.append(str.toUpperCase(locale));
                                sb3.append(Build.MODEL.toUpperCase(locale));
                                sb3.append(Build.MANUFACTURER.toUpperCase(locale));
                                sb2.append(i11);
                                strArr[0] = Data.MD5(sb2.toString());
                                C3322ae.m6432b().m6444a("key_pddt", strArr[0]);
                                C3322ae.m6432b().m6442a("key_lgpdt", System.currentTimeMillis());
                            }
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return strArr[0];
    }

    /* renamed from: c */
    public String m6408c() {
        if (TextUtils.isEmpty(this.f4765b)) {
            String strM6451b = C3322ae.m6432b().m6451b("key_rdt2", (String) null);
            if (!TextUtils.isEmpty(strM6451b)) {
                this.f4765b = strM6451b;
            }
        }
        return this.f4765b;
    }

    /* renamed from: e */
    public synchronized String m6410e() {
        String strM6408c;
        strM6408c = m6408c();
        if (TextUtils.isEmpty(strM6408c)) {
            strM6408c = m6400j();
            this.f4765b = strM6408c;
            if (!TextUtils.isEmpty(strM6408c)) {
                C3322ae.m6432b().m6444a("key_rdt2", strM6408c);
            }
        }
        return strM6408c;
    }

    /* renamed from: n */
    private List<String> m6404n() {
        final ArrayList arrayList = new ArrayList();
        C3479DH.requester(FlySDK.getContext()).getSA().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.ab.7
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                if (dHResponse.getSA() != null && !dHResponse.getSA().isEmpty()) {
                    Iterator<HashMap<String, String>> it = dHResponse.getSA().iterator();
                    while (it.hasNext()) {
                        String str = it.next().get(C3313l.m6341a("003k,fifk"));
                        if (str != null && !str.contains("com.google.android") && !str.contains("com.miui.packageinstaller")) {
                            arrayList.add(str);
                        }
                    }
                    Collections.sort(arrayList);
                }
            }
        });
        return arrayList;
    }

    /* renamed from: b */
    public String m6407b() {
        return "2";
    }

    /* renamed from: d */
    public boolean m6409d() {
        if (!TextUtils.isEmpty(this.f4765b)) {
            return false;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(this.f4765b)) {
                    return false;
                }
                return TextUtils.isEmpty(C3322ae.m6432b().m6451b("key_rdt2", (String) null));
            } finally {
            }
        }
    }

    /* renamed from: f */
    public String m6411f() {
        if (TextUtils.isEmpty(this.f4766c)) {
            synchronized (this.f4770h) {
                try {
                    if (TextUtils.isEmpty(this.f4766c) && TextUtils.isEmpty(this.f4766c)) {
                        if (C3327c.m6544a()) {
                            this.f4766c = m6403m();
                        } else if (this.f4771i.compareAndSet(false, true)) {
                            C3327c.m6537a(new C3327c.b() { // from class: cn.fly.commons.ab.1
                                @Override // cn.fly.commons.C3327c.b
                                /* renamed from: a */
                                public void mo6415a() {
                                    C3319ab c3319ab = C3319ab.this;
                                    c3319ab.f4766c = c3319ab.m6403m();
                                }
                            }, new boolean[0]);
                        }
                    }
                } finally {
                }
            }
        }
        return this.f4766c;
    }

    /* renamed from: g */
    public String m6412g() {
        if (TextUtils.isEmpty(this.f4764a)) {
            synchronized (this.f4769g) {
                try {
                    if (TextUtils.isEmpty(this.f4764a)) {
                        if (C3327c.m6544a()) {
                            this.f4764a = m6402l();
                            m6398b(this.f4764a);
                        } else {
                            C3327c.m6537a(new C3327c.b() { // from class: cn.fly.commons.ab.3
                                @Override // cn.fly.commons.C3327c.b
                                /* renamed from: a */
                                public void mo6415a() {
                                    C3479DH.requester(FlySDK.getContext()).getDM(true).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.ab.3.1
                                        @Override // cn.fly.tools.utils.C3479DH.DHResponder
                                        public void onResponse(C3479DH.DHResponse dHResponse) throws Throwable {
                                            dHResponse.getDM();
                                        }
                                    });
                                    C3327c.m6536a(this);
                                }
                            }, new boolean[0]);
                        }
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                } finally {
                }
            }
        }
        return this.f4764a;
    }

    /* renamed from: h */
    public String m6413h() {
        if (!TextUtils.isEmpty(this.f4764a)) {
            return this.f4764a;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) C3322ae.m6432b().m6437a("key_drds");
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        return (String) linkedHashMap.keySet().iterator().next();
    }

    /* renamed from: i */
    public HashMap<String, Integer> m6414i() {
        return this.f4768f;
    }

    private C3319ab() {
    }

    /* renamed from: b */
    private String m6397b(boolean z11) {
        String strM6412g;
        if (z11) {
            strM6412g = m6413h();
        } else {
            strM6412g = m6412g();
        }
        if (!TextUtils.isEmpty(strM6412g)) {
            return "12" + m6399c(strM6412g);
        }
        return RoomMasterTable.DEFAULT_ID + m6399c(UUID.randomUUID().toString());
    }

    /* renamed from: j */
    private String m6400j() {
        if (!TextUtils.isEmpty(m6412g())) {
            return "12" + m6399c(m6412g());
        }
        if (!TextUtils.isEmpty(m6411f())) {
            return "22" + m6399c(m6411f());
        }
        if (!TextUtils.isEmpty(m6401k())) {
            return "32" + m6399c(this.f4767d);
        }
        return RoomMasterTable.DEFAULT_ID + m6399c(UUID.randomUUID().toString());
    }

    /* renamed from: k */
    private String m6401k() {
        C3479DH.requester(FlySDK.getContext()).getOD().request(new C3479DH.DHResponder() { // from class: cn.fly.commons.ab.2
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                String od2 = dHResponse.getOD();
                List<String> listAsList = Arrays.asList("00000000-0000-0000-0000-000000000000", "00000000000000000000000000000000");
                C3301a.c cVarM6472j = C3322ae.m6432b().m6472j();
                if (cVarM6472j != null && cVarM6472j.m6264d() != null) {
                    listAsList = cVarM6472j.m6264d();
                }
                if (!TextUtils.isEmpty(od2) && !listAsList.contains(od2)) {
                    C3319ab.this.f4767d = od2;
                }
            }
        });
        return this.f4767d;
    }

    /* renamed from: l */
    private String m6402l() throws Throwable {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 18) {
            return null;
        }
        String brandForFly = C3479DH.SyncMtd.getBrandForFly();
        String manufacturerForFly = C3479DH.SyncMtd.getManufacturerForFly();
        if ("SMARTISAN".equalsIgnoreCase(brandForFly) || "SMARTISAN".equalsIgnoreCase(manufacturerForFly)) {
            return null;
        }
        final String[] strArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C3320ac.f4787a.execute(new AbstractRunnableC3524i() { // from class: cn.fly.commons.ab.5
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM6341a = C3313l.m6341a("061hNfjkgeeiigiii*gQfgjlik7gd;emee1h.iigjMdg8fgedimemejfkejggjliikgjlieemLj3fkfjBd,fjijgg5dNggemelgjfkijedifigifRd9iiigigjljl'd%iggi");
                UUID uuid = new UUID(-1301668207276963122L, -6645017420763422227L);
                MediaDrm mediaDrm = null;
                try {
                    try {
                        MediaDrm mediaDrm2 = new MediaDrm(uuid);
                        try {
                            C3440f.m7455a(FlySDK.getContext()).m7470a(mediaDrm2.getClass(), mediaDrm2, C3313l.m6341a("012fejCejee8g=eigjRgjNeh'k"), new Class[]{Object.class, byte[].class, String.class}, new Object[]{new WeakReference(mediaDrm2), C3319ab.this.m6395a(uuid), strM6341a}, (Class<?>) null, (Class<?>) null);
                            byte[] propertyByteArray = mediaDrm2.getPropertyByteArray(C3313l.m6341a("014Fed2g!eeej9dg flUf>ejefeh2g?ffed"));
                            strArr[0] = Data.byteToHex(propertyByteArray, 0, propertyByteArray.length);
                            FlyLog.getInstance().m7919d("rddd wv c " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                            countDownLatch.countDown();
                            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                mediaDrm2.release();
                            } else {
                                mediaDrm2.release();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            mediaDrm = mediaDrm2;
                            try {
                                FlyLog.getInstance().m7920d(th);
                                countDownLatch.countDown();
                                if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                    if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                } else if (mediaDrm != null) {
                                    mediaDrm.release();
                                }
                            } catch (Throwable th3) {
                                try {
                                    countDownLatch.countDown();
                                    if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                        if (mediaDrm != null) {
                                            mediaDrm.release();
                                        }
                                    } else if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                    throw th3;
                                } catch (Throwable th4) {
                                    FlyLog.getInstance().m7920d(th4);
                                    throw th3;
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        FlyLog.getInstance().m7920d(th5);
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        });
        countDownLatch.await(1L, TimeUnit.SECONDS);
        return strArr[0];
    }

    /* renamed from: a */
    public static C3319ab m6391a() {
        if (f4763e == null) {
            synchronized (C3319ab.class) {
                try {
                    if (f4763e == null) {
                        f4763e = new C3319ab();
                    }
                } finally {
                }
            }
        }
        return f4763e;
    }

    /* renamed from: c */
    private String m6399c(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        String manufacturerForFly = C3479DH.SyncMtd.getManufacturerForFly();
        String modelForFly = C3479DH.SyncMtd.getModelForFly();
        if (!TextUtils.isEmpty(manufacturerForFly)) {
            sb2.append(manufacturerForFly.trim().toUpperCase());
        }
        if (!TextUtils.isEmpty(modelForFly)) {
            sb2.append(modelForFly.trim().toUpperCase());
        }
        return Data.MD5(sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m6398b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = (HashMap) C3322ae.m6432b().m6437a("key_drds");
            if (map == null) {
                map = new HashMap();
            }
            if (map.containsKey(str)) {
                int iIntValue = ((Integer) map.get(str)).intValue();
                if (iIntValue < 100000) {
                    map.put(str, Integer.valueOf(iIntValue + 1));
                }
            } else {
                map.put(str, 1);
            }
            ArrayList<Map.Entry> arrayList = new ArrayList(map.entrySet());
            Collections.sort(arrayList, new Comparator<Map.Entry<String, Integer>>() { // from class: cn.fly.commons.ab.4
                @Override // java.util.Comparator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
                    return entry2.getValue().compareTo(entry.getValue());
                }
            });
            for (int size = arrayList.size(); size > 7; size--) {
                arrayList.remove(size - 1);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : arrayList) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            C3322ae.m6432b().m6443a("key_drds", linkedHashMap);
            this.f4768f = new LinkedHashMap();
            int iMin = Math.min(3, arrayList.size());
            for (int i11 = 0; i11 < iMin; i11++) {
                Map.Entry entry2 = (Map.Entry) arrayList.get(i11);
                this.f4768f.put(entry2.getKey(), entry2.getValue());
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }

    /* renamed from: a */
    public String m6405a(boolean z11) {
        String strM6408c = m6408c();
        if (!TextUtils.isEmpty(strM6408c)) {
            return strM6408c;
        }
        String strM6397b = m6397b(z11);
        this.f4765b = strM6397b;
        if (!TextUtils.isEmpty(strM6397b)) {
            C3322ae.m6432b().m6444a("key_rdt2", strM6397b);
        }
        return strM6397b;
    }

    /* renamed from: a */
    public void m6406a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.f4765b)) {
            return;
        }
        FlyLog.getInstance().m7919d("rddd saveRD pre is " + this.f4765b + " cur is " + str, new Object[0]);
        C3322ae.m6432b().m6444a("key_rdt2", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public byte[] m6395a(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = (7 - i11) * 8;
            bArr[i11] = (byte) (mostSignificantBits >>> i12);
            bArr[i11 + 8] = (byte) (leastSignificantBits >>> i12);
        }
        return bArr;
    }
}
