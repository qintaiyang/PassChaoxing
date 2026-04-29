package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31893ay;
import com.xiaomi.push.C32220z;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.EnumC32042gl;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ah */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32154ah {

    /* renamed from: a */
    private static volatile C32154ah f123954a;

    /* renamed from: a */
    protected SharedPreferences f123955a;

    /* renamed from: a */
    private HashSet<a> f123956a = new HashSet<>();

    /* renamed from: b */
    protected SharedPreferences f123957b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.service.ah$a */
    public static abstract class a implements Runnable {
        private String mDescription;
        private int mId;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public abstract void onCallback();

        public a(int i11, String str) {
            this.mId = i11;
            this.mDescription = str;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.mId == ((a) obj).mId;
        }

        public int hashCode() {
            return this.mId;
        }

        @Override // java.lang.Runnable
        public final void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            onCallback();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public synchronized void m130814a(a aVar) {
        if (!this.f123956a.contains(aVar)) {
            this.f123956a.add(aVar);
        }
    }

    /* renamed from: b */
    public void m130818b() {
        AbstractC31818b.m128239c("OC_Callback : receive new oc data");
        HashSet hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f123956a);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }

    private C32154ah(Context context) {
        this.f123955a = context.getSharedPreferences("mipush_oc_normal", 0);
        this.f123957b = context.getSharedPreferences("mipush_oc_custom", 0);
    }

    /* renamed from: a */
    public synchronized void m130813a() {
        this.f123956a.clear();
    }

    /* renamed from: a */
    public static C32154ah m130805a(Context context) {
        if (f123954a == null) {
            synchronized (C32154ah.class) {
                try {
                    if (f123954a == null) {
                        f123954a = new C32154ah(context);
                    }
                } finally {
                }
            }
        }
        return f123954a;
    }

    /* renamed from: a */
    public void m130816a(List<Pair<EnumC32042gl, Integer>> list, List<Pair<Integer, Object>> list2) {
        if (!C32220z.m131263a(list) && !C32220z.m131263a(list2)) {
            SharedPreferences.Editor editorEdit = this.f123955a.edit();
            editorEdit.clear();
            for (Pair<EnumC32042gl, Integer> pair : list) {
                Object obj = pair.first;
                if (obj != null && pair.second != null) {
                    editorEdit.putInt(m130807a((EnumC32042gl) obj), ((Integer) pair.second).intValue());
                }
            }
            for (Pair<Integer, Object> pair2 : list2) {
                Object obj2 = pair2.first;
                if (obj2 != null && pair2.second != null) {
                    m130808a(editorEdit, pair2, m130806a(((Integer) obj2).intValue()));
                }
            }
            editorEdit.apply();
            return;
        }
        AbstractC31818b.m128227a("not update oc, because versions or configs are empty");
    }

    /* renamed from: a */
    public void m130815a(List<Pair<Integer, Object>> list) {
        if (C32220z.m131263a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f123957b.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null) {
                String strM130806a = m130806a(((Integer) obj).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strM130806a);
                } else {
                    m130808a(editorEdit, pair, strM130806a);
                }
            }
        }
        editorEdit.apply();
    }

    /* renamed from: a */
    private void m130808a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        Object obj = pair.second;
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str.equals(m130806a(EnumC32041gk.AppIsInstalledList.m129895a()))) {
                editor.putString(str, C31893ay.m128720a(str2));
                return;
            } else {
                editor.putString(str, str2);
                return;
            }
        }
        if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        }
    }

    /* renamed from: a */
    public int m130809a(int i11, int i12) {
        try {
            String strM130806a = m130806a(i11);
            if (this.f123957b.contains(strM130806a)) {
                return this.f123957b.getInt(strM130806a, 0);
            }
            return this.f123955a.contains(strM130806a) ? this.f123955a.getInt(strM130806a, 0) : i12;
        } catch (Exception e11) {
            AbstractC31818b.m128227a(i11 + " oc int error " + e11);
            return i12;
        }
    }

    /* renamed from: a */
    public long m130811a(int i11, long j11) {
        try {
            String strM130806a = m130806a(i11);
            if (this.f123957b.contains(strM130806a)) {
                return this.f123957b.getLong(strM130806a, 0L);
            }
            return this.f123955a.contains(strM130806a) ? this.f123955a.getLong(strM130806a, 0L) : j11;
        } catch (Exception e11) {
            AbstractC31818b.m128227a(i11 + " oc long error " + e11);
            return j11;
        }
    }

    /* renamed from: a */
    public String m130812a(int i11, String str) {
        try {
            String strM130806a = m130806a(i11);
            if (this.f123957b.contains(strM130806a)) {
                return this.f123957b.getString(strM130806a, null);
            }
            return this.f123955a.contains(strM130806a) ? this.f123955a.getString(strM130806a, null) : str;
        } catch (Exception e11) {
            AbstractC31818b.m128227a(i11 + " oc string error " + e11);
            return str;
        }
    }

    /* renamed from: a */
    public boolean m130817a(int i11, boolean z11) {
        try {
            String strM130806a = m130806a(i11);
            if (this.f123957b.contains(strM130806a)) {
                return this.f123957b.getBoolean(strM130806a, false);
            }
            return this.f123955a.contains(strM130806a) ? this.f123955a.getBoolean(strM130806a, false) : z11;
        } catch (Exception e11) {
            AbstractC31818b.m128227a(i11 + " oc boolean error " + e11);
            return z11;
        }
    }

    /* renamed from: a */
    public int m130810a(EnumC32042gl enumC32042gl, int i11) {
        try {
            return this.f123955a.getInt(m130807a(enumC32042gl), i11);
        } catch (Exception e11) {
            AbstractC31818b.m128227a(enumC32042gl + " version error " + e11);
            return i11;
        }
    }

    /* renamed from: a */
    private String m130806a(int i11) {
        return "oc_" + i11;
    }

    /* renamed from: a */
    private String m130807a(EnumC32042gl enumC32042gl) {
        return "oc_version_" + enumC32042gl.m129897a();
    }
}
