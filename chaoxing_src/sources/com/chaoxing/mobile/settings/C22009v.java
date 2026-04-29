package com.chaoxing.mobile.settings;

import com.networkbench.agent.impl.NBSSpanMetricUnit;
import io.noties.markwon.image.C34306j;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.settings.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C22009v {

    /* renamed from: a */
    public static final String f81285a = "sh";

    /* renamed from: b */
    public static final String f81286b = "\n";

    /* renamed from: c */
    public static final String f81287c = "exit\n";

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ad, code lost:
    
        r8.printStackTrace();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x012b A[Catch: IOException -> 0x0122, TRY_LEAVE, TryCatch #15 {IOException -> 0x0122, blocks: (B:94:0x011e, B:98:0x0126, B:100:0x012b), top: B:113:0x011e }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00eb A[Catch: IOException -> 0x00e7, TryCatch #11 {IOException -> 0x00e7, blocks: (B:66:0x00e3, B:70:0x00eb, B:72:0x00f0), top: B:109:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f0 A[Catch: IOException -> 0x00e7, TRY_LEAVE, TryCatch #11 {IOException -> 0x00e7, blocks: (B:66:0x00e3, B:70:0x00eb, B:72:0x00f0), top: B:109:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9 A[PHI: r1 r2 r3 r4
  0x00f9: PHI (r1v5 java.io.DataOutputStream) = (r1v3 java.io.DataOutputStream), (r1v6 java.io.DataOutputStream) binds: [B:75:0x00f7, B:90:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x00f9: PHI (r2v8 ??) = (r2v6 ??), (r2v9 ??) binds: [B:75:0x00f7, B:90:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x00f9: PHI (r3v7 java.lang.Process) = (r3v5 java.lang.Process), (r3v8 java.lang.Process) binds: [B:75:0x00f7, B:90:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x00f9: PHI (r4v7 java.io.BufferedReader) = (r4v5 java.io.BufferedReader), (r4v8 java.io.BufferedReader) binds: [B:75:0x00f7, B:90:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010c A[Catch: IOException -> 0x0108, TryCatch #12 {IOException -> 0x0108, blocks: (B:81:0x0104, B:85:0x010c, B:87:0x0111), top: B:111:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111 A[Catch: IOException -> 0x0108, TRY_LEAVE, TryCatch #12 {IOException -> 0x0108, blocks: (B:81:0x0104, B:85:0x010c, B:87:0x0111), top: B:111:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126 A[Catch: IOException -> 0x0122, TryCatch #15 {IOException -> 0x0122, blocks: (B:94:0x011e, B:98:0x0126, B:100:0x012b), top: B:113:0x011e }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.BufferedReader] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> m87816b(String[] strArr) throws Throwable {
        BufferedReader bufferedReader;
        Process process;
        Process processExec;
        DataOutputStream dataOutputStream;
        Process process2;
        BufferedReader bufferedReader2;
        Process process3;
        BufferedReader bufferedReader3;
        ArrayList arrayList = new ArrayList();
        DataOutputStream dataOutputStream2 = null;
        if (strArr != null) {
            ?? length = strArr.length;
            try {
                if (length != 0) {
                    try {
                        processExec = Runtime.getRuntime().exec("sh");
                        try {
                            dataOutputStream = new DataOutputStream(processExec.getOutputStream());
                        } catch (IOException e11) {
                            e = e11;
                            bufferedReader = null;
                        } catch (Exception e12) {
                            e = e12;
                            bufferedReader = null;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader = null;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        length = 0;
                        process = null;
                        bufferedReader = null;
                    } catch (Exception e14) {
                        e = e14;
                        length = 0;
                        process = null;
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                        length = 0;
                        process = null;
                        bufferedReader = null;
                    }
                    try {
                        for (String str : strArr) {
                            if (str != null) {
                                dataOutputStream.write(str.getBytes());
                                dataOutputStream.writeBytes("\n");
                                dataOutputStream.flush();
                            }
                        }
                        dataOutputStream.writeBytes("exit\n");
                        dataOutputStream.flush();
                        processExec.waitFor();
                        BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(processExec.getErrorStream()));
                            while (true) {
                                try {
                                    String line = bufferedReader4.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    arrayList.add(line);
                                } catch (IOException e15) {
                                    process3 = processExec;
                                    bufferedReader3 = bufferedReader4;
                                    e = e15;
                                    dataOutputStream2 = dataOutputStream;
                                    process = process3;
                                    length = bufferedReader3;
                                    e.printStackTrace();
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e16) {
                                            e16.printStackTrace();
                                            if (process != null) {
                                            }
                                            return arrayList;
                                        }
                                    }
                                    if (length != 0) {
                                        length.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (process != null) {
                                    }
                                    return arrayList;
                                } catch (Exception e17) {
                                    process2 = processExec;
                                    bufferedReader2 = bufferedReader4;
                                    e = e17;
                                    dataOutputStream2 = dataOutputStream;
                                    process = process2;
                                    length = bufferedReader2;
                                    e.printStackTrace();
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e18) {
                                            e18.printStackTrace();
                                            if (process != null) {
                                                process.destroy();
                                            }
                                            return arrayList;
                                        }
                                    }
                                    if (length != 0) {
                                        length.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (process != null) {
                                    }
                                    return arrayList;
                                } catch (Throwable th4) {
                                    th = th4;
                                    dataOutputStream2 = dataOutputStream;
                                    process = processExec;
                                    length = bufferedReader4;
                                    th = th;
                                    if (dataOutputStream2 != null) {
                                        try {
                                            dataOutputStream2.close();
                                        } catch (IOException e19) {
                                            e19.printStackTrace();
                                            if (process == null) {
                                                throw th;
                                            }
                                            process.destroy();
                                            throw th;
                                        }
                                    }
                                    if (length != 0) {
                                        length.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (process == null) {
                                    }
                                }
                            }
                            do {
                            } while (bufferedReader.readLine() != null);
                            dataOutputStream.close();
                            bufferedReader4.close();
                            bufferedReader.close();
                            processExec.destroy();
                        } catch (IOException e21) {
                            process3 = processExec;
                            bufferedReader3 = bufferedReader4;
                            e = e21;
                            bufferedReader = null;
                        } catch (Exception e22) {
                            process2 = processExec;
                            bufferedReader2 = bufferedReader4;
                            e = e22;
                            bufferedReader = null;
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader = null;
                        }
                    } catch (IOException e23) {
                        e = e23;
                        bufferedReader = null;
                        dataOutputStream2 = dataOutputStream;
                        process = processExec;
                        length = bufferedReader;
                        e.printStackTrace();
                        if (dataOutputStream2 != null) {
                        }
                        if (length != 0) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (process != null) {
                        }
                        return arrayList;
                    } catch (Exception e24) {
                        e = e24;
                        bufferedReader = null;
                        dataOutputStream2 = dataOutputStream;
                        process = processExec;
                        length = bufferedReader;
                        e.printStackTrace();
                        if (dataOutputStream2 != null) {
                        }
                        if (length != 0) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (process != null) {
                        }
                        return arrayList;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = null;
                        dataOutputStream2 = dataOutputStream;
                        process = processExec;
                        length = bufferedReader;
                        if (dataOutputStream2 != null) {
                        }
                        if (length != 0) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (process == null) {
                        }
                    }
                    return arrayList;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static List<String> m87815a(String command) {
        return m87816b(new String[]{command});
    }

    /* renamed from: c */
    public static String m87817c(List<String> delayList) {
        if (delayList.isEmpty()) {
            return null;
        }
        double d11 = 0.0d;
        for (int i11 = 0; i11 < delayList.size(); i11++) {
            d11 += Double.parseDouble(delayList.get(i11));
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.000");
        if (d11 == 0.0d) {
            return "0ms";
        }
        return decimalFormat.format(d11 / delayList.size()) + NBSSpanMetricUnit.Millisecond;
    }

    /* renamed from: d */
    public static String m87818d(List<String> lostList) {
        if (lostList.isEmpty()) {
            return null;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < lostList.size(); i12++) {
            try {
                i11 += Integer.parseInt(lostList.get(i12));
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
        }
        return i11 + "";
    }

    /* renamed from: e */
    public static String m87819e(List<String> results) {
        if (!results.isEmpty() && results.size() > 1) {
            String str = results.get(results.size() - 1);
            if (str.contains("avg")) {
                return str.split("/")[4];
            }
        }
        return null;
    }

    /* renamed from: f */
    public static String m87820f(List<String> results) {
        if (!results.isEmpty() && results.size() > 2) {
            if (results.get(results.size() - 2).contains("packet loss")) {
                try {
                    return String.valueOf(new BigDecimal((Float.parseFloat(r6.substring(r6.indexOf("received") + 10, r6.indexOf(C34306j.f129810a))) / 100.0d) * 1.0d).setScale(0, 4));
                } catch (NumberFormatException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public static String m87821g(List<String> results) {
        if (results.isEmpty()) {
            return null;
        }
        String str = results.get(0);
        if (str.contains("PING")) {
            Matcher matcher = Pattern.compile("((http|ftp|https)://)?(([a-zA-Z0-9\\._-]+\\.[a-zA-Z]{2,6})|([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}))(:[0-9]{1,4})*(/[a-zA-Z0-9\\&%_\\./-~-]*)?", 2).matcher(str);
            if (matcher.find()) {
                return matcher.group(0);
            }
        }
        return null;
    }

    /* renamed from: h */
    public static String m87822h(List<String> results) {
        if (results.isEmpty()) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\d+\\.\\d+\\.\\d+\\.\\d+").matcher(results.get(0));
        if (!matcher.find()) {
            return null;
        }
        return matcher.group(0);
    }
}
