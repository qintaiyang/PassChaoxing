package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.taobao.accs.common.Constants;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C31890av;
import com.xiaomi.push.C32010fg;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32034gd;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32098k;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.EnumC32101n;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32199m {

    /* renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C32199m f124133a;

    /* renamed from: a */
    private long f124135a;

    /* renamed from: a */
    private final Context f124136a;

    /* renamed from: a */
    private final SharedPreferences f124137a;

    /* renamed from: b */
    private final boolean f124144b;

    /* renamed from: c */
    private final boolean f124146c;

    /* renamed from: a */
    private final AtomicInteger f124139a = new AtomicInteger(0);

    /* renamed from: a */
    private String f124138a = null;

    /* renamed from: a */
    private volatile boolean f124140a = false;

    /* renamed from: b */
    private String f124142b = null;

    /* renamed from: b */
    private final AtomicInteger f124143b = new AtomicInteger(0);

    /* renamed from: c */
    private final AtomicInteger f124145c = new AtomicInteger(0);

    /* renamed from: a */
    private int f124134a = -1;

    /* renamed from: b */
    private long f124141b = -1;

    /* renamed from: d */
    private final boolean f124147d = m131032g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.m$a */
    public static class a {
        /* renamed from: a */
        public static String m131042a() {
            return "support_wifi_digest";
        }

        /* renamed from: b */
        public static String m131045b(String str) {
            return String.format("HB_dead_time_%s", str);
        }

        /* renamed from: a */
        public static String m131043a(String str) {
            return String.format("HB_%s", str);
        }

        /* renamed from: b */
        public static String m131044b() {
            return "record_support_wifi_digest_reported_time";
        }

        /* renamed from: c */
        public static String m131046c() {
            return "record_hb_count_start";
        }

        /* renamed from: d */
        public static String m131047d() {
            return "record_short_hb_count";
        }

        /* renamed from: e */
        public static String m131048e() {
            return "record_long_hb_count";
        }

        /* renamed from: f */
        public static String m131049f() {
            return "record_hb_change";
        }

        /* renamed from: g */
        public static String m131050g() {
            return "record_mobile_ptc";
        }

        /* renamed from: h */
        public static String m131051h() {
            return "record_wifi_ptc";
        }

        /* renamed from: i */
        public static String m131052i() {
            return "record_ptc_start";
        }

        /* renamed from: j */
        public static String m131053j() {
            return "keep_short_hb_effective_time";
        }
    }

    /* renamed from: b */
    private void m131019b(String str) {
        if ("WIFI-ID-UNKNOWN".equals(str)) {
            String str2 = this.f124138a;
            if (str2 == null || !str2.startsWith("W-")) {
                if (this.f124147d) {
                    this.f124138a = "W-NETWORK_ID_WIFI_DEFAULT";
                } else {
                    this.f124138a = null;
                }
            }
        } else {
            this.f124138a = str;
        }
        int i11 = this.f124137a.getInt(a.m131043a(this.f124138a), -1);
        long j11 = this.f124137a.getLong(a.m131045b(this.f124138a), -1L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i11 != -1) {
            if (j11 == -1) {
                this.f124137a.edit().putLong(a.m131045b(this.f124138a), jCurrentTimeMillis + m131024d()).apply();
            } else if (jCurrentTimeMillis > j11) {
                this.f124137a.edit().remove(a.m131043a(this.f124138a)).remove(a.m131045b(this.f124138a)).apply();
            }
        }
        this.f124139a.getAndSet(0);
        if (TextUtils.isEmpty(this.f124138a) || m131013a() != -1) {
            this.f124140a = false;
        } else {
            this.f124140a = true;
        }
        AbstractC31818b.m128227a(String.format("[HB] network changed, netid:%s, %s", this.f124138a, Boolean.valueOf(this.f124140a)));
    }

    /* renamed from: e */
    private void m131027e() {
        if (this.f124137a.getBoolean(a.m131042a(), false)) {
            return;
        }
        this.f124137a.edit().putBoolean(a.m131042a(), true).apply();
    }

    /* renamed from: f */
    private void m131029f() {
        int i11 = this.f124134a;
        String strM131051h = i11 != 0 ? i11 != 1 ? null : a.m131051h() : a.m131050g();
        if (TextUtils.isEmpty(strM131051h)) {
            return;
        }
        if (this.f124137a.getLong(a.m131052i(), -1L) == -1) {
            this.f124135a = System.currentTimeMillis();
            this.f124137a.edit().putLong(a.m131052i(), this.f124135a).apply();
        }
        this.f124137a.edit().putInt(strM131051h, this.f124137a.getInt(strM131051h, 0) + 1).apply();
    }

    /* renamed from: g */
    private void m131031g() {
        int i11;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (m131023c()) {
            String string = this.f124137a.getString(a.m131049f(), null);
            char c11 = 0;
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split("###")) != null) {
                int i12 = 0;
                while (i12 < strArrSplit.length) {
                    if (!TextUtils.isEmpty(strArrSplit[i12]) && (strArrSplit2 = strArrSplit[i12].split(":::")) != null && strArrSplit2.length >= 4) {
                        String str = strArrSplit2[c11];
                        String str2 = strArrSplit2[1];
                        String str3 = strArrSplit2[2];
                        String str4 = strArrSplit2[3];
                        HashMap map = new HashMap();
                        map.put("event", "change");
                        map.put(Constants.KEY_MODEL, C32098k.m130575a());
                        map.put("net_type", str2);
                        map.put("net_name", str);
                        map.put("interval", str3);
                        map.put("timestamp", str4);
                        m131015a("category_hb_change", null, map);
                        AbstractC31818b.m128227a("[HB] report hb changed events.");
                    }
                    i12++;
                    c11 = 0;
                }
                this.f124137a.edit().remove(a.m131049f()).apply();
            }
            if (this.f124137a.getBoolean(a.m131042a(), false)) {
                long j11 = this.f124137a.getLong(a.m131044b(), 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - j11 > 1296000000) {
                    HashMap map2 = new HashMap();
                    map2.put("event", "support");
                    map2.put(Constants.KEY_MODEL, C32098k.m130575a());
                    map2.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
                    m131015a("category_hb_change", null, map2);
                    AbstractC31818b.m128227a("[HB] report support wifi digest events.");
                    this.f124137a.edit().putLong(a.m131044b(), jCurrentTimeMillis).apply();
                }
            }
            if (m131028e()) {
                int i13 = this.f124137a.getInt(a.m131047d(), 0);
                int i14 = this.f124137a.getInt(a.m131048e(), 0);
                if (i13 > 0 || i14 > 0) {
                    long j12 = this.f124137a.getLong(a.m131046c(), -1L);
                    String strValueOf = String.valueOf(235000);
                    String strValueOf2 = String.valueOf(j12);
                    String strValueOf3 = String.valueOf(System.currentTimeMillis());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("interval", strValueOf);
                        jSONObject.put("c_short", String.valueOf(i13));
                        jSONObject.put("c_long", String.valueOf(i14));
                        jSONObject.put("count", String.valueOf(i13 + i14));
                        jSONObject.put("start_time", strValueOf2);
                        jSONObject.put("end_time", strValueOf3);
                        String string2 = jSONObject.toString();
                        HashMap map3 = new HashMap();
                        map3.put("event", "long_and_short_hb_count");
                        m131015a("category_hb_count", string2, map3);
                        AbstractC31818b.m128227a("[HB] report short/long hb count events.");
                    } catch (Throwable unused) {
                    }
                }
                this.f124137a.edit().putInt(a.m131047d(), 0).putInt(a.m131048e(), 0).putLong(a.m131046c(), System.currentTimeMillis()).apply();
            }
            if (m131030f()) {
                String strValueOf4 = String.valueOf(this.f124135a);
                String strValueOf5 = String.valueOf(System.currentTimeMillis());
                int i15 = this.f124137a.getInt(a.m131050g(), 0);
                if (i15 > 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("net_type", "M");
                        jSONObject2.put("ptc", i15);
                        jSONObject2.put("start_time", strValueOf4);
                        jSONObject2.put("end_time", strValueOf5);
                        String string3 = jSONObject2.toString();
                        HashMap map4 = new HashMap();
                        map4.put("event", "ptc_event");
                        m131015a("category_lc_ptc", string3, map4);
                        AbstractC31818b.m128227a("[HB] report ping timeout count events of mobile network.");
                        this.f124137a.edit().putInt(a.m131050g(), 0).apply();
                        i11 = 0;
                    } catch (Throwable unused2) {
                        i11 = 0;
                        this.f124137a.edit().putInt(a.m131050g(), 0).apply();
                    }
                } else {
                    i11 = 0;
                }
                int i16 = this.f124137a.getInt(a.m131051h(), i11);
                if (i16 > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("net_type", ExifInterface.LONGITUDE_WEST);
                        jSONObject3.put("ptc", i16);
                        jSONObject3.put("start_time", strValueOf4);
                        jSONObject3.put("end_time", strValueOf5);
                        String string4 = jSONObject3.toString();
                        HashMap map5 = new HashMap();
                        map5.put("event", "ptc_event");
                        m131015a("category_lc_ptc", string4, map5);
                        AbstractC31818b.m128227a("[HB] report ping timeout count events of wifi network.");
                    } catch (Throwable unused3) {
                    }
                    this.f124137a.edit().putInt(a.m131051h(), 0).apply();
                }
                this.f124135a = System.currentTimeMillis();
                this.f124137a.edit().putLong(a.m131052i(), this.f124135a).apply();
            }
        }
    }

    /* renamed from: a */
    public void m131034a() {
    }

    /* renamed from: c */
    public void m131040c() {
        if (m131026d()) {
            this.f124142b = this.f124138a;
        }
    }

    /* renamed from: d */
    public void m131041d() {
        if (m131026d()) {
            m131031g();
            if (this.f124140a) {
                this.f124139a.getAndSet(0);
            }
        }
    }

    /* renamed from: a */
    public static C32199m m131014a(Context context) {
        if (f124133a == null) {
            synchronized (C32199m.class) {
                try {
                    if (f124133a == null) {
                        f124133a = new C32199m(context);
                    }
                } finally {
                }
            }
        }
        return f124133a;
    }

    private C32199m(Context context) {
        this.f124136a = context;
        this.f124146c = C32097j.m130562a(context);
        this.f124144b = C32154ah.m130805a(context).m130817a(EnumC32041gk.IntelligentHeartbeatSwitchBoolean.m129895a(), true);
        SharedPreferences sharedPreferences = context.getSharedPreferences("hb_record", 0);
        this.f124137a = sharedPreferences;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getLong(a.m131046c(), -1L) == -1) {
            sharedPreferences.edit().putLong(a.m131046c(), jCurrentTimeMillis).apply();
        }
        long j11 = sharedPreferences.getLong(a.m131052i(), -1L);
        this.f124135a = j11;
        if (j11 == -1) {
            this.f124135a = jCurrentTimeMillis;
            sharedPreferences.edit().putLong(a.m131052i(), jCurrentTimeMillis).apply();
        }
    }

    /* renamed from: c */
    private long m131021c() {
        return this.f124137a.getLong(a.m131053j(), -1L);
    }

    /* renamed from: e */
    private boolean m131028e() {
        long j11 = this.f124137a.getLong(a.m131046c(), -1L);
        if (j11 == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j11 > jCurrentTimeMillis || jCurrentTimeMillis - j11 >= 259200000;
    }

    /* renamed from: c */
    private void m131022c(String str) {
        if (m131018a(str)) {
            this.f124137a.edit().putInt(a.m131043a(str), 235000).apply();
            this.f124137a.edit().putLong(a.m131045b(this.f124138a), System.currentTimeMillis() + m131024d()).apply();
        }
    }

    /* renamed from: d */
    private long m131024d() {
        return C32154ah.m130805a(this.f124136a).m130811a(EnumC32041gk.ShortHeartbeatEffectivePeriodMsLong.m129895a(), C8768q1.f29111J);
    }

    /* renamed from: d */
    private void m131025d(String str) {
        String str2;
        String string;
        if (m131023c() && !TextUtils.isEmpty(str)) {
            if (str.startsWith("W-")) {
                str2 = ExifInterface.LONGITUDE_WEST;
            } else if (!str.startsWith("M-")) {
                return;
            } else {
                str2 = "M";
            }
            String strValueOf = String.valueOf(235000);
            String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(":::");
            sb2.append(str2);
            sb2.append(":::");
            sb2.append(strValueOf);
            sb2.append(":::");
            sb2.append(strValueOf2);
            String string2 = this.f124137a.getString(a.m131049f(), null);
            if (TextUtils.isEmpty(string2)) {
                string = sb2.toString();
            } else {
                string = string2 + "###" + sb2.toString();
            }
            this.f124137a.edit().putString(a.m131049f(), string).apply();
        }
    }

    /* renamed from: a */
    public synchronized void m131036a(C31890av c31890av) {
        try {
            if (m131026d()) {
                String str = null;
                if (c31890av != null) {
                    if (c31890av.m128692a() == 0) {
                        String strM128698b = c31890av.m128698b();
                        if (!TextUtils.isEmpty(strM128698b) && !"UNKNOWN".equalsIgnoreCase(strM128698b)) {
                            str = "M-" + strM128698b;
                        }
                        m131019b(str);
                        this.f124134a = 0;
                    } else if (c31890av.m128692a() != 1 && c31890av.m128692a() != 6) {
                        m131019b(null);
                        this.f124134a = -1;
                    } else {
                        m131019b("WIFI-ID-UNKNOWN");
                        this.f124134a = 1;
                    }
                } else {
                    m131019b(null);
                    this.f124134a = -1;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    private boolean m131023c() {
        return m131026d() && C32154ah.m130805a(this.f124136a).m130817a(EnumC32041gk.IntelligentHeartbeatDataCollectSwitchBoolean.m129895a(), true) && EnumC32101n.China.name().equals(C32173b.m130927a(this.f124136a).m130930a());
    }

    /* renamed from: f */
    private boolean m131030f() {
        if (this.f124135a == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f124135a;
        return j11 > jCurrentTimeMillis || jCurrentTimeMillis - j11 >= 259200000;
    }

    /* renamed from: b */
    public void m131039b() {
        if (m131026d()) {
            m131029f();
            if (this.f124140a && !TextUtils.isEmpty(this.f124138a) && this.f124138a.equals(this.f124142b)) {
                this.f124139a.getAndIncrement();
                AbstractC31818b.m128227a("[HB] ping timeout count:" + this.f124139a);
                if (m131017a()) {
                    AbstractC31818b.m128227a("[HB] change hb interval for net:" + this.f124138a);
                    m131022c(this.f124138a);
                    this.f124140a = false;
                    this.f124139a.getAndSet(0);
                    m131025d(this.f124138a);
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized void m131037a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                m131027e();
            }
            if (m131026d() && !TextUtils.isEmpty(str)) {
                m131019b("W-" + str);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    private boolean m131026d() {
        return this.f124146c && (this.f124144b || this.f124147d || ((m131021c() > System.currentTimeMillis() ? 1 : (m131021c() == System.currentTimeMillis() ? 0 : -1)) >= 0));
    }

    /* renamed from: a */
    public void m131035a(int i11) {
        this.f124137a.edit().putLong(a.m131053j(), System.currentTimeMillis() + (i11 * 1000)).apply();
    }

    /* renamed from: b */
    public long m131038b() {
        return this.f124141b;
    }

    /* renamed from: a */
    private boolean m131017a() {
        return this.f124139a.get() >= Math.max(C32154ah.m130805a(this.f124136a).m130809a(EnumC32041gk.IntelligentHeartbeatNATCountInt.m129895a(), 3), 3);
    }

    /* renamed from: b */
    private boolean m131020b() {
        if (!TextUtils.isEmpty(this.f124138a)) {
            if (this.f124138a.startsWith("M-")) {
                if (!C32154ah.m130805a(this.f124136a).m130817a(EnumC32041gk.IntelligentHeartbeatUseInMobileNetworkBoolean.m129895a(), false)) {
                    return true;
                }
            } else if (this.f124138a.equals("W-NETWORK_ID_WIFI_DEFAULT") && !m131032g()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public long m131033a() {
        int iM131013a;
        long jM129682b = C32010fg.m129682b();
        if (this.f124146c && !m131020b() && ((C32154ah.m130805a(this.f124136a).m130817a(EnumC32041gk.IntelligentHeartbeatSwitchBoolean.m129895a(), true) || m131021c() >= System.currentTimeMillis()) && (iM131013a = m131013a()) != -1)) {
            jM129682b = iM131013a;
        }
        if (!TextUtils.isEmpty(this.f124138a) && !"WIFI-ID-UNKNOWN".equals(this.f124138a) && this.f124134a == 1) {
            m131016a(jM129682b < 300000);
        }
        this.f124141b = jM129682b;
        AbstractC31818b.m128227a("[HB] ping interval:" + jM129682b);
        return jM129682b;
    }

    /* renamed from: a */
    private int m131013a() {
        if (!TextUtils.isEmpty(this.f124138a)) {
            try {
                return this.f124137a.getInt(a.m131043a(this.f124138a), -1);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    /* renamed from: a */
    private boolean m131018a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("W-") || str.startsWith("M-");
    }

    /* renamed from: a */
    private void m131016a(boolean z11) {
        String strM131048e;
        if (m131023c()) {
            int iIncrementAndGet = (z11 ? this.f124143b : this.f124145c).incrementAndGet();
            AbstractC31818b.m128236b(String.format("[HB] %s ping interval count: %s", z11 ? "short" : "long", Integer.valueOf(iIncrementAndGet)));
            if (iIncrementAndGet >= 5) {
                if (z11) {
                    strM131048e = a.m131047d();
                } else {
                    strM131048e = a.m131048e();
                }
                int i11 = this.f124137a.getInt(strM131048e, 0) + iIncrementAndGet;
                this.f124137a.edit().putInt(strM131048e, i11).apply();
                AbstractC31818b.m128227a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", z11 ? "short" : "long", Integer.valueOf(i11)));
                if (z11) {
                    this.f124143b.set(0);
                } else {
                    this.f124145c.set(0);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m131015a(String str, String str2, Map<String, String> map) {
        String str3;
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d(str);
        c32040gj.m129877c("hb_name");
        c32040gj.m129862a("hb_channel");
        c32040gj.m129861a(1L);
        c32040gj.m129873b(str2);
        c32040gj.m129864a(false);
        c32040gj.m129872b(System.currentTimeMillis());
        c32040gj.m129889g(this.f124136a.getPackageName());
        c32040gj.m129884e("com.xiaomi.xmsf");
        if (map == null) {
            map = new HashMap<>();
        }
        C32202p c32202pM131097a = C32203q.m131097a(this.f124136a);
        if (c32202pM131097a == null || TextUtils.isEmpty(c32202pM131097a.f124177a)) {
            str3 = null;
        } else {
            String[] strArrSplit = c32202pM131097a.f124177a.split("@");
            if (strArrSplit.length > 0) {
                str3 = strArrSplit[0];
            }
        }
        map.put("uuid", str3);
        map.put(Constants.KEY_MODEL, C32098k.m130575a());
        Context context = this.f124136a;
        map.put("avc", String.valueOf(C32030g.m129806a(context, context.getPackageName())));
        map.put("pvc", String.valueOf(BuildConfig.VERSION_CODE));
        map.put("cvc", String.valueOf(48));
        c32040gj.m129863a(map);
        C32034gd c32034gdM129842a = C32034gd.m129842a(this.f124136a);
        if (c32034gdM129842a != null) {
            c32034gdM129842a.m129846a(c32040gj, this.f124136a.getPackageName());
        }
    }

    /* renamed from: g */
    private boolean m131032g() {
        return C32154ah.m130805a(this.f124136a).m130817a(EnumC32041gk.IntelligentHeartbeatForUnsupportWifiDigestBoolean.m129895a(), true);
    }
}
