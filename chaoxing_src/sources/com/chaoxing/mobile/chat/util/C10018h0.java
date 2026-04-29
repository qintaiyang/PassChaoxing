package com.chaoxing.mobile.chat.util;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10018h0 {

    /* renamed from: a */
    public static final String f33502a = "su";

    /* renamed from: b */
    public static final String f33503b = "sh";

    /* renamed from: c */
    public static final String f33504c = "exit\n";

    /* renamed from: d */
    public static final String f33505d = "\n";

    /* renamed from: f */
    public static a m38239f(String[] commands, boolean isRoot) {
        return m38240g(commands, isRoot, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:(4:168|7|(1:9)(1:21)|22)|(7:172|23|156|24|(3:26|(2:28|176)(2:29|175)|30)|174|38)|(19:162|40|166|41|160|42|170|43|(3:164|44|(1:46)(1:177))|(2:53|(1:55)(0))|78|(1:80)|(1:84)|87|123|(1:125)(1:126)|(1:129)|130|131)(1:77)|149|78|(0)|(0)|87|123|(0)(0)|(0)|130|131) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0134, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x013c, code lost:
    
        r2.printStackTrace();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0161 A[Catch: IOException -> 0x015d, TryCatch #25 {IOException -> 0x015d, blocks: (B:96:0x0159, B:100:0x0161, B:102:0x0166), top: B:158:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0166 A[Catch: IOException -> 0x015d, TRY_LEAVE, TryCatch #25 {IOException -> 0x015d, blocks: (B:96:0x0159, B:100:0x0161, B:102:0x0166), top: B:158:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x016f A[PHI: r1 r2 r3 r4 r5 r9 r10
  0x016f: PHI (r1v8 java.lang.StringBuilder) = (r1v7 java.lang.StringBuilder), (r1v11 java.lang.StringBuilder) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r2v4 int) = (r2v3 int), (r2v6 int) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r3v10 java.io.DataOutputStream) = (r3v9 java.io.DataOutputStream), (r3v12 java.io.DataOutputStream) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r4v9 java.io.BufferedReader) = (r4v8 java.io.BufferedReader), (r4v11 java.io.BufferedReader) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r5v6 ??) = (r5v5 ??), (r5v8 ??) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r9v12 java.lang.StringBuilder) = (r9v11 java.lang.StringBuilder), (r9v14 java.lang.StringBuilder) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]
  0x016f: PHI (r10v10 java.lang.Process) = (r10v9 java.lang.Process), (r10v12 java.lang.Process) binds: [B:105:0x016d, B:121:0x0195] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0189 A[Catch: IOException -> 0x0185, TryCatch #8 {IOException -> 0x0185, blocks: (B:112:0x0181, B:116:0x0189, B:118:0x018e), top: B:151:0x0181 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x018e A[Catch: IOException -> 0x0185, TRY_LEAVE, TryCatch #8 {IOException -> 0x0185, blocks: (B:112:0x0181, B:116:0x0189, B:118:0x018e), top: B:151:0x0181 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b7 A[Catch: IOException -> 0x01b3, TryCatch #3 {IOException -> 0x01b3, blocks: (B:133:0x01af, B:137:0x01b7, B:139:0x01bc), top: B:147:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bc A[Catch: IOException -> 0x01b3, TRY_LEAVE, TryCatch #3 {IOException -> 0x01b3, blocks: (B:133:0x01af, B:137:0x01b7, B:139:0x01bc), top: B:147:0x01af }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0181 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0130 A[Catch: IOException -> 0x0134, TryCatch #4 {IOException -> 0x0134, blocks: (B:78:0x012b, B:80:0x0130, B:84:0x0138), top: B:149:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0138 A[Catch: IOException -> 0x0134, TRY_LEAVE, TryCatch #4 {IOException -> 0x0134, blocks: (B:78:0x012b, B:80:0x0130, B:84:0x0138), top: B:149:0x012b }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m38240g(String[] strArr, boolean z11, boolean z12) throws Throwable {
        Process processExec;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        StringBuilder sb2;
        Process process;
        ?? r12;
        ?? r13;
        DataOutputStream dataOutputStream;
        ?? r52;
        ?? r42;
        ?? r14;
        int i11;
        ?? r43;
        ?? r15;
        BufferedReader bufferedReader3;
        StringBuilder sb3;
        StringBuilder sb4;
        int iWaitFor;
        DataOutputStream dataOutputStream2;
        BufferedReader bufferedReader4;
        BufferedReader bufferedReader5;
        DataOutputStream dataOutputStream3 = null;
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    try {
                        processExec = Runtime.getRuntime().exec(z11 ? f33502a : "sh");
                    } catch (IOException e11) {
                        e = e11;
                        sb2 = null;
                        process = null;
                        r13 = null;
                    } catch (Exception e12) {
                        e = e12;
                        sb2 = null;
                        process = null;
                        r12 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        processExec = null;
                        bufferedReader = null;
                    }
                    try {
                        dataOutputStream2 = new DataOutputStream(processExec.getOutputStream());
                        try {
                            try {
                                for (String str : strArr) {
                                    if (str != null) {
                                        dataOutputStream2.write(str.getBytes());
                                        dataOutputStream2.writeBytes("\n");
                                        dataOutputStream2.flush();
                                    }
                                }
                                dataOutputStream2.writeBytes("exit\n");
                                dataOutputStream2.flush();
                                iWaitFor = processExec.waitFor();
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedReader = null;
                                bufferedReader2 = null;
                            }
                        } catch (IOException e13) {
                            e = e13;
                            process = processExec;
                            sb2 = null;
                            r15 = null;
                            r43 = null;
                            r52 = null;
                            dataOutputStream = dataOutputStream2;
                            i11 = -1;
                            sb3 = r15;
                            bufferedReader3 = r43;
                            e.printStackTrace();
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                    if (process != null) {
                                        process.destroy();
                                    }
                                    sb4 = sb2;
                                    z12 = sb3;
                                    iWaitFor = i11;
                                    return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                                }
                            }
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                            }
                            if (r52 != null) {
                                r52.close();
                            }
                            if (process != null) {
                            }
                            sb4 = sb2;
                            z12 = sb3;
                            iWaitFor = i11;
                            return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                        } catch (Exception e15) {
                            e = e15;
                            process = processExec;
                            sb2 = null;
                            r14 = null;
                            r42 = null;
                            r52 = null;
                            dataOutputStream = dataOutputStream2;
                            i11 = -1;
                            sb3 = r14;
                            bufferedReader3 = r42;
                            e.printStackTrace();
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                    if (process != null) {
                                    }
                                    sb4 = sb2;
                                    z12 = sb3;
                                    iWaitFor = i11;
                                    return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                                }
                            }
                            if (bufferedReader3 != null) {
                                bufferedReader3.close();
                            }
                            if (r52 != null) {
                                r52.close();
                            }
                            if (process != null) {
                            }
                            sb4 = sb2;
                            z12 = sb3;
                            iWaitFor = i11;
                            return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                        }
                    } catch (IOException e17) {
                        e = e17;
                        process = processExec;
                        sb2 = null;
                        r13 = null;
                        dataOutputStream = r13;
                        DataOutputStream dataOutputStream4 = dataOutputStream;
                        r52 = dataOutputStream4;
                        r15 = r13;
                        r43 = dataOutputStream4;
                        i11 = -1;
                        sb3 = r15;
                        bufferedReader3 = r43;
                        e.printStackTrace();
                        if (dataOutputStream != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (r52 != null) {
                        }
                        if (process != null) {
                        }
                        sb4 = sb2;
                        z12 = sb3;
                        iWaitFor = i11;
                        return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                    } catch (Exception e18) {
                        e = e18;
                        process = processExec;
                        sb2 = null;
                        r12 = null;
                        dataOutputStream = r12;
                        DataOutputStream dataOutputStream5 = dataOutputStream;
                        r52 = dataOutputStream5;
                        r14 = r12;
                        r42 = dataOutputStream5;
                        i11 = -1;
                        sb3 = r14;
                        bufferedReader3 = r42;
                        e.printStackTrace();
                        if (dataOutputStream != null) {
                        }
                        if (bufferedReader3 != null) {
                        }
                        if (r52 != null) {
                        }
                        if (process != null) {
                        }
                        sb4 = sb2;
                        z12 = sb3;
                        iWaitFor = i11;
                        return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        bufferedReader2 = bufferedReader;
                        if (dataOutputStream3 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        if (processExec == null) {
                        }
                    }
                    if (z12 != 0) {
                        try {
                            sb4 = new StringBuilder();
                        } catch (IOException e19) {
                            e = e19;
                            process = processExec;
                            sb2 = null;
                            bufferedReader5 = null;
                        } catch (Exception e21) {
                            e = e21;
                            process = processExec;
                            sb2 = null;
                            bufferedReader4 = null;
                        }
                        try {
                            StringBuilder sb5 = new StringBuilder();
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                                try {
                                    bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getErrorStream()));
                                    while (true) {
                                        try {
                                            String line = bufferedReader.readLine();
                                            if (line == null) {
                                                break;
                                            }
                                            sb4.append(line);
                                        } catch (IOException e22) {
                                            sb2 = sb4;
                                            e = e22;
                                            r52 = bufferedReader2;
                                            bufferedReader3 = bufferedReader;
                                            dataOutputStream = dataOutputStream2;
                                            i11 = iWaitFor;
                                            sb3 = sb5;
                                            process = processExec;
                                            e.printStackTrace();
                                            if (dataOutputStream != null) {
                                            }
                                            if (bufferedReader3 != null) {
                                            }
                                            if (r52 != null) {
                                            }
                                            if (process != null) {
                                            }
                                            sb4 = sb2;
                                            z12 = sb3;
                                            iWaitFor = i11;
                                            return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                                        } catch (Exception e23) {
                                            sb2 = sb4;
                                            e = e23;
                                            r52 = bufferedReader2;
                                            bufferedReader3 = bufferedReader;
                                            dataOutputStream = dataOutputStream2;
                                            i11 = iWaitFor;
                                            sb3 = sb5;
                                            process = processExec;
                                            e.printStackTrace();
                                            if (dataOutputStream != null) {
                                            }
                                            if (bufferedReader3 != null) {
                                            }
                                            if (r52 != null) {
                                            }
                                            if (process != null) {
                                            }
                                            sb4 = sb2;
                                            z12 = sb3;
                                            iWaitFor = i11;
                                            return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                                        } catch (Throwable th5) {
                                            th = th5;
                                            dataOutputStream3 = dataOutputStream2;
                                            if (dataOutputStream3 != null) {
                                                try {
                                                    dataOutputStream3.close();
                                                } catch (IOException e24) {
                                                    e24.printStackTrace();
                                                    if (processExec == null) {
                                                        throw th;
                                                    }
                                                    processExec.destroy();
                                                    throw th;
                                                }
                                            }
                                            if (bufferedReader != null) {
                                                bufferedReader.close();
                                            }
                                            if (bufferedReader2 != null) {
                                                bufferedReader2.close();
                                            }
                                            if (processExec == null) {
                                            }
                                        }
                                    }
                                    while (true) {
                                        String line2 = bufferedReader2.readLine();
                                        z12 = sb5;
                                        if (line2 != null) {
                                            sb5.append(line2);
                                        }
                                    }
                                    dataOutputStream2.close();
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    if (bufferedReader2 != null) {
                                        bufferedReader2.close();
                                    }
                                    processExec.destroy();
                                } catch (IOException e25) {
                                    sb2 = sb4;
                                    e = e25;
                                    bufferedReader3 = bufferedReader;
                                    dataOutputStream = dataOutputStream2;
                                    i11 = iWaitFor;
                                    sb3 = sb5;
                                    process = processExec;
                                    r52 = null;
                                } catch (Exception e26) {
                                    sb2 = sb4;
                                    e = e26;
                                    bufferedReader3 = bufferedReader;
                                    dataOutputStream = dataOutputStream2;
                                    i11 = iWaitFor;
                                    sb3 = sb5;
                                    process = processExec;
                                    r52 = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    bufferedReader2 = null;
                                }
                            } catch (IOException e27) {
                                sb2 = sb4;
                                e = e27;
                                dataOutputStream = dataOutputStream2;
                                i11 = iWaitFor;
                                sb3 = sb5;
                                process = processExec;
                                bufferedReader3 = null;
                                r52 = null;
                            } catch (Exception e28) {
                                sb2 = sb4;
                                e = e28;
                                dataOutputStream = dataOutputStream2;
                                i11 = iWaitFor;
                                sb3 = sb5;
                                process = processExec;
                                bufferedReader3 = null;
                                r52 = null;
                            }
                        } catch (IOException e29) {
                            sb2 = sb4;
                            e = e29;
                            process = processExec;
                            bufferedReader5 = null;
                            r52 = bufferedReader5;
                            dataOutputStream = dataOutputStream2;
                            i11 = iWaitFor;
                            sb3 = r52;
                            bufferedReader3 = bufferedReader5;
                            e.printStackTrace();
                            if (dataOutputStream != null) {
                            }
                            if (bufferedReader3 != null) {
                            }
                            if (r52 != null) {
                            }
                            if (process != null) {
                            }
                            sb4 = sb2;
                            z12 = sb3;
                            iWaitFor = i11;
                            return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                        } catch (Exception e31) {
                            sb2 = sb4;
                            e = e31;
                            process = processExec;
                            bufferedReader4 = null;
                            r52 = bufferedReader4;
                            dataOutputStream = dataOutputStream2;
                            i11 = iWaitFor;
                            sb3 = r52;
                            bufferedReader3 = bufferedReader4;
                            e.printStackTrace();
                            if (dataOutputStream != null) {
                            }
                            if (bufferedReader3 != null) {
                            }
                            if (r52 != null) {
                            }
                            if (process != null) {
                            }
                            sb4 = sb2;
                            z12 = sb3;
                            iWaitFor = i11;
                            return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                        }
                        return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                    }
                    sb4 = null;
                    z12 = 0;
                    bufferedReader = null;
                    bufferedReader2 = null;
                    dataOutputStream2.close();
                    if (bufferedReader != null) {
                    }
                    if (bufferedReader2 != null) {
                    }
                    processExec.destroy();
                    return new a(iWaitFor, sb4 != null ? null : sb4.toString(), z12 != 0 ? z12.toString() : null);
                }
            } catch (Throwable th7) {
                th = th7;
                processExec = z12;
                dataOutputStream3 = dataOutputStream;
                bufferedReader = bufferedReader3;
                bufferedReader2 = r52;
            }
        }
        return new a(-1, null, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.h0$a */
    public static class a {

        /* renamed from: a */
        public int f33506a;

        /* renamed from: b */
        public String f33507b;

        /* renamed from: c */
        public String f33508c;

        public a(int result) {
            this.f33506a = result;
        }

        public a(int result, String successMsg, String errorMsg) {
            this.f33506a = result;
            this.f33507b = successMsg;
            this.f33508c = errorMsg;
        }
    }

    /* renamed from: a */
    public static boolean m38234a() {
        return m38236c("echo root", true, false).f33506a == 0;
    }

    /* renamed from: d */
    public static a m38237d(List<String> commands, boolean isRoot) {
        return m38240g(commands == null ? null : (String[]) commands.toArray(new String[0]), isRoot, true);
    }

    /* renamed from: e */
    public static a m38238e(List<String> commands, boolean isRoot, boolean isNeedResultMsg) {
        return m38240g(commands == null ? null : (String[]) commands.toArray(new String[0]), isRoot, isNeedResultMsg);
    }

    /* renamed from: b */
    public static a m38235b(String command, boolean isRoot) {
        return m38240g(new String[]{command}, isRoot, true);
    }

    /* renamed from: c */
    public static a m38236c(String command, boolean isRoot, boolean isNeedResultMsg) {
        return m38240g(new String[]{command}, isRoot, isNeedResultMsg);
    }
}
