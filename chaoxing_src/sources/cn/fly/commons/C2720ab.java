package cn.fly.commons;

import android.content.pm.ApplicationInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.room.RoomMasterTable;
import cn.fly.FlySDK;
import cn.fly.commons.C2702a;
import cn.fly.commons.C2728c;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.C2848c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p037a.C2841f;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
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

/* renamed from: cn.fly.commons.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2720ab {

    /* renamed from: e */
    private static volatile C2720ab f2814e;

    /* renamed from: f */
    private HashMap<String, Integer> f2819f;

    /* renamed from: a */
    private volatile String f2815a = null;

    /* renamed from: b */
    private volatile String f2816b = null;

    /* renamed from: c */
    private volatile String f2817c = null;

    /* renamed from: d */
    private volatile String f2818d = null;

    /* renamed from: g */
    private final byte[] f2820g = new byte[0];

    /* renamed from: h */
    private final byte[] f2821h = new byte[0];

    /* renamed from: i */
    private AtomicBoolean f2822i = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public String m2816m() {
        long j2;
        final String[] strArr = new String[1];
        if (C2728c.m2966a(C2714l.m2750a("003ehh"))) {
            try {
                String strM2866b = C2723ae.m2847b().m2866b("key_pddt", (String) null);
                strArr[0] = strM2866b;
                if (!TextUtils.isEmpty(strM2866b)) {
                    long jM2865b = C2723ae.m2847b().m2865b("key_lgpdt", 0L);
                    try {
                        j2 = Long.parseLong(String.valueOf(C2728c.m2953a(C2714l.m2750a("006Sgjfdgjfk[ek"), 604800))) * 1000;
                    } catch (Throwable unused) {
                        j2 = 604800000;
                    }
                    if (System.currentTimeMillis() - jM2865b < j2) {
                        FlyLog.getInstance().d("rddd che p useable", new Object[0]);
                        return strArr[0];
                    }
                }
                if ((C2714l.m2750a("004$eeejeeel").equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly()) && DH.SyncMtd.getOSVersionIntForFly() <= 25) || (C2714l.m2750a("006iCeh0e'ghXg%ej").equalsIgnoreCase(DH.SyncMtd.getManufacturerForFly()) && DH.SyncMtd.getOSVersionIntForFly() <= 22)) {
                    return null;
                }
                final List<String> listM2817n = m2817n();
                if (!listM2817n.isEmpty()) {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final StringBuilder sb = new StringBuilder();
                    DH.RequestBuilder requestBuilderRequester = DH.requester(FlySDK.getContext());
                    Iterator<String> it = listM2817n.iterator();
                    while (it.hasNext()) {
                        requestBuilderRequester.getAInfoForPkg(it.next(), 1);
                    }
                    requestBuilderRequester.request(new DH.DHResponder() { // from class: cn.fly.commons.ab.6
                        public void onResponse(DH.DHResponse dHResponse) {
                            int i2 = 0;
                            for (int i3 = 0; i3 < listM2817n.size(); i3++) {
                                try {
                                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(new int[]{i3});
                                    if (aInfoForPkg != null) {
                                        sb.append((String) listM2817n.get(i3));
                                        sb.append(C2848c.m4006a(aInfoForPkg, (String) listM2817n.get(i3)));
                                        i2++;
                                    }
                                } catch (Throwable th) {
                                    countDownLatch.countDown();
                                    throw th;
                                }
                            }
                            if (i2 > 0) {
                                StringBuilder sb2 = sb;
                                String str = Build.BRAND;
                                Locale locale = Locale.ROOT;
                                sb2.append(str.toUpperCase(locale));
                                sb2.append(Build.MODEL.toUpperCase(locale));
                                sb2.append(Build.MANUFACTURER.toUpperCase(locale));
                                sb.append(i2);
                                strArr[0] = Data.MD5(sb.toString());
                                C2723ae.m2847b().m2859a("key_pddt", strArr[0]);
                                C2723ae.m2847b().m2857a("key_lgpdt", System.currentTimeMillis());
                            }
                            countDownLatch.countDown();
                        }
                    });
                    try {
                        countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable unused2) {
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return strArr[0];
    }

    /* renamed from: c */
    public String m2821c() {
        if (TextUtils.isEmpty(this.f2816b)) {
            String strM2866b = C2723ae.m2847b().m2866b("key_rdt2", (String) null);
            if (!TextUtils.isEmpty(strM2866b)) {
                this.f2816b = strM2866b;
            }
        }
        return this.f2816b;
    }

    /* renamed from: e */
    public synchronized String m2823e() {
        String strM2821c;
        strM2821c = m2821c();
        if (TextUtils.isEmpty(strM2821c)) {
            strM2821c = m2813j();
            this.f2816b = strM2821c;
            if (!TextUtils.isEmpty(strM2821c)) {
                C2723ae.m2847b().m2859a("key_rdt2", strM2821c);
            }
        }
        return strM2821c;
    }

    /* renamed from: n */
    private List<String> m2817n() {
        final ArrayList arrayList = new ArrayList();
        DH.requester(FlySDK.getContext()).getSA().request(new DH.DHResponder() { // from class: cn.fly.commons.ab.7
            public void onResponse(DH.DHResponse dHResponse) {
                if (dHResponse.getSA() != null && !dHResponse.getSA().isEmpty()) {
                    Iterator it = dHResponse.getSA().iterator();
                    while (it.hasNext()) {
                        String str = (String) ((HashMap) it.next()).get(C2714l.m2750a("003k,fifk"));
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
    public String m2820b() {
        return ExifInterface.GPS_MEASUREMENT_2D;
    }

    /* renamed from: d */
    public boolean m2822d() {
        if (!TextUtils.isEmpty(this.f2816b)) {
            return false;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(this.f2816b)) {
                    return false;
                }
                return TextUtils.isEmpty(C2723ae.m2847b().m2866b("key_rdt2", (String) null));
            } finally {
            }
        }
    }

    /* renamed from: f */
    public String m2824f() {
        if (TextUtils.isEmpty(this.f2817c)) {
            synchronized (this.f2821h) {
                try {
                    if (TextUtils.isEmpty(this.f2817c) && TextUtils.isEmpty(this.f2817c)) {
                        if (C2728c.m2965a()) {
                            this.f2817c = m2816m();
                        } else if (this.f2822i.compareAndSet(false, true)) {
                            C2728c.m2958a(new C2728c.b() { // from class: cn.fly.commons.ab.1
                                @Override // cn.fly.commons.C2728c.b
                                /* renamed from: a */
                                public void mo2828a() {
                                    C2720ab c2720ab = C2720ab.this;
                                    c2720ab.f2817c = c2720ab.m2816m();
                                }
                            }, new boolean[0]);
                        }
                    }
                } finally {
                }
            }
        }
        return this.f2817c;
    }

    /* renamed from: g */
    public String m2825g() {
        if (TextUtils.isEmpty(this.f2815a)) {
            synchronized (this.f2820g) {
                try {
                    if (TextUtils.isEmpty(this.f2815a)) {
                        if (C2728c.m2965a()) {
                            this.f2815a = m2815l();
                            m2811b(this.f2815a);
                        } else {
                            C2728c.m2958a(new C2728c.b() { // from class: cn.fly.commons.ab.3
                                @Override // cn.fly.commons.C2728c.b
                                /* renamed from: a */
                                public void mo2828a() {
                                    DH.requester(FlySDK.getContext()).getDM(true).request(new DH.DHResponder() { // from class: cn.fly.commons.ab.3.1
                                        public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                                            dHResponse.getDM();
                                        }
                                    });
                                    C2728c.m2957a(this);
                                }
                            }, new boolean[0]);
                        }
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                } finally {
                }
            }
        }
        return this.f2815a;
    }

    /* renamed from: h */
    public String m2826h() {
        if (!TextUtils.isEmpty(this.f2815a)) {
            return this.f2815a;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) C2723ae.m2847b().m2852a("key_drds");
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        return (String) linkedHashMap.keySet().iterator().next();
    }

    /* renamed from: i */
    public HashMap<String, Integer> m2827i() {
        return this.f2819f;
    }

    private C2720ab() {
    }

    /* renamed from: b */
    private String m2810b(boolean z) {
        String strM2825g;
        if (z) {
            strM2825g = m2826h();
        } else {
            strM2825g = m2825g();
        }
        if (!TextUtils.isEmpty(strM2825g)) {
            return "12" + m2812c(strM2825g);
        }
        return RoomMasterTable.DEFAULT_ID + m2812c(UUID.randomUUID().toString());
    }

    /* renamed from: j */
    private String m2813j() {
        if (!TextUtils.isEmpty(m2825g())) {
            return "12" + m2812c(m2825g());
        }
        if (!TextUtils.isEmpty(m2824f())) {
            return "22" + m2812c(m2824f());
        }
        if (!TextUtils.isEmpty(m2814k())) {
            return "32" + m2812c(this.f2818d);
        }
        return RoomMasterTable.DEFAULT_ID + m2812c(UUID.randomUUID().toString());
    }

    /* renamed from: k */
    private String m2814k() {
        DH.requester(FlySDK.getContext()).getOD().request(new DH.DHResponder() { // from class: cn.fly.commons.ab.2
            public void onResponse(DH.DHResponse dHResponse) {
                String od = dHResponse.getOD();
                List<String> listAsList = Arrays.asList("00000000-0000-0000-0000-000000000000", "00000000000000000000000000000000");
                C2702a.c cVarM2887j = C2723ae.m2847b().m2887j();
                if (cVarM2887j != null && cVarM2887j.m2668d() != null) {
                    listAsList = cVarM2887j.m2668d();
                }
                if (!TextUtils.isEmpty(od) && !listAsList.contains(od)) {
                    C2720ab.this.f2818d = od;
                }
            }
        });
        return this.f2818d;
    }

    /* renamed from: l */
    private String m2815l() throws Throwable {
        if (DH.SyncMtd.getOSVersionIntForFly() < 18) {
            return null;
        }
        String brandForFly = DH.SyncMtd.getBrandForFly();
        String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
        if ("SMARTISAN".equalsIgnoreCase(brandForFly) || "SMARTISAN".equalsIgnoreCase(manufacturerForFly)) {
            return null;
        }
        final String[] strArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C2721ac.f2838a.execute(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.ab.5
            /* renamed from: a */
            public void m2830a() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM2750a = C2714l.m2750a("061hNfjkgeeiigiii*gQfgjlik7gd;emee1h.iigjMdg8fgedimemejfkejggjliikgjlieemLj3fkfjBd,fjijgg5dNggemelgjfkijedifigifRd9iiigigjljl'd%iggi");
                UUID uuid = new UUID(-1301668207276963122L, -6645017420763422227L);
                MediaDrm mediaDrm = null;
                try {
                    try {
                        MediaDrm mediaDrm2 = new MediaDrm(uuid);
                        try {
                            C2841f.m3979a(FlySDK.getContext()).m3994a(mediaDrm2.getClass(), mediaDrm2, C2714l.m2750a("012fejCejee8g=eigjRgjNeh'k"), new Class[]{Object.class, byte[].class, String.class}, new Object[]{new WeakReference(mediaDrm2), C2720ab.this.m2808a(uuid), strM2750a}, (Class<?>) null, (Class<?>) null);
                            byte[] propertyByteArray = mediaDrm2.getPropertyByteArray(C2714l.m2750a("014Fed2g!eeej9dg flUf>ejefeh2g?ffed"));
                            strArr[0] = Data.byteToHex(propertyByteArray, 0, propertyByteArray.length);
                            FlyLog.getInstance().d("rddd wv c " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                            countDownLatch.countDown();
                            if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                mediaDrm2.release();
                            } else {
                                mediaDrm2.release();
                            }
                        } catch (Throwable th) {
                            th = th;
                            mediaDrm = mediaDrm2;
                            try {
                                FlyLog.getInstance().d(th);
                                countDownLatch.countDown();
                                if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                    if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                } else if (mediaDrm != null) {
                                    mediaDrm.release();
                                }
                            } catch (Throwable th2) {
                                try {
                                    countDownLatch.countDown();
                                    if (DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                        if (mediaDrm != null) {
                                            mediaDrm.release();
                                        }
                                    } else if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                    throw th2;
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().d(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        FlyLog.getInstance().d(th4);
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        });
        countDownLatch.await(1L, TimeUnit.SECONDS);
        return strArr[0];
    }

    /* renamed from: a */
    public static C2720ab m2804a() {
        if (f2814e == null) {
            synchronized (C2720ab.class) {
                try {
                    if (f2814e == null) {
                        f2814e = new C2720ab();
                    }
                } finally {
                }
            }
        }
        return f2814e;
    }

    /* renamed from: c */
    private String m2812c(String str) {
        StringBuilder sb = new StringBuilder(str);
        String manufacturerForFly = DH.SyncMtd.getManufacturerForFly();
        String modelForFly = DH.SyncMtd.getModelForFly();
        if (!TextUtils.isEmpty(manufacturerForFly)) {
            sb.append(manufacturerForFly.trim().toUpperCase());
        }
        if (!TextUtils.isEmpty(modelForFly)) {
            sb.append(modelForFly.trim().toUpperCase());
        }
        return Data.MD5(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m2811b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = (HashMap) C2723ae.m2847b().m2852a("key_drds");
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
            C2723ae.m2847b().m2858a("key_drds", linkedHashMap);
            this.f2819f = new LinkedHashMap();
            int iMin = Math.min(3, arrayList.size());
            for (int i2 = 0; i2 < iMin; i2++) {
                Map.Entry entry2 = (Map.Entry) arrayList.get(i2);
                this.f2819f.put(entry2.getKey(), entry2.getValue());
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    /* renamed from: a */
    public String m2818a(boolean z) {
        String strM2821c = m2821c();
        if (!TextUtils.isEmpty(strM2821c)) {
            return strM2821c;
        }
        String strM2810b = m2810b(z);
        this.f2816b = strM2810b;
        if (!TextUtils.isEmpty(strM2810b)) {
            C2723ae.m2847b().m2859a("key_rdt2", strM2810b);
        }
        return strM2810b;
    }

    /* renamed from: a */
    public void m2819a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.f2816b)) {
            return;
        }
        FlyLog.getInstance().d("rddd saveRD pre is " + this.f2816b + " cur is " + str, new Object[0]);
        C2723ae.m2847b().m2859a("key_rdt2", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public byte[] m2808a(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = (7 - i2) * 8;
            bArr[i2] = (byte) (mostSignificantBits >>> i3);
            bArr[i2 + 8] = (byte) (leastSignificantBits >>> i3);
        }
        return bArr;
    }
}
