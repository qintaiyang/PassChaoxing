package cn.fly.commons;

import android.content.pm.ApplicationInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import cn.fly.FlySDK;
import cn.fly.commons.C2785a;
import cn.fly.commons.C2811c;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.C2947c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p052a.C2924f;
import cn.fly.tools.utils.AbstractRunnableC3008i;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.Data;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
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
import xcrash.C7790k;

/* renamed from: cn.fly.commons.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2803ab {

    /* renamed from: e */
    private static volatile C2803ab f3056e;

    /* renamed from: f */
    private HashMap<String, Integer> f3061f;

    /* renamed from: a */
    private volatile String f3057a = null;

    /* renamed from: b */
    private volatile String f3058b = null;

    /* renamed from: c */
    private volatile String f3059c = null;

    /* renamed from: d */
    private volatile String f3060d = null;

    /* renamed from: g */
    private final byte[] f3062g = new byte[0];

    /* renamed from: h */
    private final byte[] f3063h = new byte[0];

    /* renamed from: i */
    private AtomicBoolean f3064i = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public String m3112m() {
        long j9;
        final String[] strArr = new String[1];
        if (C2811c.m3254a(C2797l.m3050a("003ehh"))) {
            try {
                String strM3160b = C2806ae.m3141b().m3160b("key_pddt", (String) null);
                strArr[0] = strM3160b;
                if (!TextUtils.isEmpty(strM3160b)) {
                    long jM3159b = C2806ae.m3141b().m3159b("key_lgpdt", 0L);
                    try {
                        j9 = Long.parseLong(String.valueOf(C2811c.m3241a(C2797l.m3050a("006Sgjfdgjfk[ek"), 604800))) * 1000;
                    } catch (Throwable unused) {
                        j9 = 604800000;
                    }
                    if (System.currentTimeMillis() - jM3159b < j9) {
                        FlyLog.getInstance().m4628d("rddd che p useable", new Object[0]);
                        return strArr[0];
                    }
                }
                if ((C2797l.m3050a("004$eeejeeel").equalsIgnoreCase(C2963DH.SyncMtd.getManufacturerForFly()) && C2963DH.SyncMtd.getOSVersionIntForFly() <= 25) || (C2797l.m3050a("006iCeh0e'ghXg%ej").equalsIgnoreCase(C2963DH.SyncMtd.getManufacturerForFly()) && C2963DH.SyncMtd.getOSVersionIntForFly() <= 22)) {
                    return null;
                }
                final List<String> listM3113n = m3113n();
                if (!listM3113n.isEmpty()) {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    final StringBuilder sb = new StringBuilder();
                    C2963DH.RequestBuilder requestBuilderRequester = C2963DH.requester(FlySDK.getContext());
                    Iterator<String> it = listM3113n.iterator();
                    while (it.hasNext()) {
                        requestBuilderRequester.getAInfoForPkg(it.next(), 1);
                    }
                    requestBuilderRequester.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.ab.6
                        @Override // cn.fly.tools.utils.C2963DH.DHResponder
                        public void onResponse(C2963DH.DHResponse dHResponse) {
                            int i9 = 0;
                            for (int i10 = 0; i10 < listM3113n.size(); i10++) {
                                try {
                                    ApplicationInfo aInfoForPkg = dHResponse.getAInfoForPkg(i10);
                                    if (aInfoForPkg != null) {
                                        sb.append((String) listM3113n.get(i10));
                                        sb.append(C2947c.m4604a(aInfoForPkg, (String) listM3113n.get(i10)));
                                        i9++;
                                    }
                                } catch (Throwable th) {
                                    countDownLatch.countDown();
                                    throw th;
                                }
                            }
                            if (i9 > 0) {
                                StringBuilder sb2 = sb;
                                String str = Build.BRAND;
                                Locale locale = Locale.ROOT;
                                sb2.append(str.toUpperCase(locale));
                                sb2.append(Build.MODEL.toUpperCase(locale));
                                sb2.append(Build.MANUFACTURER.toUpperCase(locale));
                                sb.append(i9);
                                strArr[0] = Data.MD5(sb.toString());
                                C2806ae.m3141b().m3153a("key_pddt", strArr[0]);
                                C2806ae.m3141b().m3151a("key_lgpdt", System.currentTimeMillis());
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
                FlyLog.getInstance().m4629d(th);
            }
        }
        return strArr[0];
    }

    /* renamed from: c */
    public String m3117c() {
        if (TextUtils.isEmpty(this.f3058b)) {
            String strM3160b = C2806ae.m3141b().m3160b("key_rdt2", (String) null);
            if (!TextUtils.isEmpty(strM3160b)) {
                this.f3058b = strM3160b;
            }
        }
        return this.f3058b;
    }

    /* renamed from: e */
    public synchronized String m3119e() {
        String strM3117c;
        strM3117c = m3117c();
        if (TextUtils.isEmpty(strM3117c)) {
            strM3117c = m3109j();
            this.f3058b = strM3117c;
            if (!TextUtils.isEmpty(strM3117c)) {
                C2806ae.m3141b().m3153a("key_rdt2", strM3117c);
            }
        }
        return strM3117c;
    }

    /* renamed from: n */
    private List<String> m3113n() {
        final ArrayList arrayList = new ArrayList();
        C2963DH.requester(FlySDK.getContext()).getSA().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.ab.7
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                if (dHResponse.getSA() != null && !dHResponse.getSA().isEmpty()) {
                    Iterator<HashMap<String, String>> it = dHResponse.getSA().iterator();
                    while (it.hasNext()) {
                        String str = it.next().get(C2797l.m3050a("003k,fifk"));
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
    public String m3116b() {
        return "2";
    }

    /* renamed from: d */
    public boolean m3118d() {
        if (!TextUtils.isEmpty(this.f3058b)) {
            return false;
        }
        synchronized (this) {
            try {
                if (!TextUtils.isEmpty(this.f3058b)) {
                    return false;
                }
                return TextUtils.isEmpty(C2806ae.m3141b().m3160b("key_rdt2", (String) null));
            } finally {
            }
        }
    }

    /* renamed from: f */
    public String m3120f() {
        if (TextUtils.isEmpty(this.f3059c)) {
            synchronized (this.f3063h) {
                try {
                    if (TextUtils.isEmpty(this.f3059c) && TextUtils.isEmpty(this.f3059c)) {
                        if (C2811c.m3253a()) {
                            this.f3059c = m3112m();
                        } else if (this.f3064i.compareAndSet(false, true)) {
                            C2811c.m3246a(new C2811c.b() { // from class: cn.fly.commons.ab.1
                                @Override // cn.fly.commons.C2811c.b
                                /* renamed from: a */
                                public void mo3124a() {
                                    C2803ab c2803ab = C2803ab.this;
                                    c2803ab.f3059c = c2803ab.m3112m();
                                }
                            }, new boolean[0]);
                        }
                    }
                } finally {
                }
            }
        }
        return this.f3059c;
    }

    /* renamed from: g */
    public String m3121g() {
        if (TextUtils.isEmpty(this.f3057a)) {
            synchronized (this.f3062g) {
                try {
                    if (TextUtils.isEmpty(this.f3057a)) {
                        if (C2811c.m3253a()) {
                            this.f3057a = m3111l();
                            m3107b(this.f3057a);
                        } else {
                            C2811c.m3246a(new C2811c.b() { // from class: cn.fly.commons.ab.3
                                @Override // cn.fly.commons.C2811c.b
                                /* renamed from: a */
                                public void mo3124a() {
                                    C2963DH.requester(FlySDK.getContext()).getDM(true).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.ab.3.1
                                        @Override // cn.fly.tools.utils.C2963DH.DHResponder
                                        public void onResponse(C2963DH.DHResponse dHResponse) throws Throwable {
                                            dHResponse.getDM();
                                        }
                                    });
                                    C2811c.m3245a(this);
                                }
                            }, new boolean[0]);
                        }
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().m4629d(th);
                } finally {
                }
            }
        }
        return this.f3057a;
    }

    /* renamed from: h */
    public String m3122h() {
        if (!TextUtils.isEmpty(this.f3057a)) {
            return this.f3057a;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) C2806ae.m3141b().m3146a("key_drds");
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        return (String) linkedHashMap.keySet().iterator().next();
    }

    /* renamed from: i */
    public HashMap<String, Integer> m3123i() {
        return this.f3061f;
    }

    private C2803ab() {
    }

    /* renamed from: b */
    private String m3106b(boolean z9) {
        String strM3121g;
        if (z9) {
            strM3121g = m3122h();
        } else {
            strM3121g = m3121g();
        }
        if (!TextUtils.isEmpty(strM3121g)) {
            return AiChannelData.channel_text_to_image + m3108c(strM3121g);
        }
        return RoomMasterTable.DEFAULT_ID + m3108c(UUID.randomUUID().toString());
    }

    /* renamed from: j */
    private String m3109j() {
        if (!TextUtils.isEmpty(m3121g())) {
            return AiChannelData.channel_text_to_image + m3108c(m3121g());
        }
        if (!TextUtils.isEmpty(m3120f())) {
            return "22" + m3108c(m3120f());
        }
        if (!TextUtils.isEmpty(m3110k())) {
            return "32" + m3108c(this.f3060d);
        }
        return RoomMasterTable.DEFAULT_ID + m3108c(UUID.randomUUID().toString());
    }

    /* renamed from: k */
    private String m3110k() {
        C2963DH.requester(FlySDK.getContext()).getOD().request(new C2963DH.DHResponder() { // from class: cn.fly.commons.ab.2
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                String od = dHResponse.getOD();
                List<String> listAsList = Arrays.asList("00000000-0000-0000-0000-000000000000", "00000000000000000000000000000000");
                C2785a.c cVarM3181j = C2806ae.m3141b().m3181j();
                if (cVarM3181j != null && cVarM3181j.m2973d() != null) {
                    listAsList = cVarM3181j.m2973d();
                }
                if (!TextUtils.isEmpty(od) && !listAsList.contains(od)) {
                    C2803ab.this.f3060d = od;
                }
            }
        });
        return this.f3060d;
    }

    /* renamed from: l */
    private String m3111l() throws Throwable {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 18) {
            return null;
        }
        String brandForFly = C2963DH.SyncMtd.getBrandForFly();
        String manufacturerForFly = C2963DH.SyncMtd.getManufacturerForFly();
        if (C7790k.b.f24152f.equalsIgnoreCase(brandForFly) || C7790k.b.f24152f.equalsIgnoreCase(manufacturerForFly)) {
            return null;
        }
        final String[] strArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        C2804ac.f3080a.execute(new AbstractRunnableC3008i() { // from class: cn.fly.commons.ab.5
            @Override // cn.fly.tools.utils.AbstractRunnableC3008i
            /* renamed from: a */
            public void mo2871a() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM3050a = C2797l.m3050a("061hNfjkgeeiigiii*gQfgjlik7gd;emee1h.iigjMdg8fgedimemejfkejggjliikgjlieemLj3fkfjBd,fjijgg5dNggemelgjfkijedifigifRd9iiigigjljl'd%iggi");
                UUID uuid = new UUID(-1301668207276963122L, -6645017420763422227L);
                MediaDrm mediaDrm = null;
                try {
                    try {
                        MediaDrm mediaDrm2 = new MediaDrm(uuid);
                        try {
                            C2924f.m4164a(FlySDK.getContext()).m4179a(mediaDrm2.getClass(), mediaDrm2, C2797l.m3050a("012fejCejee8g=eigjRgjNeh'k"), new Class[]{Object.class, byte[].class, String.class}, new Object[]{new WeakReference(mediaDrm2), C2803ab.this.m3104a(uuid), strM3050a}, (Class<?>) null, (Class<?>) null);
                            byte[] propertyByteArray = mediaDrm2.getPropertyByteArray(C2797l.m3050a("014Fed2g!eeej9dg flUf>ejefeh2g?ffed"));
                            strArr[0] = Data.byteToHex(propertyByteArray, 0, propertyByteArray.length);
                            FlyLog.getInstance().m4628d("rddd wv c " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                            countDownLatch.countDown();
                            if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                mediaDrm2.release();
                            } else {
                                mediaDrm2.release();
                            }
                        } catch (Throwable th) {
                            th = th;
                            mediaDrm = mediaDrm2;
                            try {
                                FlyLog.getInstance().m4629d(th);
                                countDownLatch.countDown();
                                if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                    if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                } else if (mediaDrm != null) {
                                    mediaDrm.release();
                                }
                            } catch (Throwable th2) {
                                try {
                                    countDownLatch.countDown();
                                    if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                                        if (mediaDrm != null) {
                                            mediaDrm.release();
                                        }
                                    } else if (mediaDrm != null) {
                                        mediaDrm.release();
                                    }
                                    throw th2;
                                } catch (Throwable th3) {
                                    FlyLog.getInstance().m4629d(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        FlyLog.getInstance().m4629d(th4);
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
    public static C2803ab m3100a() {
        if (f3056e == null) {
            synchronized (C2803ab.class) {
                try {
                    if (f3056e == null) {
                        f3056e = new C2803ab();
                    }
                } finally {
                }
            }
        }
        return f3056e;
    }

    /* renamed from: c */
    private String m3108c(String str) {
        StringBuilder sb = new StringBuilder(str);
        String manufacturerForFly = C2963DH.SyncMtd.getManufacturerForFly();
        String modelForFly = C2963DH.SyncMtd.getModelForFly();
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
    private void m3107b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = (HashMap) C2806ae.m3141b().m3146a("key_drds");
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
            C2806ae.m3141b().m3152a("key_drds", linkedHashMap);
            this.f3061f = new LinkedHashMap();
            int iMin = Math.min(3, arrayList.size());
            for (int i9 = 0; i9 < iMin; i9++) {
                Map.Entry entry2 = (Map.Entry) arrayList.get(i9);
                this.f3061f.put(entry2.getKey(), entry2.getValue());
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }

    /* renamed from: a */
    public String m3114a(boolean z9) {
        String strM3117c = m3117c();
        if (!TextUtils.isEmpty(strM3117c)) {
            return strM3117c;
        }
        String strM3106b = m3106b(z9);
        this.f3058b = strM3106b;
        if (!TextUtils.isEmpty(strM3106b)) {
            C2806ae.m3141b().m3153a("key_rdt2", strM3106b);
        }
        return strM3106b;
    }

    /* renamed from: a */
    public void m3115a(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, this.f3058b)) {
            return;
        }
        FlyLog.getInstance().m4628d("rddd saveRD pre is " + this.f3058b + " cur is " + str, new Object[0]);
        C2806ae.m3141b().m3153a("key_rdt2", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public byte[] m3104a(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        byte[] bArr = new byte[16];
        for (int i9 = 0; i9 < 8; i9++) {
            int i10 = (7 - i9) * 8;
            bArr[i9] = (byte) (mostSignificantBits >>> i10);
            bArr[i9 + 8] = (byte) (leastSignificantBits >>> i10);
        }
        return bArr;
    }
}
