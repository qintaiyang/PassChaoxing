package cn.fly.tools.p086b;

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
import androidx.core.os.C1266b;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3374e;
import cn.fly.commons.C3391r;
import cn.fly.commons.CSCenter;
import cn.fly.commons.FlyMeta;
import cn.fly.commons.p076a.C3313l;
import cn.fly.commons.p078c.C3331d;
import cn.fly.tools.C3463c;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.C3516a;
import cn.fly.tools.utils.C3520e;
import cn.fly.tools.utils.C3521f;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.NtFetcher;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.ResHelper;
import com.xiaomi.mipush.sdk.Constants;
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
public class C3448b {

    /* renamed from: b */
    private static C3448b f5648b;

    /* renamed from: a */
    private Context f5649a;

    /* renamed from: c */
    private volatile int f5650c = -1;

    /* renamed from: a */
    public static synchronized C3448b m7596a(Context context) {
        try {
            if (f5648b == null && context != null) {
                f5648b = new C3448b(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5648b;
    }

    /* renamed from: aF */
    private boolean m7607aF() {
        try {
            return ((Boolean) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(C3313l.m6341a("016efJedekelejedemelgjemgm0g^ggehfk")), C3313l.m6341a("019Gejgjgm]g=ggehfkfkRgYekfeelMffgdjgLed"), new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: I */
    public boolean m7626I() {
        return C3479DH.SyncMtd.getOSVersionIntForFly() >= 17 ? Settings.Secure.getInt(this.f5649a.getContentResolver(), "adb_enabled", 0) > 0 : Settings.Secure.getInt(this.f5649a.getContentResolver(), "adb_enabled", 0) > 0;
    }

    /* renamed from: J */
    public boolean m7627J() {
        return C3479DH.SyncMtd.getOSVersionIntForFly() >= 17 ? Settings.Secure.getInt(this.f5649a.getContentResolver(), "development_settings_enabled", 0) > 0 : Settings.Secure.getInt(this.f5649a.getContentResolver(), "development_settings_enabled", 0) > 0;
    }

    /* renamed from: L */
    public boolean m7629L() {
        return false;
    }

    /* renamed from: N */
    public boolean m7631N() {
        String host;
        int port;
        try {
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 14) {
                host = System.getProperty(C3313l.m6341a("014ijjk6em1kVekelfjfdglelgjBj"));
                String property = System.getProperty(C3313l.m6341a("014ijjk*em)kGekelfjfdhmelek(j"));
                if (property == null) {
                    property = "-1";
                }
                try {
                    port = Integer.parseInt(property);
                } catch (Throwable unused) {
                    port = -1;
                }
            } else {
                host = Proxy.getHost(this.f5649a);
                port = Proxy.getPort(this.f5649a);
            }
            return (TextUtils.isEmpty(host) || port == -1) ? false : true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* renamed from: P */
    public String m7633P() {
        try {
            String id2 = TimeZone.getDefault().getID();
            if (!TextUtils.isEmpty(id2)) {
                return id2;
            }
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            Settings.System.getConfiguration(this.f5649a.getContentResolver(), configuration);
            Locale locale = configuration.locale;
            if (locale == null) {
                locale = Locale.getDefault();
            }
            return Calendar.getInstance(locale).getTimeZone().getID();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: al */
    public String m7663al() {
        String strGroup = null;
        try {
            String strMo7551ay = C3449c.m7704a(this.f5649a).m7709d().mo7551ay();
            String strMo7512a = C3449c.m7704a(this.f5649a).m7709d().mo7512a("ro.build.ver.physical");
            if (!TextUtils.isEmpty(strMo7512a) && strMo7512a.contains(strMo7551ay)) {
                Matcher matcher = Pattern.compile(strMo7551ay + "(\\.\\d+)?").matcher(strMo7512a);
                while (matcher.find()) {
                    strGroup = matcher.group();
                }
            }
            return strGroup;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return strGroup;
        }
    }

    /* renamed from: ap */
    public Object m7667ap() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int i11;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        Object systemServiceSafe;
        int i12 = -1;
        HashMap map = null;
        if (C3374e.m6801h()) {
            Object objInvokeInstanceMethodNoThrow = CSCenter.getInstance().isCellLocationDataEnable() ? (!C3479DH.SyncMtd.checkPermission(C3313l.m6341a("041ef(edekelejedem=kgDekegejgjgjejelHfNemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh")) || (systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005kiYel3fg"))) == null) ? null : ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3313l.m6341a("015Tfk;gjYfe8ghhAgfel^dej.ejel>f"), null, new Object[0]) : CSCenter.getInstance().getCellLocation();
            if (objInvokeInstanceMethodNoThrow != null) {
                map = new HashMap();
                if (C3313l.m6341a("016^feedeg6eYfeKghhGgfel!dej0ejelPf").equals(objInvokeInstanceMethodNoThrow.getClass().getSimpleName())) {
                    map.put(C3313l.m6341a("016:feedegGe*fe5ghhRgfel:dej^ejel^f"), 1);
                    int iIntValue7 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("022=fkLgjPgk$eOgjCgMfmVjej6ejelJf%gf)ejQej)j+ehedPg"), -1, new Object[0]), -1)).intValue();
                    iIntValue4 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("023)fk.gj+gkEe>gjEg=fm)jej3ejelKfUgfel.f5fkej]j.ehedZg"), -1, new Object[0]), -1)).intValue();
                    iIntValue5 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("0166fk:gjOgk0eRgj*gTfm9jejRejel!f7ffed"), -1, new Object[0]), -1)).intValue();
                    iIntValue6 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("011Efk5gj3fmfdgjCjgAegffed"), -1, new Object[0]), -1)).intValue();
                    iIntValue3 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("012<fk:gjXfhPgj$ghelekfiffed"), -1, new Object[0]), -1)).intValue();
                    i11 = iIntValue7;
                    iIntValue2 = -1;
                    iIntValue = -1;
                } else {
                    map.put(C3313l.m6341a("016]feedegNe@fe0ghhUgfel@dej6ejelRf"), -1);
                    iIntValue = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("006Rfk<gj7hmgj'd"), -1, new Object[0]), -1)).intValue();
                    int iIntValue8 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("0065fkBgjIgf$ed"), -1, new Object[0]), -1)).intValue();
                    iIntValue2 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, C3313l.m6341a("006:fk<gj_feejed"), -1, new Object[0]), -1)).intValue();
                    i12 = iIntValue8;
                    iIntValue3 = -1;
                    i11 = -1;
                    iIntValue4 = -1;
                    iIntValue5 = -1;
                    iIntValue6 = -1;
                }
                map.put(C3313l.m6341a("003hed"), Integer.valueOf(i12));
                map.put(C3313l.m6341a("004dghh"), Integer.valueOf(iIntValue2));
                map.put(C3313l.m6341a("003k8gjId"), Integer.valueOf(iIntValue));
                map.put(C3313l.m6341a("003,ggejed"), Integer.valueOf(iIntValue5));
                map.put(C3313l.m6341a("0036gjejed"), Integer.valueOf(iIntValue6));
                map.put(C3313l.m6341a("003f(ejed"), Integer.valueOf(iIntValue3));
                map.put(C3313l.m6341a("003hej"), Integer.valueOf(i11));
                map.put(C3313l.m6341a("003hPelDf"), Integer.valueOf(iIntValue4));
            }
        }
        return map;
    }

    /* renamed from: av */
    public boolean m7673av() {
        return false;
    }

    /* renamed from: b */
    public String m7675b() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str.trim() : str;
    }

    /* renamed from: c */
    public String m7678c() {
        return Build.MANUFACTURER;
    }

    /* renamed from: d */
    public String m7680d() {
        try {
            String str = C3449c.m7704a(this.f5649a).m7709d().mo7583n() + "|" + C3479DH.SyncMtd.getOSVersionIntForFly() + "|" + C3479DH.SyncMtd.getManufacturerForFly() + "|" + m7690l() + "|" + m7689k();
            String strM7677b = m7677b(false);
            if (strM7677b == null) {
                strM7677b = "";
            } else if (strM7677b.length() > 16) {
                strM7677b = strM7677b.substring(0, 16);
            }
            return Data.Base64AES(str, strM7677b);
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return "";
        }
    }

    /* renamed from: e */
    public String m7682e() {
        return C3449c.m7704a(this.f5649a).m7709d().mo7582m() + "|" + C3479DH.SyncMtd.getOSVersionIntForFly() + "|" + C3479DH.SyncMtd.getManufacturerForFly() + "|" + m7690l() + "|" + m7689k();
    }

    /* renamed from: f */
    public int m7684f() {
        return Build.VERSION.SDK_INT;
    }

    /* renamed from: g */
    public String m7685g() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: h */
    public String m7686h() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: p */
    public int m7694p() {
        try {
            int iIntValue = ((Integer) FlyMeta.get(null, C3313l.m6341a("011*ee@gYekgjejelTf;feeledXg"), Integer.class, 0)).intValue();
            if (iIntValue > 0) {
                return iIntValue;
            }
            Object objMo7554b = C3449c.m7704a(this.f5649a).m7709d().mo7554b(false, 0, m7692n(), 0);
            return C3479DH.SyncMtd.getOSVersionIntForFly() >= 28 ? (int) C3463c.m7909g(objMo7554b, C3479DH.SyncMtd.getPackageName()) : C3463c.m7907f(objMo7554b, C3479DH.SyncMtd.getPackageName());
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return 0;
        }
    }

    /* renamed from: t */
    public String m7698t() throws Throwable {
        return null;
    }

    /* renamed from: u */
    public ArrayList<HashMap<String, Object>> m7699u() {
        if (!C3374e.m6801h()) {
            return null;
        }
        try {
            if (!m7681d(C3313l.m6341a("041efUedekelejedem2kg,ekegejgjgjejel?fLemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh")) || m7632O()) {
                return null;
            }
            List arrayList = new ArrayList();
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005kiOel@fg"));
                if (systemServiceSafe != null) {
                    arrayList = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, C3313l.m6341a("022 fk8gj8fhZg3ejfkUi=ggelekejAfEfkfe<ghhPff1f^fgel"), new Object[0]);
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
                Integer num = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C3313l.m6341a("006Nfk<gjUfeejed"), new Object[0]), -1);
                int iIntValue = num.intValue();
                Integer num2 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C3313l.m6341a("0065fk-gj5gf'ed"), new Object[0]), -1);
                int iIntValue2 = num2.intValue();
                Integer num3 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C3313l.m6341a("007FfkYgjRhkgjgjej"), new Object[0]), -1);
                num3.intValue();
                Integer num4 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C3313l.m6341a("006Gfk2gj[hmgjHd"), new Object[0]), -1);
                num4.intValue();
                Integer num5 = (Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, C3313l.m6341a("014=fk<gjGfhLgj%ghelekfigdfdKkg"), new Object[0]), -1);
                num5.intValue();
                if (iIntValue != -1 && iIntValue2 != -1) {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put(C3313l.m6341a("004dghh"), num);
                    map.put(C3313l.m6341a("003hed"), num2);
                    map.put(C3313l.m6341a("004Hekgjgjej"), num3);
                    map.put(C3313l.m6341a("003k*gj.d"), num4);
                    map.put(C3313l.m6341a("011fgj5ghelekfigdfdMkg"), num5);
                    arrayList2.add(map);
                }
            }
            if (arrayList2.size() > 0) {
                return arrayList2;
            }
            return null;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: aB */
    private HashMap<String, String> m7603aB() {
        try {
            return (HashMap) ResHelper.readObjectFromFile(ResHelper.getDataCacheFile(this.f5649a, C3313l.m6341a("004Sem^ef7gj")).getAbsolutePath());
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            ResHelper.getDataCacheFile(this.f5649a, C3313l.m6341a("004?emQefPgj")).delete();
            return null;
        }
    }

    /* renamed from: aC */
    private Set<String> m7604aC() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th2;
        Object objM6932c;
        HashSet hashSet = new HashSet();
        if (C3374e.m6795b() && !C3313l.m6341a("005BegNgPejheeh").equalsIgnoreCase(C3479DH.SyncMtd.getManufacturerForFly()) && C3456j.m7886a()) {
            try {
                try {
                    objM6932c = C3391r.m6932c(C3313l.m6341a("016k+egjgLh%ejgj[j+jg5ked=fiJe*fkGg'gj"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("014!fk%gjHffOfkFeh!j>fm[jZek%geLeg"), new Object[0]);
                        try {
                            inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                            } catch (Throwable th3) {
                                bufferedReader = null;
                                th2 = th3;
                            }
                            try {
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    String strTrim = line.trim();
                                    if (strTrim.length() > 8 && strTrim.substring(0, 8).equalsIgnoreCase(C3313l.m6341a("008kedPfiTe;fkTgl"))) {
                                        String strTrim2 = strTrim.substring(8).trim();
                                        if (!TextUtils.isEmpty(strTrim2)) {
                                            hashSet.add(strTrim2);
                                        }
                                    }
                                }
                                C3391r.m6924a(bufferedReader, inputStreamReader, inputStream);
                                if (objM6932c != null) {
                                    ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("0077ed2g4gjLj5ekelfd"), new Object[0]);
                                    return hashSet;
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                try {
                                    FlyLog.getInstance().m7936w(th2);
                                    C3391r.m6924a(bufferedReader, inputStreamReader, inputStream);
                                    if (objM6932c != null) {
                                        ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("0077ed2g4gjLj5ekelfd"), new Object[0]);
                                    }
                                    return hashSet;
                                } catch (Throwable th5) {
                                    C3391r.m6924a(bufferedReader, inputStreamReader, inputStream);
                                    if (objM6932c != null) {
                                        try {
                                            ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("0077ed2g4gjLj5ekelfd"), new Object[0]);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    throw th5;
                                }
                            }
                        } catch (Throwable th6) {
                            bufferedReader = null;
                            th2 = th6;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th7) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th2 = th7;
                        inputStream = null;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th8) {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
                th2 = th8;
                objM6932c = null;
            }
        }
        return hashSet;
    }

    /* renamed from: aD */
    private Set<String> m7605aD() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th2;
        Object objM6932c;
        HashSet hashSet = new HashSet();
        if (C3374e.m6795b()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    objM6932c = C3391r.m6932c(C3313l.m6341a("032d.egedjg?kedXfiZeSfkQgOjgefeh7gBekfdil^edj(ejeeejLj8ej>gBgjjgilNe*jg") + C3313l.m6341a("026efHedekelejedemejEfjgfjNemMedjKejel]fEemidgefffh") + " " + C3313l.m6341a("008Vililehgj:g=ekjggi"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("014 fkRgj]ffCfk*eh6jJfm]j4ekQgeLeg"), new Object[0]);
                        if (inputStream != null) {
                            try {
                                inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                                try {
                                    bufferedReader = new BufferedReader(inputStreamReader);
                                    try {
                                        String strM6341a = C3313l.m6341a("012ked^fiRe9fkKgKfhEe4egYg6jj");
                                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                            String strTrim = line.trim();
                                            if (strTrim.length() > strM6341a.length() && strTrim.substring(0, strM6341a.length()).equalsIgnoreCase(strM6341a)) {
                                                String strTrim2 = strTrim.substring(strM6341a.length()).trim();
                                                if (!TextUtils.isEmpty(strTrim2)) {
                                                    hashSet.add(strTrim2);
                                                }
                                            }
                                        }
                                        bufferedReader2 = bufferedReader;
                                    } catch (Throwable th3) {
                                        th2 = th3;
                                        try {
                                            FlyLog.getInstance().m7936w(th2);
                                            C3391r.m6924a(bufferedReader, inputStreamReader, inputStream);
                                            if (objM6932c != null) {
                                                ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("007)ed.g.gjIj_ekelfd"), new Object[0]);
                                            }
                                            return hashSet;
                                        } catch (Throwable th4) {
                                            C3391r.m6924a(bufferedReader, inputStreamReader, inputStream);
                                            if (objM6932c != null) {
                                                try {
                                                    ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("007)ed.g.gjIj_ekelfd"), new Object[0]);
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    bufferedReader = null;
                                    th2 = th5;
                                }
                            } catch (Throwable th6) {
                                bufferedReader = null;
                                th2 = th6;
                                inputStreamReader = null;
                            }
                        } else {
                            inputStreamReader = null;
                        }
                        C3391r.m6924a(bufferedReader2, inputStreamReader, inputStream);
                        if (objM6932c != null) {
                            ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("007)ed.g.gjIj_ekelfd"), new Object[0]);
                            return hashSet;
                        }
                    } catch (Throwable th7) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th2 = th7;
                        inputStream = null;
                    }
                } catch (Throwable th8) {
                    inputStream = null;
                    inputStreamReader = null;
                    bufferedReader = null;
                    th2 = th8;
                    objM6932c = null;
                }
            } catch (Throwable unused2) {
            }
        }
        return hashSet;
    }

    /* renamed from: aE */
    private Set<String> m7606aE() {
        HashSet hashSet = new HashSet();
        if (C3374e.m6795b()) {
            for (int i11 = 10000; i11 <= 13000; i11++) {
                String[] strArr = (String[]) ReflectHelper.invokeInstanceMethod(this.f5649a.getPackageManager(), "getPackagesForUid", new Object[]{Integer.valueOf(i11)}, new Class[]{Integer.TYPE}, null);
                if (strArr != null && !TextUtils.isEmpty(strArr[0]) && !strArr[0].startsWith(C3313l.m6341a("035d[elegemfkelelfkBhg9em'efAedekelejedemCjVekej?diWekelegOghWejggekWeDekfd"))) {
                    hashSet.add(strArr[0]);
                }
            }
        }
        return hashSet;
    }

    /* renamed from: ax */
    private String m7608ax() {
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + C3449c.m7704a(this.f5649a).m7709d().mo7583n()));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: ay */
    private String m7609ay() {
        HashMap map;
        HashMap<String, Object> mapM7610az = m7610az();
        if (mapM7610az == null || (map = (HashMap) mapM7610az.get(C3313l.m6341a("0101ed3gGeeej0dg8ffDf(fgel"))) == null) {
            return null;
        }
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + ((String) map.get(C3313l.m6341a("005CegeledSgh")))));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* renamed from: az */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HashMap<String, Object> m7610az() {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        HashMap<String, Object> mapM7598a;
        File dataCacheFile = ResHelper.getDataCacheFile(this.f5649a, C3313l.m6341a("014d,elegegLm+edgggj,m,emedehejed"), true);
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
                mapM7598a = (HashMap) objectInputStream.readObject();
                C3391r.m6924a(objectInputStream, fileInputStream);
            } catch (Throwable unused3) {
                C3391r.m6924a(objectInputStream, fileInputStream);
                mapM7598a = null;
                if (mapM7598a != null) {
                    mapM7598a = m7598a(dataCacheFile);
                    if (!mapM7598a.isEmpty()) {
                    }
                }
                return null;
            }
            if (mapM7598a != null || mapM7598a.isEmpty()) {
                mapM7598a = m7598a(dataCacheFile);
            }
            if (!mapM7598a.isEmpty()) {
                return (HashMap) mapM7598a.get(C3313l.m6341a("010:ed0g]eeej.dgUff2f6fgel"));
            }
        }
        return null;
    }

    /* renamed from: f */
    private boolean m7614f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[a-z0-9]+$");
    }

    /* renamed from: g */
    private void m7615g(String str) {
        FileOutputStream fileOutputStream;
        File cacheRootFile = ResHelper.getCacheRootFile(this.f5649a, C3313l.m6341a("0039emedfi"));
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
                    C3391r.m6924a(objectOutputStream2, fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        C3391r.m6924a(objectOutputStream, fileOutputStream);
                    } catch (Throwable th3) {
                        C3391r.m6924a(objectOutputStream, fileOutputStream);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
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
    private boolean m7616h(String str) {
        boolean z11;
        Object objM6932c;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        BufferedReader bufferedReader = null;
        try {
            try {
                objM6932c = C3391r.m6932c(C3313l.m6341a("002kNgj"));
                try {
                    inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("014QfkOgjYffJfk^ehMjOfm.j2ekRgeIeg"), new Object[0]);
                    try {
                        ?? inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                            try {
                                Pattern patternCompile = Pattern.compile("^\\s*(\\S+)\\s+(\\d+)\\s+(\\d+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+(\\d+)\\s+(\\w)\\s+(.+)$");
                                z11 = true;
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
                                            String packageName = C3479DH.SyncMtd.getPackageName();
                                            if ((TextUtils.equals(packageName, strGroup3) && (TextUtils.equals(strGroup, str) || TextUtils.equals(strGroup2, str))) || (strGroup3 != null && strGroup3.contains(packageName) && TextUtils.equals(str, strGroup))) {
                                                z11 = false;
                                            }
                                        }
                                    } catch (Throwable unused) {
                                        bufferedReader = bufferedReader2;
                                        inputStream3 = inputStreamReader;
                                        C3391r.m6924a(bufferedReader, inputStream3, inputStream);
                                        if (objM6932c != null) {
                                        }
                                        return z11;
                                    }
                                }
                                C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader2, inputStreamReader, inputStream});
                            } catch (Throwable unused2) {
                                bufferedReader = bufferedReader2;
                                inputStream2 = inputStreamReader;
                                z11 = true;
                                inputStream3 = inputStream2;
                                C3391r.m6924a(bufferedReader, inputStream3, inputStream);
                                if (objM6932c != null) {
                                }
                                return z11;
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
                    z11 = true;
                    inputStream3 = inputStream2;
                    C3391r.m6924a(bufferedReader, inputStream3, inputStream);
                    if (objM6932c != null) {
                        ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("007$ed'gGgj*jHekelfd"), new Object[0]);
                    }
                    return z11;
                }
            } catch (Throwable unused6) {
                objM6932c = null;
                inputStream = null;
            }
            if (objM6932c != null) {
                ReflectHelper.invokeInstanceMethod(objM6932c, C3313l.m6341a("007$ed'gGgj*jHekelfd"), new Object[0]);
            }
        } catch (Throwable unused7) {
        }
        return z11;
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
    public HashMap<String, Object> m7618A() {
        HashMap<String, Object> map = new HashMap<>();
        try {
            FileReader fileReader = new FileReader(C3313l.m6341a("013mk$ekelKdmdk,ehej*fOfgel"));
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            ArrayList arrayList = new ArrayList();
            map.put(C3313l.m6341a("010k[ekelNdg_gjgjelekgj"), arrayList);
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
                    if (strTrim.startsWith(C3313l.m6341a("009kLekelMdgCgjgjelek"))) {
                        if (map2 != null) {
                            arrayList.add(map2);
                        }
                        map2 = new HashMap();
                    }
                    String[] strArrSplit = strTrim.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length > 1) {
                        if (map2 == null) {
                            map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                        } else {
                            map2.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return map;
        }
    }

    /* renamed from: B */
    public ArrayList<ArrayList<String>> m7619B() {
        ArrayList<ArrayList<String>> arrayList = new ArrayList<>();
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 28) {
            try {
                FileReader fileReader = new FileReader(C3313l.m6341a("017mk>ekelXdmjj7fdQmJedekejee+gCekgj"));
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
            } catch (Throwable th2) {
                FlyLog.getInstance().m7919d(th2.getMessage(), new Object[0]);
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public String m7620C() {
        String strM7749a = C3451e.m7745a(this.f5649a).m7749a(C3313l.m6341a("0140ekelemfi6g1ek=fghCemefSg3egeh"), "0");
        return strM7749a == null ? "0" : strM7749a;
    }

    /* renamed from: D */
    public HashMap<String, HashMap<String, Long>> m7621D() {
        long availableBlocksLong;
        long freeBlocksLong;
        long blockCountLong;
        long blockSizeLong;
        HashMap<String, HashMap<String, Long>> map = new HashMap<>();
        String[] strArr = {C3313l.m6341a("006%gjed:deTeked"), C3313l.m6341a("0044edYeje")};
        for (int i11 = 0; i11 < 2; i11++) {
            String str = strArr[i11];
            HashMap<String, Long> map2 = new HashMap<>();
            map2.put("available", -1L);
            map2.put(C3313l.m6341a("004Yfgek'gg"), -1L);
            map2.put(C3313l.m6341a("005jTelQjeh"), -1L);
            map.put(str, map2);
        }
        HashMap map3 = new HashMap();
        String strM7697s = m7697s();
        if (strM7697s != null) {
            map3.put(C3313l.m6341a("006?gjedEde^eked"), new StatFs(strM7697s));
        }
        File dataDirectory = Environment.getDataDirectory();
        if (dataDirectory != null) {
            map3.put(C3313l.m6341a("004Ied9eje"), new StatFs(dataDirectory.getPath()));
        }
        for (Map.Entry entry : map3.entrySet()) {
            StatFs statFs = (StatFs) entry.getValue();
            if (C3479DH.SyncMtd.getOSVersionIntForFly() <= 18) {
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
            long j11 = blockCountLong * blockSizeLong;
            HashMap<String, Long> map4 = map.get(entry.getKey());
            map4.put("available", Long.valueOf(availableBlocksLong));
            map4.put(C3313l.m6341a("0046fgekDgg"), Long.valueOf(freeBlocksLong));
            map4.put(C3313l.m6341a("005j[el'jeh"), Long.valueOf(j11));
        }
        return map;
    }

    /* renamed from: E */
    public HashMap<String, Long> m7622E() {
        HashMap<String, Long> map = new HashMap<>();
        map.put("available", -1L);
        map.put(C3313l.m6341a("005j@el;jeh"), -1L);
        map.put(C3313l.m6341a("0050ejgjgfelgh"), -1L);
        map.put(C3313l.m6341a("009ji_ek0gZgjUi elWh ed"), -1L);
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("008edj.ejeeej[j!fd"));
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3313l.m6341a("013.fkCgj5id]g5egelekfdffQfGfgel"), null, memoryInfo);
        map.put("available", Long.valueOf(memoryInfo.availMem));
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 16) {
            map.put(C3313l.m6341a("005jMel_jeh"), Long.valueOf(memoryInfo.totalMem));
        }
        map.put(C3313l.m6341a("005Jejgjgfelgh"), Long.valueOf(memoryInfo.lowMemory ? 1L : 0L));
        map.put(C3313l.m6341a("009ji,ek+g]gj i4el!hZed"), Long.valueOf(memoryInfo.threshold));
        return map;
    }

    /* renamed from: G */
    public boolean m7624G() {
        String[] strArr = {C3313l.m6341a("020d@elegem'jQel]k ihel<if(ghehemeg!eLfkejgjfi"), C3313l.m6341a("024;ejelemfkej,jiSehggemSiTehgjfifdedfkemeg0e>fkejgjfi"), C3313l.m6341a("032Jed%g4emekelggeeem=efOedekelejedemfjUk6elgjCg@edemejCf%gj-jehhg*ek"), C3313l.m6341a("028Yelekfkemeg2g!elgh?dejOemNgIedfjEkBelgj2g>edemegXefe*fk7gHek"), C3313l.m6341a("0272egelKgBemgjGi*ejheehfiehemekNg^edejek?gdj>gj*jEelek*e1fk?g"), C3313l.m6341a("018Zeg3g*emgh;g6ejgjQiRehemfiYg]ekHfghIgjeh"), C3313l.m6341a("0277ejelemfkej5ji,ehggemeeeeggifgiiigiemegOei>elgjViEelihel"), C3313l.m6341a("013Rglelelfiemhfejehhgehemhh2k"), "club.youppgd.adhook", C3313l.m6341a("027NejGdSehem]f2eh9hhkj;ekem$ekkh6ejgj0jGed^gjgdjTelek"), C3313l.m6341a("032Tejelemfkej]ji%ehggemZi<ehgjfifdedfkemegLgEegelekfdedHgjgdj$elek"), C3313l.m6341a("034d)elegemfkej8jiYehggemEdekfj@ekej4k6gjemfi2g-ek=fgh5fg9heVgj:igNek")};
        for (int i11 = 0; i11 < 12; i11++) {
            if (C3449c.m7704a(this.f5649a).m7709d().mo7508a(strArr[i11], 0) != null) {
                return true;
            }
        }
        try {
            throw new Exception("msk");
        } catch (Throwable th2) {
            for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(C3313l.m6341a("035 ed3gUemekelggeeemRefTedekelejedemfj2kLelgj[g:edemhh[kVelgjWg7edgkekejedfk4g"))) {
                    return true;
                }
            }
            try {
                try {
                    ClassLoader.getSystemClassLoader().loadClass(C3313l.m6341a("036Ued8g3emekelggeeemPef*edekelejedemfj7kOelgjXgHedemhhQkGelgj2gDedglEghkgFekgj")).newInstance();
                    try {
                        ClassLoader.getSystemClassLoader().loadClass(C3313l.m6341a("035Zed,gYemekelggeeem%efUedekelejedemfj$k]elgjJg6edemhhZkJelgj7g]edgkekejedfk=g")).newInstance();
                    } catch (IllegalAccessException | InstantiationException unused) {
                    }
                    return true;
                } catch (IllegalAccessException | InstantiationException unused2) {
                    return true;
                }
            } catch (Throwable unused3) {
                BufferedReader bufferedReader = null;
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader(C3313l.m6341a("006mkYekelJdm") + Process.myPid() + C3313l.m6341a("005m$egHek;gj")));
                    boolean zContains = false;
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null || zContains) {
                                break;
                            }
                            zContains = line.toLowerCase().contains(C3313l.m6341a("006[fjQk:elgjMgCed"));
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader = bufferedReader2;
                            try {
                                FlyLog.getInstance().m7920d(th);
                                C3391r.m6924a(bufferedReader);
                                return false;
                            } catch (Throwable th4) {
                                C3391r.m6924a(bufferedReader);
                                throw th4;
                            }
                        }
                    }
                    C3391r.m6924a(bufferedReader2);
                    return zContains;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
    }

    /* renamed from: H */
    public boolean m7625H() {
        return (this.f5649a.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* renamed from: K */
    public boolean m7628K() {
        Intent intentM6913a = C3391r.m6913a((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return intentM6913a != null && intentM6913a.getIntExtra("plugged", -1) == 2;
    }

    /* renamed from: M */
    public boolean m7630M() {
        ApplicationInfo applicationInfoMo7509a = C3449c.m7704a(this.f5649a).m7709d().mo7509a(false, C3479DH.SyncMtd.getPackageName(), 1);
        return (applicationInfoMo7509a == null || (applicationInfoMo7509a.flags & 2) == 0) ? false : true;
    }

    /* renamed from: Q */
    public String m7634Q() {
        return C3449c.m7704a(this.f5649a).m7709d().mo7512a(C3313l.m6341a("015_ekelemggehej[hXedemfg.heWeeelek"));
    }

    /* renamed from: R */
    public String m7635R() {
        return C3449c.m7704a(this.f5649a).m7709d().mo7512a(C3313l.m6341a("020]fkgjegemee]gYekgjejel;f(emgg@e<gj5g*gg^ef*ed"));
    }

    /* renamed from: S */
    public String m7636S() {
        return C3449c.m7704a(this.f5649a).m7709d().mo7512a(C3313l.m6341a("016_ekelem6k*ekeledeh8dj@emggelKe;eked"));
    }

    /* renamed from: T */
    public String m7637T() {
        return C3449c.m7704a(this.f5649a).m7709d().mo7512a(C3313l.m6341a("017EekelemggelUeSekedem.khej0fgelekeg"));
    }

    /* renamed from: U */
    public int m7638U() {
        return NtFetcher.getInstance(this.f5649a).getDtNtType();
    }

    /* renamed from: V */
    public String m7639V() {
        return Build.BRAND;
    }

    /* renamed from: W */
    public boolean m7640W() {
        return m7611b(this.f5649a) != 0;
    }

    /* renamed from: X */
    public String m7641X() {
        try {
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 28) {
                return Application.getProcessName();
            }
            Method declaredMethod = Class.forName(C3313l.m6341a("026efOedekelejedemVekk8emge>djKejeeejAj5fdgdUi]ekIge:ed"), false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            return objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Throwable th2) {
            FlyLog.getInstance().m7919d("getProcessName: " + th2, new Object[0]);
            return "";
        }
    }

    /* renamed from: Y */
    public long m7642Y() {
        Object objMo7554b = C3449c.m7704a(this.f5649a).m7709d().mo7554b(false, 0, m7692n(), 0);
        if (objMo7554b != null) {
            return C3463c.m7905e(objMo7554b, C3479DH.SyncMtd.getPackageName());
        }
        return 0L;
    }

    /* renamed from: Z */
    public String m7643Z() {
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
    public String m7652aa() {
        Object objM6932c;
        InputStream inputStream;
        ?? bufferedReader;
        String line;
        Closeable closeable;
        try {
            objM6932c = C3391r.m6932c(C3313l.m6341a("021dej=jgLmk,ekel=dm^gj[gh=fgAmd>fkekelehJk"));
        } catch (Throwable th2) {
            th = th2;
            objM6932c = null;
            inputStream = null;
        }
        try {
            inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("014.fkBgjXffBfkTeh>jZfmFj^ekWge-eg"), null, new Object[0]);
            if (inputStream != null) {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    try {
                        line = bufferedReader.readLine();
                        closeable = bufferedReader;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            FlyLog.getInstance().m7920d(th);
                            C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                            if (objM6932c != null) {
                                ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007=ed]g7gjYj+ekelfd"), null, new Object[0]);
                            }
                            return null;
                        } catch (Throwable th4) {
                            C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                            if (objM6932c != null) {
                                ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007=ed]g7gjYj+ekelfd"), null, new Object[0]);
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bufferedReader = 0;
                }
            } else {
                closeable = null;
                line = null;
            }
            C3391r.m6924a(closeable, inputStream);
            if (objM6932c != null) {
                ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007=ed]g7gjYj+ekelfd"), null, new Object[0]);
            }
            return line;
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            bufferedReader = inputStream;
            FlyLog.getInstance().m7920d(th);
            C3391r.m6924a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
            if (objM6932c != null) {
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
    public String m7653ab() {
        Object objM6932c;
        InputStream inputStream;
        InputStream inputStream2;
        try {
            objM6932c = C3391r.m6932c(C3313l.m6341a("017dej7jg6mk:ekelTdmdk<ehejQf6fgel"));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("014.fkFgj9ff-fkLeh jKfm>j+ek8ge,eg"), null, new Object[0]);
                if (inputStream == null) {
                    C3391r.m6924a(null, inputStream);
                    if (objM6932c == null) {
                        return "";
                    }
                    ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007]edFg_gjOjKekelfd"), null, new Object[0]);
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
                        } catch (Throwable th2) {
                            th = th2;
                            inputStream2 = bufferedReader;
                            try {
                                FlyLog.getInstance().m7920d(th);
                                C3391r.m6924a(inputStream2, inputStream);
                                if (objM6932c != null) {
                                }
                            } catch (Throwable th3) {
                                C3391r.m6924a(inputStream2, inputStream);
                                if (objM6932c != null) {
                                    ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                                }
                                throw th3;
                            }
                        }
                    }
                    bufferedReader.close();
                    String lowerCase = stringBuffer.toString().toLowerCase();
                    C3391r.m6924a(bufferedReader, inputStream);
                    if (objM6932c != null) {
                        ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                    }
                    return lowerCase;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream2 = null;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream = null;
                inputStream2 = inputStream;
                FlyLog.getInstance().m7920d(th);
                C3391r.m6924a(inputStream2, inputStream);
                if (objM6932c != null) {
                    return "";
                }
                ReflectHelper.invokeInstanceMethodNoThrow(objM6932c, C3313l.m6341a("007]edFg_gjOjKekelfd"), null, new Object[0]);
                return "";
            }
        } catch (Throwable th6) {
            th = th6;
            objM6932c = null;
            inputStream = null;
        }
    }

    /* renamed from: ac */
    public String m7654ac() {
        return C3331d.m6601b(this.f5649a);
    }

    /* renamed from: ae */
    public HashMap<String, Object> m7656ae() {
        return C3331d.m6599a(this.f5649a);
    }

    /* renamed from: af */
    public String m7657af() {
        return Settings.Secure.getString(this.f5649a.getContentResolver(), C3313l.m6341a("010efPedekelejedeiejed"));
    }

    /* renamed from: ag */
    public long m7658ag() {
        return Build.TIME;
    }

    /* renamed from: ah */
    public double m7659ah() {
        return ResHelper.getScreenInch(this.f5649a);
    }

    /* renamed from: ai */
    public int m7660ai() {
        return ResHelper.getScreenPpi(this.f5649a);
    }

    /* renamed from: aj */
    public boolean m7661aj() {
        return C3313l.m6341a("007^glTe,ekegel'fPfd").equalsIgnoreCase((String) ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(C3313l.m6341a("025d)elegem*i2ehUeZghJgLejemgjfdgj;jg$egemgkehejVhPedhjfj"), null), C3313l.m6341a("010UfkNgjGhigjgkek_ef>ed"), null, new Object[0]));
    }

    /* renamed from: ak */
    public String m7662ak() {
        return C3449c.m7704a(this.f5649a).m7709d().mo7512a(C3313l.m6341a("028i1gheigj]d2emggehej.h^edemKkhej:fgelekegemee>g.ekgjejel3f"));
    }

    /* renamed from: am */
    public int m7664am() {
        try {
            return Settings.Secure.getInt(this.f5649a.getContentResolver(), C3313l.m6341a("015k'ehek8gReiegeled$gAeigj;jejg"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: ao */
    public int m7666ao() {
        try {
            return Settings.Secure.getInt(this.f5649a.getContentResolver(), C3313l.m6341a("024k^ehekSg6eiWgfiefdgMedeiegeled%gZeigjAjejg"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: as */
    public boolean m7670as() {
        String strSubstring;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(C3313l.m6341a("006mkFekel dm") + Process.myPid() + C3313l.m6341a("007m,gjQjejYehgj"), "r");
            strSubstring = "0";
            while (true) {
                try {
                    String line = randomAccessFile2.readLine();
                    if (line == null) {
                        break;
                    }
                    String strReplace = line.trim().replace("\t", "").trim().replace(" ", "");
                    if (strReplace.contains(C3313l.m6341a("0109gdek=edgKekhmejed$l"))) {
                        strSubstring = strReplace.substring(10);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile = randomAccessFile2;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        C3391r.m6924a(randomAccessFile);
                        if (TextUtils.isEmpty(strSubstring)) {
                        }
                        return false;
                    } catch (Throwable th3) {
                        C3391r.m6924a(randomAccessFile);
                        throw th3;
                    }
                }
            }
            C3391r.m6924a(randomAccessFile2);
        } catch (Throwable th4) {
            th = th4;
            strSubstring = "0";
        }
        if (!TextUtils.isEmpty(strSubstring) || TextUtils.equals("0", strSubstring)) {
            return false;
        }
        return m7616h(strSubstring);
    }

    /* renamed from: aw */
    public String m7674aw() {
        return TextUtils.join(",", Build.SUPPORTED_ABIS);
    }

    /* renamed from: c */
    public String m7679c(String str) {
        ApplicationInfo applicationInfoMo7508a;
        CharSequence charSequenceM7910g;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str) || (applicationInfoMo7508a = C3449c.m7704a(this.f5649a).m7709d().mo7508a(str, 1)) == null || (charSequenceM7910g = C3463c.m7910g(applicationInfoMo7508a, str)) == null) {
                return null;
            }
            return charSequenceM7910g.toString();
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: i */
    public String m7687i() {
        return this.f5649a.getResources().getConfiguration().locale.getLanguage();
    }

    /* renamed from: k */
    public String m7689k() {
        int[] screenSize = ResHelper.getScreenSize(this.f5649a);
        if (this.f5649a.getResources().getConfiguration().orientation == 1) {
            return screenSize[0] + "x" + screenSize[1];
        }
        return screenSize[1] + "x" + screenSize[0];
    }

    /* renamed from: l */
    public String m7690l() {
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005ki*el8fg"));
        if (systemServiceSafe == null) {
            return "-1";
        }
        String simOperator = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3313l.m6341a("014.fk_gj=fmejeghi0kg+ek_ej6elek"), null, new Object[0]) : CSCenter.getInstance().getSimOperator();
        return TextUtils.isEmpty(simOperator) ? "-1" : simOperator;
    }

    /* renamed from: m */
    public String m7691m() {
        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005ki-elFfg"));
        if (systemServiceSafe == null) {
            return null;
        }
        String simOperatorName = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3313l.m6341a("0181fk=gjOfmejeghiEkg+ek;ej_elekfh'eLeg:g"), null, new Object[0]) : CSCenter.getInstance().getSimOperatorName();
        if (TextUtils.isEmpty(simOperatorName)) {
            return null;
        }
        return simOperatorName;
    }

    /* renamed from: n */
    public String m7692n() {
        return this.f5649a.getPackageName();
    }

    /* renamed from: o */
    public String m7693o() {
        try {
            ApplicationInfo applicationInfoMo7544ar = C3449c.m7704a(this.f5649a).m7709d().mo7544ar();
            String packageName = C3479DH.SyncMtd.getPackageName();
            String strM7899b = C3463c.m7899b(applicationInfoMo7544ar, packageName);
            if (strM7899b != null) {
                if (C3479DH.SyncMtd.getOSVersionIntForFly() < 25 || strM7899b.endsWith(".*")) {
                    return strM7899b;
                }
                ReflectHelper.importClassNoThrow(strM7899b, null);
            }
            int iM7901c = C3463c.m7901c(applicationInfoMo7544ar, packageName);
            return iM7901c > 0 ? this.f5649a.getString(iM7901c) : String.valueOf(C3463c.m7904d(applicationInfoMo7544ar, packageName));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return "";
        }
    }

    /* renamed from: q */
    public String m7695q() {
        try {
            String str = (String) FlyMeta.get(null, C3313l.m6341a("011$eeMgWekgjejelVf6fh%e;eg$g"), String.class, null);
            return !TextUtils.isEmpty(str) ? str : C3463c.m7902c(C3449c.m7704a(this.f5649a).m7709d().mo7554b(false, 0, m7692n(), 0), C3479DH.SyncMtd.getPackageName());
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return "1.0";
        }
    }

    /* renamed from: v */
    public String m7700v() {
        String strM6341a = C3313l.m6341a("009Sflfhgmhjhdfffhhjgm");
        UiModeManager uiModeManager = (UiModeManager) C3479DH.SyncMtd.getSystemServiceSafe("uimode");
        if (uiModeManager == null) {
            return strM6341a;
        }
        switch (uiModeManager.getCurrentModeType()) {
            case 1:
                return C3313l.m6341a("0052fhhieiflff");
            case 2:
                return C3313l.m6341a("004'gmhjfmjd");
            case 3:
                return C3313l.m6341a("003Tfegehk");
            case 4:
                return C3313l.m6341a("010?gdhjgfhjhlfffmffhifh");
            case 5:
                return C3313l.m6341a("009Ngehmhmgfffgefhfehj");
            case 6:
                return C3313l.m6341a("005Yhggegdfegl");
            case 7:
                return C3313l.m6341a("009'hlhkglhjgegmfmhjgd");
            default:
                return C3313l.m6341a("0094flfhgmhjhdfffhhjgm");
        }
    }

    private C3448b(Context context) {
        this.f5649a = context.getApplicationContext();
    }

    /* renamed from: aA */
    private String m7602aA() {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream;
        File cacheRootFile;
        File file = new File(m7697s(), C3313l.m6341a("008[fm)ie5ek:g2fmgmjd"));
        if (file.exists()) {
            File file2 = new File(file, C3313l.m6341a("003?emedfi"));
            if (file2.exists() && (cacheRootFile = ResHelper.getCacheRootFile(this.f5649a, C3313l.m6341a("003^emedfi"))) != null && file2.renameTo(cacheRootFile)) {
                file2.delete();
            }
        }
        File cacheRootFile2 = ResHelper.getCacheRootFile(this.f5649a, C3313l.m6341a("003Demedfi"));
        String strValueOf = null;
        if (cacheRootFile2 != null && !cacheRootFile2.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(cacheRootFile2);
            try {
                objectInputStream = new ObjectInputStream(fileInputStream);
            } catch (Throwable th2) {
                th = th2;
                objectInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            objectInputStream = null;
            fileInputStream = null;
        }
        try {
            Object object = objectInputStream.readObject();
            if (object != null && (object instanceof char[])) {
                strValueOf = String.valueOf((char[]) object);
            }
            C3391r.m6924a(objectInputStream, fileInputStream);
            return strValueOf;
        } catch (Throwable th4) {
            th = th4;
            try {
                FlyLog.getInstance().m7920d(th);
                C3391r.m6924a(objectInputStream, fileInputStream);
                return null;
            } catch (Throwable th5) {
                C3391r.m6924a(objectInputStream, fileInputStream);
                throw th5;
            }
        }
    }

    /* renamed from: w */
    public static Context m7617w() {
        return C3391r.m6912a();
    }

    /* renamed from: F */
    public String m7623F() {
        return C3521f.m8267a().m8270b();
    }

    /* renamed from: O */
    public boolean m7632O() {
        boolean z11;
        boolean z12;
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 29) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (C3449c.m7704a(this.f5649a).m7709d().mo7544ar().targetSdkVersion >= 29) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z11 || !z12) {
            return false;
        }
        return true;
    }

    /* renamed from: ad */
    public boolean m7655ad() {
        if (CSCenter.getInstance().isSystemInfoAvailable()) {
            if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 17 && Settings.Global.getInt(this.f5649a.getContentResolver(), "auto_time", 0) != 1) {
                return false;
            }
            return true;
        }
        if (Settings.Global.getInt(this.f5649a.getContentResolver(), "auto_time", 0) != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: an */
    public String m7665an() {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 23) {
            return Build.VERSION.SECURITY_PATCH;
        }
        return "";
    }

    /* renamed from: aq */
    public String m7668aq() {
        LocaleList localeListM1749a;
        Locale locale;
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 33 || (localeListM1749a = C1266b.m1749a(ReflectHelper.invokeInstanceMethodNoThrow(C3479DH.SyncMtd.getSystemServiceSafe("locale"), "getApplicationLocales", null, new Object[0]))) == null || localeListM1749a.isEmpty() || (locale = localeListM1749a.get(0)) == null) {
            return null;
        }
        return locale.getLanguage();
    }

    /* renamed from: ar */
    public int m7669ar() {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 34) {
            try {
                return ((Integer) ReflectHelper.invokeInstanceMethod(this.f5649a.getSystemService(Class.forName("android.app.GrammaticalInflectionManager")), "getApplicationGrammaticalGender", new Object[0])).intValue();
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    /* renamed from: at */
    public ArrayList<HashMap<String, Object>> m7671at() {
        List<CellInfo> allCellInfo;
        Object systemServiceSafe;
        int oSVersionIntForFly = C3479DH.SyncMtd.getOSVersionIntForFly();
        if (oSVersionIntForFly >= 17 && C3374e.m6801h()) {
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                FlyLog.getInstance().m7919d("gtci: direct", new Object[0]);
                if (((oSVersionIntForFly < 29 && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("041ef)edekelejedemBkgKekegejgjgjejel f.emgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) || (oSVersionIntForFly >= 29 && C3479DH.SyncMtd.checkPermission(C3313l.m6341a("039efLedekelejedem]kgVekegejgjgjejelJfNemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh")))) && (systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("005kiUel:fg"))) != null) {
                    allCellInfo = (List) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, "getAllCellInfo", null, new Object[0]);
                } else {
                    allCellInfo = null;
                }
            } else {
                FlyLog.getInstance().m7919d("gtci: mcc", new Object[0]);
                allCellInfo = CSCenter.getInstance().getAllCellInfo();
            }
            if (allCellInfo != null && !allCellInfo.isEmpty()) {
                ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
                for (CellInfo cellInfo : allCellInfo) {
                    if (C3516a.a.m8206a(cellInfo)) {
                        arrayList.add(m7599a(cellInfo));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(m7599a(allCellInfo.get(0)));
                }
                return arrayList;
            }
        }
        return null;
    }

    /* renamed from: au */
    public boolean m7672au() {
        if (!m7607aF() && !m7670as()) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public boolean m7683e(String str) {
        return C3449c.m7704a(this.f5649a).m7709d().mo7509a(true, str, 0) != null;
    }

    /* renamed from: j */
    public String m7688j() {
        return Locale.getDefault().getCountry();
    }

    /* renamed from: r */
    public ArrayList<HashMap<String, String>> m7696r() {
        if (CSCenter.getInstance().isAppListDataEnable()) {
            ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
            try {
                if (C3479DH.SyncMtd.getOSVersionIntForFly() <= 25) {
                    return m7597a(m7604aC());
                }
                ArrayList arrayList2 = (ArrayList) C3327c.m6532a(C3313l.m6341a("004eh!el[h"), (Object) null);
                if (arrayList2 == null || arrayList2.size() == 0) {
                    arrayList2 = new ArrayList(Arrays.asList("1", "2"));
                }
                for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                    arrayList = m7612b(Integer.parseInt(String.valueOf(arrayList2.get(i11))));
                    if (arrayList != null && !arrayList.isEmpty() && arrayList.size() > 1) {
                        return arrayList;
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
                return new ArrayList<>();
            }
        }
        List<PackageInfo> packageInfos = CSCenter.getInstance().getPackageInfos();
        if (packageInfos != null && !packageInfos.isEmpty()) {
            HashMap<String, Object> map = new HashMap<>();
            for (PackageInfo packageInfo : packageInfos) {
                map.put(packageInfo.packageName, packageInfo);
            }
            return m7648a(map);
        }
        return new ArrayList<>();
    }

    /* renamed from: s */
    public String m7697s() {
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 29 && C3449c.m7704a(this.f5649a).m7709d().mo7544ar().targetSdkVersion >= 29 && "mounted".equals(Environment.getExternalStorageState())) {
            return this.f5649a.getExternalFilesDir(null).getAbsolutePath();
        }
        return this.f5649a.getFilesDir().getAbsolutePath();
    }

    /* renamed from: x */
    public HashMap<String, Object> m7701x() {
        Object connectionInfo;
        String strReplace;
        if (C3374e.m6796c()) {
            try {
                if (m7681d(C3313l.m6341a("036ef<edekelejedemBkgSekegejgjgjejel9fSemgefefehjfmfmeihgffhdffeifmgdgegdhj"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("004@ghejfgej"));
                        if (systemServiceSafe != null) {
                            connectionInfo = ReflectHelper.invokeInstanceMethod(systemServiceSafe, C3313l.m6341a("017CfkBgjVfeel5ffgdjSejel:fSff+f[fgel"), new Object[0]);
                        } else {
                            connectionInfo = null;
                        }
                    } else {
                        connectionInfo = CSCenter.getInstance().getConnectionInfo();
                    }
                    if (connectionInfo != null) {
                        HashMap<String, Object> map = new HashMap<>();
                        map.put("bsmt", (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, C3313l.m6341a("0088fk<gjUgkfmfmffgm"), null, new Object[0]));
                        String str = (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, C3313l.m6341a("007Ifk-gjNfmfmffgm"), null, new Object[0]);
                        if (str == null) {
                            strReplace = null;
                        } else {
                            strReplace = str.replace("\"", "");
                        }
                        map.put("ssmt", strReplace);
                        try {
                            Boolean bool = (Boolean) ReflectHelper.invokeInstanceMethod(connectionInfo, C3313l.m6341a("0132fk+gj-glejeded'gf.fmfmffgm"), new Object[0]);
                            bool.booleanValue();
                            map.put(C3313l.m6341a("006iFejededVgf"), bool);
                        } catch (Throwable unused) {
                        }
                        try {
                            Integer num = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C3313l.m6341a("0129fk<gj=gfej:fDfifmEkgg:ed"), new Object[0]);
                            num.intValue();
                            map.put("spmt", num);
                        } catch (Throwable unused2) {
                        }
                        try {
                            Integer num2 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C3313l.m6341a("012NfkXgj.fhMgjLghelekfiffed"), new Object[0]);
                            num2.intValue();
                            map.put(C3313l.m6341a("009fgj@ghelekfiffed"), num2);
                        } catch (Throwable unused3) {
                        }
                        try {
                            Integer num3 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C3313l.m6341a("007SfkCgj^hkgjgjej"), new Object[0]);
                            num3.intValue();
                            map.put(C3313l.m6341a("005hg[ee]gh"), num3);
                        } catch (Throwable unused4) {
                        }
                        try {
                            Integer num4 = (Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, C3313l.m6341a("012VfkQgj hdekZgOefehHgfd6fd"), new Object[0]);
                            num4.intValue();
                            map.put(C3313l.m6341a("009YfgekWgMefeh,gfd?fd"), num4);
                        } catch (Throwable unused5) {
                        }
                        return map;
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return null;
    }

    /* renamed from: y */
    public ArrayList<HashMap<String, Object>> m7702y() {
        List list;
        String[] strArrSplit;
        String[] strArrSplit2;
        ArrayList arrayList;
        String string;
        if (C3374e.m6797d()) {
            try {
                if (m7681d(C3313l.m6341a("036ef@edekelejedemJkgLekegejgjgjejel'f5emgefefehjfmfmeihgffhdffeifmgdgegdhj"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("004@ghejfgej"));
                        if (systemServiceSafe == null) {
                            return null;
                        }
                        list = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, C3313l.m6341a("014VfkBgjNfmSdefIhk_g^gjeh^hj:gj"), new Object[0]);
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
                    if (C3479DH.SyncMtd.getOSVersionIntForFly() > 27) {
                        strArrSplit = C3313l.m6341a("0869fmfmffgmkigkfmfmffgmki[dekeMggej)hJej(j'ejMgMgjki9hg4eeSgh]kifgekGg+efeh(gfdDfdkiRdieffgh'hgejed;jiBki)dgfjgXekhdekNgSefgiki,dgfjgFekhdek'g,efigkiAj ejegKgGgjEjeWeg?k").split(",");
                        strArrSplit2 = C3313l.m6341a("031-ee9gf;ehOgZfh;e;eg%g_kijgelNkg%ekMej+elekhdekejFgf0edFhDfdfhMeLeg'g").split(",");
                    } else {
                        strArrSplit = "SSID,BSSID,hessid,anqpDomainId,capabilities,level,frequency,channelWidth,centerFreq0,centerFreq1,timestamp,seen,isAutoJoinCandidate,numIpConfigFailures,blackListTimestamp,untrusted,numConnection,numUsage,distanceCm,distanceSdCm,flags".split(",");
                        strArrSplit2 = C3313l.m6341a("039ZghejfgejfmgjejedkieeFgf%ehIgUfh7eLeg g2kielMkgYekDej9elekhdekejSgf@edQhTfdfhBe eg3g").split(",");
                    }
                    ArrayList<HashMap<String, Object>> arrayList3 = new ArrayList<>();
                    for (Object obj : list) {
                        HashMap<String, Object> map = new HashMap<>();
                        int length = strArrSplit.length;
                        String str = null;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                break;
                            }
                            String strTrim = strArrSplit[i11].trim();
                            if (C3313l.m6341a("0049fmfmffgm").equals(strTrim)) {
                                str = (String) ReflectHelper.getInstanceField(obj, strTrim, null);
                                if (TextUtils.isEmpty(str)) {
                                    break;
                                }
                                map.put(strTrim, str);
                                i11++;
                            } else {
                                if (C3313l.m6341a("012dekeRggejRh^ejQjWejIgOgj").equals(strTrim)) {
                                    String str2 = (String) ReflectHelper.getInstanceField(obj, strTrim, null);
                                    if (str2 != null && str2.contains("[IBSS]")) {
                                        str = null;
                                        break;
                                    }
                                    map.put(strTrim, str2);
                                } else {
                                    map.put(strTrim, ReflectHelper.getInstanceField(obj, strTrim, null));
                                }
                                i11++;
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
                                map.put(C3313l.m6341a("021HejgjiegiifigigidGd]hkgdgdhk9gDgj@k'el5fGed)gCek"), ReflectHelper.invokeInstanceMethod(obj, C3313l.m6341a("018KejgjiegiifigigegPd0hk.gBgjVk3el_fVedYgMek"), new Object[0]));
                            } catch (Throwable unused2) {
                            }
                            try {
                                if (C3479DH.SyncMtd.getOSVersionIntForFly() < 28) {
                                    List list2 = (List) ReflectHelper.getInstanceField(obj, C3313l.m6341a("009ef@ef-kEgfej9fg0gj"));
                                    String strM6341a = C3313l.m6341a("009efVef$kGgfej[fg^gj");
                                    if (list2 == null) {
                                        arrayList = null;
                                    } else {
                                        arrayList = new ArrayList(list2);
                                    }
                                    map.put(strM6341a, arrayList);
                                }
                            } catch (Throwable unused3) {
                            }
                            arrayList3.add(map);
                        }
                    }
                    return arrayList3;
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7936w(th2);
            }
        }
        return null;
    }

    /* renamed from: z */
    public boolean m7703z() {
        Object systemServiceSafe;
        if (!C3374e.m6797d() || !CSCenter.getInstance().isWifiDataEnable() || !C3479DH.SyncMtd.checkPermission(C3313l.m6341a("036efRedekelejedem1kgJekegejgjgjejelDfAemfeglgefhjehjeihgffhdffeifmgdgegdhj")) || (systemServiceSafe = C3479DH.SyncMtd.getSystemServiceSafe(C3313l.m6341a("004Tghejfgej"))) == null) {
            return false;
        }
        return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, C3313l.m6341a("009Pgj'je)ekHj_fmFdef"), Boolean.FALSE, new Object[0])).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m7651a() {
        boolean z11;
        String strM6935d = C3391r.m6935d();
        if (strM6935d == null || strM6935d.length() != 5) {
            z11 = false;
        } else {
            if (strM6935d.charAt(3) != '1') {
                if (strM6935d.charAt(4) == '1') {
                }
            }
            z11 = true;
        }
        return z11;
    }

    /* renamed from: b */
    public String m7676b(String str) {
        Object objMo7510a;
        Signature[] signatureArrM7900b;
        try {
            if (str.equals(C3479DH.SyncMtd.getPackageName())) {
                objMo7510a = C3449c.m7704a(this.f5649a).m7709d().mo7554b(false, 0, str, 64);
            } else {
                objMo7510a = C3449c.m7704a(this.f5649a).m7709d().mo7510a(false, 0, str, 64);
            }
            if (objMo7510a == null || (signatureArrM7900b = C3463c.m7900b(objMo7510a, str)) == null || signatureArrM7900b.length <= 0) {
                return null;
            }
            return Data.MD5(signatureArrM7900b[0].toByteArray());
        } catch (Exception e11) {
            FlyLog.getInstance().m7936w(e11);
            return null;
        }
    }

    /* renamed from: a */
    public String m7645a(String str) {
        return C3451e.m7745a(this.f5649a).m7748a(str);
    }

    /* renamed from: a */
    public String m7646a(boolean z11) {
        return NtFetcher.getInstance(this.f5649a).getNtType(z11);
    }

    /* renamed from: a */
    public String m7644a(int i11) {
        long jCurrentTimeMillis = System.currentTimeMillis() ^ SystemClock.elapsedRealtime();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(jCurrentTimeMillis);
        SecureRandom secureRandom = new SecureRandom();
        for (int i12 = 0; i12 < i11; i12++) {
            if (C3313l.m6341a("004dieLek").equalsIgnoreCase(C3313l.m6341a(secureRandom.nextInt(2) % 2 == 0 ? "004die7ek" : "003f>eheg"))) {
                stringBuffer.insert(i12 + 1, (char) (secureRandom.nextInt(26) + 97));
            } else {
                stringBuffer.insert(stringBuffer.length(), secureRandom.nextInt(10));
            }
        }
        return stringBuffer.toString().substring(0, 40);
    }

    /* renamed from: d */
    public boolean m7681d(String str) throws Throwable {
        int iCheckPermission;
        if (C3479DH.SyncMtd.getOSVersionIntForFly() >= 23) {
            ReflectHelper.importClassNoThrow(C3313l.m6341a("023ef0edekelejedem6dXel8fjgfjBemfeelRfjgTfjYj"), null);
            iCheckPermission = -1;
            Integer num = (Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f5649a, C3313l.m6341a("019digd?fifm^gh1fghm5g5ekegejgjgjejel*f"), -1, str);
            if (num != null) {
                iCheckPermission = num.intValue();
            }
        } else {
            iCheckPermission = this.f5649a.getPackageManager().checkPermission(str, m7692n());
        }
        return iCheckPermission == 0;
    }

    /* renamed from: b */
    public String m7677b(boolean z11) {
        String strM7609ay = m7609ay();
        if (!z11 && (TextUtils.isEmpty(strM7609ay) || strM7609ay.length() < 40)) {
            strM7609ay = m7608ax();
        }
        if (!TextUtils.isEmpty(strM7609ay) && strM7609ay.length() >= 40 && m7614f(strM7609ay)) {
            return strM7609ay.trim();
        }
        String strM7602aA = m7602aA();
        if (!TextUtils.isEmpty(strM7602aA) && strM7602aA.length() >= 40 && m7614f(strM7602aA)) {
            return strM7602aA.trim();
        }
        String strM7644a = m7644a(40);
        if (TextUtils.isEmpty(strM7644a)) {
            return strM7644a;
        }
        String strTrim = strM7644a.trim();
        m7615g(strTrim);
        return strTrim;
    }

    /* renamed from: a */
    private HashMap<String, Object> m7598a(File file) {
        return m7600a(C3449c.m7704a(this.f5649a).m7709d().mo7583n(), ResHelper.readFromFileNoCompress(file));
    }

    /* renamed from: a */
    private HashMap<String, Object> m7600a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return new HashMap<>();
        }
    }

    /* renamed from: b */
    private void m7613b(HashMap<String, String> map) {
        if (map != null) {
            ResHelper.saveObjectToFile(ResHelper.getDataCacheFile(this.f5649a, C3313l.m6341a("004-em6efQgj")).getAbsolutePath(), map);
        }
    }

    /* renamed from: b */
    private ArrayList<HashMap<String, String>> m7612b(int i11) {
        Set<String> setM7883a;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        try {
            if (i11 == 1) {
                setM7883a = C3456j.m7883a(this.f5649a, 1);
            } else if (i11 == 2) {
                setM7883a = m7605aD();
            } else if (i11 == 3) {
                setM7883a = m7604aC();
            } else if (i11 != 4) {
                setM7883a = i11 != 5 ? null : m7606aE();
            } else {
                setM7883a = C3456j.m7883a(this.f5649a, 4);
            }
            if (setM7883a != null && !setM7883a.isEmpty()) {
                arrayList = m7597a(setM7883a);
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
        }
        FlyLog.getInstance().m7919d("DH PD: ap " + arrayList.size() + " tpe " + i11, new Object[0]);
        return arrayList;
    }

    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m7647a(ArrayList<HashMap<String, String>> arrayList, int i11) {
        try {
            FlyLog.getInstance().m7919d("DH PD: fabt " + i11, new Object[0]);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList<HashMap<String, String>> arrayList2 = new ArrayList<>();
            Iterator<HashMap<String, String>> it = arrayList.iterator();
            while (it.hasNext()) {
                HashMap<String, String> next = it.next();
                boolean zEquals = TextUtils.equals("1", next.get(C3313l.m6341a("0053ejgjgjfdgj")));
                if (i11 != 1 || !zEquals) {
                    if (i11 != 2 || zEquals) {
                        HashMap<String, String> map = new HashMap<>(next);
                        map.remove(C3313l.m6341a("005^ejgjgjfdgj"));
                        arrayList2.add(map);
                    }
                }
            }
            return arrayList2;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
            return null;
        }
    }

    /* renamed from: a */
    private ArrayList<HashMap<String, String>> m7597a(Set<String> set) {
        if (C3374e.m6795b() && set != null && !set.isEmpty()) {
            HashMap<String, Object> map = new HashMap<>();
            for (String str : set) {
                map.put(str, C3449c.m7704a(this.f5649a).m7709d().mo7554b(true, 0, str, 0));
            }
            if (!map.isEmpty()) {
                return m7648a(map);
            }
        }
        return new ArrayList<>();
    }

    /* renamed from: b */
    private int m7611b(Context context) {
        String strM7641X = m7641X();
        if (TextUtils.isEmpty(strM7641X)) {
            return -1;
        }
        return strM7641X.equals(C3463c.m7908f(C3449c.m7704a(context).m7709d().mo7508a(m7692n(), 0), m7692n())) ? 1 : 0;
    }

    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m7648a(HashMap<String, Object> map) {
        String string;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        if (C3374e.m6795b()) {
            try {
                PackageManager packageManager = this.f5649a.getPackageManager();
                HashMap<String, String> mapM7603aB = m7603aB();
                if (map != null && !map.isEmpty()) {
                    boolean z11 = false;
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            HashMap<String, String> map2 = new HashMap<>();
                            ApplicationInfo applicationInfoM7896a = C3463c.m7896a(value, key);
                            if (applicationInfoM7896a != null) {
                                if (m7601a(applicationInfoM7896a)) {
                                    map2.put(C3313l.m6341a("005Sejgjgjfdgj"), "1");
                                } else {
                                    map2.put(C3313l.m6341a("005*ejgjgjfdgj"), "0");
                                }
                                map2.put(C3313l.m6341a("003k=fifk"), key);
                                CharSequence text = null;
                                if (mapM7603aB != null) {
                                    string = mapM7603aB.get(Data.MD5(key));
                                } else {
                                    mapM7603aB = new HashMap<>();
                                    string = null;
                                }
                                if (TextUtils.isEmpty(string)) {
                                    try {
                                        try {
                                            text = C3463c.m7910g(applicationInfoM7896a, key);
                                        } catch (Throwable unused) {
                                        }
                                    } catch (Throwable unused2) {
                                        int iM7901c = C3463c.m7901c(applicationInfoM7896a, key);
                                        if (iM7901c > 0) {
                                            text = packageManager.getText(key, iM7901c, applicationInfoM7896a);
                                        }
                                    }
                                    string = text == null ? key : text.toString();
                                    mapM7603aB.put(Data.MD5(key), string);
                                    z11 = true;
                                }
                                map2.put(C3313l.m6341a("004fe3eg.g"), string);
                                map2.put(C3313l.m6341a("007!ee9g]ekgjejelDf"), C3463c.m7902c(value, key));
                                map2.put(C3313l.m6341a("006gfe%gg3hg"), C3463c.m7906e(applicationInfoM7896a, key) ? "1" : "0");
                                map2.put(C3313l.m6341a("016_fgejekgjOjBff8f^gj;jehhBgdejeg;g"), String.valueOf(C3463c.m7903d(value, key)));
                                map2.put(C3313l.m6341a("014heEgjAjXfl0kIed'ejg_gdejegQg"), String.valueOf(C3463c.m7905e(value, key)));
                                arrayList.add(map2);
                            }
                        }
                    }
                    if (z11) {
                        m7613b(mapM7603aB);
                    }
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().m7920d(th2);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private boolean m7601a(ApplicationInfo applicationInfo) {
        int i11 = applicationInfo.flags;
        return ((i11 & 1) == 1) || ((i11 & 128) != 0);
    }

    /* renamed from: a */
    public List m7649a(int i11, int i12, boolean z11, boolean z12) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return C3520e.m8241a().m8261a(this.f5649a, i11, i12, z11, z12);
        }
        FlyLog.getInstance().m7919d("glctn can not be called from Main Thread", new Object[0]);
        return null;
    }

    /* renamed from: a */
    public void m7650a(final BlockingQueue<Boolean> blockingQueue) {
        if (C3374e.m6797d() && CSCenter.getInstance().isWifiDataEnable()) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: cn.fly.tools.b.b.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        C3391r.m6919a(this);
                        if (C3313l.m6341a("029efLedekelejedemUfgj-emghejfgejemfmfegefheihkhjfmflgfgdfm").equals(intent.getAction())) {
                            blockingQueue.put(Boolean.TRUE);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7920d(th2);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(C3313l.m6341a("029ef,edekelejedem6fgj^emghejfgejemfmfegefheihkhjfmflgfgdfm"));
            C3391r.m6913a(broadcastReceiver, intentFilter);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HashMap<String, Object> m7599a(Object obj) {
        String str;
        String strM8227v;
        String strM8228w;
        int iM8223r;
        int iM8225t;
        String strValueOf;
        long j11;
        int i11;
        int i12;
        int i13;
        int iM8230y;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str2;
        String str3;
        int iM8215j;
        int iM8217l;
        String str4;
        int oSVersionIntForFly = C3479DH.SyncMtd.getOSVersionIntForFly();
        Object objM8212g = C3516a.a.m8212g(obj);
        HashMap<String, Object> map = new HashMap<>();
        if (C3516a.a.m8207b(obj)) {
            strValueOf = String.valueOf(C3516a.a.m8213h(objM8212g));
            int iM8214i = C3516a.a.m8214i(objM8212g);
            if (iM8214i < 10) {
                str4 = "0" + iM8214i;
            } else {
                str4 = "" + iM8214i;
            }
            iM8215j = C3516a.a.m8215j(objM8212g);
            long jM8216k = C3516a.a.m8216k(objM8212g);
            iM8217l = C3516a.a.m8217l(objM8212g);
            str = str4;
            j11 = jM8216k;
            iM8230y = -1;
            i14 = -1;
            i15 = -1;
            i16 = -1;
            i12 = -1;
            i17 = 1;
        } else {
            str = null;
            if (C3516a.a.m8208c(obj)) {
                int iM8218m = C3516a.a.m8218m(objM8212g);
                int iM8219n = C3516a.a.m8219n(objM8212g);
                int iM8220o = C3516a.a.m8220o(objM8212g);
                int iM8221p = C3516a.a.m8221p(objM8212g);
                long jM8222q = C3516a.a.m8222q(objM8212g);
                i13 = iM8218m;
                i16 = iM8221p;
                strValueOf = null;
                j11 = jM8222q;
                i11 = -1;
                i12 = -1;
                i17 = 2;
                i14 = iM8219n;
                i15 = iM8220o;
                iM8230y = -1;
            } else if (C3516a.a.m8209d(obj)) {
                strValueOf = String.valueOf(C3516a.a.m8213h(objM8212g));
                int iM8214i2 = C3516a.a.m8214i(objM8212g);
                if (iM8214i2 < 10) {
                    str3 = "0" + iM8214i2;
                } else {
                    str3 = "" + iM8214i2;
                }
                iM8215j = C3516a.a.m8215j(objM8212g);
                long jM8216k2 = C3516a.a.m8216k(objM8212g);
                iM8217l = C3516a.a.m8217l(objM8212g);
                str = str3;
                j11 = jM8216k2;
                iM8230y = -1;
                i14 = -1;
                i15 = -1;
                i16 = -1;
                i12 = -1;
                i17 = 3;
            } else {
                if (C3516a.a.m8210e(obj)) {
                    String strValueOf2 = String.valueOf(C3516a.a.m8213h(objM8212g));
                    int iM8214i3 = C3516a.a.m8214i(objM8212g);
                    if (iM8214i3 < 10) {
                        str2 = "0" + iM8214i3;
                    } else {
                        str2 = "" + iM8214i3;
                    }
                    int iM8223r2 = C3516a.a.m8223r(objM8212g);
                    long jM8224s = C3516a.a.m8224s(objM8212g);
                    int iM8225t2 = C3516a.a.m8225t(objM8212g);
                    iM8230y = oSVersionIntForFly >= 24 ? C3516a.a.m8226u(objM8212g) : -1;
                    strValueOf = strValueOf2;
                    i12 = iM8225t2;
                    j11 = jM8224s;
                    i13 = -1;
                    i15 = -1;
                    i16 = -1;
                    i17 = 4;
                    str = str2;
                    i11 = iM8223r2;
                    i18 = -1;
                    i14 = -1;
                } else {
                    long jM8229x = -1;
                    if (C3516a.a.m8211f(obj)) {
                        try {
                            strM8227v = C3516a.a.m8227v(objM8212g);
                            try {
                                strM8228w = C3516a.a.m8228w(objM8212g);
                                try {
                                    iM8223r = C3516a.a.m8223r(objM8212g);
                                    try {
                                        jM8229x = C3516a.a.m8229x(objM8212g);
                                        iM8225t = C3516a.a.m8225t(objM8212g);
                                        try {
                                            iM8230y = C3516a.a.m8230y(objM8212g);
                                            strValueOf = strM8227v;
                                            j11 = jM8229x;
                                            i11 = iM8223r;
                                            i12 = iM8225t;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            i16 = -1;
                                            i17 = 5;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            FlyLog.getInstance().m7920d(th);
                                            strValueOf = strM8227v;
                                            j11 = jM8229x;
                                            i11 = iM8223r;
                                            i12 = iM8225t;
                                            i13 = -1;
                                            iM8230y = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            i16 = -1;
                                            i17 = -1;
                                            str = strM8228w;
                                            i18 = -1;
                                            if (C3479DH.SyncMtd.getOSVersionIntForFly() < 30) {
                                            }
                                            map.put(C3313l.m6341a("003hed"), Integer.valueOf(i11));
                                            map.put(C3313l.m6341a("004dghh"), Long.valueOf(j11));
                                            map.put(C3313l.m6341a("003k:gjPd"), Integer.valueOf(i18));
                                            map.put(C3313l.m6341a("003^gjejed"), Integer.valueOf(i13));
                                            map.put(C3313l.m6341a("003f6ejed"), Integer.valueOf(i14));
                                            map.put(C3313l.m6341a("003hej"), Integer.valueOf(i15));
                                            map.put(C3313l.m6341a("003hUel?f"), Integer.valueOf(i16));
                                            map.put("mcc", strValueOf);
                                            map.put(DispatchConstants.MNC, str);
                                            map.put(C3313l.m6341a("004jDfdNkg"), Integer.valueOf(i17));
                                            map.put("pci", Integer.valueOf(i12));
                                            map.put("xarfcn", Integer.valueOf(iM8230y));
                                            map.put("dbm", Integer.valueOf(iM8205A));
                                            return map;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        iM8225t = -1;
                                        FlyLog.getInstance().m7920d(th);
                                        strValueOf = strM8227v;
                                        j11 = jM8229x;
                                        i11 = iM8223r;
                                        i12 = iM8225t;
                                        i13 = -1;
                                        iM8230y = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        i16 = -1;
                                        i17 = -1;
                                        str = strM8228w;
                                        i18 = -1;
                                        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 30) {
                                        }
                                        map.put(C3313l.m6341a("003hed"), Integer.valueOf(i11));
                                        map.put(C3313l.m6341a("004dghh"), Long.valueOf(j11));
                                        map.put(C3313l.m6341a("003k:gjPd"), Integer.valueOf(i18));
                                        map.put(C3313l.m6341a("003^gjejed"), Integer.valueOf(i13));
                                        map.put(C3313l.m6341a("003f6ejed"), Integer.valueOf(i14));
                                        map.put(C3313l.m6341a("003hej"), Integer.valueOf(i15));
                                        map.put(C3313l.m6341a("003hUel?f"), Integer.valueOf(i16));
                                        map.put("mcc", strValueOf);
                                        map.put(DispatchConstants.MNC, str);
                                        map.put(C3313l.m6341a("004jDfdNkg"), Integer.valueOf(i17));
                                        map.put("pci", Integer.valueOf(i12));
                                        map.put("xarfcn", Integer.valueOf(iM8230y));
                                        map.put("dbm", Integer.valueOf(iM8205A));
                                        return map;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    iM8223r = -1;
                                    iM8225t = -1;
                                    FlyLog.getInstance().m7920d(th);
                                    strValueOf = strM8227v;
                                    j11 = jM8229x;
                                    i11 = iM8223r;
                                    i12 = iM8225t;
                                    i13 = -1;
                                    iM8230y = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i16 = -1;
                                    i17 = -1;
                                    str = strM8228w;
                                    i18 = -1;
                                    if (C3479DH.SyncMtd.getOSVersionIntForFly() < 30) {
                                    }
                                    map.put(C3313l.m6341a("003hed"), Integer.valueOf(i11));
                                    map.put(C3313l.m6341a("004dghh"), Long.valueOf(j11));
                                    map.put(C3313l.m6341a("003k:gjPd"), Integer.valueOf(i18));
                                    map.put(C3313l.m6341a("003^gjejed"), Integer.valueOf(i13));
                                    map.put(C3313l.m6341a("003f6ejed"), Integer.valueOf(i14));
                                    map.put(C3313l.m6341a("003hej"), Integer.valueOf(i15));
                                    map.put(C3313l.m6341a("003hUel?f"), Integer.valueOf(i16));
                                    map.put("mcc", strValueOf);
                                    map.put(DispatchConstants.MNC, str);
                                    map.put(C3313l.m6341a("004jDfdNkg"), Integer.valueOf(i17));
                                    map.put("pci", Integer.valueOf(i12));
                                    map.put("xarfcn", Integer.valueOf(iM8230y));
                                    map.put("dbm", Integer.valueOf(iM8205A));
                                    return map;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                strM8228w = null;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            strM8227v = null;
                            strM8228w = null;
                        }
                        str = strM8228w;
                    } else {
                        j11 = -1;
                        strValueOf = null;
                        i13 = -1;
                        iM8230y = -1;
                        i18 = -1;
                        i14 = -1;
                        i11 = -1;
                        i15 = -1;
                        i16 = -1;
                        i12 = -1;
                        i17 = -1;
                    }
                }
                int iM8205A = C3479DH.SyncMtd.getOSVersionIntForFly() < 30 ? C3516a.a.m8205A(C3516a.a.m8231z(obj)) : -1;
                map.put(C3313l.m6341a("003hed"), Integer.valueOf(i11));
                map.put(C3313l.m6341a("004dghh"), Long.valueOf(j11));
                map.put(C3313l.m6341a("003k:gjPd"), Integer.valueOf(i18));
                map.put(C3313l.m6341a("003^gjejed"), Integer.valueOf(i13));
                map.put(C3313l.m6341a("003f6ejed"), Integer.valueOf(i14));
                map.put(C3313l.m6341a("003hej"), Integer.valueOf(i15));
                map.put(C3313l.m6341a("003hUel?f"), Integer.valueOf(i16));
                map.put("mcc", strValueOf);
                map.put(DispatchConstants.MNC, str);
                map.put(C3313l.m6341a("004jDfdNkg"), Integer.valueOf(i17));
                map.put("pci", Integer.valueOf(i12));
                map.put("xarfcn", Integer.valueOf(iM8230y));
                map.put("dbm", Integer.valueOf(iM8205A));
                return map;
            }
            i18 = -1;
            if (C3479DH.SyncMtd.getOSVersionIntForFly() < 30) {
            }
            map.put(C3313l.m6341a("003hed"), Integer.valueOf(i11));
            map.put(C3313l.m6341a("004dghh"), Long.valueOf(j11));
            map.put(C3313l.m6341a("003k:gjPd"), Integer.valueOf(i18));
            map.put(C3313l.m6341a("003^gjejed"), Integer.valueOf(i13));
            map.put(C3313l.m6341a("003f6ejed"), Integer.valueOf(i14));
            map.put(C3313l.m6341a("003hej"), Integer.valueOf(i15));
            map.put(C3313l.m6341a("003hUel?f"), Integer.valueOf(i16));
            map.put("mcc", strValueOf);
            map.put(DispatchConstants.MNC, str);
            map.put(C3313l.m6341a("004jDfdNkg"), Integer.valueOf(i17));
            map.put("pci", Integer.valueOf(i12));
            map.put("xarfcn", Integer.valueOf(iM8230y));
            map.put("dbm", Integer.valueOf(iM8205A));
            return map;
        }
        i11 = iM8215j;
        i18 = iM8217l;
        i13 = -1;
        if (C3479DH.SyncMtd.getOSVersionIntForFly() < 30) {
        }
        map.put(C3313l.m6341a("003hed"), Integer.valueOf(i11));
        map.put(C3313l.m6341a("004dghh"), Long.valueOf(j11));
        map.put(C3313l.m6341a("003k:gjPd"), Integer.valueOf(i18));
        map.put(C3313l.m6341a("003^gjejed"), Integer.valueOf(i13));
        map.put(C3313l.m6341a("003f6ejed"), Integer.valueOf(i14));
        map.put(C3313l.m6341a("003hej"), Integer.valueOf(i15));
        map.put(C3313l.m6341a("003hUel?f"), Integer.valueOf(i16));
        map.put("mcc", strValueOf);
        map.put(DispatchConstants.MNC, str);
        map.put(C3313l.m6341a("004jDfdNkg"), Integer.valueOf(i17));
        map.put("pci", Integer.valueOf(i12));
        map.put("xarfcn", Integer.valueOf(iM8230y));
        map.put("dbm", Integer.valueOf(iM8205A));
        return map;
    }
}
