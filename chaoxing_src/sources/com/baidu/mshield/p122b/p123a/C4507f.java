package com.baidu.mshield.p122b.p123a;

import com.baidu.mshield.p122b.p125c.C4510a;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4507f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.b.a.f$a */
    public static class a {

        /* renamed from: a */
        public int f12542a;

        /* renamed from: b */
        public String f12543b;

        /* renamed from: c */
        public String f12544c;

        public String toString() {
            return "CommandResult{result=" + this.f12542a + ", successMsg='" + this.f12543b + "', errorMsg='" + this.f12544c + "'}";
        }

        public a(int i9, String str, String str2) {
            this.f12542a = i9;
            this.f12543b = str;
            this.f12544c = str2;
        }
    }

    /* renamed from: a */
    public static a m11994a(String str, boolean z9) {
        return m11995a(new String[]{str}, z9, true);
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
    public static a m11995a(String[] strArr, boolean z9, boolean z10) throws IOException {
        String str;
        ?? r12;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        int i9;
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
                        z9 = Runtime.getRuntime().exec(z9 != 0 ? "su" : "sh");
                        try {
                            DataOutputStream dataOutputStream2 = new DataOutputStream(z9.getOutputStream());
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
                                iWaitFor = z9.waitFor();
                                if (z10) {
                                    StringBuilder sb = new StringBuilder();
                                    StringBuilder sb2 = new StringBuilder();
                                    bufferedReader = new BufferedReader(new InputStreamReader(z9.getInputStream()));
                                    try {
                                        bufferedReader2 = new BufferedReader(new InputStreamReader(z9.getErrorStream()));
                                        while (true) {
                                            try {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                sb.append(line);
                                                sb.append("|");
                                            } catch (IOException e10) {
                                                e = e10;
                                                obj2 = null;
                                            } catch (Throwable th) {
                                                th = th;
                                                obj = null;
                                            }
                                        }
                                        string = sb.toString();
                                    } catch (IOException e11) {
                                        e = e11;
                                        str = null;
                                        bufferedReader2 = null;
                                        dataOutputStream = dataOutputStream2;
                                        i9 = iWaitFor;
                                        r12 = bufferedReader2;
                                        z9 = z9;
                                        C4510a.m12009a(e);
                                        if (dataOutputStream != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (bufferedReader2 != null) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str = null;
                                        bufferedReader2 = null;
                                        dataOutputStream = dataOutputStream2;
                                        i9 = iWaitFor;
                                        r12 = bufferedReader2;
                                        z9 = z9;
                                        C4510a.m12009a(th);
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
                                            sb2.append(line2);
                                            sb2.append("|");
                                        }
                                        String string2 = sb2.toString();
                                        if (string2.length() > 0) {
                                            string2 = string2.substring(0, string2.length() - 1);
                                        }
                                        str2 = string2;
                                        bufferedReader3 = bufferedReader;
                                    } catch (IOException e12) {
                                        str3 = string;
                                        e = e12;
                                        obj2 = null;
                                        r12 = obj2;
                                        str = str3;
                                        dataOutputStream = dataOutputStream2;
                                        i9 = iWaitFor;
                                        z9 = z9;
                                        C4510a.m12009a(e);
                                        if (dataOutputStream != null) {
                                        }
                                        if (bufferedReader != null) {
                                        }
                                        if (bufferedReader2 != null) {
                                        }
                                    } catch (Throwable th3) {
                                        str4 = string;
                                        th = th3;
                                        obj = null;
                                        r12 = obj;
                                        str = str4;
                                        dataOutputStream = dataOutputStream2;
                                        i9 = iWaitFor;
                                        z9 = z9;
                                        C4510a.m12009a(th);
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
                                } catch (IOException e13) {
                                    C4510a.m12009a(e13);
                                }
                            } catch (IOException e14) {
                                e = e14;
                                str = null;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                str = null;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            }
                        } catch (IOException e15) {
                            e = e15;
                            str = null;
                            r12 = 0;
                            bufferedReader = null;
                            bufferedReader2 = null;
                            i9 = -1;
                            z9 = z9;
                            C4510a.m12009a(e);
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e16) {
                                    C4510a.m12009a(e16);
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str = null;
                            r12 = 0;
                            bufferedReader = null;
                            bufferedReader2 = null;
                            i9 = -1;
                            z9 = z9;
                            C4510a.m12009a(th);
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e17) {
                                    C4510a.m12009a(e17);
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                        }
                    } catch (IOException e18) {
                        e = e18;
                        z9 = 0;
                    } catch (Throwable th6) {
                        th = th6;
                        z9 = 0;
                    }
                    z9.destroy();
                    i9 = iWaitFor;
                    r12 = str2;
                    str = string;
                    return new a(i9, str, r12);
                }
            } finally {
            }
        }
        return new a(-1, null, null);
    }
}
