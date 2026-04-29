package cn.fly.commons;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.p076a.C3313l;
import cn.fly.tools.FlyLog;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3523h;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import com.chaoxing.mobile.office.utils.C20074a;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.umeng.analytics.pro.C30761bd;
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
public class C3384k {

    /* renamed from: b */
    private static C3384k f5089b = new C3384k();

    /* renamed from: c */
    private volatile boolean f5091c = false;

    /* renamed from: d */
    private volatile long f5092d = 0;

    /* renamed from: e */
    private final ConcurrentHashMap<String, Object> f5093e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private final ConcurrentHashMap<String, Object> f5094f = new ConcurrentHashMap<>();

    /* renamed from: a */
    public final AtomicBoolean f5090a = new AtomicBoolean(false);

    /* renamed from: b */
    public boolean m6876b() {
        return m6875a(false);
    }

    /* renamed from: c */
    public ConcurrentHashMap<String, Object> m6877c() {
        return this.f5093e;
    }

    /* renamed from: b */
    private synchronized boolean m6869b(boolean z11) {
        long jLongValue;
        String str;
        try {
            if (z11) {
                HashMap mapFromJson = HashonHelper.fromJson(C3322ae.m6432b().m6463e());
                if (mapFromJson.isEmpty()) {
                    mapFromJson = HashonHelper.fromJson(C3322ae.m6432b().m6460d());
                }
                jLongValue = ((Long) ResHelper.forceCast(mapFromJson.get(C3313l.m6341a("004gdg4fj")), 5L)).longValue() * 1000;
                str = (String) ResHelper.forceCast(mapFromJson.get(C3313l.m6341a("002d[ed")), C3313l.m6341a("006Fififigigigig"));
            } else {
                jLongValue = ((Long) C3327c.m6532a(C3313l.m6341a("004gdgGfj"), 5L)).longValue() * 1000;
                str = (String) C3327c.m6532a(C3313l.m6341a("002d2ed"), C3313l.m6341a("006+ififigigigig"));
            }
            if (this.f5092d != 0 && System.currentTimeMillis() - this.f5092d <= jLongValue) {
                return this.f5091c;
            }
            boolean z12 = m6864a(str) || m6871d();
            if (this.f5092d == 0 || z12 != this.f5091c) {
                m6870c(z12);
            }
            this.f5092d = System.currentTimeMillis();
            this.f5091c = z12;
            return z12;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7925e(th2);
            return true;
        }
    }

    /* renamed from: c */
    private void m6870c(boolean z11) {
        HashMap map = new HashMap();
        map.put(C3313l.m6341a("005dhgeLek"), Integer.valueOf(!z11 ? 1 : 0));
        map.put(C3313l.m6341a("002EehAd"), ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("002EehAd")), 0));
        map.put(C3313l.m6341a("002-ehed"), ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("002-ehed")), 0));
        map.put(C3313l.m6341a("002@eeGk"), ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("002@eeGk")), 0));
        map.put(C3313l.m6341a("002'gh4k"), ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("002'gh4k")), 0));
        map.put(C3313l.m6341a("002Fek?j"), ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("002Fek?j")), 0));
        map.put(C3313l.m6341a("002JfjPk"), ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("002JfjPk")), 0));
        map.put("ncr", Integer.valueOf(m6871d() ? 1 : 0));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(C3313l.m6341a("004j$fd*kg"), "ECMT");
        map2.put(C3313l.m6341a("004[ed6eje"), map);
        map2.put(C3313l.m6341a("008>edHejgjTejegAg"), Long.valueOf(jCurrentTimeMillis));
        C3373d.m6767a().m6777a(jCurrentTimeMillis, map2);
    }

    /* renamed from: e */
    private boolean m6872e() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        C3479DH.requester(FlySDK.getContext()).getCarrierStrict(false).request(new C3479DH.DHResponder() { // from class: cn.fly.commons.k.2
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                String carrierStrict = dHResponse.getCarrierStrict(new int[0]);
                if (!TextUtils.isEmpty(carrierStrict) && !TextUtils.equals("-1", carrierStrict)) {
                    linkedBlockingQueue.offer(Boolean.valueOf(!carrierStrict.startsWith("460")));
                }
                linkedBlockingQueue.offer(Boolean.valueOf(!C3384k.this.m6862a(FlySDK.getContext())));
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

    private C3384k() {
    }

    /* renamed from: a */
    public static C3384k m6859a() {
        return f5089b;
    }

    /* renamed from: d */
    private boolean m6871d() {
        long jM8327b = C3523h.m8320a(FlySDK.getContext()).m8327b("ncat", 0L);
        if (jM8327b > 0) {
            if (System.currentTimeMillis() - jM8327b <= C20074a.f73703d) {
                return true;
            }
            C3523h.m8320a(FlySDK.getContext()).m8321a("ncat");
        }
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m6875a(boolean z11) {
        return !m6869b(z11);
    }

    /* renamed from: a */
    private boolean m6864a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            char[] charArray = str.toCharArray();
            HashMap map = new HashMap();
            boolean zM6861a = false;
            for (int i11 = 0; i11 < charArray.length; i11++) {
                char c11 = charArray[i11];
                if (c11 == '1') {
                    zM6861a |= m6861a(i11);
                } else if (c11 != '0') {
                    List arrayList = (List) map.get(Character.valueOf(c11));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(i11));
                    map.put(Character.valueOf(charArray[i11]), arrayList);
                }
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                boolean zM6861a2 = true;
                while (it2.hasNext()) {
                    zM6861a2 &= m6861a(((Integer) it2.next()).intValue());
                }
                zM6861a |= zM6861a2;
            }
            return zM6861a;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7925e(th2);
            return true;
        }
    }

    /* renamed from: a */
    private boolean m6861a(final int i11) {
        final boolean[] zArr = {true};
        C3479DH.RequestBuilder requestBuilderRequester = C3479DH.requester(FlySDK.getContext());
        if (i11 == 0) {
            requestBuilderRequester.checkUA();
        } else if (i11 == 1) {
            requestBuilderRequester.usbEnable();
        } else if (i11 == 2) {
            requestBuilderRequester.vpn();
        } else if (i11 == 3) {
            requestBuilderRequester.isMwpy();
        } else if (i11 == 4) {
            requestBuilderRequester.isRooted();
        } else if (i11 == 5) {
            requestBuilderRequester.m7975cx();
        }
        requestBuilderRequester.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.k.1
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                int i12 = i11;
                if (i12 == 0) {
                    zArr[0] = dHResponse.checkUA();
                    C3384k.this.f5093e.put(C3313l.m6341a("0024eh d"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i12 == 1) {
                    zArr[0] = dHResponse.usbEnable();
                    C3384k.this.f5093e.put(C3313l.m6341a("002;ehed"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i12 == 2) {
                    zArr[0] = dHResponse.vpn();
                    C3384k.this.f5093e.put(C3313l.m6341a("002Tee>k"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i12 == 3) {
                    zArr[0] = dHResponse.isMwpy();
                    C3384k.this.f5093e.put(C3313l.m6341a("002Ogh)k"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else if (i12 == 4) {
                    zArr[0] = dHResponse.isRooted();
                    C3384k.this.f5093e.put(C3313l.m6341a("002+ekZj"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else {
                    if (i12 != 5) {
                        return;
                    }
                    zArr[0] = dHResponse.m7969cx();
                    C3384k.this.f5093e.put(C3313l.m6341a("002Afj2k"), Integer.valueOf(zArr[0] ? 1 : 0));
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: b */
    private boolean m6867b(String str) {
        String strM6935d = C3391r.m6935d();
        if (TextUtils.isEmpty(strM6935d) || strM6935d.length() < str.length()) {
            return false;
        }
        String[] strArrSplit = strM6935d.split("");
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean zEquals = false;
        for (int i11 = 0; i11 < charArray.length; i11++) {
            char c11 = charArray[i11];
            if (c11 == '1') {
                zEquals |= TextUtils.equals(strArrSplit[i11], "1");
            } else if (c11 == '2') {
                arrayList.add(Integer.valueOf(i11));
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
    public boolean m6874a(HashMap<String, Object> map) {
        try {
            List<String> list = (List) ResHelper.forceCast(map.get("j"), null);
            if (list != null && list.size() > 0) {
                boolean zM6865a = false;
                for (String str : list) {
                    if (str.contains(",")) {
                        boolean zM6865a2 = true;
                        for (String str2 : str.split(",")) {
                            zM6865a2 &= m6865a(str2, map);
                        }
                        zM6865a |= zM6865a2;
                    } else {
                        zM6865a |= m6865a(str, map);
                    }
                }
                this.f5093e.put(C3313l.m6341a("006)fk<k!eiekVg+gj"), Boolean.valueOf(!zM6865a));
                return !zM6865a;
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7925e(th2);
        }
        this.f5093e.put(C3313l.m6341a("006Zfk_kDeiekUgRgj"), Boolean.TRUE);
        return true;
    }

    /* renamed from: b */
    private boolean m6868b(final ArrayList<Boolean> arrayList, final List<String> list) {
        C3479DH.RequestBuilder requestBuilderRequester = C3479DH.requester(FlySDK.getContext());
        if (list == null || list.size() == 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            requestBuilderRequester.isPackageInstalled(it.next());
        }
        final boolean[] zArr = {false};
        requestBuilderRequester.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.k.4
            @Override // cn.fly.tools.utils.C3479DH.DHResponder
            public void onResponse(C3479DH.DHResponse dHResponse) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    boolean zIsPackageInstalled = dHResponse.isPackageInstalled(i11);
                    arrayList.add(Boolean.valueOf(zIsPackageInstalled));
                    boolean[] zArr2 = zArr;
                    boolean z11 = zIsPackageInstalled | zArr2[0];
                    zArr2[0] = z11;
                    if (z11) {
                        return;
                    }
                }
            }
        });
        return zArr[0];
    }

    /* renamed from: a */
    private boolean m6865a(String str, HashMap<String, Object> map) {
        boolean z11 = false;
        if (TextUtils.equals(str, "a")) {
            if (((Integer) ResHelper.forceCast(map.get("a"), 0)).intValue() == 1 && m6872e()) {
                z11 = true;
            }
            this.f5094f.put("a", Boolean.valueOf(z11));
            return z11;
        }
        if (TextUtils.equals(str, "p")) {
            List<String> list = (List) ResHelper.forceCast(map.get("p"), null);
            ArrayList<Boolean> arrayList = new ArrayList<>();
            boolean zM6868b = m6868b(arrayList, list);
            this.f5094f.put("p", arrayList);
            return zM6868b;
        }
        if (TextUtils.equals(str, "fp")) {
            List<String> list2 = (List) ResHelper.forceCast(map.get("fp"), null);
            ArrayList<Boolean> arrayList2 = new ArrayList<>();
            boolean zM6868b2 = m6868b(arrayList2, list2);
            this.f5094f.put("fp", arrayList2);
            return zM6868b2;
        }
        if (TextUtils.equals(str, "s")) {
            boolean zM6866a = m6866a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("s"), null));
            this.f5094f.put("s", Boolean.valueOf(zM6866a));
            return zM6866a;
        }
        if (TextUtils.equals(str, "fs")) {
            boolean zM6866a2 = m6866a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("fs"), null));
            this.f5094f.put("fs", Boolean.valueOf(zM6866a2));
            return zM6866a2;
        }
        if (TextUtils.equals(str, "d")) {
            if (((Integer) ResHelper.forceCast(map.get("d"), 0)).intValue() == 1 && C3449c.m7704a(FlySDK.getContext()).m7709d().mo7522aE()) {
                z11 = true;
            }
            this.f5094f.put("d", Boolean.valueOf(z11));
            return z11;
        }
        if (TextUtils.equals(str, C30761bd.f117881t)) {
            boolean zM6867b = m6867b((String) ResHelper.forceCast(map.get(C30761bd.f117881t), ""));
            this.f5094f.put(C30761bd.f117881t, Boolean.valueOf(zM6867b));
            return zM6867b;
        }
        if (!TextUtils.equals(str, "fda")) {
            return false;
        }
        boolean zM6938a = C3392s.m6938a();
        this.f5094f.put("fda", Boolean.valueOf(zM6938a));
        return zM6938a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m6862a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        return locale.getLanguage().startsWith("zh") && TextUtils.equals(locale.getCountry(), C27341e.f103034e);
    }

    /* renamed from: a */
    private boolean m6866a(ArrayList<Boolean> arrayList, final List<String> list) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (list != null && list.size() > 0) {
            C3479DH.RequestBuilder requestBuilderRequester = C3479DH.requester(FlySDK.getContext());
            for (int i11 = 0; i11 < list.size(); i11++) {
                requestBuilderRequester.queryIntentServices(new Intent(list.get(i11)), 0);
            }
            requestBuilderRequester.request(new C3479DH.DHResponder() { // from class: cn.fly.commons.k.3
                @Override // cn.fly.tools.utils.C3479DH.DHResponder
                public void onResponse(C3479DH.DHResponse dHResponse) {
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i12);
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
    public void m6873a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3) {
        try {
            Object obj = this.f5093e.get(C3313l.m6341a("006g)egeiek;g:gj"));
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) ResHelper.forceCast(obj, bool);
            boolean zBooleanValue = bool2.booleanValue();
            Boolean bool3 = (Boolean) ResHelper.forceCast(this.f5093e.get(C3313l.m6341a("006@fk]k^eiek+g3gj")), bool);
            boolean zBooleanValue2 = bool3.booleanValue();
            HashMap map4 = new HashMap(4);
            map4.put(C3313l.m6341a("003Lek4gNgj"), bool2);
            map4.put(C3313l.m6341a("003Yekejed"), ResHelper.forceCast(map.get(C3313l.m6341a("003Yekejed")), null));
            if (!zBooleanValue && map2 != null) {
                map4.put(C3313l.m6341a("0034gjejed"), ResHelper.forceCast(map2.get(C3313l.m6341a("0034gjejed")), null));
            } else {
                map4.put(C3313l.m6341a("003Cgjejed"), ResHelper.forceCast(map.get(C3313l.m6341a("003Cgjejed")), null));
            }
            this.f5093e.put(C3313l.m6341a("006g'egeiek]gHgj"), HashonHelper.fromHashMap(map4));
            if (zBooleanValue) {
                HashMap map5 = new HashMap(4);
                map5.put(C3313l.m6341a("0035ekEg!gj"), bool3);
                map5.put(C3313l.m6341a("003Cekejed"), ResHelper.forceCast(map.get(C3313l.m6341a("003Cekejed")), null));
                if (zBooleanValue2 || map3 == null) {
                    map5.put(C3313l.m6341a("0035gjejed"), ResHelper.forceCast(map.get(C3313l.m6341a("0035gjejed")), null));
                } else {
                    map5.put(C3313l.m6341a("003!gjejed"), ResHelper.forceCast(map3.get(C3313l.m6341a("003!gjejed")), null));
                }
                map5.putAll(this.f5094f);
                this.f5093e.put(C3313l.m6341a("006Gfk4k0eiek]gNgj"), HashonHelper.fromHashMap(map5));
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
    }
}
