package cn.fly.commons;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.bingoogolapple.swipebacklayout.C2623d;
import cn.fly.FlySDK;
import cn.fly.commons.p028a.C2714l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.commons.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2785k {

    /* renamed from: b */
    private static C2785k f3140b = new C2785k();

    /* renamed from: c */
    private volatile boolean f3142c = false;

    /* renamed from: d */
    private volatile long f3143d = 0;

    /* renamed from: e */
    private final ConcurrentHashMap<String, Object> f3144e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private final ConcurrentHashMap<String, Object> f3145f = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AtomicBoolean f3141a = new AtomicBoolean(false);

    /* renamed from: b */
    public boolean m3313b() {
        return m3312a(false);
    }

    /* renamed from: c */
    public ConcurrentHashMap<String, Object> m3314c() {
        return this.f3144e;
    }

    /* renamed from: b */
    private synchronized boolean m3306b(boolean z) {
        long jLongValue;
        String str;
        try {
            if (z) {
                HashMap mapFromJson = HashonHelper.fromJson(C2723ae.m2847b().m2878e());
                if (mapFromJson.isEmpty()) {
                    mapFromJson = HashonHelper.fromJson(C2723ae.m2847b().m2875d());
                }
                jLongValue = ((Long) ResHelper.forceCast(mapFromJson.get(C2714l.m2750a("004gdg4fj")), 5L)).longValue() * 1000;
                str = (String) ResHelper.forceCast(mapFromJson.get(C2714l.m2750a("002d[ed")), C2714l.m2750a("006Fififigigigig"));
            } else {
                jLongValue = ((Long) C2728c.m2953a(C2714l.m2750a("004gdgGfj"), 5L)).longValue() * 1000;
                str = (String) C2728c.m2953a(C2714l.m2750a("002d2ed"), C2714l.m2750a("006+ififigigigig"));
            }
            if (this.f3143d != 0 && System.currentTimeMillis() - this.f3143d <= jLongValue) {
                return this.f3142c;
            }
            boolean z2 = m3301a(str) || m3308d();
            if (this.f3143d == 0 || z2 != this.f3142c) {
                m3307c(z2);
            }
            this.f3143d = System.currentTimeMillis();
            this.f3142c = z2;
            return z2;
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
            return true;
        }
    }

    /* renamed from: c */
    private void m3307c(boolean z) {
        HashMap map = new HashMap();
        map.put(C2714l.m2750a("005dhgeLek"), Integer.valueOf(!z ? 1 : 0));
        map.put(C2714l.m2750a("002EehAd"), ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("002EehAd")), 0));
        map.put(C2714l.m2750a("002-ehed"), ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("002-ehed")), 0));
        map.put(C2714l.m2750a("002@eeGk"), ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("002@eeGk")), 0));
        map.put(C2714l.m2750a("002'gh4k"), ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("002'gh4k")), 0));
        map.put(C2714l.m2750a("002Fek?j"), ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("002Fek?j")), 0));
        map.put(C2714l.m2750a("002JfjPk"), ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("002JfjPk")), 0));
        map.put("ncr", Integer.valueOf(m3308d() ? 1 : 0));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2714l.m2750a("004j$fd*kg"), "ECMT");
        map2.put(C2714l.m2750a("004[ed6eje"), map);
        map2.put(C2714l.m2750a("008>edHejgjTejegAg"), Long.valueOf(jCurrentTimeMillis));
        C2774d.m3197a().m3207a(jCurrentTimeMillis, map2);
    }

    /* renamed from: e */
    private boolean m3309e() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        DH.requester(FlySDK.getContext()).getCarrierStrict(false).request(new DH.DHResponder() { // from class: cn.fly.commons.k.2
            public void onResponse(DH.DHResponse dHResponse) {
                String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
                if (!TextUtils.isEmpty(carrierStrict) && !TextUtils.equals("-1", carrierStrict)) {
                    linkedBlockingQueue.offer(Boolean.valueOf(!carrierStrict.startsWith("460")));
                }
                linkedBlockingQueue.offer(Boolean.valueOf(!C2785k.this.m3299a(FlySDK.getContext())));
            }
        });
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(120L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private C2785k() {
    }

    /* renamed from: a */
    public static C2785k m3296a() {
        return f3140b;
    }

    /* renamed from: d */
    private boolean m3308d() {
        long jB = cn.fly.tools.utils.h.a(FlySDK.getContext()).b("ncat", 0L);
        if (jB > 0) {
            if (System.currentTimeMillis() - jB <= 604800000) {
                return true;
            }
            cn.fly.tools.utils.h.a(FlySDK.getContext()).a("ncat");
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m3312a(boolean z) {
        return !m3306b(z);
    }

    /* renamed from: a */
    private boolean m3301a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            char[] charArray = str.toCharArray();
            HashMap map = new HashMap();
            boolean zM3298a = false;
            for (int i2 = 0; i2 < charArray.length; i2++) {
                char c2 = charArray[i2];
                if (c2 == '1') {
                    zM3298a |= m3298a(i2);
                } else if (c2 != '0') {
                    List arrayList = (List) map.get(Character.valueOf(c2));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(i2));
                    map.put(Character.valueOf(charArray[i2]), arrayList);
                }
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                boolean zM3298a2 = true;
                while (it2.hasNext()) {
                    zM3298a2 &= m3298a(((Integer) it2.next()).intValue());
                }
                zM3298a |= zM3298a2;
            }
            return zM3298a;
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m3298a(final int i2) {
        final boolean[] zArr = {true};
        DH.RequestBuilder requestBuilderRequester = DH.requester(FlySDK.getContext());
        if (i2 == 0) {
            requestBuilderRequester.checkUA();
        } else if (i2 == 1) {
            requestBuilderRequester.usbEnable();
        } else if (i2 == 2) {
            requestBuilderRequester.vpn();
        } else if (i2 == 3) {
            requestBuilderRequester.isMwpy();
        } else if (i2 == 4) {
            requestBuilderRequester.isRooted();
        } else if (i2 == 5) {
            requestBuilderRequester.cx();
        }
        requestBuilderRequester.request(new DH.DHResponder() { // from class: cn.fly.commons.k.1
            public void onResponse(DH.DHResponse dHResponse) {
                int i3 = i2;
                if (i3 == 0) {
                    zArr[0] = dHResponse.checkUA();
                    C2785k.this.f3144e.put(C2714l.m2750a("0024eh d"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i3 == 1) {
                    zArr[0] = dHResponse.usbEnable();
                    C2785k.this.f3144e.put(C2714l.m2750a("002;ehed"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i3 == 2) {
                    zArr[0] = dHResponse.vpn();
                    C2785k.this.f3144e.put(C2714l.m2750a("002Tee>k"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i3 == 3) {
                    zArr[0] = dHResponse.isMwpy();
                    C2785k.this.f3144e.put(C2714l.m2750a("002Ogh)k"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else if (i3 == 4) {
                    zArr[0] = dHResponse.isRooted();
                    C2785k.this.f3144e.put(C2714l.m2750a("002+ekZj"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else {
                    if (i3 != 5) {
                        return;
                    }
                    zArr[0] = dHResponse.cx();
                    C2785k.this.f3144e.put(C2714l.m2750a("002Afj2k"), Integer.valueOf(zArr[0] ? 1 : 0));
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: b */
    private boolean m3304b(String str) {
        String strM3372d = C2792r.m3372d();
        if (TextUtils.isEmpty(strM3372d) || strM3372d.length() < str.length()) {
            return false;
        }
        String[] strArrSplit = strM3372d.split("");
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean zEquals = false;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            char c2 = charArray[i2];
            if (c2 == '1') {
                zEquals |= TextUtils.equals(strArrSplit[i2], "1");
            } else if (c2 == '2') {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        if (arrayList.size() <= 0) {
            return zEquals;
        }
        Iterator it = arrayList.iterator();
        boolean zEquals2 = true;
        while (it.hasNext()) {
            zEquals2 &= TextUtils.equals(strArrSplit[((Integer) it.next()).intValue()], "1");
        }
        return zEquals | zEquals2;
    }

    /* renamed from: a */
    public boolean m3311a(HashMap<String, Object> map) {
        try {
            List<String> list = (List) ResHelper.forceCast(map.get("j"), (Object) null);
            if (list != null && list.size() > 0) {
                boolean zM3302a = false;
                for (String str : list) {
                    if (str.contains(",")) {
                        boolean zM3302a2 = true;
                        for (String str2 : str.split(",")) {
                            zM3302a2 &= m3302a(str2, map);
                        }
                        zM3302a |= zM3302a2;
                    } else {
                        zM3302a |= m3302a(str, map);
                    }
                }
                this.f3144e.put(C2714l.m2750a("006)fk<k!eiekVg+gj"), Boolean.valueOf(!zM3302a));
                return !zM3302a;
            }
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
        }
        this.f3144e.put(C2714l.m2750a("006Zfk_kDeiekUgRgj"), Boolean.TRUE);
        return true;
    }

    /* renamed from: b */
    private boolean m3305b(final ArrayList<Boolean> arrayList, final List<String> list) {
        DH.RequestBuilder requestBuilderRequester = DH.requester(FlySDK.getContext());
        if (list == null || list.size() == 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            requestBuilderRequester.isPackageInstalled(it.next());
        }
        final boolean[] zArr = {false};
        requestBuilderRequester.request(new DH.DHResponder() { // from class: cn.fly.commons.k.4
            public void onResponse(DH.DHResponse dHResponse) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    boolean zIsPackageInstalled = dHResponse.isPackageInstalled(new int[]{i2});
                    arrayList.add(Boolean.valueOf(zIsPackageInstalled));
                    boolean[] zArr2 = zArr;
                    boolean z = zIsPackageInstalled | zArr2[0];
                    zArr2[0] = z;
                    if (z) {
                        return;
                    }
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: a */
    private boolean m3302a(String str, HashMap<String, Object> map) {
        boolean z = false;
        if (TextUtils.equals(str, "a")) {
            if (((Integer) ResHelper.forceCast(map.get("a"), 0)).intValue() == 1 && m3309e()) {
                z = true;
            }
            this.f3145f.put("a", Boolean.valueOf(z));
            return z;
        }
        if (TextUtils.equals(str, "p")) {
            List<String> list = (List) ResHelper.forceCast(map.get("p"), (Object) null);
            ArrayList<Boolean> arrayList = new ArrayList<>();
            boolean zM3305b = m3305b(arrayList, list);
            this.f3145f.put("p", arrayList);
            return zM3305b;
        }
        if (TextUtils.equals(str, "fp")) {
            List<String> list2 = (List) ResHelper.forceCast(map.get("fp"), (Object) null);
            ArrayList<Boolean> arrayList2 = new ArrayList<>();
            boolean zM3305b2 = m3305b(arrayList2, list2);
            this.f3145f.put("fp", arrayList2);
            return zM3305b2;
        }
        if (TextUtils.equals(str, "s")) {
            boolean zM3303a = m3303a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("s"), (Object) null));
            this.f3145f.put("s", Boolean.valueOf(zM3303a));
            return zM3303a;
        }
        if (TextUtils.equals(str, "fs")) {
            boolean zM3303a2 = m3303a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("fs"), (Object) null));
            this.f3145f.put("fs", Boolean.valueOf(zM3303a2));
            return zM3303a2;
        }
        if (TextUtils.equals(str, C2623d.f2053l)) {
            if (((Integer) ResHelper.forceCast(map.get(C2623d.f2053l), 0)).intValue() == 1 && cn.fly.tools.b.c.a(FlySDK.getContext()).d().aE()) {
                z = true;
            }
            this.f3145f.put(C2623d.f2053l, Boolean.valueOf(z));
            return z;
        }
        if (TextUtils.equals(str, "bl")) {
            boolean zM3304b = m3304b((String) ResHelper.forceCast(map.get("bl"), ""));
            this.f3145f.put("bl", Boolean.valueOf(zM3304b));
            return zM3304b;
        }
        if (!TextUtils.equals(str, "fda")) {
            return false;
        }
        boolean zM3376a = C2793s.m3376a();
        this.f3145f.put("fda", Boolean.valueOf(zM3376a));
        return zM3376a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m3299a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        return locale.getLanguage().startsWith("zh") && TextUtils.equals(locale.getCountry(), "CN");
    }

    /* renamed from: a */
    private boolean m3303a(ArrayList<Boolean> arrayList, final List<String> list) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (list != null && list.size() > 0) {
            DH.RequestBuilder requestBuilderRequester = DH.requester(FlySDK.getContext());
            for (int i2 = 0; i2 < list.size(); i2++) {
                requestBuilderRequester.queryIntentServices(new Intent(list.get(i2)), 0);
            }
            requestBuilderRequester.request(new DH.DHResponder() { // from class: cn.fly.commons.k.3
                public void onResponse(DH.DHResponse dHResponse) {
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        List listQueryIntentServices = dHResponse.queryIntentServices(new int[]{i3});
                        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                            linkedBlockingQueue.offer(Boolean.TRUE);
                        }
                    }
                    linkedBlockingQueue.offer(Boolean.FALSE);
                }
            });
        }
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(150L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    public void m3310a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3) {
        try {
            Object obj = this.f3144e.get(C2714l.m2750a("006g)egeiek;g:gj"));
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) ResHelper.forceCast(obj, bool);
            boolean zBooleanValue = bool2.booleanValue();
            Boolean bool3 = (Boolean) ResHelper.forceCast(this.f3144e.get(C2714l.m2750a("006@fk]k^eiek+g3gj")), bool);
            boolean zBooleanValue2 = bool3.booleanValue();
            HashMap map4 = new HashMap(4);
            map4.put(C2714l.m2750a("003Lek4gNgj"), bool2);
            map4.put(C2714l.m2750a("003Yekejed"), ResHelper.forceCast(map.get(C2714l.m2750a("003Yekejed")), (Object) null));
            if (!zBooleanValue && map2 != null) {
                map4.put(C2714l.m2750a("0034gjejed"), ResHelper.forceCast(map2.get(C2714l.m2750a("0034gjejed")), (Object) null));
            } else {
                map4.put(C2714l.m2750a("003Cgjejed"), ResHelper.forceCast(map.get(C2714l.m2750a("003Cgjejed")), (Object) null));
            }
            this.f3144e.put(C2714l.m2750a("006g'egeiek]gHgj"), HashonHelper.fromHashMap(map4));
            if (zBooleanValue) {
                HashMap map5 = new HashMap(4);
                map5.put(C2714l.m2750a("0035ekEg!gj"), bool3);
                map5.put(C2714l.m2750a("003Cekejed"), ResHelper.forceCast(map.get(C2714l.m2750a("003Cekejed")), (Object) null));
                if (zBooleanValue2 || map3 == null) {
                    map5.put(C2714l.m2750a("0035gjejed"), ResHelper.forceCast(map.get(C2714l.m2750a("0035gjejed")), (Object) null));
                } else {
                    map5.put(C2714l.m2750a("003!gjejed"), ResHelper.forceCast(map3.get(C2714l.m2750a("003!gjejed")), (Object) null));
                }
                map5.putAll(this.f3145f);
                this.f3144e.put(C2714l.m2750a("006Gfk4k0eiek]gNgj"), HashonHelper.fromHashMap(map5));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }
}
