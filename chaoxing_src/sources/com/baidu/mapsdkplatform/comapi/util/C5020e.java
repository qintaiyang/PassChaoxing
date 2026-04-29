package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5020e {

    /* renamed from: a */
    private static volatile C5020e f14226a;

    /* renamed from: b */
    private boolean f14227b = false;

    /* renamed from: c */
    private boolean f14228c = true;

    /* renamed from: d */
    private final List<C5019d> f14229d = new ArrayList();

    /* renamed from: e */
    private C5019d f14230e = null;

    /* renamed from: b */
    public static C5020e m15197b() {
        if (f14226a == null) {
            synchronized (C5020e.class) {
                try {
                    if (f14226a == null) {
                        f14226a = new C5020e();
                    }
                } finally {
                }
            }
        }
        return f14226a;
    }

    /* renamed from: a */
    public C5019d m15198a() {
        return this.f14230e;
    }

    /* renamed from: a */
    public C5019d m15199a(Context context) {
        String string = context.getSharedPreferences("map_pref", 0).getString("PREFFERED_SD_CARD", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        for (C5019d c5019d : this.f14229d) {
            if (c5019d.m15195c().equals(string)) {
                return c5019d;
            }
        }
        return null;
    }

    private C5020e() {
    }

    /* renamed from: a */
    public boolean m15200a(Context context, C5019d c5019d) {
        String strM15195c = c5019d.m15195c();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("map_pref", 0).edit();
        editorEdit.putString("PREFFERED_SD_CARD", strM15195c);
        return editorEdit.commit();
    }

    /* renamed from: b */
    public void m15201b(Context context) {
        if (this.f14227b || context == null) {
            return;
        }
        this.f14227b = true;
        try {
            this.f14228c = false;
            this.f14230e = new C5019d(context);
            this.f14229d.clear();
            this.f14229d.add(this.f14230e);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            if (this.f14229d.size() > 0) {
                C5019d c5019d = null;
                int i11 = 0;
                for (C5019d c5019d2 : this.f14229d) {
                    if (new File(c5019d2.m15193a()).exists()) {
                        i11++;
                        c5019d = c5019d2;
                    }
                }
                if (i11 == 0) {
                    C5019d c5019dM15199a = m15199a(context);
                    this.f14230e = c5019dM15199a;
                    if (c5019dM15199a == null) {
                        Iterator<C5019d> it = this.f14229d.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C5019d next = it.next();
                            if (m15200a(context, next)) {
                                this.f14230e = next;
                                break;
                            }
                        }
                    }
                } else if (i11 == 1) {
                    if (m15200a(context, c5019d)) {
                        this.f14230e = c5019d;
                    }
                } else {
                    this.f14230e = m15199a(context);
                }
                if (this.f14230e == null) {
                    this.f14230e = this.f14229d.get(0);
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        try {
            if (this.f14230e == null) {
                this.f14228c = false;
                this.f14230e = new C5019d(context);
                this.f14229d.clear();
                this.f14229d.add(this.f14230e);
            }
        } catch (Exception e13) {
            e13.printStackTrace();
        }
    }
}
