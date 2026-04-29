package com.baidu.mshield.p136x0.p138d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p136x0.p147l.C4576c;
import com.baidu.sec.privacy.p167f.C4807c;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4558g {

    /* renamed from: a */
    public static String f12673a = "";

    /* renamed from: b */
    public static String m12348b(Context context) {
        if (TextUtils.isEmpty(f12673a)) {
            f12673a = new C4558g().m12358f(context);
        }
        return f12673a;
    }

    /* renamed from: a */
    public String m12349a(Context context) {
        String strM12346a = C4556e.m12346a(context);
        if (TextUtils.isEmpty("") && TextUtils.isEmpty(strM12346a)) {
            return "1|" + C4522e.m12059a(UUID.randomUUID().toString());
        }
        return "0|" + C4522e.m12059a("" + strM12346a);
    }

    /* renamed from: c */
    public String m12354c(Context context) {
        try {
            C4576c c4576c = new C4576c(context);
            String strM12467c = c4576c.m12467c();
            if (!TextUtils.isEmpty(strM12467c)) {
                return strM12467c;
            }
            String strM12465b = c4576c.m12465b();
            if (TextUtils.isEmpty(strM12465b)) {
                return "";
            }
            c4576c.m12466b(strM12465b);
            return strM12465b;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    /* renamed from: d */
    public String m12356d(Context context) {
        try {
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        if (!m12351a(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            return "";
        }
        if (!C4807c.m13594d(context)) {
            C4510a.m12008a("getNewUidBySdCard isCanRequestNetBackground=false");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        sb.append(str);
        sb.append(".zp");
        sb.append(str);
        sb.append(".icosc");
        File fileM12029a = C4515a.m12029a(context, sb.toString());
        if (fileM12029a.exists()) {
            return m12350a(fileM12029a);
        }
        return "";
    }

    /* renamed from: e */
    public String m12357e(Context context) {
        try {
            return m12353b(context, "com.q.zi.i");
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m12358f(Context context) {
        boolean z9;
        boolean z10;
        String strM12354c = m12354c(context);
        boolean z11 = false;
        if (TextUtils.isEmpty(strM12354c)) {
            strM12354c = m12357e(context);
            z10 = true;
            if (TextUtils.isEmpty(strM12354c)) {
                strM12354c = m12356d(context);
                if (TextUtils.isEmpty(strM12354c)) {
                    strM12354c = m12349a(context);
                    z9 = true;
                } else {
                    z9 = false;
                }
                z11 = true;
                if (!z11 || TextUtils.isEmpty(m12354c(context))) {
                    new C4576c(context).m12464a(strM12354c);
                }
                if (!z10 || TextUtils.isEmpty(m12357e(context))) {
                    m12352a(context, "com.q.zi.i", strM12354c);
                }
                if (m12351a(context, "android.permission.WRITE_EXTERNAL_STORAGE") && (z9 || TextUtils.isEmpty(m12356d(context)))) {
                    m12355c(context, strM12354c);
                }
                return strM12354c;
            }
            z9 = false;
            z11 = true;
        } else {
            z9 = false;
        }
        z10 = false;
        if (!z11) {
            new C4576c(context).m12464a(strM12354c);
        }
        if (!z10) {
            m12352a(context, "com.q.zi.i", strM12354c);
        }
        if (m12351a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            m12355c(context, strM12354c);
        }
        return strM12354c;
    }

    /* renamed from: a */
    public final String m12350a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
        } catch (Throwable th) {
            th = th;
            fileReader = null;
        }
        try {
            char[] cArr = new char[8192];
            CharArrayWriter charArrayWriter = new CharArrayWriter();
            while (true) {
                int i9 = fileReader.read(cArr);
                if (i9 > 0) {
                    charArrayWriter.write(cArr, 0, i9);
                } else {
                    String string = charArrayWriter.toString();
                    try {
                        fileReader.close();
                        return string;
                    } catch (Throwable th2) {
                        C4555d.m12313a(th2);
                        return string;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                C4555d.m12313a(th);
                return null;
            } finally {
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Throwable th4) {
                        C4555d.m12313a(th4);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final String m12353b(Context context, String str) {
        try {
            return C4515a.m12039d(context, str);
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return null;
        }
    }

    /* renamed from: c */
    public final void m12355c(Context context, String str) {
        Throwable th;
        FileWriter fileWriter;
        try {
            try {
                if (Build.VERSION.SDK_INT > 28) {
                    return;
                }
                if (!C4515a.m12040d(context)) {
                    C4510a.m12008a("tryPutExternalStorageValue isCanRequestNetBackground=false");
                    return;
                }
                File fileM12029a = C4515a.m12029a(context, Environment.getExternalStorageDirectory() + File.separator + ".zp");
                File file = new File(fileM12029a, ".icosc");
                if (fileM12029a.exists()) {
                    if (!fileM12029a.isDirectory()) {
                        fileM12029a.delete();
                        fileM12029a.mkdirs();
                    }
                } else {
                    fileM12029a.mkdirs();
                }
                fileWriter = new FileWriter(file, false);
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C4555d.m12313a(th);
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th3) {
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (Throwable th4) {
                                C4555d.m12313a(th4);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                C4555d.m12313a(th5);
            }
        } catch (Throwable th6) {
            th = th6;
            fileWriter = null;
        }
    }

    /* renamed from: a */
    public final boolean m12351a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m12352a(Context context, String str, String str2) {
        try {
            C4515a.m12033a(context, str, str2);
            return true;
        } catch (Throwable th) {
            C4555d.m12313a(th);
            return false;
        }
    }
}
