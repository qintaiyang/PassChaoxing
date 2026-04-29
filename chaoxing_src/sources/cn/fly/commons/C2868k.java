package cn.fly.commons;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import cn.bingoogolapple.swipebacklayout.C2706d;
import cn.fly.FlySDK;
import cn.fly.commons.p043a.C2797l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p053b.C2933c;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3007h;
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
public class C2868k {

    /* renamed from: b */
    private static C2868k f3382b = new C2868k();

    /* renamed from: c */
    private volatile boolean f3384c = false;

    /* renamed from: d */
    private volatile long f3385d = 0;

    /* renamed from: e */
    private final ConcurrentHashMap<String, Object> f3386e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private final ConcurrentHashMap<String, Object> f3387f = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AtomicBoolean f3383a = new AtomicBoolean(false);

    /* renamed from: b */
    public boolean m3585b() {
        return m3584a(false);
    }

    /* renamed from: c */
    public ConcurrentHashMap<String, Object> m3586c() {
        return this.f3386e;
    }

    /* renamed from: b */
    private synchronized boolean m3578b(boolean z9) {
        long jLongValue;
        String str;
        try {
            if (z9) {
                HashMap mapFromJson = HashonHelper.fromJson(C2806ae.m3141b().m3172e());
                if (mapFromJson.isEmpty()) {
                    mapFromJson = HashonHelper.fromJson(C2806ae.m3141b().m3169d());
                }
                jLongValue = ((Long) ResHelper.forceCast(mapFromJson.get(C2797l.m3050a("004gdg4fj")), 5L)).longValue() * 1000;
                str = (String) ResHelper.forceCast(mapFromJson.get(C2797l.m3050a("002d[ed")), C2797l.m3050a("006Fififigigigig"));
            } else {
                jLongValue = ((Long) C2811c.m3241a(C2797l.m3050a("004gdgGfj"), 5L)).longValue() * 1000;
                str = (String) C2811c.m3241a(C2797l.m3050a("002d2ed"), C2797l.m3050a("006+ififigigigig"));
            }
            if (this.f3385d != 0 && System.currentTimeMillis() - this.f3385d <= jLongValue) {
                return this.f3384c;
            }
            boolean z10 = m3573a(str) || m3580d();
            if (this.f3385d == 0 || z10 != this.f3384c) {
                m3579c(z10);
            }
            this.f3385d = System.currentTimeMillis();
            this.f3384c = z10;
            return z10;
        } catch (Throwable th) {
            FlyLog.getInstance().m4634e(th);
            return true;
        }
    }

    /* renamed from: c */
    private void m3579c(boolean z9) {
        HashMap map = new HashMap();
        map.put(C2797l.m3050a("005dhgeLek"), Integer.valueOf(!z9 ? 1 : 0));
        map.put(C2797l.m3050a("002EehAd"), ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("002EehAd")), 0));
        map.put(C2797l.m3050a("002-ehed"), ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("002-ehed")), 0));
        map.put(C2797l.m3050a("002@eeGk"), ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("002@eeGk")), 0));
        map.put(C2797l.m3050a("002'gh4k"), ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("002'gh4k")), 0));
        map.put(C2797l.m3050a("002Fek?j"), ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("002Fek?j")), 0));
        map.put(C2797l.m3050a("002JfjPk"), ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("002JfjPk")), 0));
        map.put("ncr", Integer.valueOf(m3580d() ? 1 : 0));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C2797l.m3050a("004j$fd*kg"), "ECMT");
        map2.put(C2797l.m3050a("004[ed6eje"), map);
        map2.put(C2797l.m3050a("008>edHejgjTejegAg"), Long.valueOf(jCurrentTimeMillis));
        C2857d.m3476a().m3486a(jCurrentTimeMillis, map2);
    }

    /* renamed from: e */
    private boolean m3581e() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        C2963DH.requester(FlySDK.getContext()).getCarrierStrict(false).request(new C2963DH.DHResponder() { // from class: cn.fly.commons.k.2
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
                if (!TextUtils.isEmpty(carrierStrict) && !TextUtils.equals("-1", carrierStrict)) {
                    linkedBlockingQueue.offer(Boolean.valueOf(!carrierStrict.startsWith("460")));
                }
                linkedBlockingQueue.offer(Boolean.valueOf(!C2868k.this.m3571a(FlySDK.getContext())));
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

    private C2868k() {
    }

    /* renamed from: a */
    public static C2868k m3568a() {
        return f3382b;
    }

    /* renamed from: d */
    private boolean m3580d() {
        long jM5036b = C3007h.m5029a(FlySDK.getContext()).m5036b("ncat", 0L);
        if (jM5036b > 0) {
            if (System.currentTimeMillis() - jM5036b <= 604800000) {
                return true;
            }
            C3007h.m5029a(FlySDK.getContext()).m5030a("ncat");
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m3584a(boolean z9) {
        return !m3578b(z9);
    }

    /* renamed from: a */
    private boolean m3573a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            char[] charArray = str.toCharArray();
            HashMap map = new HashMap();
            boolean zM3570a = false;
            for (int i9 = 0; i9 < charArray.length; i9++) {
                char c10 = charArray[i9];
                if (c10 == '1') {
                    zM3570a |= m3570a(i9);
                } else if (c10 != '0') {
                    List arrayList = (List) map.get(Character.valueOf(c10));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(i9));
                    map.put(Character.valueOf(charArray[i9]), arrayList);
                }
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                boolean zM3570a2 = true;
                while (it2.hasNext()) {
                    zM3570a2 &= m3570a(((Integer) it2.next()).intValue());
                }
                zM3570a |= zM3570a2;
            }
            return zM3570a;
        } catch (Throwable th) {
            FlyLog.getInstance().m4634e(th);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m3570a(final int i9) {
        final boolean[] zArr = {true};
        C2963DH.RequestBuilder requestBuilderRequester = C2963DH.requester(FlySDK.getContext());
        if (i9 == 0) {
            requestBuilderRequester.checkUA();
        } else if (i9 == 1) {
            requestBuilderRequester.usbEnable();
        } else if (i9 == 2) {
            requestBuilderRequester.vpn();
        } else if (i9 == 3) {
            requestBuilderRequester.isMwpy();
        } else if (i9 == 4) {
            requestBuilderRequester.isRooted();
        } else if (i9 == 5) {
            requestBuilderRequester.m4684cx();
        }
        requestBuilderRequester.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.k.1
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                int i10 = i9;
                if (i10 == 0) {
                    zArr[0] = dHResponse.checkUA();
                    C2868k.this.f3386e.put(C2797l.m3050a("0024eh d"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i10 == 1) {
                    zArr[0] = dHResponse.usbEnable();
                    C2868k.this.f3386e.put(C2797l.m3050a("002;ehed"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i10 == 2) {
                    zArr[0] = dHResponse.vpn();
                    C2868k.this.f3386e.put(C2797l.m3050a("002Tee>k"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i10 == 3) {
                    zArr[0] = dHResponse.isMwpy();
                    C2868k.this.f3386e.put(C2797l.m3050a("002Ogh)k"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else if (i10 == 4) {
                    zArr[0] = dHResponse.isRooted();
                    C2868k.this.f3386e.put(C2797l.m3050a("002+ekZj"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else {
                    if (i10 != 5) {
                        return;
                    }
                    zArr[0] = dHResponse.m4678cx();
                    C2868k.this.f3386e.put(C2797l.m3050a("002Afj2k"), Integer.valueOf(zArr[0] ? 1 : 0));
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: b */
    private boolean m3576b(String str) {
        String strM3644d = C2875r.m3644d();
        if (TextUtils.isEmpty(strM3644d) || strM3644d.length() < str.length()) {
            return false;
        }
        String[] strArrSplit = strM3644d.split("");
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean zEquals = false;
        for (int i9 = 0; i9 < charArray.length; i9++) {
            char c10 = charArray[i9];
            if (c10 == '1') {
                zEquals |= TextUtils.equals(strArrSplit[i9], "1");
            } else if (c10 == '2') {
                arrayList.add(Integer.valueOf(i9));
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
    public boolean m3583a(HashMap<String, Object> map) {
        try {
            List<String> list = (List) ResHelper.forceCast(map.get("j"), null);
            if (list != null && list.size() > 0) {
                boolean zM3574a = false;
                for (String str : list) {
                    if (str.contains(",")) {
                        boolean zM3574a2 = true;
                        for (String str2 : str.split(",")) {
                            zM3574a2 &= m3574a(str2, map);
                        }
                        zM3574a |= zM3574a2;
                    } else {
                        zM3574a |= m3574a(str, map);
                    }
                }
                this.f3386e.put(C2797l.m3050a("006)fk<k!eiekVg+gj"), Boolean.valueOf(!zM3574a));
                return !zM3574a;
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4634e(th);
        }
        this.f3386e.put(C2797l.m3050a("006Zfk_kDeiekUgRgj"), Boolean.TRUE);
        return true;
    }

    /* renamed from: b */
    private boolean m3577b(final ArrayList<Boolean> arrayList, final List<String> list) {
        C2963DH.RequestBuilder requestBuilderRequester = C2963DH.requester(FlySDK.getContext());
        if (list == null || list.size() == 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            requestBuilderRequester.isPackageInstalled(it.next());
        }
        final boolean[] zArr = {false};
        requestBuilderRequester.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.k.4
            @Override // cn.fly.tools.utils.C2963DH.DHResponder
            public void onResponse(C2963DH.DHResponse dHResponse) {
                for (int i9 = 0; i9 < list.size(); i9++) {
                    boolean zIsPackageInstalled = dHResponse.isPackageInstalled(i9);
                    arrayList.add(Boolean.valueOf(zIsPackageInstalled));
                    boolean[] zArr2 = zArr;
                    boolean z9 = zIsPackageInstalled | zArr2[0];
                    zArr2[0] = z9;
                    if (z9) {
                        return;
                    }
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: a */
    private boolean m3574a(String str, HashMap<String, Object> map) {
        boolean z9 = false;
        if (TextUtils.equals(str, "a")) {
            if (((Integer) ResHelper.forceCast(map.get("a"), 0)).intValue() == 1 && m3581e()) {
                z9 = true;
            }
            this.f3387f.put("a", Boolean.valueOf(z9));
            return z9;
        }
        if (TextUtils.equals(str, "p")) {
            List<String> list = (List) ResHelper.forceCast(map.get("p"), null);
            ArrayList<Boolean> arrayList = new ArrayList<>();
            boolean zM3577b = m3577b(arrayList, list);
            this.f3387f.put("p", arrayList);
            return zM3577b;
        }
        if (TextUtils.equals(str, "fp")) {
            List<String> list2 = (List) ResHelper.forceCast(map.get("fp"), null);
            ArrayList<Boolean> arrayList2 = new ArrayList<>();
            boolean zM3577b2 = m3577b(arrayList2, list2);
            this.f3387f.put("fp", arrayList2);
            return zM3577b2;
        }
        if (TextUtils.equals(str, "s")) {
            boolean zM3575a = m3575a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("s"), null));
            this.f3387f.put("s", Boolean.valueOf(zM3575a));
            return zM3575a;
        }
        if (TextUtils.equals(str, "fs")) {
            boolean zM3575a2 = m3575a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("fs"), null));
            this.f3387f.put("fs", Boolean.valueOf(zM3575a2));
            return zM3575a2;
        }
        if (TextUtils.equals(str, C2706d.f2295l)) {
            if (((Integer) ResHelper.forceCast(map.get(C2706d.f2295l), 0)).intValue() == 1 && C2933c.m4413a(FlySDK.getContext()).m4418d().mo4231aE()) {
                z9 = true;
            }
            this.f3387f.put(C2706d.f2295l, Boolean.valueOf(z9));
            return z9;
        }
        if (TextUtils.equals(str, "bl")) {
            boolean zM3576b = m3576b((String) ResHelper.forceCast(map.get("bl"), ""));
            this.f3387f.put("bl", Boolean.valueOf(zM3576b));
            return zM3576b;
        }
        if (!TextUtils.equals(str, "fda")) {
            return false;
        }
        boolean zM3647a = C2876s.m3647a();
        this.f3387f.put("fda", Boolean.valueOf(zM3647a));
        return zM3647a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m3571a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        return locale.getLanguage().startsWith("zh") && TextUtils.equals(locale.getCountry(), "CN");
    }

    /* renamed from: a */
    private boolean m3575a(ArrayList<Boolean> arrayList, final List<String> list) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (list != null && list.size() > 0) {
            C2963DH.RequestBuilder requestBuilderRequester = C2963DH.requester(FlySDK.getContext());
            for (int i9 = 0; i9 < list.size(); i9++) {
                requestBuilderRequester.queryIntentServices(new Intent(list.get(i9)), 0);
            }
            requestBuilderRequester.request(new C2963DH.DHResponder() { // from class: cn.fly.commons.k.3
                @Override // cn.fly.tools.utils.C2963DH.DHResponder
                public void onResponse(C2963DH.DHResponse dHResponse) {
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i10);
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
    public void m3582a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3) {
        try {
            Object obj = this.f3386e.get(C2797l.m3050a("006g)egeiek;g:gj"));
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) ResHelper.forceCast(obj, bool);
            boolean zBooleanValue = bool2.booleanValue();
            Boolean bool3 = (Boolean) ResHelper.forceCast(this.f3386e.get(C2797l.m3050a("006@fk]k^eiek+g3gj")), bool);
            boolean zBooleanValue2 = bool3.booleanValue();
            HashMap map4 = new HashMap(4);
            map4.put(C2797l.m3050a("003Lek4gNgj"), bool2);
            map4.put(C2797l.m3050a("003Yekejed"), ResHelper.forceCast(map.get(C2797l.m3050a("003Yekejed")), null));
            if (!zBooleanValue && map2 != null) {
                map4.put(C2797l.m3050a("0034gjejed"), ResHelper.forceCast(map2.get(C2797l.m3050a("0034gjejed")), null));
            } else {
                map4.put(C2797l.m3050a("003Cgjejed"), ResHelper.forceCast(map.get(C2797l.m3050a("003Cgjejed")), null));
            }
            this.f3386e.put(C2797l.m3050a("006g'egeiek]gHgj"), HashonHelper.fromHashMap(map4));
            if (zBooleanValue) {
                HashMap map5 = new HashMap(4);
                map5.put(C2797l.m3050a("0035ekEg!gj"), bool3);
                map5.put(C2797l.m3050a("003Cekejed"), ResHelper.forceCast(map.get(C2797l.m3050a("003Cekejed")), null));
                if (zBooleanValue2 || map3 == null) {
                    map5.put(C2797l.m3050a("0035gjejed"), ResHelper.forceCast(map.get(C2797l.m3050a("0035gjejed")), null));
                } else {
                    map5.put(C2797l.m3050a("003!gjejed"), ResHelper.forceCast(map3.get(C2797l.m3050a("003!gjejed")), null));
                }
                map5.putAll(this.f3387f);
                this.f3386e.put(C2797l.m3050a("006Gfk4k0eiek]gNgj"), HashonHelper.fromHashMap(map5));
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
    }
}
