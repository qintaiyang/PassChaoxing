package com.meizu.p369v;

import com.meizu.p365r.C29014b;
import com.meizu.p366s.C29018a;
import com.meizu.p367t.C29021c;
import com.meizu.p367t.C29023e;
import com.meizu.p367t.C29027i;
import com.meizu.p367t.C29029k;
import com.meizu.p372y.C29054b;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.v.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C29033a {

    /* renamed from: a */
    private static String f109351a;

    /* renamed from: a */
    public static C29029k m116410a(C29014b c29014b) throws C29018a {
        try {
            C29027i.b bVarM116371a = new C29027i.b().m116371a(c29014b.m116195o());
            m116411a(bVarM116371a, c29014b);
            C29027i c29027iM116374a = bVarM116371a.m116375b().m116374a();
            c29014b.m116180a(new C29023e());
            C29029k c29029kMo116271a = c29014b.m116185e().mo116271a(c29027iM116374a);
            C29054b.m116494a(c29029kMo116271a, c29014b.m116186f(), c29014b.m116187g());
            return c29029kMo116271a;
        } catch (IOException e11) {
            try {
                File file = new File(c29014b.m116186f() + File.separator + c29014b.m116187g());
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            throw new C29018a(e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m116411a(C29027i.b bVar, C29014b c29014b) {
        String strM116196p;
        C29021c c29021cM116188h;
        if (c29014b.m116196p() == null) {
            String str = f109351a;
            if (str != null) {
                c29014b.m116181a(str);
                strM116196p = f109351a;
            }
            c29021cM116188h = c29014b.m116188h();
            if (c29021cM116188h == null) {
                bVar.m116368a(c29021cM116188h);
                if (c29014b.m116196p() == null || c29021cM116188h.m116283a().contains("User-Agent")) {
                    return;
                }
                bVar.m116373a("User-Agent", c29014b.m116196p());
                return;
            }
            return;
        }
        strM116196p = c29014b.m116196p();
        bVar.m116373a("User-Agent", strM116196p);
        c29021cM116188h = c29014b.m116188h();
        if (c29021cM116188h == null) {
        }
    }

    /* renamed from: b */
    public static C29029k m116412b(C29014b c29014b) throws C29018a {
        try {
            C29027i.b bVarM116371a = new C29027i.b().m116371a(c29014b.m116195o());
            m116411a(bVarM116371a, c29014b);
            int iM116189i = c29014b.m116189i();
            if (iM116189i == 0) {
                bVarM116371a = bVarM116371a.m116375b();
            } else if (iM116189i == 1) {
                bVarM116371a = bVarM116371a.m116378c(c29014b.m116191k());
            } else if (iM116189i == 2) {
                bVarM116371a = bVarM116371a.m116379d(c29014b.m116191k());
            } else if (iM116189i == 3) {
                bVarM116371a = bVarM116371a.m116370a(c29014b.m116191k());
            } else if (iM116189i == 4) {
                bVarM116371a = bVarM116371a.m116377c();
            } else if (iM116189i == 5) {
                bVarM116371a = bVarM116371a.m116376b(c29014b.m116191k());
            }
            C29027i c29027iM116374a = bVarM116371a.m116374a();
            c29014b.m116180a(new C29023e());
            return c29014b.m116185e().mo116271a(c29027iM116374a);
        } catch (IOException e11) {
            throw new C29018a(e11);
        }
    }

    /* renamed from: c */
    public static C29029k m116413c(C29014b c29014b) throws C29018a {
        try {
            C29027i.b bVarM116371a = new C29027i.b().m116371a(c29014b.m116195o());
            m116411a(bVarM116371a, c29014b);
            C29027i c29027iM116374a = bVarM116371a.m116378c(new C29034b(c29014b.m116190j(), c29014b.m116194n())).m116374a();
            c29014b.m116180a(new C29023e());
            return c29014b.m116185e().mo116271a(c29027iM116374a);
        } catch (IOException e11) {
            throw new C29018a(e11);
        }
    }
}
