package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.mobile.office.utils.C20074a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.C32173b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cg */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31929cg {

    /* renamed from: a */
    protected static Context f122142a;

    /* renamed from: a */
    private static a f122143a;

    /* renamed from: a */
    private static C31929cg f122144a;

    /* renamed from: c */
    private static String f122147c;

    /* renamed from: d */
    private static String f122148d;

    /* renamed from: a */
    private long f122149a;

    /* renamed from: a */
    private InterfaceC31928cf f122150a;

    /* renamed from: a */
    protected b f122151a;

    /* renamed from: a */
    private String f122152a;

    /* renamed from: a */
    protected final Map<String, C31926cd> f122153a;

    /* renamed from: b */
    private final long f122154b;

    /* renamed from: b */
    private String f122155b;

    /* renamed from: c */
    private long f122156c;

    /* renamed from: b */
    protected static final Map<String, C31925cc> f122146b = new HashMap();

    /* renamed from: a */
    protected static boolean f122145a = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.cg$a */
    public interface a {
        /* renamed from: a */
        C31929cg mo128978a(Context context, InterfaceC31928cf interfaceC31928cf, b bVar, String str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.cg$b */
    public interface b {
        /* renamed from: a */
        String mo128979a(String str);
    }

    public C31929cg(Context context, InterfaceC31928cf interfaceC31928cf, b bVar, String str) {
        this(context, interfaceC31928cf, bVar, str, null, null);
    }

    /* renamed from: a */
    public static synchronized C31929cg m128947a() {
        C31929cg c31929cg;
        c31929cg = f122144a;
        if (c31929cg == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return c31929cg;
    }

    /* renamed from: b */
    public C31925cc m128965b(String str) {
        return m128958a(str, true);
    }

    /* renamed from: c */
    public C31925cc m128969c(String str) {
        C31926cd c31926cd;
        C31925cc c31925ccM128935a;
        synchronized (this.f122153a) {
            m128964a();
            c31926cd = this.f122153a.get(str);
        }
        if (c31926cd == null || (c31925ccM128935a = c31926cd.m128935a()) == null) {
            return null;
        }
        return c31925ccM128935a;
    }

    /* renamed from: d */
    public C31925cc m128972d(String str) {
        C31925cc c31925cc;
        Map<String, C31925cc> map = f122146b;
        synchronized (map) {
            c31925cc = map.get(str);
        }
        return c31925cc;
    }

    /* renamed from: e */
    public C31925cc m128975e(String str) {
        if (System.currentTimeMillis() - this.f122156c <= this.f122149a * 60000) {
            return null;
        }
        this.f122156c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        C31925cc c31925cc = m128950a(arrayList).get(0);
        if (c31925cc != null) {
            this.f122149a = 0L;
            return c31925cc;
        }
        long j11 = this.f122149a;
        if (j11 >= 15) {
            return null;
        }
        this.f122149a = j11 + 1;
        return null;
    }

    public C31929cg(Context context, InterfaceC31928cf interfaceC31928cf, b bVar, String str, String str2, String str3) {
        this.f122153a = new HashMap();
        this.f122152a = "0";
        this.f122149a = 0L;
        this.f122154b = 15L;
        this.f122156c = 0L;
        this.f122155b = "isp_prov_city_country_ip";
        this.f122151a = bVar;
        if (interfaceC31928cf == null) {
            this.f122150a = new InterfaceC31928cf() { // from class: com.xiaomi.push.cg.1
                @Override // com.xiaomi.push.InterfaceC31928cf
                /* renamed from: a */
                public boolean mo128946a(String str4) {
                    return true;
                }
            };
        } else {
            this.f122150a = interfaceC31928cf;
        }
        this.f122152a = str;
        f122147c = str2 == null ? context.getPackageName() : str2;
        f122148d = str3 == null ? m128956g() : str3;
    }

    /* renamed from: f */
    private String m128955f() {
        return "host_fallbacks";
    }

    /* renamed from: g */
    private String m128956g() throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = f122142a.getPackageManager().getPackageInfo(f122142a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* renamed from: b */
    public String m128966b() {
        return "resolver.msg.xiaomi.net";
    }

    /* renamed from: b */
    public void m128967b() {
        ArrayList<String> arrayList;
        synchronized (this.f122153a) {
            try {
                m128964a();
                arrayList = new ArrayList<>(this.f122153a.keySet());
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C31926cd c31926cd = this.f122153a.get(arrayList.get(size));
                    if (c31926cd != null && c31926cd.m128935a() != null) {
                        arrayList.remove(size);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList<C31925cc> arrayListM128950a = m128950a(arrayList);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (arrayListM128950a.get(i11) != null) {
                m128963a(arrayList.get(i11), arrayListM128950a.get(i11));
            }
        }
    }

    /* renamed from: d */
    public String m128973d() throws IOException {
        BufferedInputStream bufferedInputStream;
        FileInputStream fileInputStream;
        File file;
        try {
            file = new File(f122142a.getFilesDir(), m128955f());
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
            fileInputStream = null;
        }
        if (file.isFile()) {
            fileInputStream = new FileInputStream(file);
            try {
                bufferedInputStream = new BufferedInputStream(fileInputStream);
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
            try {
                String str = new String(C32057h.m130122a(m128954a(), C32217w.m131254a((InputStream) bufferedInputStream)), StandardCharsets.UTF_8);
                AbstractC31818b.m128236b("load host fallbacks = " + str);
                return str;
            } catch (Throwable th4) {
                th = th4;
                try {
                    AbstractC31818b.m128227a("load host exception " + th.getMessage());
                    return null;
                } finally {
                    C32217w.m131249a((Closeable) bufferedInputStream);
                    C32217w.m131249a((Closeable) fileInputStream);
                }
            }
        }
        C32217w.m131249a((Closeable) null);
        C32217w.m131249a((Closeable) null);
        return null;
    }

    /* renamed from: a */
    public static synchronized void m128952a(a aVar) {
        f122143a = aVar;
        f122144a = null;
    }

    /* renamed from: c */
    public String m128970c() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (this.f122153a) {
            try {
                for (Map.Entry<String, C31926cd> entry : this.f122153a.entrySet()) {
                    sb2.append(entry.getKey());
                    sb2.append(":\n");
                    sb2.append(entry.getValue().toString());
                    sb2.append("\n");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static synchronized void m128951a(Context context, InterfaceC31928cf interfaceC31928cf, b bVar, String str, String str2, String str3) {
        try {
            Context applicationContext = context.getApplicationContext();
            f122142a = applicationContext;
            if (applicationContext == null) {
                f122142a = context;
            }
            if (f122144a == null) {
                a aVar = f122143a;
                if (aVar == null) {
                    f122144a = new C31929cg(context, interfaceC31928cf, bVar, str, str2, str3);
                } else {
                    f122144a = aVar.mo128978a(context, interfaceC31928cf, bVar, str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: e */
    public String m128976e() {
        if ("com.xiaomi.xmsf".equals(f122147c)) {
            return f122147c;
        }
        return f122147c + ":pushservice";
    }

    /* renamed from: e */
    public void m128977e() {
        String next;
        synchronized (this.f122153a) {
            try {
                Iterator<C31926cd> it = this.f122153a.values().iterator();
                while (it.hasNext()) {
                    it.next().m128941a(true);
                }
                while (true) {
                    Iterator<String> it2 = this.f122153a.keySet().iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (this.f122153a.get(next).m128938a().isEmpty()) {
                            break;
                        }
                    }
                    this.f122153a.remove(next);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static String m128948a() {
        if (f122142a == null) {
            return "unknown";
        }
        try {
            C31890av c31890avM128665a = C31889au.m128665a();
            if (c31890avM128665a == null) {
                return "unknown";
            }
            if (c31890avM128665a.m128692a() == 1) {
                return "WIFI-UNKNOWN";
            }
            return c31890avM128665a.m128695a() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + c31890avM128665a.m128698b();
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: b */
    public void m128968b(String str) {
        synchronized (this.f122153a) {
            try {
                this.f122153a.clear();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("ver") == 2) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            C31926cd c31926cdM128936a = new C31926cd().m128936a(jSONArrayOptJSONArray.getJSONObject(i11));
                            this.f122153a.put(c31926cdM128936a.m128937a(), c31926cdM128936a);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i12);
                            String strOptString = jSONObject2.optString("host");
                            if (!TextUtils.isEmpty(strOptString)) {
                                try {
                                    C31925cc c31925ccM128913a = new C31925cc(strOptString).m128913a(jSONObject2);
                                    f122146b.put(c31925ccM128913a.f122129b, c31925ccM128913a);
                                    AbstractC31818b.m128227a("load local reserved host for " + c31925ccM128913a.f122129b);
                                } catch (JSONException unused) {
                                    AbstractC31818b.m128227a("parse reserved host fail.");
                                }
                            }
                        }
                    }
                } else {
                    throw new JSONException("Bad version");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m128971c() {
        FileOutputStream fileOutputStreamOpenFileOutput;
        BufferedOutputStream bufferedOutputStream;
        Throwable th2;
        Exception e11;
        synchronized (this.f122153a) {
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                String string = m128960a().toString();
                AbstractC31818b.m128236b("persist host fallbacks = " + string);
                if (TextUtils.isEmpty(string)) {
                    fileOutputStreamOpenFileOutput = null;
                } else {
                    fileOutputStreamOpenFileOutput = f122142a.openFileOutput(m128955f(), 0);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStreamOpenFileOutput);
                        try {
                            try {
                                bufferedOutputStream.write(C32057h.m130123b(m128954a(), string.getBytes(StandardCharsets.UTF_8)));
                                bufferedOutputStream.flush();
                                bufferedOutputStream2 = bufferedOutputStream;
                            } catch (Exception e12) {
                                e11 = e12;
                                AbstractC31818b.m128227a("persist bucket failure: " + e11.getMessage());
                                C32217w.m131249a(bufferedOutputStream);
                                C32217w.m131249a(fileOutputStreamOpenFileOutput);
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            C32217w.m131249a(bufferedOutputStream);
                            C32217w.m131249a(fileOutputStreamOpenFileOutput);
                            throw th2;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        bufferedOutputStream = null;
                        e11 = e;
                        AbstractC31818b.m128227a("persist bucket failure: " + e11.getMessage());
                        C32217w.m131249a(bufferedOutputStream);
                        C32217w.m131249a(fileOutputStreamOpenFileOutput);
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                        th2 = th;
                        C32217w.m131249a(bufferedOutputStream);
                        C32217w.m131249a(fileOutputStreamOpenFileOutput);
                        throw th2;
                    }
                }
                C32217w.m131249a(bufferedOutputStream2);
            } catch (Exception e14) {
                e = e14;
                fileOutputStreamOpenFileOutput = null;
                bufferedOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStreamOpenFileOutput = null;
                bufferedOutputStream = null;
            }
            C32217w.m131249a(fileOutputStreamOpenFileOutput);
        }
    }

    /* renamed from: a */
    public C31925cc m128957a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m128958a(new URL(str).getHost(), true);
        }
        throw new IllegalArgumentException("the url is empty");
    }

    /* renamed from: d */
    public void m128974d() {
        String strM128976e = m128976e();
        try {
            File file = new File(f122142a.getFilesDir(), strM128976e);
            if (file.exists()) {
                boolean zDelete = file.delete();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Delete old host fallbacks file ");
                sb2.append(strM128976e);
                sb2.append(zDelete ? " successful." : " failed.");
                AbstractC31818b.m128227a(sb2.toString());
                return;
            }
            AbstractC31818b.m128236b("Old host fallbacks file " + strM128976e + " does not exist.");
        } catch (Exception e11) {
            AbstractC31818b.m128227a("Delete old host fallbacks file " + strM128976e + " error: " + e11.getMessage());
        }
    }

    /* renamed from: a */
    public C31925cc m128958a(String str, boolean z11) {
        C31925cc c31925ccM128975e;
        AbstractC31818b.m128238b("HostManager", "-->getFallbacksByHost(): host=", str, ", fetchRemoteIfNeed=", Boolean.valueOf(z11));
        if (!TextUtils.isEmpty(str)) {
            if (!this.f122150a.mo128946a(str)) {
                return null;
            }
            C31925cc c31925ccM128969c = m128969c(str);
            return (c31925ccM128969c == null || !c31925ccM128969c.mo128933b()) ? (z11 && C31889au.m128680a(f122142a) && (c31925ccM128975e = m128975e(str)) != null) ? c31925ccM128975e : new C31925cc(str, c31925ccM128969c) { // from class: com.xiaomi.push.cg.2

                /* renamed from: a */
                C31925cc f122158a;

                /* renamed from: b */
                final /* synthetic */ C31925cc f122160b;

                @Override // com.xiaomi.push.C31925cc
                /* renamed from: a */
                public synchronized ArrayList<String> mo128917a(boolean z12) {
                    ArrayList<String> arrayList;
                    try {
                        arrayList = new ArrayList<>();
                        C31925cc c31925cc = this.f122158a;
                        if (c31925cc != null) {
                            arrayList.addAll(c31925cc.mo128917a(true));
                        }
                        Map<String, C31925cc> map = C31929cg.f122146b;
                        synchronized (map) {
                            try {
                                C31925cc c31925cc2 = map.get(((C31925cc) this).f122129b);
                                if (c31925cc2 != null) {
                                    Iterator<String> it = c31925cc2.mo128917a(true).iterator();
                                    while (it.hasNext()) {
                                        String next = it.next();
                                        if (arrayList.indexOf(next) == -1) {
                                            arrayList.add(next);
                                        }
                                    }
                                    arrayList.remove(((C31925cc) this).f122129b);
                                    arrayList.add(((C31925cc) this).f122129b);
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    return arrayList;
                }

                @Override // com.xiaomi.push.C31925cc
                /* renamed from: b */
                public boolean mo128933b() {
                    return false;
                }

                {
                    this.f122160b = c31925ccM128969c;
                    this.f122158a = c31925ccM128969c;
                    ((C31925cc) this).f122129b = ((C31925cc) this).f122129b;
                    if (c31925ccM128969c != null) {
                        this.f122133f = c31925ccM128969c.f122133f;
                    }
                }

                @Override // com.xiaomi.push.C31925cc
                /* renamed from: a */
                public synchronized void mo128926a(String str2, C31924cb c31924cb) {
                    C31925cc c31925cc = this.f122158a;
                    if (c31925cc != null) {
                        c31925cc.mo128926a(str2, c31924cb);
                    }
                }
            } : c31925ccM128969c;
        }
        throw new IllegalArgumentException("the host is empty");
    }

    /* renamed from: a */
    private ArrayList<C31925cc> m128950a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        m128977e();
        synchronized (this.f122153a) {
            try {
                m128964a();
                for (String str : this.f122153a.keySet()) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            } finally {
            }
        }
        Map<String, C31925cc> map = f122146b;
        synchronized (map) {
            try {
                for (Object obj : map.values().toArray()) {
                    C31925cc c31925cc = (C31925cc) obj;
                    if (!c31925cc.mo128933b()) {
                        f122146b.remove(c31925cc.f122129b);
                    }
                }
            } finally {
            }
        }
        if (!arrayList.contains(m128966b())) {
            arrayList.add(m128966b());
        }
        ArrayList<C31925cc> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            arrayList2.add(null);
        }
        try {
            String str2 = C31889au.m128684d(f122142a) ? "wifi" : "wap";
            String strMo128959a = mo128959a(arrayList, str2, this.f122152a, true);
            if (!TextUtils.isEmpty(strMo128959a)) {
                JSONObject jSONObject3 = new JSONObject(strMo128959a);
                AbstractC31818b.m128236b(strMo128959a);
                if ("OK".equalsIgnoreCase(jSONObject3.getString(ExifInterface.LATITUDE_SOUTH))) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject("R");
                    String string = jSONObject4.getString("province");
                    String string2 = jSONObject4.getString("city");
                    String string3 = jSONObject4.getString("isp");
                    String string4 = jSONObject4.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP);
                    String string5 = jSONObject4.getString(C30777bt.f117938O);
                    JSONObject jSONObject5 = jSONObject4.getJSONObject(str2);
                    AbstractC31818b.m128239c("get bucket: net=" + string3 + ", hosts=" + jSONObject5.toString());
                    int i12 = 0;
                    while (i12 < arrayList.size()) {
                        String str3 = arrayList.get(i12);
                        JSONArray jSONArrayOptJSONArray = jSONObject5.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            AbstractC31818b.m128227a("no bucket found for " + str3);
                            jSONObject = jSONObject5;
                        } else {
                            C31925cc c31925cc2 = new C31925cc(str3);
                            int i13 = 0;
                            while (i13 < jSONArrayOptJSONArray.length()) {
                                String string6 = jSONArrayOptJSONArray.getString(i13);
                                if (TextUtils.isEmpty(string6)) {
                                    jSONObject2 = jSONObject5;
                                } else {
                                    jSONObject2 = jSONObject5;
                                    c31925cc2.m128921a(new C31932cj(string6, jSONArrayOptJSONArray.length() - i13));
                                }
                                i13++;
                                jSONObject5 = jSONObject2;
                            }
                            jSONObject = jSONObject5;
                            arrayList2.set(i12, c31925cc2);
                            c31925cc2.f122134g = string5;
                            c31925cc2.f122130c = string;
                            c31925cc2.f122132e = string3;
                            c31925cc2.f122133f = string4;
                            c31925cc2.f122131d = string2;
                            if (jSONObject4.has("stat-percent")) {
                                c31925cc2.m128919a(jSONObject4.getDouble("stat-percent"));
                            }
                            if (jSONObject4.has("stat-domain")) {
                                c31925cc2.m128930b(jSONObject4.getString("stat-domain"));
                            }
                            if (jSONObject4.has(RemoteMessageConst.TTL)) {
                                c31925cc2.m128920a(jSONObject4.getInt(RemoteMessageConst.TTL) * 1000);
                            }
                            m128962a(c31925cc2.m128914a());
                        }
                        i12++;
                        jSONObject5 = jSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        long j11 = jSONObject4.has("reserved-ttl") ? jSONObject4.getInt("reserved-ttl") * 1000 : C20074a.f73703d;
                        Iterator itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String str4 = (String) itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(str4);
                            if (jSONArrayOptJSONArray2 == null) {
                                AbstractC31818b.m128227a("no bucket found for " + str4);
                            } else {
                                C31925cc c31925cc3 = new C31925cc(str4);
                                c31925cc3.m128920a(j11);
                                for (int i14 = 0; i14 < jSONArrayOptJSONArray2.length(); i14++) {
                                    String string7 = jSONArrayOptJSONArray2.getString(i14);
                                    if (!TextUtils.isEmpty(string7)) {
                                        c31925cc3.m128921a(new C31932cj(string7, jSONArrayOptJSONArray2.length() - i14));
                                    }
                                }
                                Map<String, C31925cc> map2 = f122146b;
                                synchronized (map2) {
                                    try {
                                        if (this.f122150a.mo128946a(str4)) {
                                            map2.put(str4, c31925cc3);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e11) {
            AbstractC31818b.m128227a("failed to get bucket " + e11.getMessage());
        }
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            C31925cc c31925cc4 = arrayList2.get(i15);
            if (c31925cc4 != null) {
                m128963a(arrayList.get(i15), c31925cc4);
            }
        }
        m128971c();
        return arrayList2;
    }

    /* renamed from: a */
    public String mo128959a(ArrayList<String> arrayList, String str, String str2, boolean z11) throws IOException, NumberFormatException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<InterfaceC31888at> arrayList3 = new ArrayList();
        arrayList3.add(new C31886ar("type", str));
        if (str.equals("wap")) {
            arrayList3.add(new C31886ar("conpt", m128949a(C31889au.m128670a(f122142a))));
        }
        if (z11) {
            arrayList3.add(new C31886ar("reserved", "1"));
        }
        arrayList3.add(new C31886ar("uuid", str2));
        arrayList3.add(new C31886ar("list", C31897bb.m128762a(arrayList, ",")));
        arrayList3.add(new C31886ar("countrycode", C32173b.m130927a(f122142a).m130932b()));
        arrayList3.add(new C31886ar("push_sdk_vc", String.valueOf(BuildConfig.VERSION_CODE)));
        String strM128966b = m128966b();
        C31925cc c31925ccM128969c = m128969c(strM128966b);
        String str3 = String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", strM128966b);
        if (c31925ccM128969c == null) {
            arrayList2.add(str3);
            Map<String, C31925cc> map = f122146b;
            synchronized (map) {
                try {
                    C31925cc c31925cc = map.get(strM128966b);
                    if (c31925cc != null) {
                        Iterator<String> it = c31925cc.mo128917a(true).iterator();
                        while (it.hasNext()) {
                            arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=5.0", it.next()));
                        }
                    }
                } finally {
                }
            }
        } else {
            arrayList2 = c31925ccM128969c.m128916a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e11 = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            for (InterfaceC31888at interfaceC31888at : arrayList3) {
                builderBuildUpon.appendQueryParameter(interfaceC31888at.mo128658a(), interfaceC31888at.mo128659b());
            }
            try {
                b bVar = this.f122151a;
                if (bVar == null) {
                    return C31889au.m128671a(f122142a, new URL(builderBuildUpon.toString()));
                }
                return bVar.mo128979a(builderBuildUpon.toString());
            } catch (IOException e12) {
                e11 = e12;
            }
        }
        if (e11 == null) {
            return null;
        }
        AbstractC31818b.m128227a("network exception: " + e11.getMessage());
        throw e11;
    }

    /* renamed from: a */
    public void m128961a() {
        synchronized (this.f122153a) {
            this.f122153a.clear();
        }
    }

    /* renamed from: a */
    public void m128963a(String str, C31925cc c31925cc) {
        if (!TextUtils.isEmpty(str) && c31925cc != null) {
            if (this.f122150a.mo128946a(str)) {
                synchronized (this.f122153a) {
                    try {
                        m128964a();
                        if (this.f122153a.containsKey(str)) {
                            this.f122153a.get(str).m128940a(c31925cc);
                        } else {
                            C31926cd c31926cd = new C31926cd(str);
                            c31926cd.m128940a(c31925cc);
                            this.f122153a.put(str, c31926cd);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("the argument is invalid " + str + ", " + c31925cc);
    }

    /* renamed from: a */
    public boolean m128964a() {
        synchronized (this.f122153a) {
            try {
                if (f122145a) {
                    return true;
                }
                f122145a = true;
                this.f122153a.clear();
                try {
                    String strM128973d = m128973d();
                    if (!TextUtils.isEmpty(strM128973d)) {
                        m128968b(strM128973d);
                        AbstractC31818b.m128236b("loading the new hosts succeed");
                        return true;
                    }
                } catch (Throwable th2) {
                    AbstractC31818b.m128227a("load bucket failure: " + th2.getMessage());
                }
                return false;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: a */
    public static void m128953a(String str, String str2) {
        Map<String, C31925cc> map = f122146b;
        C31925cc c31925cc = map.get(str);
        synchronized (map) {
            try {
                if (c31925cc == null) {
                    C31925cc c31925cc2 = new C31925cc(str);
                    c31925cc2.m128920a(C20074a.f73703d);
                    c31925cc2.m128922a(str2);
                    map.put(str, c31925cc2);
                } else {
                    c31925cc.m128922a(str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private byte[] m128954a() {
        return C31896ba.m128757a(f122142a.getPackageName() + "_key_salt");
    }

    /* renamed from: a */
    public static String m128949a(String str) throws UnsupportedEncodingException {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i11 = 0; i11 < bytes.length; i11++) {
                byte b11 = bytes[i11];
                int i12 = b11 & InterfaceC3877j.a.f7822b0;
                if (i12 != 240) {
                    bytes[i11] = (byte) (((b11 & 15) ^ ((byte) (((b11 >> 4) + length) & 15))) | i12);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: a */
    public void m128962a(String str) {
        this.f122155b = str;
    }

    /* renamed from: a */
    public JSONObject m128960a() {
        JSONObject jSONObject;
        synchronized (this.f122153a) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("ver", 2);
                JSONArray jSONArray = new JSONArray();
                Iterator<C31926cd> it = this.f122153a.values().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().m128939a());
                }
                jSONObject.put("data", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                Iterator<C31925cc> it2 = f122146b.values().iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next().m128918a());
                }
                jSONObject.put("reserved", jSONArray2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jSONObject;
    }
}
