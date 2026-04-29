package com.unicom.online.account.kernel;

import android.util.Log;

/* renamed from: com.unicom.online.account.kernel.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31534aj {

    /* renamed from: a */
    private static boolean f121003a = false;

    /* renamed from: b */
    private static int f121004b = 2;

    /* renamed from: c */
    private static long f121005c;

    /* renamed from: d */
    private static int f121006d;

    /* renamed from: e */
    private static int f121007e;

    /* renamed from: f */
    private static StringBuilder f121008f = new StringBuilder();

    /* renamed from: g */
    private static StringBuilder f121009g = new StringBuilder();

    /* renamed from: h */
    private static StringBuilder f121010h = new StringBuilder();

    /* renamed from: i */
    private static StringBuilder f121011i = new StringBuilder();

    /* renamed from: a */
    public static String m127353a(int i11) {
        StringBuilder sb2;
        if (i11 == 0) {
            sb2 = f121009g;
        } else if (i11 == 1) {
            sb2 = f121008f;
        } else if (i11 == 2) {
            sb2 = f121010h;
        } else {
            if (i11 != 3) {
                return "no info";
            }
            sb2 = f121011i;
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private static void m127359b(int i11, String str) {
        StringBuilder sb2;
        if (f121003a) {
            if (i11 == 0) {
                sb2 = f121009g;
            } else {
                if (i11 != 2) {
                    if (i11 == 3) {
                        sb2 = f121011i;
                    }
                    f121008f.append(str);
                }
                sb2 = f121010h;
            }
            sb2.append(str);
            f121008f.append(str);
        }
    }

    /* renamed from: a */
    public static void m127354a() {
        f121006d = 0;
        f121007e = 0;
        f121009g.setLength(0);
        f121009g.append("\n\n■★■★■★■★■★■★■★■★■★■\n\ncom debug info\n\n■★■★■★■★■★■★■★■★■★■\n\n");
        f121008f.setLength(0);
        f121008f.append("\n\n■★■★■★■★■★■★■★■★■★■\n\nall debug info\n\n■★■★■★■★■★■★■★■★■★■\n\n");
        f121010h.setLength(0);
        f121010h.append("\n\n■★■★■★■★■★■★■★■★■★■\n\nresult  info\n\n■★■★■★■★■★■★■★■★■★■\n\n");
        f121011i.setLength(0);
        f121011i.append("\n\n■★■★■★■★■★■★■★■★■★■\n\ncost time  info\n\n■★■★■★■★■★■★■★■★■★■\n\n");
    }

    /* renamed from: b */
    public static void m127360b(String str) {
        if (f121003a) {
            Log.e("UniAccount", C31527ac.m127326d() + " " + str);
            m127355a(0, str);
        }
    }

    /* renamed from: c */
    public static void m127361c(String str) {
        Log.e("UniAccount", C31527ac.m127326d() + " " + str);
        m127355a(0, str);
    }

    /* renamed from: a */
    public static void m127355a(int i11, String str) {
        if (f121003a) {
            if (i11 == 3) {
                StringBuilder sb2 = new StringBuilder("【");
                int i12 = f121007e;
                f121007e = i12 + 1;
                sb2.append(i12);
                sb2.append("】:");
                sb2.append(str);
                sb2.append("\n");
                m127359b(i11, sb2.toString());
                i11 = 1;
            }
            StringBuilder sb3 = new StringBuilder("【");
            int i13 = f121006d;
            f121006d = i13 + 1;
            sb3.append(i13);
            sb3.append("】\n时间戳:");
            sb3.append(System.currentTimeMillis());
            sb3.append("\n时间差:");
            sb3.append(System.currentTimeMillis() - f121005c);
            sb3.append("\n数据:\n");
            sb3.append(str);
            sb3.append("\n\n");
            m127359b(i11, sb3.toString());
            f121005c = System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    public static void m127356a(Exception exc) {
        if (f121003a) {
            exc.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m127357a(String str) {
        if (f121003a) {
            Log.d("UniAccount", C31527ac.m127326d() + " " + str);
            m127355a(0, str);
        }
    }

    /* renamed from: a */
    public static void m127358a(boolean z11) {
        f121003a = z11;
    }
}
