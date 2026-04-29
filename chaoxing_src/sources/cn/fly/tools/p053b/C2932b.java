package cn.fly.tools.p053b;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.net.Proxy;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.NeighboringCellInfo;
import android.text.TextUtils;
import androidx.core.os.C1071b;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2858e;
import cn.fly.commons.C2875r;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyMeta;
import cn.fly.commons.p043a.C2797l;
import cn.fly.commons.p045c.C2815d;
import cn.fly.tools.C2947c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.C3000a;
import cn.fly.tools.utils.C3004e;
import cn.fly.tools.utils.C3005f;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.NtFetcher;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.BlockingQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: cn.fly.tools.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2932b {

    /* renamed from: b */
    private static C2932b f3941b;

    /* renamed from: a */
    private Context f3942a;

    /* renamed from: c */
    private volatile int f3943c = -1;

    /* renamed from: a */
    public static synchronized C2932b m4305a(Context context) {
        try {
            if (f3941b == null && context != null) {
                f3941b = new C2932b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3941b;
    }

    /* renamed from: aF */
    private boolean m4316aF() {
        try {
            return ((Boolean) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C2797l.m3050a("016efJedekelejedemelgjemgm0g^ggehfk")), C2797l.m3050a("019Gejgjgm]g=ggehfkfkRgYekfeelMffgdjgLed"), new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: I */
    public boolean m4335I() {
        return C2963DH.SyncMtd.getOSVersionIntForFly() >= 17 ? Settings.Secure.getInt(this.f3942a.getContentResolver(), "adb_enabled", 0) > 0 : Settings.Secure.getInt(this.f3942a.getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* renamed from: J */
    public boolean m4336J() {
        return C2963DH.SyncMtd.getOSVersionIntForFly() >= 17 ? Settings.Secure.getInt(this.f3942a.getContentResolver(), "development_settings_enabled", 0) > 0 : Settings.Secure.getInt(this.f3942a.getContentResolver(), "development_settings_enabled", 0) > 0;
    }

    /* renamed from: L */
    public boolean m4338L() {
        return false;
    }

    /* renamed from: N */
    public boolean m4340N() {
        String host;
        int port;
        try {
            if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 14) {
                host = System.getProperty(C2797l.m3050a("014ijjk6em1kVekelfjfdglelgjBj"));
                String property = System.getProperty(C2797l.m3050a("014ijjk*em)kGekelfjfdhmelek(j"));
                if (property == null) {
                    property = "-1";
                }
                try {
                    port = Integer.parseInt(property);
                } catch (Throwable unused) {
                    port = -1;
                }
            } else {
                host = Proxy.getHost(this.f3942a);
                port = Proxy.getPort(this.f3942a);
            }
            return (TextUtils.isEmpty(host) || port == -1) ? false : true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* renamed from: P */
    public String m4342P() {
        try {
            String id = TimeZone.getDefault().getID();
            if (!TextUtils.isEmpty(id)) {
                return id;
            }
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            Settings.System.getConfiguration(this.f3942a.getContentResolver(), configuration);
            Locale locale = configuration.locale;
            if (locale == null) {
                locale = Locale.getDefault();
            }
            return Calendar.getInstance(locale).getTimeZone().getID();
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: al */
    public String m4372al() {
        String strGroup = null;
        try {
            String strMo4260ay = C2933c.m4413a(this.f3942a).m4418d().mo4260ay();
            String strMo4221a = C2933c.m4413a(this.f3942a).m4418d().mo4221a("ro.build.ver.physical");
            if (!TextUtils.isEmpty(strMo4221a) && strMo4221a.contains(strMo4260ay)) {
                Matcher matcher = Pattern.compile(strMo4260ay + "(\\.\\d+)?").matcher(strMo4221a);
                while (matcher.find()) {
                    strGroup = matcher.group();
                }
            }
            return strGroup;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return strGroup;
        }
    }

    /* renamed from: ap */
    public Object m4376ap() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int i9;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        Object systemServiceSafe;
        int i10 = -1;
        HashMap map = null;
        if (C2858e.m3510h()) {
            Object objInvokeInstanceMethodNoThrow = CSCenter.getInstance().isCellLocationDataEnable() ? (!C2963DH.SyncMtd.checkPermission(C2797l.m3050a("041ef(edekelejedem=kgDekegejgjgjejelHfNemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh")) || (systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005kiYel3fg"))) == null) ? null : ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2797l.m3050a("015Tfk;gjYfe8ghhAgfel^dej.ejel>f"), null, new Object[0]) : CSCenter.getInstance().getCellLocation();
            if (objInvokeInstanceMethodNoThrow != null) {
                map = new HashMap();
                if (C2797l.m3050a("016^feedeg6eYfeKghhGgfel!dej0ejelPf").equals(objInvokeInstanceMethodNoThrow.getClass().getSimpleName())) {
                    map.put(C2797l.m3050a("016:feedegGe*fe5ghhRgfel:dej^ejel^f"), 1);
                    int iIntValue7 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("022=fkLgjPgk$eOgjCgMfmVjej6ejelJf%gf)ejQej)j+ehedPg"), -1, new Object[0]), -1)).intValue();
                    iIntValue4 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("023)fk.gj+gkEe>gjEg=fm)jej3ejelKfUgfel.f5fkej]j.ehedZg"), -1, new Object[0]), -1)).intValue();
                    iIntValue5 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("0166fk:gjOgk0eRgj*gTfm9jejRejel!f7ffed"), -1, new Object[0]), -1)).intValue();
                    iIntValue6 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("011Efk5gj3fmfdgjCjgAegffed"), -1, new Object[0]), -1)).intValue();
                    iIntValue3 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("012<fk:gjXfhPgj$ghelekfiffed"), -1, new Object[0]), -1)).intValue();
                    i9 = iIntValue7;
                    iIntValue2 = -1;
                    iIntValue = -1;
                } else {
                    map.put(C2797l.m3050a("016]feedegNe@fe0ghhUgfel@dej6ejelRf"), -1);
                    iIntValue = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("006Rfk<gj7hmgj'd"), -1, new Object[0]), -1)).intValue();
                    int iIntValue8 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("0065fkBgjIgf$ed"), -1, new Object[0]), -1)).intValue();
                    iIntValue2 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C2797l.m3050a("006:fk<gj_feejed"), -1, new Object[0]), -1)).intValue();
                    i10 = iIntValue8;
                    iIntValue3 = -1;
                    i9 = -1;
                    iIntValue4 = -1;
                    iIntValue5 = -1;
                    iIntValue6 = -1;
                }
                map.put(C2797l.m3050a("003hed"), Integer.valueOf(i10));
                map.put(C2797l.m3050a("004dghh"), Integer.valueOf(iIntValue2));
                map.put(C2797l.m3050a("003k8gjId"), Integer.valueOf(iIntValue));
                map.put(C2797l.m3050a("003,ggejed"), Integer.valueOf(iIntValue5));
                map.put(C2797l.m3050a("0036gjejed"), Integer.valueOf(iIntValue6));
                map.put(C2797l.m3050a("003f(ejed"), Integer.valueOf(iIntValue3));
                map.put(C2797l.m3050a("003hej"), Integer.valueOf(i9));
                map.put(C2797l.m3050a("003hPelDf"), Integer.valueOf(iIntValue4));
            }
        }
        return map;
    }

    /* renamed from: av */
    public boolean m4382av() {
        return false;
    }

    /* renamed from: b */
    public String m4384b() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str.trim() : str;
    }

    /* renamed from: c */
    public String m4387c() {
        return Build.MANUFACTURER;
    }

    /* renamed from: d */
    public String m4389d() {
        try {
            String str = C2933c.m4413a(this.f3942a).m4418d().mo4292n() + "|" + C2963DH.SyncMtd.getOSVersionIntForFly() + "|" + C2963DH.SyncMtd.getManufacturerForFly() + "|" + m4399l() + "|" + m4398k();
            String strM4386b = m4386b(false);
            if (strM4386b == null) {
                strM4386b = "";
            } else if (strM4386b.length() > 16) {
                strM4386b = strM4386b.substring(0, 16);
            }
            return Data.Base64AES(str, strM4386b);
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return "";
        }
    }

    /* renamed from: e */
    public String m4391e() {
        return C2933c.m4413a(this.f3942a).m4418d().mo4291m() + "|" + C2963DH.SyncMtd.getOSVersionIntForFly() + "|" + C2963DH.SyncMtd.getManufacturerForFly() + "|" + m4399l() + "|" + m4398k();
    }

    /* renamed from: f */
    public int m4393f() {
        return Build.VERSION.SDK_INT;
    }

    /* renamed from: g */
    public String m4394g() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: h */
    public String m4395h() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: p */
    public int m4403p() {
        try {
            int iIntValue = ((Integer) FlyMeta.get(null, C2797l.m3050a("011*ee@gYekgjejelTf;feeledXg"), Integer.class, 0)).intValue();
            if (iIntValue > 0) {
                return iIntValue;
            }
            Object objMo4263b = C2933c.m4413a(this.f3942a).m4418d().mo4263b(false, 0, m4401n(), 0);
            return C2963DH.SyncMtd.getOSVersionIntForFly() >= 28 ? (int) C2947c.m4618g(objMo4263b, C2963DH.SyncMtd.getPackageName()) : C2947c.m4616f(objMo4263b, C2963DH.SyncMtd.getPackageName());
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return 0;
        }
    }

    /* renamed from: t */
    public String m4407t() throws Throwable {
        return null;
    }

    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> m4408u() {
        if (!C2858e.m3510h()) {
            return null;
        }
        try {
            if (!m4390d(C2797l.m3050a("041efUedekelejedem2kg,ekegejgjgjejel?fLemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh")) || m4341O()) {
                return null;
            }
            List arrayList = new ArrayList();
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005kiOel@fg"));
                if (systemServiceSafe != null) {
                    arrayList = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, C2797l.m3050a("022 fk8gj8fhZg3ejfkUi=ggelekejAfEfkfe<ghhPff1f^fgel"), new Object[0]);
                }
            } else {
                List<NeighboringCellInfo> neighboringCellInfo = CSCenter.getInstance().getNeighboringCellInfo();
                if (neighboringCellInfo != null && !neighboringCellInfo.isEmpty()) {
                    arrayList.addAll(neighboringCellInfo);
                }
            }
            if (arrayList == null || arrayList.size() <= 0) {
                return null;
            }
            ArrayList<HashMap<String, Object>> arrayList2 = new ArrayList<>();
            for (Object obj : arrayList) {
                Integer num = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C2797l.m3050a("006Nfk<gjUfeejed"), new Object[0]), -1);
                int iIntValue = num.intValue();
                Integer num2 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C2797l.m3050a("0065fk-gj5gf'ed"), new Object[0]), -1);
                int iIntValue2 = num2.intValue();
                Integer num3 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C2797l.m3050a("007FfkYgjRhkgjgjej"), new Object[0]), -1);
                num3.intValue();
                Integer num4 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C2797l.m3050a("006Gfk2gj[hmgjHd"), new Object[0]), -1);
                num4.intValue();
                Integer num5 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C2797l.m3050a("014=fk<gjGfhLgj%ghelekfigdfdKkg"), new Object[0]), -1);
                num5.intValue();
                if (iIntValue != -1 && iIntValue2 != -1) {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put(C2797l.m3050a("004dghh"), num);
                    map.put(C2797l.m3050a("003hed"), num2);
                    map.put(C2797l.m3050a("004Hekgjgjej"), num3);
                    map.put(C2797l.m3050a("003k*gj.d"), num4);
                    map.put(C2797l.m3050a("011fgj5ghelekfigdfdMkg"), num5);
                    arrayList2.add(map);
                }
            }
            if (arrayList2.size() > 0) {
                return arrayList2;
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: aB */
    private HashMap<String, String> m4312aB() {
        try {
            return (HashMap) ResHelper.readObjectFromFile(ResHelper.getDataCacheFile(this.f3942a, C2797l.m3050a("004Sem^ef7gj")).getAbsolutePath());
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            ResHelper.getDataCacheFile(this.f3942a, C2797l.m3050a("004?emQefPgj")).delete();
            return null;
        }
    }

    /* renamed from: aC */
    private Set<String> m4313aC() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        Object objM3641c;
        HashSet hashSet = new HashSet();
        if (C2858e.m3504b() && !C2797l.m3050a("005BegNgPejheeh").equalsIgnoreCase(C2963DH.SyncMtd.getManufacturerForFly()) && C2940j.m4595a()) {
            try {
                try {
                    objM3641c = C2875r.m3641c(C2797l.m3050a("016k+egjgLh%ejgj[j+jg5ked=fiJe*fkGg'gj"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("014!fk%gjHffOfkFeh!j>fm[jZek%geLeg"), new Object[0]);
                        try {
                            inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                            } catch (Throwable th2) {
                                bufferedReader = null;
                                th = th2;
                            }
                            try {
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    String strTrim = line.trim();
                                    if (strTrim.length() > 8 && strTrim.substring(0, 8).equalsIgnoreCase(C2797l.m3050a("008kedPfiTe;fkTgl"))) {
                                        String strTrim2 = strTrim.substring(8).trim();
                                        if (!TextUtils.isEmpty(strTrim2)) {
                                            hashSet.add(strTrim2);
                                        }
                                    }
                                }
                                C2875r.m3633a(bufferedReader, inputStreamReader, inputStream);
                                if (objM3641c != null) {
                                    ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("0077ed2g4gjLj5ekelfd"), new Object[0]);
                                    return hashSet;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    FlyLog.getInstance().m4645w(th);
                                    C2875r.m3633a(bufferedReader, inputStreamReader, inputStream);
                                    if (objM3641c != null) {
                                        ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("0077ed2g4gjLj5ekelfd"), new Object[0]);
                                    }
                                    return hashSet;
                                } catch (Throwable th4) {
                                    C2875r.m3633a(bufferedReader, inputStreamReader, inputStream);
                                    if (objM3641c != null) {
                                        try {
                                            ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("0077ed2g4gjLj5ekelfd"), new Object[0]);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            bufferedReader = null;
                            th = th5;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        inputStream = null;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th7) {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
                th = th7;
                objM3641c = null;
            }
        }
        return hashSet;
    }

    /* renamed from: aD */
    private Set<String> m4314aD() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        Object objM3641c;
        HashSet hashSet = new HashSet();
        if (C2858e.m3504b()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    objM3641c = C2875r.m3641c(C2797l.m3050a("032d.egedjg?kedXfiZeSfkQgOjgefeh7gBekfdil^edj(ejeeejLj8ej>gBgjjgilNe*jg") + C2797l.m3050a("026efHedekelejedemejEfjgfjNemMedjKejel]fEemidgefffh") + " " + C2797l.m3050a("008Vililehgj:g=ekjggi"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("014 fkRgj]ffCfk*eh6jJfm]j4ekQgeLeg"), new Object[0]);
                        if (inputStream != null) {
                            try {
                                inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                                try {
                                    bufferedReader = new BufferedReader(inputStreamReader);
                                    try {
                                        String strM3050a = C2797l.m3050a("012ked^fiRe9fkKgKfhEe4egYg6jj");
                                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                            String strTrim = line.trim();
                                            if (strTrim.length() > strM3050a.length() && strTrim.substring(0, strM3050a.length()).equalsIgnoreCase(strM3050a)) {
                                                String strTrim2 = strTrim.substring(strM3050a.length()).trim();
                                                if (!TextUtils.isEmpty(strTrim2)) {
                                                    hashSet.add(strTrim2);
                                                }
                                            }
                                        }
                                        bufferedReader2 = bufferedReader;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            FlyLog.getInstance().m4645w(th);
                                            C2875r.m3633a(bufferedReader, inputStreamReader, inputStream);
                                            if (objM3641c != null) {
                                                ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("007)ed.g.gjIj_ekelfd"), new Object[0]);
                                            }
                                            return hashSet;
                                        } catch (Throwable th3) {
                                            C2875r.m3633a(bufferedReader, inputStreamReader, inputStream);
                                            if (objM3641c != null) {
                                                try {
                                                    ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("007)ed.g.gjIj_ekelfd"), new Object[0]);
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    bufferedReader = null;
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                bufferedReader = null;
                                th = th5;
                                inputStreamReader = null;
                            }
                        } else {
                            inputStreamReader = null;
                        }
                        C2875r.m3633a(bufferedReader2, inputStreamReader, inputStream);
                        if (objM3641c != null) {
                            ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("007)ed.g.gjIj_ekelfd"), new Object[0]);
                            return hashSet;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        inputStream = null;
                    }
                } catch (Throwable th7) {
                    inputStream = null;
                    inputStreamReader = null;
                    bufferedReader = null;
                    th = th7;
                    objM3641c = null;
                }
            } catch (Throwable unused2) {
            }
        }
        return hashSet;
    }

    /* renamed from: aE */
    private Set<String> m4315aE() {
        HashSet hashSet = new HashSet();
        if (C2858e.m3504b()) {
            for (int i9 = 10000; i9 <= 13000; i9++) {
                String[] strArr = (String[]) ReflectHelper.invokeInstanceMethod(this.f3942a.getPackageManager(), "getPackagesForUid", new Object[]{Integer.valueOf(i9)}, new Class[]{Integer.TYPE}, null);
                if (strArr != null && !TextUtils.isEmpty(strArr[0]) && !strArr[0].startsWith(C2797l.m3050a("035d[elegemfkelelfkBhg9em'efAedekelejedemCjVekej?diWekelegOghWejggekWeDekfd"))) {
                    hashSet.add(strArr[0]);
                }
            }
        }
        return hashSet;
    }

    /* renamed from: ax */
    private String m4317ax() {
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + ":" + ((Object) null) + ":" + C2933c.m4413a(this.f3942a).m4418d().mo4292n()));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: ay */
    private String m4318ay() {
        HashMap map;
        HashMap<String, Object> mapM4319az = m4319az();
        if (mapM4319az == null || (map = (HashMap) mapM4319az.get(C2797l.m3050a("0101ed3gGeeej0dg8ffDf(fgel"))) == null) {
            return null;
        }
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + ":" + ((Object) null) + ":" + ((String) map.get(C2797l.m3050a("005CegeledSgh")))));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* renamed from: az */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HashMap<String, Object> m4319az() {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        HashMap<String, Object> mapM4307a;
        File dataCacheFile = ResHelper.getDataCacheFile(this.f3942a, C2797l.m3050a("014d,elegegLm+edgggj,m,emedehejed"), true);
        if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
            try {
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    objectInputStream = new ObjectInputStream(fileInputStream);
                } catch (Throwable unused) {
                    objectInputStream = null;
                }
            } catch (Throwable unused2) {
                fileInputStream = null;
                objectInputStream = null;
            }
            try {
                mapM4307a = (HashMap) objectInputStream.readObject();
                C2875r.m3633a(objectInputStream, fileInputStream);
            } catch (Throwable unused3) {
                C2875r.m3633a(objectInputStream, fileInputStream);
                mapM4307a = null;
                if (mapM4307a != null) {
                    mapM4307a = m4307a(dataCacheFile);
                    if (!mapM4307a.isEmpty()) {
                    }
                }
                return null;
            }
            if (mapM4307a != null || mapM4307a.isEmpty()) {
                mapM4307a = m4307a(dataCacheFile);
            }
            if (!mapM4307a.isEmpty()) {
                return (HashMap) mapM4307a.get(C2797l.m3050a("010:ed0g]eeej.dgUff2f6fgel"));
            }
        }
        return null;
    }

    /* renamed from: f */
    private boolean m4323f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[a-z0-9]+$");
    }

    /* renamed from: g */
    private void m4324g(String str) {
        FileOutputStream fileOutputStream;
        File cacheRootFile = ResHelper.getCacheRootFile(this.f3942a, C2797l.m3050a("0039emedfi"));
        if (cacheRootFile != null && cacheRootFile.exists()) {
            cacheRootFile.delete();
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(cacheRootFile);
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream2.writeObject(str.toCharArray());
                    objectOutputStream2.flush();
                    C2875r.m3633a(objectOutputStream2, fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    try {
                        FlyLog.getInstance().m4629d(th);
                        C2875r.m3633a(objectOutputStream, fileOutputStream);
                    } catch (Throwable th2) {
                        C2875r.m3633a(objectOutputStream, fileOutputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6 A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00bf, blocks: (B:30:0x008e, B:41:0x00b6), top: B:57:0x000a }] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.InputStreamReader, java.io.Reader] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m4325h(String str) {
        boolean z9;
        Object objM3641c;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        BufferedReader bufferedReader = null;
        try {
            try {
                objM3641c = C2875r.m3641c(C2797l.m3050a("002kNgj"));
                try {
                    inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("014QfkOgjYffJfk^ehMjOfm.j2ekRgeIeg"), new Object[0]);
                    try {
                        ?? inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                Pattern patternCompile = Pattern.compile("^\\s*(\\S+)\\s+(\\d+)\\s+(\\d+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+(\\d+)\\s+(\\w)\\s+(.+)$");
                                z9 = true;
                                while (true) {
                                    try {
                                        String line = bufferedReader2.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        Matcher matcher = patternCompile.matcher(line);
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(2);
                                            String strGroup2 = matcher.group(3);
                                            String strGroup3 = matcher.group(6);
                                            String packageName = C2963DH.SyncMtd.getPackageName();
                                            if ((TextUtils.equals(packageName, strGroup3) && (TextUtils.equals(strGroup, str) || TextUtils.equals(strGroup2, str))) || (strGroup3 != null && strGroup3.contains(packageName) && TextUtils.equals(str, strGroup))) {
                                                z9 = false;
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        bufferedReader = bufferedReader2;
                                        inputStream3 = inputStreamReader;
                                        C2875r.m3633a(bufferedReader, inputStream3, inputStream);
                                        if (objM3641c != null) {
                                        }
                                        return z9;
                                    }
                                }
                                C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader2, inputStreamReader, inputStream});
                            } catch (Throwable unused2) {
                                bufferedReader = bufferedReader2;
                                inputStream2 = inputStreamReader;
                                z9 = true;
                                inputStream3 = inputStream2;
                                C2875r.m3633a(bufferedReader, inputStream3, inputStream);
                                if (objM3641c != null) {
                                }
                                return z9;
                            }
                        } catch (Throwable unused3) {
                            inputStream2 = inputStreamReader;
                        }
                    } catch (Throwable unused4) {
                        inputStream2 = null;
                    }
                } catch (Throwable unused5) {
                    inputStream = null;
                    inputStream2 = inputStream;
                    z9 = true;
                    inputStream3 = inputStream2;
                    C2875r.m3633a(bufferedReader, inputStream3, inputStream);
                    if (objM3641c != null) {
                        ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("007$ed'gGgj*jHekelfd"), new Object[0]);
                    }
                    return z9;
                }
            } catch (Throwable unused6) {
                objM3641c = null;
                inputStream = null;
            }
            if (objM3641c != null) {
                ReflectHelper.invokeInstanceMethod(objM3641c, C2797l.m3050a("007$ed'gGgj*jHekelfd"), new Object[0]);
            }
        } catch (Throwable unused7) {
        }
        return z9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        r3.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r5 == null) goto L33;
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, Object> m4327A() {
        HashMap<String, Object> map = new HashMap<>();
        try {
            FileReader fileReader = new FileReader(C2797l.m3050a("013mk$ekelKdmdk,ehej*fOfgel"));
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            ArrayList arrayList = new ArrayList();
            map.put(C2797l.m3050a("010k[ekelNdg_gjgjelekgj"), arrayList);
            while (true) {
                HashMap map2 = null;
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        fileReader.close();
                        return map;
                    }
                    if (TextUtils.isEmpty(line)) {
                        break;
                    }
                    String strTrim = line.trim();
                    if (strTrim.startsWith(C2797l.m3050a("009kLekelMdgCgjgjelek"))) {
                        if (map2 != null) {
                            arrayList.add(map2);
                        }
                        map2 = new HashMap();
                    }
                    String[] strArrSplit = strTrim.split(":");
                    if (strArrSplit.length > 1) {
                        if (map2 == null) {
                            map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                        } else {
                            map2.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return map;
        }
    }

    /* renamed from: B */
    public ArrayList<ArrayList<String>> m4328B() {
        ArrayList<ArrayList<String>> arrayList = new ArrayList<>();
        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 28) {
            try {
                FileReader fileReader = new FileReader(C2797l.m3050a("017mk>ekelXdmjj7fdQmJedekejee+gCekgj"));
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        fileReader.close();
                        return arrayList;
                    }
                    if (!TextUtils.isEmpty(line)) {
                        String[] strArrSplit = line.trim().split(" ");
                        if (strArrSplit.length > 1) {
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            for (String str : strArrSplit) {
                                if (!TextUtils.isEmpty(str)) {
                                    arrayList2.add(str.trim());
                                }
                            }
                            arrayList.add(arrayList2);
                        }
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4628d(th.getMessage(), new Object[0]);
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public String m4329C() {
        String strM4458a = C2935e.m4454a(this.f3942a).m4458a(C2797l.m3050a("0140ekelemfi6g1ek=fghCemefSg3egeh"), "0");
        return strM4458a == null ? "0" : strM4458a;
    }

    /* renamed from: D */
    public HashMap<String, HashMap<String, Long>> m4330D() {
        long availableBlocksLong;
        long freeBlocksLong;
        long blockCountLong;
        long blockSizeLong;
        HashMap<String, HashMap<String, Long>> map = new HashMap<>();
        String[] strArr = {C2797l.m3050a("006%gjed:deTeked"), C2797l.m3050a("0044edYeje")};
        for (int i9 = 0; i9 < 2; i9++) {
            String str = strArr[i9];
            HashMap<String, Long> map2 = new HashMap<>();
            map2.put("available", -1L);
            map2.put(C2797l.m3050a("004Yfgek'gg"), -1L);
            map2.put(C2797l.m3050a("005jTelQjeh"), -1L);
            map.put(str, map2);
        }
        HashMap map3 = new HashMap();
        String strM4406s = m4406s();
        if (strM4406s != null) {
            map3.put(C2797l.m3050a("006?gjedEde^eked"), new StatFs(strM4406s));
        }
        File dataDirectory = Environment.getDataDirectory();
        if (dataDirectory != null) {
            map3.put(C2797l.m3050a("004Ied9eje"), new StatFs(dataDirectory.getPath()));
        }
        for (Map.Entry entry : map3.entrySet()) {
            StatFs statFs = (StatFs) entry.getValue();
            if (C2963DH.SyncMtd.getOSVersionIntForFly() <= 18) {
                availableBlocksLong = statFs.getAvailableBlocks() * statFs.getBlockSize();
                freeBlocksLong = statFs.getFreeBlocks() * statFs.getBlockSize();
                blockCountLong = statFs.getBlockCount();
                blockSizeLong = statFs.getBlockSize();
            } else {
                availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                freeBlocksLong = statFs.getFreeBlocksLong() * statFs.getBlockSizeLong();
                blockCountLong = statFs.getBlockCountLong();
                blockSizeLong = statFs.getBlockSizeLong();
            }
            long j9 = blockCountLong * blockSizeLong;
            HashMap<String, Long> map4 = map.get(entry.getKey());
            map4.put("available", Long.valueOf(availableBlocksLong));
            map4.put(C2797l.m3050a("0046fgekDgg"), Long.valueOf(freeBlocksLong));
            map4.put(C2797l.m3050a("005j[el'jeh"), Long.valueOf(j9));
        }
        return map;
    }

    /* renamed from: E */
    public HashMap<String, Long> m4331E() {
        HashMap<String, Long> map = new HashMap<>();
        map.put("available", -1L);
        map.put(C2797l.m3050a("005j@el;jeh"), -1L);
        map.put(C2797l.m3050a("0050ejgjgfelgh"), -1L);
        map.put(C2797l.m3050a("009ji_ek0gZgjUi elWh ed"), -1L);
        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("008edj.ejeeej[j!fd"));
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2797l.m3050a("013.fkCgj5id]g5egelekfdffQfGfgel"), null, memoryInfo);
        map.put("available", Long.valueOf(memoryInfo.availMem));
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 16) {
            map.put(C2797l.m3050a("005jMel_jeh"), Long.valueOf(memoryInfo.totalMem));
        }
        map.put(C2797l.m3050a("005Jejgjgfelgh"), Long.valueOf(memoryInfo.lowMemory ? 1L : 0L));
        map.put(C2797l.m3050a("009ji,ek+g]gj i4el!hZed"), Long.valueOf(memoryInfo.threshold));
        return map;
    }

    /* renamed from: G */
    public boolean m4333G() {
        String[] strArr = {C2797l.m3050a("020d@elegem'jQel]k ihel<if(ghehemeg!eLfkejgjfi"), C2797l.m3050a("024;ejelemfkej,jiSehggemSiTehgjfifdedfkemeg0e>fkejgjfi"), C2797l.m3050a("032Jed%g4emekelggeeem=efOedekelejedemfjUk6elgjCg@edemejCf%gj-jehhg*ek"), C2797l.m3050a("028Yelekfkemeg2g!elgh?dejOemNgIedfjEkBelgj2g>edemegXefe*fk7gHek"), C2797l.m3050a("0272egelKgBemgjGi*ejheehfiehemekNg^edejek?gdj>gj*jEelek*e1fk?g"), C2797l.m3050a("018Zeg3g*emgh;g6ejgjQiRehemfiYg]ekHfghIgjeh"), C2797l.m3050a("0277ejelemfkej5ji,ehggemeeeeggifgiiigiemegOei>elgjViEelihel"), C2797l.m3050a("013Rglelelfiemhfejehhgehemhh2k"), "club.youppgd.adhook", C2797l.m3050a("027NejGdSehem]f2eh9hhkj;ekem$ekkh6ejgj0jGed^gjgdjTelek"), C2797l.m3050a("032Tejelemfkej]ji%ehggemZi<ehgjfifdedfkemegLgEegelekfdedHgjgdj$elek"), C2797l.m3050a("034d)elegemfkej8jiYehggemEdekfj@ekej4k6gjemfi2g-ek=fgh5fg9heVgj:igNek")};
        for (int i9 = 0; i9 < 12; i9++) {
            if (C2933c.m4413a(this.f3942a).m4418d().mo4217a(strArr[i9], 0) != null) {
                return true;
            }
        }
        try {
            throw new Exception("msk");
        } catch (Throwable th) {
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(C2797l.m3050a("035 ed3gUemekelggeeemRefTedekelejedemfj2kLelgj[g:edemhh[kVelgjWg7edgkekejedfk4g"))) {
                    return true;
                }
            }
            try {
                try {
                    ClassLoader.getSystemClassLoader().loadClass(C2797l.m3050a("036Ued8g3emekelggeeemPef*edekelejedemfj7kOelgjXgHedemhhQkGelgj2gDedglEghkgFekgj")).newInstance();
                    try {
                        ClassLoader.getSystemClassLoader().loadClass(C2797l.m3050a("035Zed,gYemekelggeeem%efUedekelejedemfj$k]elgjJg6edemhhZkJelgj7g]edgkekejedfk=g")).newInstance();
                    } catch (IllegalAccessException | InstantiationException unused) {
                    }
                    return true;
                } catch (IllegalAccessException | InstantiationException unused2) {
                    return true;
                }
            } catch (Throwable unused3) {
                BufferedReader bufferedReader = null;
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(C2797l.m3050a("006mkYekelJdm") + Process.myPid() + C2797l.m3050a("005m$egHek;gj")));
                    boolean zContains = false;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null || zContains) {
                                break;
                            }
                            zContains = line.toLowerCase().contains(C2797l.m3050a("006[fjQk:elgjMgCed"));
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = bufferedReader2;
                            try {
                                FlyLog.getInstance().m4629d(th);
                                C2875r.m3633a(bufferedReader);
                                return false;
                            } catch (Throwable th3) {
                                C2875r.m3633a(bufferedReader);
                                throw th3;
                            }
                        }
                    }
                    C2875r.m3633a(bufferedReader2);
                    return zContains;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
    }

    /* renamed from: H */
    public boolean m4334H() {
        return (this.f3942a.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: K */
    public boolean m4337K() {
        Intent intentM3622a = C2875r.m3622a((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return intentM3622a != null && intentM3622a.getIntExtra("plugged", -1) == 2;
    }

    /* renamed from: M */
    public boolean m4339M() {
        ApplicationInfo applicationInfoMo4218a = C2933c.m4413a(this.f3942a).m4418d().mo4218a(false, C2963DH.SyncMtd.getPackageName(), 1);
        return (applicationInfoMo4218a == null || (applicationInfoMo4218a.flags & 2) == 0) ? false : true;
    }

    /* renamed from: Q */
    public String m4343Q() {
        return C2933c.m4413a(this.f3942a).m4418d().mo4221a(C2797l.m3050a("015_ekelemggehej[hXedemfg.heWeeelek"));
    }

    /* renamed from: R */
    public String m4344R() {
        return C2933c.m4413a(this.f3942a).m4418d().mo4221a(C2797l.m3050a("020]fkgjegemee]gYekgjejel;f(emgg@e<gj5g*gg^ef*ed"));
    }

    /* renamed from: S */
    public String m4345S() {
        return C2933c.m4413a(this.f3942a).m4418d().mo4221a(C2797l.m3050a("016_ekelem6k*ekeledeh8dj@emggelKe;eked"));
    }

    /* renamed from: T */
    public String m4346T() {
        return C2933c.m4413a(this.f3942a).m4418d().mo4221a(C2797l.m3050a("017EekelemggelUeSekedem.khej0fgelekeg"));
    }

    /* renamed from: U */
    public int m4347U() {
        return NtFetcher.getInstance(this.f3942a).getDtNtType();
    }

    /* renamed from: V */
    public String m4348V() {
        return Build.BRAND;
    }

    /* renamed from: W */
    public boolean m4349W() {
        return m4320b(this.f3942a) != 0;
    }

    /* renamed from: X */
    public String m4350X() {
        try {
            if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                return Application.getProcessName();
            }
            Method declaredMethod = Class.forName(C2797l.m3050a("026efOedekelejedemVekk8emge>djKejeeejAj5fdgdUi]ekIge:ed"), false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            return objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Throwable th) {
            FlyLog.getInstance().m4628d("getProcessName: " + th, new Object[0]);
            return "";
        }
    }

    /* renamed from: Y */
    public long m4351Y() {
        Object objMo4263b = C2933c.m4413a(this.f3942a).m4418d().mo4263b(false, 0, m4401n(), 0);
        if (objMo4263b != null) {
            return C2947c.m4614e(objMo4263b, C2963DH.SyncMtd.getPackageName());
        }
        return 0L;
    }

    /* renamed from: Z */
    public String m4352Z() {
        return Build.DEVICE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.BufferedReader] */
    /* renamed from: aa */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m4361aa() {
        Object objM3641c;
        InputStream inputStream;
        ?? bufferedReader;
        String line;
        Closeable closeable;
        try {
            objM3641c = C2875r.m3641c(C2797l.m3050a("021dej=jgLmk,ekel=dm^gj[gh=fgAmd>fkekelehJk"));
        } catch (Throwable th) {
            th = th;
            objM3641c = null;
            inputStream = null;
        }
        try {
            inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("014.fkBgjXffBfkTeh>jZfmFj^ekWge-eg"), null, new Object[0]);
            if (inputStream != null) {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    try {
                        line = bufferedReader.readLine();
                        closeable = bufferedReader;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            FlyLog.getInstance().m4629d(th);
                            C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                            if (objM3641c != null) {
                                ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007=ed]g7gjYj+ekelfd"), null, new Object[0]);
                            }
                            return null;
                        } catch (Throwable th3) {
                            C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                            if (objM3641c != null) {
                                ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007=ed]g7gjYj+ekelfd"), null, new Object[0]);
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = 0;
                }
            } else {
                closeable = null;
                line = null;
            }
            C2875r.m3633a(closeable, inputStream);
            if (objM3641c != null) {
                ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007=ed]g7gjYj+ekelfd"), null, new Object[0]);
            }
            return line;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
            bufferedReader = inputStream;
            FlyLog.getInstance().m4629d(th);
            C2875r.m3633a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
            if (objM3641c != null) {
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* renamed from: ab */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m4362ab() {
        Object objM3641c;
        InputStream inputStream;
        InputStream inputStream2;
        try {
            objM3641c = C2875r.m3641c(C2797l.m3050a("017dej7jg6mk:ekelTdmdk<ehejQf6fgel"));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("014.fkFgj9ff-fkLeh jKfm>j+ek8ge,eg"), null, new Object[0]);
                if (inputStream == null) {
                    C2875r.m3633a(null, inputStream);
                    if (objM3641c == null) {
                        return "";
                    }
                    ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                    return "";
                }
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            stringBuffer.append(line);
                        } catch (Throwable th) {
                            th = th;
                            inputStream2 = bufferedReader;
                            try {
                                FlyLog.getInstance().m4629d(th);
                                C2875r.m3633a(inputStream2, inputStream);
                                if (objM3641c != null) {
                                }
                            } catch (Throwable th2) {
                                C2875r.m3633a(inputStream2, inputStream);
                                if (objM3641c != null) {
                                    ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                                }
                                throw th2;
                            }
                        }
                    }
                    bufferedReader.close();
                    String lowerCase = stringBuffer.toString().toLowerCase();
                    C2875r.m3633a(bufferedReader, inputStream);
                    if (objM3641c != null) {
                        ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                    }
                    return lowerCase;
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                inputStream2 = inputStream;
                FlyLog.getInstance().m4629d(th);
                C2875r.m3633a(inputStream2, inputStream);
                if (objM3641c != null) {
                    return "";
                }
                ReflectHelper.invokeInstanceMethodNoThrow(objM3641c, C2797l.m3050a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                return "";
            }
        } catch (Throwable th5) {
            th = th5;
            objM3641c = null;
            inputStream = null;
        }
    }

    /* renamed from: ac */
    public String m4363ac() {
        return C2815d.m3310b(this.f3942a);
    }

    /* renamed from: ae */
    public HashMap<String, Object> m4365ae() {
        return C2815d.m3308a(this.f3942a);
    }

    /* renamed from: af */
    public String m4366af() {
        return Settings.Secure.getString(this.f3942a.getContentResolver(), C2797l.m3050a("010efPedekelejedeiejed"));
    }

    /* renamed from: ag */
    public long m4367ag() {
        return Build.TIME;
    }

    /* renamed from: ah */
    public double m4368ah() {
        return ResHelper.getScreenInch(this.f3942a);
    }

    /* renamed from: ai */
    public int m4369ai() {
        return ResHelper.getScreenPpi(this.f3942a);
    }

    /* renamed from: aj */
    public boolean m4370aj() {
        return C2797l.m3050a("007^glTe,ekegel'fPfd").equalsIgnoreCase((String) ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C2797l.m3050a("025d)elegem*i2ehUeZghJgLejemgjfdgj;jg$egemgkehejVhPedhjfj"), null), C2797l.m3050a("010UfkNgjGhigjgkek_ef>ed"), null, new Object[0]));
    }

    /* renamed from: ak */
    public String m4371ak() {
        return C2933c.m4413a(this.f3942a).m4418d().mo4221a(C2797l.m3050a("028i1gheigj]d2emggehej.h^edemKkhej:fgelekegemee>g.ekgjejel3f"));
    }

    /* renamed from: am */
    public int m4373am() {
        try {
            return Settings.Secure.getInt(this.f3942a.getContentResolver(), C2797l.m3050a("015k'ehek8gReiegeled$gAeigj;jejg"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: ao */
    public int m4375ao() {
        try {
            return Settings.Secure.getInt(this.f3942a.getContentResolver(), C2797l.m3050a("024k^ehekSg6eiWgfiefdgMedeiegeled%gZeigjAjejg"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: as */
    public boolean m4379as() {
        String strSubstring;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(C2797l.m3050a("006mkFekel dm") + Process.myPid() + C2797l.m3050a("007m,gjQjejYehgj"), "r");
            strSubstring = "0";
            while (true) {
                try {
                    String line = randomAccessFile2.readLine();
                    if (line == null) {
                        break;
                    }
                    String strReplace = line.trim().replace("\t", "").trim().replace(" ", "");
                    if (strReplace.contains(C2797l.m3050a("0109gdek=edgKekhmejed$l"))) {
                        strSubstring = strReplace.substring(10);
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    try {
                        FlyLog.getInstance().m4629d(th);
                        C2875r.m3633a(randomAccessFile);
                        if (TextUtils.isEmpty(strSubstring)) {
                        }
                        return false;
                    } catch (Throwable th2) {
                        C2875r.m3633a(randomAccessFile);
                        throw th2;
                    }
                }
            }
            C2875r.m3633a(randomAccessFile2);
        } catch (Throwable th3) {
            th = th3;
            strSubstring = "0";
        }
        if (!TextUtils.isEmpty(strSubstring) || TextUtils.equals("0", strSubstring)) {
            return false;
        }
        return m4325h(strSubstring);
    }

    /* renamed from: aw */
    public String m4383aw() {
        return TextUtils.join(",", Build.SUPPORTED_ABIS);
    }

    /* renamed from: c */
    public String m4388c(String str) {
        ApplicationInfo applicationInfoMo4217a;
        CharSequence charSequenceM4619g;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str) || (applicationInfoMo4217a = C2933c.m4413a(this.f3942a).m4418d().mo4217a(str, 1)) == null || (charSequenceM4619g = C2947c.m4619g(applicationInfoMo4217a, str)) == null) {
                return null;
            }
            return charSequenceM4619g.toString();
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: i */
    public String m4396i() {
        return this.f3942a.getResources().getConfiguration().locale.getLanguage();
    }

    /* renamed from: k */
    public String m4398k() {
        int[] screenSize = ResHelper.getScreenSize(this.f3942a);
        if (this.f3942a.getResources().getConfiguration().orientation == 1) {
            return screenSize[0] + "x" + screenSize[1];
        }
        return screenSize[1] + "x" + screenSize[0];
    }

    /* renamed from: l */
    public String m4399l() {
        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005ki*el8fg"));
        if (systemServiceSafe == null) {
            return "-1";
        }
        String simOperator = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2797l.m3050a("014.fk_gj=fmejeghi0kg+ek_ej6elek"), null, new Object[0]) : CSCenter.getInstance().getSimOperator();
        return TextUtils.isEmpty(simOperator) ? "-1" : simOperator;
    }

    /* renamed from: m */
    public String m4400m() {
        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005ki-elFfg"));
        if (systemServiceSafe == null) {
            return null;
        }
        String simOperatorName = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2797l.m3050a("0181fk=gjOfmejeghiEkg+ek;ej_elekfh'eLeg:g"), null, new Object[0]) : CSCenter.getInstance().getSimOperatorName();
        if (TextUtils.isEmpty(simOperatorName)) {
            return null;
        }
        return simOperatorName;
    }

    /* renamed from: n */
    public String m4401n() {
        return this.f3942a.getPackageName();
    }

    /* renamed from: o */
    public String m4402o() {
        try {
            ApplicationInfo applicationInfoMo4253ar = C2933c.m4413a(this.f3942a).m4418d().mo4253ar();
            String packageName = C2963DH.SyncMtd.getPackageName();
            String strM4608b = C2947c.m4608b(applicationInfoMo4253ar, packageName);
            if (strM4608b != null) {
                if (C2963DH.SyncMtd.getOSVersionIntForFly() < 25 || strM4608b.endsWith(".*")) {
                    return strM4608b;
                }
                ReflectHelper.importClassNoThrow(strM4608b, null);
            }
            int iM4610c = C2947c.m4610c(applicationInfoMo4253ar, packageName);
            return iM4610c > 0 ? this.f3942a.getString(iM4610c) : String.valueOf(C2947c.m4613d(applicationInfoMo4253ar, packageName));
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return "";
        }
    }

    /* renamed from: q */
    public String m4404q() {
        try {
            String str = (String) FlyMeta.get(null, C2797l.m3050a("011$eeMgWekgjejelVf6fh%e;eg$g"), String.class, null);
            return !TextUtils.isEmpty(str) ? str : C2947c.m4611c(C2933c.m4413a(this.f3942a).m4418d().mo4263b(false, 0, m4401n(), 0), C2963DH.SyncMtd.getPackageName());
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return "1.0";
        }
    }

    /* renamed from: v */
    public String m4409v() {
        String strM3050a = C2797l.m3050a("009Sflfhgmhjhdfffhhjgm");
        UiModeManager uiModeManager = (UiModeManager) C2963DH.SyncMtd.getSystemServiceSafe("uimode");
        if (uiModeManager == null) {
            return strM3050a;
        }
        switch (uiModeManager.getCurrentModeType()) {
            case 1:
                return C2797l.m3050a("0052fhhieiflff");
            case 2:
                return C2797l.m3050a("004'gmhjfmjd");
            case 3:
                return C2797l.m3050a("003Tfegehk");
            case 4:
                return C2797l.m3050a("010?gdhjgfhjhlfffmffhifh");
            case 5:
                return C2797l.m3050a("009Ngehmhmgfffgefhfehj");
            case 6:
                return C2797l.m3050a("005Yhggegdfegl");
            case 7:
                return C2797l.m3050a("009'hlhkglhjgegmfmhjgd");
            default:
                return C2797l.m3050a("0094flfhgmhjhdfffhhjgm");
        }
    }

    private C2932b(Context context) {
        this.f3942a = context.getApplicationContext();
    }

    /* renamed from: aA */
    private String m4311aA() {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream;
        File cacheRootFile;
        File file = new File(m4406s(), C2797l.m3050a("008[fm)ie5ek:g2fmgmjd"));
        if (file.exists()) {
            File file2 = new File(file, C2797l.m3050a("003?emedfi"));
            if (file2.exists() && (cacheRootFile = ResHelper.getCacheRootFile(this.f3942a, C2797l.m3050a("003^emedfi"))) != null && file2.renameTo(cacheRootFile)) {
                file2.delete();
            }
        }
        File cacheRootFile2 = ResHelper.getCacheRootFile(this.f3942a, C2797l.m3050a("003Demedfi"));
        String strValueOf = null;
        if (cacheRootFile2 != null && !cacheRootFile2.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(cacheRootFile2);
            try {
                objectInputStream = new ObjectInputStream(fileInputStream);
            } catch (Throwable th) {
                th = th;
                objectInputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            objectInputStream = null;
            fileInputStream = null;
        }
        try {
            Object object = objectInputStream.readObject();
            if (object != null && (object instanceof char[])) {
                strValueOf = String.valueOf((char[]) object);
            }
            C2875r.m3633a(objectInputStream, fileInputStream);
            return strValueOf;
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().m4629d(th);
                C2875r.m3633a(objectInputStream, fileInputStream);
                return null;
            } catch (Throwable th4) {
                C2875r.m3633a(objectInputStream, fileInputStream);
                throw th4;
            }
        }
    }

    /* renamed from: w */
    public static Context m4326w() {
        return C2875r.m3621a();
    }

    /* renamed from: F */
    public String m4332F() {
        return C3005f.m4976a().m4979b();
    }

    /* renamed from: O */
    public boolean m4341O() {
        boolean z9;
        boolean z10;
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 29) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (C2933c.m4413a(this.f3942a).m4418d().mo4253ar().targetSdkVersion >= 29) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z9 || !z10) {
            return false;
        }
        return true;
    }

    /* renamed from: ad */
    public boolean m4364ad() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 17 && Settings.Global.getInt(this.f3942a.getContentResolver(), "auto_time", 0) != 1) {
                return false;
            }
            return true;
        }
        if (Settings.Global.getInt(this.f3942a.getContentResolver(), "auto_time", 0) != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: an */
    public String m4374an() {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 23) {
            return Build.VERSION.SECURITY_PATCH;
        }
        return "";
    }

    /* renamed from: aq */
    public String m4377aq() {
        LocaleList localeListM813a;
        Locale locale;
        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 33 || (localeListM813a = C1071b.m813a(ReflectHelper.invokeInstanceMethodNoThrow(C2963DH.SyncMtd.getSystemServiceSafe("locale"), "getApplicationLocales", null, new Object[0]))) == null || localeListM813a.isEmpty() || (locale = localeListM813a.get(0)) == null) {
            return null;
        }
        return locale.getLanguage();
    }

    /* renamed from: ar */
    public int m4378ar() {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 34) {
            try {
                return ((Integer) ReflectHelper.invokeInstanceMethod(this.f3942a.getSystemService(Class.forName("android.app.GrammaticalInflectionManager")), "getApplicationGrammaticalGender", new Object[0])).intValue();
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* renamed from: at */
    public ArrayList<HashMap<String, Object>> m4380at() {
        List<CellInfo> allCellInfo;
        Object systemServiceSafe;
        int oSVersionIntForFly = C2963DH.SyncMtd.getOSVersionIntForFly();
        if (oSVersionIntForFly >= 17 && C2858e.m3510h()) {
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                FlyLog.getInstance().m4628d("gtci: direct", new Object[0]);
                if (((oSVersionIntForFly < 29 && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("041ef)edekelejedemBkgKekegejgjgjejel f.emgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) || (oSVersionIntForFly >= 29 && C2963DH.SyncMtd.checkPermission(C2797l.m3050a("039efLedekelejedem]kgVekegejgjgjejelJfNemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh")))) && (systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("005kiUel:fg"))) != null) {
                    allCellInfo = (List) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, "getAllCellInfo", null, new Object[0]);
                } else {
                    allCellInfo = null;
                }
            } else {
                FlyLog.getInstance().m4628d("gtci: mcc", new Object[0]);
                allCellInfo = CSCenter.getInstance().getAllCellInfo();
            }
            if (allCellInfo != null && !allCellInfo.isEmpty()) {
                ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
                for (CellInfo cellInfo : allCellInfo) {
                    if (C3000a.a.m4915a(cellInfo)) {
                        arrayList.add(m4308a(cellInfo));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(m4308a(allCellInfo.get(0)));
                }
                return arrayList;
            }
        }
        return null;
    }

    /* renamed from: au */
    public boolean m4381au() {
        if (!m4316aF() && !m4379as()) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public boolean m4392e(String str) {
        return C2933c.m4413a(this.f3942a).m4418d().mo4218a(true, str, 0) != null;
    }

    /* renamed from: j */
    public String m4397j() {
        return Locale.getDefault().getCountry();
    }

    /* renamed from: r */
    public ArrayList<HashMap<String, String>> m4405r() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            try {
                if (C2963DH.SyncMtd.getOSVersionIntForFly() <= 25) {
                    return m4306a(m4313aC());
                }
                ArrayList arrayList2 = (ArrayList) C2811c.m3241a(C2797l.m3050a("004eh!el[h"), (Object) null);
                if (arrayList2 == null || arrayList2.size() == 0) {
                    arrayList2 = new ArrayList(Arrays.asList("1", "2"));
                }
                for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                    arrayList = m4321b(Integer.parseInt(String.valueOf(arrayList2.get(i9))));
                    if (arrayList != null && !arrayList.isEmpty() && arrayList.size() > 1) {
                        return arrayList;
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
                return new ArrayList<>();
            }
        }
        List<PackageInfo> packageInfos = CSCenter.getInstance().getPackageInfos();
        if (packageInfos != null && !packageInfos.isEmpty()) {
            HashMap<String, Object> map = new HashMap<>();
            for (PackageInfo packageInfo : packageInfos) {
                map.put(packageInfo.packageName, packageInfo);
            }
            return m4357a(map);
        }
        return new ArrayList<>();
    }

    /* renamed from: s */
    public String m4406s() {
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 29 && C2933c.m4413a(this.f3942a).m4418d().mo4253ar().targetSdkVersion >= 29 && "mounted".equals(Environment.getExternalStorageState())) {
            return this.f3942a.getExternalFilesDir(null).getAbsolutePath();
        }
        return this.f3942a.getFilesDir().getAbsolutePath();
    }

    /* renamed from: x */
    public HashMap<String, Object> m4410x() {
        Object connectionInfo;
        String strReplace;
        if (C2858e.m3505c()) {
            try {
                if (m4390d(C2797l.m3050a("036ef<edekelejedemBkgSekegejgjgjejel9fSemgefefehjfmfmeihgffhdffeifmgdgegdhj"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("004@ghejfgej"));
                        if (systemServiceSafe != null) {
                            connectionInfo = ReflectHelper.invokeInstanceMethod(systemServiceSafe, C2797l.m3050a("017CfkBgjVfeel5ffgdjSejel:fSff+f[fgel"), new Object[0]);
                        } else {
                            connectionInfo = null;
                        }
                    } else {
                        connectionInfo = CSCenter.getInstance().getConnectionInfo();
                    }
                    if (connectionInfo != null) {
                        HashMap<String, Object> map = new HashMap<>();
                        map.put("bsmt", (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, C2797l.m3050a("0088fk<gjUgkfmfmffgm"), null, new Object[0]));
                        String str = (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, C2797l.m3050a("007Ifk-gjNfmfmffgm"), null, new Object[0]);
                        if (str == null) {
                            strReplace = null;
                        } else {
                            strReplace = str.replace("\"", "");
                        }
                        map.put("ssmt", strReplace);
                        try {
                            Boolean bool = (Boolean) ReflectHelper.invokeInstanceMethod(connectionInfo, C2797l.m3050a("0132fk+gj-glejeded'gf.fmfmffgm"), new Object[0]);
                            bool.booleanValue();
                            map.put(C2797l.m3050a("006iFejededVgf"), bool);
                        } catch (Throwable unused) {
                        }
                        try {
                            Integer num = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C2797l.m3050a("0129fk<gj=gfej:fDfifmEkgg:ed"), new Object[0]);
                            num.intValue();
                            map.put("spmt", num);
                        } catch (Throwable unused2) {
                        }
                        try {
                            Integer num2 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C2797l.m3050a("012NfkXgj.fhMgjLghelekfiffed"), new Object[0]);
                            num2.intValue();
                            map.put(C2797l.m3050a("009fgj@ghelekfiffed"), num2);
                        } catch (Throwable unused3) {
                        }
                        try {
                            Integer num3 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C2797l.m3050a("007SfkCgj^hkgjgjej"), new Object[0]);
                            num3.intValue();
                            map.put(C2797l.m3050a("005hg[ee]gh"), num3);
                        } catch (Throwable unused4) {
                        }
                        try {
                            Integer num4 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C2797l.m3050a("012VfkQgj hdekZgOefehHgfd6fd"), new Object[0]);
                            num4.intValue();
                            map.put(C2797l.m3050a("009YfgekWgMefeh,gfd?fd"), num4);
                        } catch (Throwable unused5) {
                        }
                        return map;
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return null;
    }

    /* renamed from: y */
    public ArrayList<HashMap<String, Object>> m4411y() {
        List list;
        String[] strArrSplit;
        String[] strArrSplit2;
        ArrayList arrayList;
        String string;
        if (C2858e.m3506d()) {
            try {
                if (m4390d(C2797l.m3050a("036ef@edekelejedemJkgLekegejgjgjejel'f5emgefefehjfmfmeihgffhdffeifmgdgegdhj"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("004@ghejfgej"));
                        if (systemServiceSafe == null) {
                            return null;
                        }
                        list = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, C2797l.m3050a("014VfkBgjNfmSdefIhk_g^gjeh^hj:gj"), new Object[0]);
                    } else {
                        List<ScanResult> wifiScanResults = CSCenter.getInstance().getWifiScanResults();
                        if (wifiScanResults != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(wifiScanResults);
                            list = arrayList2;
                        } else {
                            list = null;
                        }
                    }
                    if (list == null) {
                        return null;
                    }
                    if (C2963DH.SyncMtd.getOSVersionIntForFly() > 27) {
                        strArrSplit = C2797l.m3050a("0869fmfmffgmkigkfmfmffgmki[dekeMggej)hJej(j'ejMgMgjki9hg4eeSgh]kifgekGg+efeh(gfdDfdkiRdieffgh'hgejed;jiBki)dgfjgXekhdekNgSefgiki,dgfjgFekhdek'g,efigkiAj ejegKgGgjEjeWeg?k").split(",");
                        strArrSplit2 = C2797l.m3050a("031-ee9gf;ehOgZfh;e;eg%g_kijgelNkg%ekMej+elekhdekejFgf0edFhDfdfhMeLeg'g").split(",");
                    } else {
                        strArrSplit = "SSID,BSSID,hessid,anqpDomainId,capabilities,level,frequency,channelWidth,centerFreq0,centerFreq1,timestamp,seen,isAutoJoinCandidate,numIpConfigFailures,blackListTimestamp,untrusted,numConnection,numUsage,distanceCm,distanceSdCm,flags".split(",");
                        strArrSplit2 = C2797l.m3050a("039ZghejfgejfmgjejedkieeFgf%ehIgUfh7eLeg g2kielMkgYekDej9elekhdekejSgf@edQhTfdfhBe eg3g").split(",");
                    }
                    ArrayList<HashMap<String, Object>> arrayList3 = new ArrayList<>();
                    for (Object obj : list) {
                        HashMap<String, Object> map = new HashMap<>();
                        int length = strArrSplit.length;
                        String str = null;
                        int i9 = 0;
                        while (true) {
                            if (i9 >= length) {
                                break;
                            }
                            String strTrim = strArrSplit[i9].trim();
                            if (C2797l.m3050a("0049fmfmffgm").equals(strTrim)) {
                                str = (String) ReflectHelper.getInstanceField(obj, strTrim, null);
                                if (TextUtils.isEmpty(str)) {
                                    break;
                                }
                                map.put(strTrim, str);
                                i9++;
                            } else {
                                if (C2797l.m3050a("012dekeRggejRh^ejQjWejIgOgj").equals(strTrim)) {
                                    String str2 = (String) ReflectHelper.getInstanceField(obj, strTrim, null);
                                    if (str2 != null && str2.contains("[IBSS]")) {
                                        str = null;
                                        break;
                                    }
                                    map.put(strTrim, str2);
                                } else {
                                    map.put(strTrim, ReflectHelper.getInstanceField(obj, strTrim, null));
                                }
                                i9++;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            for (String str3 : strArrSplit2) {
                                try {
                                    String strTrim2 = str3.trim();
                                    Object instanceField = ReflectHelper.getInstanceField(obj, strTrim2);
                                    if (instanceField == null) {
                                        string = null;
                                    } else {
                                        string = instanceField.toString();
                                    }
                                    map.put(strTrim2, string);
                                } catch (Throwable unused) {
                                }
                            }
                            try {
                                map.put(C2797l.m3050a("021HejgjiegiifigigidGd]hkgdgdhk9gDgj@k'el5fGed)gCek"), ReflectHelper.invokeInstanceMethod(obj, C2797l.m3050a("018KejgjiegiifigigegPd0hk.gBgjVk3el_fVedYgMek"), new Object[0]));
                            } catch (Throwable unused2) {
                            }
                            try {
                                if (C2963DH.SyncMtd.getOSVersionIntForFly() < 28) {
                                    List list2 = (List) ReflectHelper.getInstanceField(obj, C2797l.m3050a("009ef@ef-kEgfej9fg0gj"));
                                    String strM3050a = C2797l.m3050a("009efVef$kGgfej[fg^gj");
                                    if (list2 == null) {
                                        arrayList = null;
                                    } else {
                                        arrayList = new ArrayList(list2);
                                    }
                                    map.put(strM3050a, arrayList);
                                }
                            } catch (Throwable unused3) {
                            }
                            arrayList3.add(map);
                        }
                    }
                    return arrayList3;
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4645w(th);
            }
        }
        return null;
    }

    /* renamed from: z */
    public boolean m4412z() {
        Object systemServiceSafe;
        if (!C2858e.m3506d() || !CSCenter.getInstance().isWifiDataEnable() || !C2963DH.SyncMtd.checkPermission(C2797l.m3050a("036efRedekelejedem1kgJekegejgjgjejelDfAemfeglgefhjehjeihgffhdffeifmgdgegdhj")) || (systemServiceSafe = C2963DH.SyncMtd.getSystemServiceSafe(C2797l.m3050a("004Tghejfgej"))) == null) {
            return false;
        }
        return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C2797l.m3050a("009Pgj'je)ekHj_fmFdef"), Boolean.FALSE, new Object[0])).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m4360a() {
        boolean z9;
        String strM3644d = C2875r.m3644d();
        if (strM3644d == null || strM3644d.length() != 5) {
            z9 = false;
        } else {
            if (strM3644d.charAt(3) != '1') {
                if (strM3644d.charAt(4) == '1') {
                }
            }
            z9 = true;
        }
        return z9;
    }

    /* renamed from: b */
    public String m4385b(String str) {
        Object objMo4219a;
        Signature[] signatureArrM4609b;
        try {
            if (str.equals(C2963DH.SyncMtd.getPackageName())) {
                objMo4219a = C2933c.m4413a(this.f3942a).m4418d().mo4263b(false, 0, str, 64);
            } else {
                objMo4219a = C2933c.m4413a(this.f3942a).m4418d().mo4219a(false, 0, str, 64);
            }
            if (objMo4219a == null || (signatureArrM4609b = C2947c.m4609b(objMo4219a, str)) == null || signatureArrM4609b.length <= 0) {
                return null;
            }
            return Data.MD5(signatureArrM4609b[0].toByteArray());
        } catch (Exception e10) {
            FlyLog.getInstance().m4645w(e10);
            return null;
        }
    }

    /* renamed from: a */
    public String m4354a(String str) {
        return C2935e.m4454a(this.f3942a).m4457a(str);
    }

    /* renamed from: a */
    public String m4355a(boolean z9) {
        return NtFetcher.getInstance(this.f3942a).getNtType(z9);
    }

    /* renamed from: a */
    public String m4353a(int i9) {
        long jCurrentTimeMillis = System.currentTimeMillis() ^ SystemClock.elapsedRealtime();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(jCurrentTimeMillis);
        SecureRandom secureRandom = new SecureRandom();
        for (int i10 = 0; i10 < i9; i10++) {
            if (C2797l.m3050a("004dieLek").equalsIgnoreCase(C2797l.m3050a(secureRandom.nextInt(2) % 2 == 0 ? "004die7ek" : "003f>eheg"))) {
                stringBuffer.insert(i10 + 1, (char) (secureRandom.nextInt(26) + 97));
            } else {
                stringBuffer.insert(stringBuffer.length(), secureRandom.nextInt(10));
            }
        }
        return stringBuffer.toString().substring(0, 40);
    }

    /* renamed from: d */
    public boolean m4390d(String str) throws Throwable {
        int iCheckPermission;
        if (C2963DH.SyncMtd.getOSVersionIntForFly() >= 23) {
            ReflectHelper.importClassNoThrow(C2797l.m3050a("023ef0edekelejedem6dXel8fjgfjBemfeelRfjgTfjYj"), null);
            iCheckPermission = -1;
            Integer num = (Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f3942a, C2797l.m3050a("019digd?fifm^gh1fghm5g5ekegejgjgjejel*f"), -1, str);
            if (num != null) {
                iCheckPermission = num.intValue();
            }
        } else {
            iCheckPermission = this.f3942a.getPackageManager().checkPermission(str, m4401n());
        }
        return iCheckPermission == 0;
    }

    /* renamed from: b */
    public String m4386b(boolean z9) {
        String strM4318ay = m4318ay();
        if (!z9 && (TextUtils.isEmpty(strM4318ay) || strM4318ay.length() < 40)) {
            strM4318ay = m4317ax();
        }
        if (!TextUtils.isEmpty(strM4318ay) && strM4318ay.length() >= 40 && m4323f(strM4318ay)) {
            return strM4318ay.trim();
        }
        String strM4311aA = m4311aA();
        if (!TextUtils.isEmpty(strM4311aA) && strM4311aA.length() >= 40 && m4323f(strM4311aA)) {
            return strM4311aA.trim();
        }
        String strM4353a = m4353a(40);
        if (TextUtils.isEmpty(strM4353a)) {
            return strM4353a;
        }
        String strTrim = strM4353a.trim();
        m4324g(strTrim);
        return strTrim;
    }

    /* renamed from: a */
    private HashMap<String, Object> m4307a(File file) {
        return m4309a(C2933c.m4413a(this.f3942a).m4418d().mo4292n(), ResHelper.readFromFileNoCompress(file));
    }

    /* renamed from: a */
    private HashMap<String, Object> m4309a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return new HashMap<>();
        }
    }

    /* renamed from: b */
    private void m4322b(HashMap<String, String> map) {
        if (map != null) {
            ResHelper.saveObjectToFile(ResHelper.getDataCacheFile(this.f3942a, C2797l.m3050a("004-em6efQgj")).getAbsolutePath(), map);
        }
    }

    /* renamed from: b */
    private ArrayList<HashMap<String, String>> m4321b(int i9) {
        Set<String> setM4592a;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        try {
            if (i9 == 1) {
                setM4592a = C2940j.m4592a(this.f3942a, 1);
            } else if (i9 == 2) {
                setM4592a = m4314aD();
            } else if (i9 == 3) {
                setM4592a = m4313aC();
            } else if (i9 != 4) {
                setM4592a = i9 != 5 ? null : m4315aE();
            } else {
                setM4592a = C2940j.m4592a(this.f3942a, 4);
            }
            if (setM4592a != null && !setM4592a.isEmpty()) {
                arrayList = m4306a(setM4592a);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
        }
        FlyLog.getInstance().m4628d("DH PD: ap " + arrayList.size() + " tpe " + i9, new Object[0]);
        return arrayList;
    }

    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m4356a(ArrayList<HashMap<String, String>> arrayList, int i9) {
        try {
            FlyLog.getInstance().m4628d("DH PD: fabt " + i9, new Object[0]);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList<HashMap<String, String>> arrayList2 = new ArrayList<>();
            Iterator<HashMap<String, String>> it = arrayList.iterator();
            while (it.hasNext()) {
                HashMap<String, String> next = it.next();
                boolean zEquals = TextUtils.equals("1", next.get(C2797l.m3050a("0053ejgjgjfdgj")));
                if (i9 != 1 || !zEquals) {
                    if (i9 != 2 || zEquals) {
                        HashMap<String, String> map = new HashMap<>(next);
                        map.remove(C2797l.m3050a("005^ejgjgjfdgj"));
                        arrayList2.add(map);
                    }
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            FlyLog.getInstance().m4645w(th);
            return null;
        }
    }

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> m4306a(Set<String> set) {
        if (C2858e.m3504b() && set != null && !set.isEmpty()) {
            HashMap<String, Object> map = new HashMap<>();
            for (String str : set) {
                map.put(str, C2933c.m4413a(this.f3942a).m4418d().mo4263b(true, 0, str, 0));
            }
            if (!map.isEmpty()) {
                return m4357a(map);
            }
        }
        return new ArrayList<>();
    }

    /* renamed from: b */
    private int m4320b(Context context) {
        String strM4350X = m4350X();
        if (TextUtils.isEmpty(strM4350X)) {
            return -1;
        }
        return strM4350X.equals(C2947c.m4617f(C2933c.m4413a(context).m4418d().mo4217a(m4401n(), 0), m4401n())) ? 1 : 0;
    }

    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m4357a(HashMap<String, Object> map) {
        String string;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        if (C2858e.m3504b()) {
            try {
                PackageManager packageManager = this.f3942a.getPackageManager();
                HashMap<String, String> mapM4312aB = m4312aB();
                if (map != null && !map.isEmpty()) {
                    boolean z9 = false;
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            HashMap<String, String> map2 = new HashMap<>();
                            ApplicationInfo applicationInfoM4605a = C2947c.m4605a(value, key);
                            if (applicationInfoM4605a != null) {
                                if (m4310a(applicationInfoM4605a)) {
                                    map2.put(C2797l.m3050a("005Sejgjgjfdgj"), "1");
                                } else {
                                    map2.put(C2797l.m3050a("005*ejgjgjfdgj"), "0");
                                }
                                map2.put(C2797l.m3050a("003k=fifk"), key);
                                CharSequence text = null;
                                if (mapM4312aB != null) {
                                    string = mapM4312aB.get(Data.MD5(key));
                                } else {
                                    mapM4312aB = new HashMap<>();
                                    string = null;
                                }
                                if (TextUtils.isEmpty(string)) {
                                    try {
                                        try {
                                            text = C2947c.m4619g(applicationInfoM4605a, key);
                                        } catch (Throwable unused) {
                                        }
                                    } catch (Throwable unused2) {
                                        int iM4610c = C2947c.m4610c(applicationInfoM4605a, key);
                                        if (iM4610c > 0) {
                                            text = packageManager.getText(key, iM4610c, applicationInfoM4605a);
                                        }
                                    }
                                    string = text == null ? key : text.toString();
                                    mapM4312aB.put(Data.MD5(key), string);
                                    z9 = true;
                                }
                                map2.put(C2797l.m3050a("004fe3eg.g"), string);
                                map2.put(C2797l.m3050a("007!ee9g]ekgjejelDf"), C2947c.m4611c(value, key));
                                map2.put(C2797l.m3050a("006gfe%gg3hg"), C2947c.m4615e(applicationInfoM4605a, key) ? "1" : "0");
                                map2.put(C2797l.m3050a("016_fgejekgjOjBff8f^gj;jehhBgdejeg;g"), String.valueOf(C2947c.m4612d(value, key)));
                                map2.put(C2797l.m3050a("014heEgjAjXfl0kIed'ejg_gdejegQg"), String.valueOf(C2947c.m4614e(value, key)));
                                arrayList.add(map2);
                            }
                        }
                    }
                    if (z9) {
                        m4322b(mapM4312aB);
                    }
                }
            } catch (Throwable th) {
                FlyLog.getInstance().m4629d(th);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private boolean m4310a(ApplicationInfo applicationInfo) {
        int i9 = applicationInfo.flags;
        return ((i9 & 1) == 1) || ((i9 & 128) != 0);
    }

    /* renamed from: a */
    public List m4358a(int i9, int i10, boolean z9, boolean z10) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return C3004e.m4950a().m4970a(this.f3942a, i9, i10, z9, z10);
        }
        FlyLog.getInstance().m4628d("glctn can not be called from Main Thread", new Object[0]);
        return null;
    }

    /* renamed from: a */
    public void m4359a(final BlockingQueue<Boolean> blockingQueue) {
        if (C2858e.m3506d() && CSCenter.getInstance().isWifiDataEnable()) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: cn.fly.tools.b.b.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        C2875r.m3628a(this);
                        if (C2797l.m3050a("029efLedekelejedemUfgj-emghejfgejemfmfegefheihkhjfmflgfgdfm").equals(intent.getAction())) {
                            blockingQueue.put(Boolean.TRUE);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4629d(th);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C2797l.m3050a("029ef,edekelejedem6fgj^emghejfgejemfmfegefheihkhjfmflgfgdfm"));
            C2875r.m3622a(broadcastReceiver, intentFilter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HashMap<String, Object> m4308a(Object obj) {
        String str;
        String strM4936v;
        String strM4937w;
        int iM4932r;
        int iM4934t;
        String strValueOf;
        long j9;
        int i9;
        int i10;
        int i11;
        int iM4939y;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str2;
        String str3;
        int iM4924j;
        int iM4926l;
        String str4;
        int oSVersionIntForFly = C2963DH.SyncMtd.getOSVersionIntForFly();
        Object objM4921g = C3000a.a.m4921g(obj);
        HashMap<String, Object> map = new HashMap<>();
        if (C3000a.a.m4916b(obj)) {
            strValueOf = String.valueOf(C3000a.a.m4922h(objM4921g));
            int iM4923i = C3000a.a.m4923i(objM4921g);
            if (iM4923i < 10) {
                str4 = "0" + iM4923i;
            } else {
                str4 = "" + iM4923i;
            }
            iM4924j = C3000a.a.m4924j(objM4921g);
            long jM4925k = C3000a.a.m4925k(objM4921g);
            iM4926l = C3000a.a.m4926l(objM4921g);
            str = str4;
            j9 = jM4925k;
            iM4939y = -1;
            i12 = -1;
            i13 = -1;
            i14 = -1;
            i10 = -1;
            i15 = 1;
        } else {
            str = null;
            if (C3000a.a.m4917c(obj)) {
                int iM4927m = C3000a.a.m4927m(objM4921g);
                int iM4928n = C3000a.a.m4928n(objM4921g);
                int iM4929o = C3000a.a.m4929o(objM4921g);
                int iM4930p = C3000a.a.m4930p(objM4921g);
                long jM4931q = C3000a.a.m4931q(objM4921g);
                i11 = iM4927m;
                i14 = iM4930p;
                strValueOf = null;
                j9 = jM4931q;
                i9 = -1;
                i10 = -1;
                i15 = 2;
                i12 = iM4928n;
                i13 = iM4929o;
                iM4939y = -1;
            } else if (C3000a.a.m4918d(obj)) {
                strValueOf = String.valueOf(C3000a.a.m4922h(objM4921g));
                int iM4923i2 = C3000a.a.m4923i(objM4921g);
                if (iM4923i2 < 10) {
                    str3 = "0" + iM4923i2;
                } else {
                    str3 = "" + iM4923i2;
                }
                iM4924j = C3000a.a.m4924j(objM4921g);
                long jM4925k2 = C3000a.a.m4925k(objM4921g);
                iM4926l = C3000a.a.m4926l(objM4921g);
                str = str3;
                j9 = jM4925k2;
                iM4939y = -1;
                i12 = -1;
                i13 = -1;
                i14 = -1;
                i10 = -1;
                i15 = 3;
            } else {
                if (C3000a.a.m4919e(obj)) {
                    String strValueOf2 = String.valueOf(C3000a.a.m4922h(objM4921g));
                    int iM4923i3 = C3000a.a.m4923i(objM4921g);
                    if (iM4923i3 < 10) {
                        str2 = "0" + iM4923i3;
                    } else {
                        str2 = "" + iM4923i3;
                    }
                    int iM4932r2 = C3000a.a.m4932r(objM4921g);
                    long jM4933s = C3000a.a.m4933s(objM4921g);
                    int iM4934t2 = C3000a.a.m4934t(objM4921g);
                    iM4939y = oSVersionIntForFly >= 24 ? C3000a.a.m4935u(objM4921g) : -1;
                    strValueOf = strValueOf2;
                    i10 = iM4934t2;
                    j9 = jM4933s;
                    i11 = -1;
                    i13 = -1;
                    i14 = -1;
                    i15 = 4;
                    str = str2;
                    i9 = iM4932r2;
                    i16 = -1;
                    i12 = -1;
                } else {
                    long jM4938x = -1;
                    if (C3000a.a.m4920f(obj)) {
                        try {
                            strM4936v = C3000a.a.m4936v(objM4921g);
                            try {
                                strM4937w = C3000a.a.m4937w(objM4921g);
                                try {
                                    iM4932r = C3000a.a.m4932r(objM4921g);
                                    try {
                                        jM4938x = C3000a.a.m4938x(objM4921g);
                                        iM4934t = C3000a.a.m4934t(objM4921g);
                                        try {
                                            iM4939y = C3000a.a.m4939y(objM4921g);
                                            strValueOf = strM4936v;
                                            j9 = jM4938x;
                                            i9 = iM4932r;
                                            i10 = iM4934t;
                                            i11 = -1;
                                            i12 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = 5;
                                        } catch (Throwable th) {
                                            th = th;
                                            FlyLog.getInstance().m4629d(th);
                                            strValueOf = strM4936v;
                                            j9 = jM4938x;
                                            i9 = iM4932r;
                                            i10 = iM4934t;
                                            i11 = -1;
                                            iM4939y = -1;
                                            i12 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            str = strM4937w;
                                            i16 = -1;
                                            if (C2963DH.SyncMtd.getOSVersionIntForFly() < 30) {
                                            }
                                            map.put(C2797l.m3050a("003hed"), Integer.valueOf(i9));
                                            map.put(C2797l.m3050a("004dghh"), Long.valueOf(j9));
                                            map.put(C2797l.m3050a("003k:gjPd"), Integer.valueOf(i16));
                                            map.put(C2797l.m3050a("003^gjejed"), Integer.valueOf(i11));
                                            map.put(C2797l.m3050a("003f6ejed"), Integer.valueOf(i12));
                                            map.put(C2797l.m3050a("003hej"), Integer.valueOf(i13));
                                            map.put(C2797l.m3050a("003hUel?f"), Integer.valueOf(i14));
                                            map.put("mcc", strValueOf);
                                            map.put(DispatchConstants.MNC, str);
                                            map.put(C2797l.m3050a("004jDfdNkg"), Integer.valueOf(i15));
                                            map.put("pci", Integer.valueOf(i10));
                                            map.put("xarfcn", Integer.valueOf(iM4939y));
                                            map.put("dbm", Integer.valueOf(iM4914A));
                                            return map;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        iM4934t = -1;
                                        FlyLog.getInstance().m4629d(th);
                                        strValueOf = strM4936v;
                                        j9 = jM4938x;
                                        i9 = iM4932r;
                                        i10 = iM4934t;
                                        i11 = -1;
                                        iM4939y = -1;
                                        i12 = -1;
                                        i13 = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        str = strM4937w;
                                        i16 = -1;
                                        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 30) {
                                        }
                                        map.put(C2797l.m3050a("003hed"), Integer.valueOf(i9));
                                        map.put(C2797l.m3050a("004dghh"), Long.valueOf(j9));
                                        map.put(C2797l.m3050a("003k:gjPd"), Integer.valueOf(i16));
                                        map.put(C2797l.m3050a("003^gjejed"), Integer.valueOf(i11));
                                        map.put(C2797l.m3050a("003f6ejed"), Integer.valueOf(i12));
                                        map.put(C2797l.m3050a("003hej"), Integer.valueOf(i13));
                                        map.put(C2797l.m3050a("003hUel?f"), Integer.valueOf(i14));
                                        map.put("mcc", strValueOf);
                                        map.put(DispatchConstants.MNC, str);
                                        map.put(C2797l.m3050a("004jDfdNkg"), Integer.valueOf(i15));
                                        map.put("pci", Integer.valueOf(i10));
                                        map.put("xarfcn", Integer.valueOf(iM4939y));
                                        map.put("dbm", Integer.valueOf(iM4914A));
                                        return map;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    iM4932r = -1;
                                    iM4934t = -1;
                                    FlyLog.getInstance().m4629d(th);
                                    strValueOf = strM4936v;
                                    j9 = jM4938x;
                                    i9 = iM4932r;
                                    i10 = iM4934t;
                                    i11 = -1;
                                    iM4939y = -1;
                                    i12 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    str = strM4937w;
                                    i16 = -1;
                                    if (C2963DH.SyncMtd.getOSVersionIntForFly() < 30) {
                                    }
                                    map.put(C2797l.m3050a("003hed"), Integer.valueOf(i9));
                                    map.put(C2797l.m3050a("004dghh"), Long.valueOf(j9));
                                    map.put(C2797l.m3050a("003k:gjPd"), Integer.valueOf(i16));
                                    map.put(C2797l.m3050a("003^gjejed"), Integer.valueOf(i11));
                                    map.put(C2797l.m3050a("003f6ejed"), Integer.valueOf(i12));
                                    map.put(C2797l.m3050a("003hej"), Integer.valueOf(i13));
                                    map.put(C2797l.m3050a("003hUel?f"), Integer.valueOf(i14));
                                    map.put("mcc", strValueOf);
                                    map.put(DispatchConstants.MNC, str);
                                    map.put(C2797l.m3050a("004jDfdNkg"), Integer.valueOf(i15));
                                    map.put("pci", Integer.valueOf(i10));
                                    map.put("xarfcn", Integer.valueOf(iM4939y));
                                    map.put("dbm", Integer.valueOf(iM4914A));
                                    return map;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                strM4937w = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            strM4936v = null;
                            strM4937w = null;
                        }
                        str = strM4937w;
                    } else {
                        j9 = -1;
                        strValueOf = null;
                        i11 = -1;
                        iM4939y = -1;
                        i16 = -1;
                        i12 = -1;
                        i9 = -1;
                        i13 = -1;
                        i14 = -1;
                        i10 = -1;
                        i15 = -1;
                    }
                }
                int iM4914A = C2963DH.SyncMtd.getOSVersionIntForFly() < 30 ? C3000a.a.m4914A(C3000a.a.m4940z(obj)) : -1;
                map.put(C2797l.m3050a("003hed"), Integer.valueOf(i9));
                map.put(C2797l.m3050a("004dghh"), Long.valueOf(j9));
                map.put(C2797l.m3050a("003k:gjPd"), Integer.valueOf(i16));
                map.put(C2797l.m3050a("003^gjejed"), Integer.valueOf(i11));
                map.put(C2797l.m3050a("003f6ejed"), Integer.valueOf(i12));
                map.put(C2797l.m3050a("003hej"), Integer.valueOf(i13));
                map.put(C2797l.m3050a("003hUel?f"), Integer.valueOf(i14));
                map.put("mcc", strValueOf);
                map.put(DispatchConstants.MNC, str);
                map.put(C2797l.m3050a("004jDfdNkg"), Integer.valueOf(i15));
                map.put("pci", Integer.valueOf(i10));
                map.put("xarfcn", Integer.valueOf(iM4939y));
                map.put("dbm", Integer.valueOf(iM4914A));
                return map;
            }
            i16 = -1;
            if (C2963DH.SyncMtd.getOSVersionIntForFly() < 30) {
            }
            map.put(C2797l.m3050a("003hed"), Integer.valueOf(i9));
            map.put(C2797l.m3050a("004dghh"), Long.valueOf(j9));
            map.put(C2797l.m3050a("003k:gjPd"), Integer.valueOf(i16));
            map.put(C2797l.m3050a("003^gjejed"), Integer.valueOf(i11));
            map.put(C2797l.m3050a("003f6ejed"), Integer.valueOf(i12));
            map.put(C2797l.m3050a("003hej"), Integer.valueOf(i13));
            map.put(C2797l.m3050a("003hUel?f"), Integer.valueOf(i14));
            map.put("mcc", strValueOf);
            map.put(DispatchConstants.MNC, str);
            map.put(C2797l.m3050a("004jDfdNkg"), Integer.valueOf(i15));
            map.put("pci", Integer.valueOf(i10));
            map.put("xarfcn", Integer.valueOf(iM4939y));
            map.put("dbm", Integer.valueOf(iM4914A));
            return map;
        }
        i9 = iM4924j;
        i16 = iM4926l;
        i11 = -1;
        if (C2963DH.SyncMtd.getOSVersionIntForFly() < 30) {
        }
        map.put(C2797l.m3050a("003hed"), Integer.valueOf(i9));
        map.put(C2797l.m3050a("004dghh"), Long.valueOf(j9));
        map.put(C2797l.m3050a("003k:gjPd"), Integer.valueOf(i16));
        map.put(C2797l.m3050a("003^gjejed"), Integer.valueOf(i11));
        map.put(C2797l.m3050a("003f6ejed"), Integer.valueOf(i12));
        map.put(C2797l.m3050a("003hej"), Integer.valueOf(i13));
        map.put(C2797l.m3050a("003hUel?f"), Integer.valueOf(i14));
        map.put("mcc", strValueOf);
        map.put(DispatchConstants.MNC, str);
        map.put(C2797l.m3050a("004jDfdNkg"), Integer.valueOf(i15));
        map.put("pci", Integer.valueOf(i10));
        map.put("xarfcn", Integer.valueOf(iM4939y));
        map.put("dbm", Integer.valueOf(iM4914A));
        return map;
    }
}
