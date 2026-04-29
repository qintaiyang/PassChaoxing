package com.baidu.mshield.p155b.p156a;

import com.baidu.mshield.p155b.p158c.C5036a;
import com.chaoxing.mobile.chat.util.C10018h0;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5033f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.b.a.f$a */
    public static class a {

        /* renamed from: a */
        public int f14269a;

        /* renamed from: b */
        public String f14270b;

        /* renamed from: c */
        public String f14271c;

        public String toString() {
            return "CommandResult{result=" + this.f14269a + ", successMsg='" + this.f14270b + "', errorMsg='" + this.f14271c + "'}";
        }

        public a(int i11, String str, String str2) {
            this.f14269a = i11;
            this.f14270b = str;
            this.f14271c = str2;
        }
    }

    /* renamed from: a */
    public static a m15275a(String str, boolean z11) {
        return m15276a(new String[]{str}, z11, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0165, code lost:
    
        if (r10 != 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x013f, code lost:
    
        if (r10 != 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0141, code lost:
    
        r9 = r11;
        r11 = r1;
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0159 A[Catch: IOException -> 0x0155, TryCatch #3 {IOException -> 0x0155, blocks: (B:100:0x0151, B:104:0x0159, B:106:0x015e), top: B:131:0x0151 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x015e A[Catch: IOException -> 0x0155, TRY_LEAVE, TryCatch #3 {IOException -> 0x0155, blocks: (B:100:0x0151, B:104:0x0159, B:106:0x015e), top: B:131:0x0151 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018c A[DONT_GENERATE, FINALLY_INSNS] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[DONT_GENERATE, FINALLY_INSNS, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0133 A[Catch: IOException -> 0x012f, TryCatch #7 {IOException -> 0x012f, blocks: (B:84:0x012b, B:88:0x0133, B:90:0x0138), top: B:136:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0138 A[Catch: IOException -> 0x012f, TRY_LEAVE, TryCatch #7 {IOException -> 0x012f, blocks: (B:84:0x012b, B:88:0x0133, B:90:0x0138), top: B:136:0x012b }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m15276a(String[] strArr, boolean z11, boolean z12) throws IOException {
        String str;
        ?? r12;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        int i11;
        String string;
        String str2;
        Object obj;
        Object obj2;
        DataOutputStream dataOutputStream = null;
        String str3 = null;
        String str4 = null;
        BufferedReader bufferedReader3 = null;
        dataOutputStream = null;
        dataOutputStream = null;
        int iWaitFor = -1;
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    try {
                        z11 = Runtime.getRuntime().exec(z11 != 0 ? C10018h0.f33502a : "sh");
                        try {
                            DataOutputStream dataOutputStream2 = new DataOutputStream(z11.getOutputStream());
                            try {
                                for (String str5 : strArr) {
                                    if (str5 != null) {
                                        dataOutputStream2.write(str5.getBytes());
                                        dataOutputStream2.writeBytes("\n");
                                        dataOutputStream2.flush();
                                    }
                                }
                                dataOutputStream2.writeBytes("exit\n");
                                dataOutputStream2.flush();
                                iWaitFor = z11.waitFor();
                                if (z12) {
                                    StringBuilder sb2 = new StringBuilder();
                                    StringBuilder sb3 = new StringBuilder();
                                    bufferedReader = new BufferedReader(new InputStreamReader(z11.getInputStream()));
                                    try {
                                        bufferedReader2 = new BufferedReader(new InputStreamReader(z11.getErrorStream()));
                                        while (true) {
                                            try {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                sb2.append(line);
                                                sb2.append("|");
                                            } catch (IOException e11) {
                                                e = e11;
                                                obj2 = null;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                obj = null;
                                            }
                                        }
                                        string = sb2.toString();
                                    } catch (IOException e12) {
                                        e = e12;
                                        str = null;
                                        bufferedReader2 = null;
                                        dataOutputStream = dataOutputStream2;
                                        i11 = iWaitFor;
                                        r12 = bufferedReader2;
                                        z11 = z11;
                                        C5036a.m15290a(e);
                                        if (dataOutputStream != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (bufferedReader2 != null) {
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str = null;
                                        bufferedReader2 = null;
                                        dataOutputStream = dataOutputStream2;
                                        i11 = iWaitFor;
                                        r12 = bufferedReader2;
                                        z11 = z11;
                                        C5036a.m15290a(th);
                                        if (dataOutputStream != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (bufferedReader2 != null) {
                                        }
                                    }
                                    try {
                                        if (string.length() > 0) {
                                            string = string.substring(0, string.length() - 1);
                                        }
                                        while (true) {
                                            String line2 = bufferedReader2.readLine();
                                            if (line2 == null) {
                                                break;
                                            }
                                            sb3.append(line2);
                                            sb3.append("|");
                                        }
                                        String string2 = sb3.toString();
                                        if (string2.length() > 0) {
                                            string2 = string2.substring(0, string2.length() - 1);
                                        }
                                        str2 = string2;
                                        bufferedReader3 = bufferedReader;
                                    } catch (IOException e13) {
                                        str3 = string;
                                        e = e13;
                                        obj2 = null;
                                        r12 = obj2;
                                        str = str3;
                                        dataOutputStream = dataOutputStream2;
                                        i11 = iWaitFor;
                                        z11 = z11;
                                        C5036a.m15290a(e);
                                        if (dataOutputStream != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (bufferedReader2 != null) {
                                        }
                                    } catch (Throwable th4) {
                                        str4 = string;
                                        th = th4;
                                        obj = null;
                                        r12 = obj;
                                        str = str4;
                                        dataOutputStream = dataOutputStream2;
                                        i11 = iWaitFor;
                                        z11 = z11;
                                        C5036a.m15290a(th);
                                        if (dataOutputStream != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (bufferedReader2 != null) {
                                        }
                                    }
                                } else {
                                    string = null;
                                    str2 = null;
                                    bufferedReader2 = null;
                                }
                                try {
                                    dataOutputStream2.close();
                                    if (bufferedReader3 != null) {
                                        bufferedReader3.close();
                                    }
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                } catch (IOException e14) {
                                    C5036a.m15290a(e14);
                                }
                            } catch (IOException e15) {
                                e = e15;
                                str = null;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            } catch (Throwable th5) {
                                th = th5;
                                str = null;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            }
                        } catch (IOException e16) {
                            e = e16;
                            str = null;
                            r12 = 0;
                            bufferedReader = null;
                            bufferedReader2 = null;
                            i11 = -1;
                            z11 = z11;
                            C5036a.m15290a(e);
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e17) {
                                    C5036a.m15290a(e17);
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            str = null;
                            r12 = 0;
                            bufferedReader = null;
                            bufferedReader2 = null;
                            i11 = -1;
                            z11 = z11;
                            C5036a.m15290a(th);
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e18) {
                                    C5036a.m15290a(e18);
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                        }
                    } catch (IOException e19) {
                        e = e19;
                        z11 = 0;
                    } catch (Throwable th7) {
                        th = th7;
                        z11 = 0;
                    }
                    z11.destroy();
                    i11 = iWaitFor;
                    r12 = str2;
                    str = string;
                    return new a(i11, str, r12);
                }
            } finally {
            }
        }
        return new a(-1, null, null);
    }
}
