package nu;

import android.annotation.SuppressLint;
import android.os.Process;
import android.text.TextUtils;
import io.noties.markwon.image.C34306j;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nu.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38019a {

    /* renamed from: b */
    public static volatile C38019a f140421b;

    /* renamed from: c */
    public static final String[] f140422c = {"sh", "-c", "top -n 1"};

    /* renamed from: a */
    public final int f140423a = Process.myPid();

    /* renamed from: a */
    public static C38019a m156605a() {
        if (f140421b == null) {
            synchronized (C38019a.class) {
                try {
                    if (f140421b == null) {
                        f140421b = new C38019a();
                    }
                } finally {
                }
            }
        }
        return f140421b;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float m156606b() throws Throwable {
        Process processExec;
        BufferedReader bufferedReader;
        IOException e11;
        float f11 = -1.0f;
        BufferedReader bufferedReader2 = null;
        try {
            processExec = Runtime.getRuntime().exec(f140422c);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                String strTrim = line.trim();
                                if (!TextUtils.isEmpty(strTrim) && strTrim.contains(String.valueOf(this.f140423a))) {
                                    String[] strArrSplit = strTrim.split(" ");
                                    ArrayList arrayList = new ArrayList();
                                    for (String str : strArrSplit) {
                                        if (!TextUtils.isEmpty(str)) {
                                            arrayList.add(str);
                                        }
                                    }
                                    if (arrayList.size() >= 11) {
                                        f11 = Float.parseFloat((String) arrayList.get(8)) / Runtime.getRuntime().availableProcessors();
                                    }
                                }
                            } else {
                                try {
                                    break;
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                        } catch (IOException e13) {
                            e11 = e13;
                            e11.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (processExec != null) {
                                processExec.destroy();
                            }
                            return f11;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        if (processExec != null) {
                            throw th;
                        }
                        processExec.destroy();
                        throw th;
                    }
                }
                bufferedReader.close();
            } catch (IOException e16) {
                bufferedReader = null;
                e11 = e16;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader2 != null) {
                }
                if (processExec != null) {
                }
            }
        } catch (IOException e17) {
            bufferedReader = null;
            e11 = e17;
            processExec = null;
        } catch (Throwable th4) {
            th = th4;
            processExec = null;
        }
        processExec.destroy();
        return f11;
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: c */
    public String m156607c() throws Throwable {
        float fM156606b = m156606b();
        if (fM156606b < 0.0f) {
            return "";
        }
        return String.format("%.1f", Float.valueOf(fM156606b)) + C34306j.f129810a;
    }
}
