package com.chaoxing.mobile.chat.util;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.manager.C8719g2;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26108n;
import de.C32522f;
import ie.C33960f;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import mm.C37784b;
import p010a9.C0112b;
import p740le.C37446k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10016g0 {

    /* renamed from: a */
    public static final String f33501a = "g0";

    /* JADX WARN: Removed duplicated region for block: B:72:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m38230a(String crashLogCatPath) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        if (TextUtils.isEmpty(crashLogCatPath)) {
            return false;
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat"}).getInputStream()));
            try {
                File file = new File(crashLogCatPath);
                File parentFile = file.getParentFile();
                if (!parentFile.exists() || !parentFile.isDirectory()) {
                    parentFile.mkdirs();
                }
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file, true));
                try {
                    String str = new SimpleDateFormat("MM-dd HH:mm:ss").format(new Date());
                    byte[] bytes = "\n".getBytes("UTF-8");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    bufferedOutputStream2.write(m38232c().getBytes(StandardCharsets.UTF_8));
                    try {
                        do {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                bufferedOutputStream2.write(line.getBytes("UTF-8"));
                                bufferedOutputStream2.write(bytes);
                                if (!line.contains(str)) {
                                }
                            }
                            break;
                        } while (Math.abs(SystemClock.elapsedRealtime() - jElapsedRealtime) <= 30000);
                        break;
                        bufferedReader2.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                    return true;
                } catch (Exception e13) {
                    bufferedOutputStream = bufferedOutputStream2;
                    e = e13;
                    bufferedReader = bufferedReader2;
                    try {
                        C6335d.m22919d().mo22908e(f33501a, "catch logcat error！", e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (bufferedOutputStream != null) {
                            throw th;
                        }
                        try {
                            bufferedOutputStream.close();
                            throw th;
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    bufferedOutputStream = bufferedOutputStream2;
                    th = th3;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                    }
                    if (bufferedOutputStream != null) {
                    }
                }
            } catch (Exception e18) {
                e = e18;
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream = null;
            }
        } catch (Exception e19) {
            e = e19;
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedOutputStream = null;
        }
    }

    /* renamed from: b */
    public static boolean m38231b(String crashLogCatPath) {
        if (TextUtils.isEmpty(crashLogCatPath)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("rm -r " + crashLogCatPath);
        C6335d.m22919d().mo22935D("catchLogcatLogWithShell commnand = logcat -d -v time -f ");
        arrayList.add("logcat -d -v time -f " + crashLogCatPath);
        if (C10018h0.m38237d(arrayList, false).f33506a != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static String m38232c() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (accountM97969F == null) {
            accountM97969F = new Account();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("--------------------------------logcat header--------------------------------");
        stringBuffer.append("\n");
        stringBuffer.append("logcat header 记录时间：" + new SimpleDateFormat("yyyyMMdd HH:mm:ss").format(new Date()));
        stringBuffer.append("\n");
        stringBuffer.append("logcat header 用户信息：puid = " + accountM97969F.getPuid() + "; uid = " + accountM97969F.getUid());
        stringBuffer.append("\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("logcat header UserAgent：");
        sb2.append(m38233d());
        stringBuffer.append(sb2.toString());
        stringBuffer.append("\n");
        stringBuffer.append("--------------------------------logcat header--------------------------------");
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public static String m38233d() throws PackageManager.NameNotFoundException {
        String str;
        Application applicationM30979m = C8104e.m30969l().m30979m();
        try {
            PackageInfo packageInfo = applicationM30979m.getPackageManager().getPackageInfo(applicationM30979m.getPackageName(), 0);
            String string = C37446k.m153820g(applicationM30979m).toString();
            if (C33960f.m137127c(string)) {
                string = C32522f.m132397d();
            }
            String str2 = Build.MODEL;
            String str3 = "Language/" + string;
            String str4 = "" + packageInfo.packageName;
            String str5 = "" + C26108n.f100227a;
            String str6 = "" + packageInfo.versionName;
            String str7 = "" + packageInfo.versionCode;
            String str8 = "" + C0112b.m566g();
            if (!C0112b.m563d() && !C0112b.m561b()) {
                str = "@Kalimdor";
            } else {
                str = "@Azeroth";
            }
            return String.format(" (device:%s) %s %s/%s_%s_%s_android_phone_%s_%s (%s)_%s", str2, str3, str4, C8719g2.f28830l, str5, str6, str7, str8, str, "" + C37784b.m155438d());
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }
}
