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
public final class C4494e {

    /* renamed from: a */
    private static volatile C4494e f12499a;

    /* renamed from: b */
    private boolean f12500b = false;

    /* renamed from: c */
    private boolean f12501c = true;

    /* renamed from: d */
    private final List<C4493d> f12502d = new ArrayList();

    /* renamed from: e */
    private C4493d f12503e = null;

    /* renamed from: b */
    public static C4494e m11916b() {
        if (f12499a == null) {
            synchronized (C4494e.class) {
                try {
                    if (f12499a == null) {
                        f12499a = new C4494e();
                    }
                } finally {
                }
            }
        }
        return f12499a;
    }

    /* renamed from: a */
    public C4493d m11917a() {
        return this.f12503e;
    }

    /* renamed from: a */
    public C4493d m11918a(Context context) {
        String string = context.getSharedPreferences("map_pref", 0).getString("PREFFERED_SD_CARD", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        for (C4493d c4493d : this.f12502d) {
            if (c4493d.m11914c().equals(string)) {
                return c4493d;
            }
        }
        return null;
    }

    private C4494e() {
    }

    /* renamed from: a */
    public boolean m11919a(Context context, C4493d c4493d) {
        String strM11914c = c4493d.m11914c();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("map_pref", 0).edit();
        editorEdit.putString("PREFFERED_SD_CARD", strM11914c);
        return editorEdit.commit();
    }

    /* renamed from: b */
    public void m11920b(Context context) {
        if (this.f12500b || context == null) {
            return;
        }
        this.f12500b = true;
        try {
            this.f12501c = false;
            this.f12503e = new C4493d(context);
            this.f12502d.clear();
            this.f12502d.add(this.f12503e);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            if (this.f12502d.size() > 0) {
                C4493d c4493d = null;
                int i9 = 0;
                for (C4493d c4493d2 : this.f12502d) {
                    if (new File(c4493d2.m11912a()).exists()) {
                        i9++;
                        c4493d = c4493d2;
                    }
                }
                if (i9 == 0) {
                    C4493d c4493dM11918a = m11918a(context);
                    this.f12503e = c4493dM11918a;
                    if (c4493dM11918a == null) {
                        Iterator<C4493d> it = this.f12502d.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C4493d next = it.next();
                            if (m11919a(context, next)) {
                                this.f12503e = next;
                                break;
                            }
                        }
                    }
                } else if (i9 == 1) {
                    if (m11919a(context, c4493d)) {
                        this.f12503e = c4493d;
                    }
                } else {
                    this.f12503e = m11918a(context);
                }
                if (this.f12503e == null) {
                    this.f12503e = this.f12502d.get(0);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        try {
            if (this.f12503e == null) {
                this.f12501c = false;
                this.f12503e = new C4493d(context);
                this.f12502d.clear();
                this.f12502d.add(this.f12503e);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
