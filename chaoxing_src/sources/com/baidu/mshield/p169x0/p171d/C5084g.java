package com.baidu.mshield.p169x0.p171d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.p180l.C5102c;
import com.baidu.sec.privacy.p200f.C5333c;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5084g {

    /* renamed from: a */
    public static String f14400a = "";

    /* renamed from: b */
    public static String m15629b(Context context) {
        if (TextUtils.isEmpty(f14400a)) {
            f14400a = new C5084g().m15639f(context);
        }
        return f14400a;
    }

    /* renamed from: a */
    public String m15630a(Context context) {
        String strM15627a = C5082e.m15627a(context);
        if (TextUtils.isEmpty("") && TextUtils.isEmpty(strM15627a)) {
            return "1|" + C5048e.m15340a(UUID.randomUUID().toString());
        }
        return "0|" + C5048e.m15340a("" + strM15627a);
    }

    /* renamed from: c */
    public String m15635c(Context context) {
        try {
            C5102c c5102c = new C5102c(context);
            String strM15748c = c5102c.m15748c();
            if (!TextUtils.isEmpty(strM15748c)) {
                return strM15748c;
            }
            String strM15746b = c5102c.m15746b();
            if (TextUtils.isEmpty(strM15746b)) {
                return "";
            }
            c5102c.m15747b(strM15746b);
            return strM15746b;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    /* renamed from: d */
    public String m15637d(Context context) {
        try {
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        if (!m15632a(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            return "";
        }
        if (!C5333c.m16875d(context)) {
            C5036a.m15289a("getNewUidBySdCard isCanRequestNetBackground=false");
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        sb2.append(str);
        sb2.append(".zp");
        sb2.append(str);
        sb2.append(".icosc");
        File fileM15310a = C5041a.m15310a(context, sb2.toString());
        if (fileM15310a.exists()) {
            return m15631a(fileM15310a);
        }
        return "";
    }

    /* renamed from: e */
    public String m15638e(Context context) {
        try {
            return m15634b(context, "com.q.zi.i");
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m15639f(Context context) {
        boolean z11;
        boolean z12;
        String strM15635c = m15635c(context);
        boolean z13 = false;
        if (TextUtils.isEmpty(strM15635c)) {
            strM15635c = m15638e(context);
            z12 = true;
            if (TextUtils.isEmpty(strM15635c)) {
                strM15635c = m15637d(context);
                if (TextUtils.isEmpty(strM15635c)) {
                    strM15635c = m15630a(context);
                    z11 = true;
                } else {
                    z11 = false;
                }
                z13 = true;
                if (!z13 || TextUtils.isEmpty(m15635c(context))) {
                    new C5102c(context).m15745a(strM15635c);
                }
                if (!z12 || TextUtils.isEmpty(m15638e(context))) {
                    m15633a(context, "com.q.zi.i", strM15635c);
                }
                if (m15632a(context, "android.permission.WRITE_EXTERNAL_STORAGE") && (z11 || TextUtils.isEmpty(m15637d(context)))) {
                    m15636c(context, strM15635c);
                }
                return strM15635c;
            }
            z11 = false;
            z13 = true;
        } else {
            z11 = false;
        }
        z12 = false;
        if (!z13) {
            new C5102c(context).m15745a(strM15635c);
        }
        if (!z12) {
            m15633a(context, "com.q.zi.i", strM15635c);
        }
        if (m15632a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            m15636c(context, strM15635c);
        }
        return strM15635c;
    }

    /* renamed from: a */
    public final String m15631a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
        } catch (Throwable th2) {
            th = th2;
            fileReader = null;
        }
        try {
            char[] cArr = new char[8192];
            CharArrayWriter charArrayWriter = new CharArrayWriter();
            while (true) {
                int i11 = fileReader.read(cArr);
                if (i11 > 0) {
                    charArrayWriter.write(cArr, 0, i11);
                } else {
                    String string = charArrayWriter.toString();
                    try {
                        fileReader.close();
                        return string;
                    } catch (Throwable th3) {
                        C5081d.m15594a(th3);
                        return string;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            try {
                C5081d.m15594a(th);
                return null;
            } finally {
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Throwable th5) {
                        C5081d.m15594a(th5);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final String m15634b(Context context, String str) {
        try {
            return C5041a.m15320d(context, str);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return null;
        }
    }

    /* renamed from: c */
    public final void m15636c(Context context, String str) {
        Throwable th2;
        FileWriter fileWriter;
        try {
            try {
                if (Build.VERSION.SDK_INT > 28) {
                    return;
                }
                if (!C5041a.m15321d(context)) {
                    C5036a.m15289a("tryPutExternalStorageValue isCanRequestNetBackground=false");
                    return;
                }
                File fileM15310a = C5041a.m15310a(context, Environment.getExternalStorageDirectory() + File.separator + ".zp");
                File file = new File(fileM15310a, ".icosc");
                if (fileM15310a.exists()) {
                    if (!fileM15310a.isDirectory()) {
                        fileM15310a.delete();
                        fileM15310a.mkdirs();
                    }
                } else {
                    fileM15310a.mkdirs();
                }
                fileWriter = new FileWriter(file, false);
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    fileWriter.close();
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        C5081d.m15594a(th2);
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th4) {
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (Throwable th5) {
                                C5081d.m15594a(th5);
                            }
                        }
                        throw th4;
                    }
                }
            } catch (Throwable th6) {
                C5081d.m15594a(th6);
            }
        } catch (Throwable th7) {
            th2 = th7;
            fileWriter = null;
        }
    }

    /* renamed from: a */
    public final boolean m15632a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return false;
        }
    }

    /* renamed from: a */
    public final boolean m15633a(Context context, String str, String str2) {
        try {
            C5041a.m15314a(context, str, str2);
            return true;
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
            return false;
        }
    }
}
