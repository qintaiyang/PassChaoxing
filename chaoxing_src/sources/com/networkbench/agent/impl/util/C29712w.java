package com.networkbench.agent.impl.util;

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29712w implements InterfaceC29699j {

    /* renamed from: a */
    private static final String f112363a = "NBSAgent.NBSSharedPerf";

    /* renamed from: b */
    private SharedPreferences f112364b;

    /* renamed from: a */
    public SharedPreferences m120066a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    @Override // com.networkbench.agent.impl.util.InterfaceC29699j
    /* renamed from: b */
    public <T> void mo119780b(String str, T t11) {
        m120064a(str, (String) t11, false);
    }

    /* renamed from: d */
    private Object m120065d(String str, Object obj) {
        if (obj instanceof Integer) {
            return Integer.valueOf(this.f112364b.getInt(str, ((Integer) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(this.f112364b.getLong(str, ((Long) obj).longValue()));
        }
        if (obj instanceof String) {
            return this.f112364b.getString(str, (String) obj);
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(this.f112364b.getBoolean(str, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(this.f112364b.getFloat(str, ((Float) obj).floatValue()));
        }
        Logger.warning(f112363a, "value type is:" + obj.getClass().getName());
        return this.f112364b.getString(str, obj.toString());
    }

    @Override // com.networkbench.agent.impl.util.InterfaceC29699j
    /* renamed from: a */
    public <T> void mo119777a(String str, T t11) {
        m120064a(str, (String) t11, true);
    }

    public C29712w(Context context, String str) throws Exception {
        if (context != null && str != null) {
            this.f112364b = m120066a(context, str);
            return;
        }
        throw new Exception("context == null || spFileName == null");
    }

    @Override // com.networkbench.agent.impl.util.InterfaceC29699j
    /* renamed from: a */
    public boolean mo119779a(String str) {
        return this.f112364b.contains(str);
    }

    @Override // com.networkbench.agent.impl.util.InterfaceC29699j
    /* renamed from: c */
    public Object mo119781c(String str, Object obj) {
        return m120065d(str, obj);
    }

    @Override // com.networkbench.agent.impl.util.InterfaceC29699j
    /* renamed from: a */
    public void mo119778a(boolean z11) {
        SharedPreferences.Editor editorEdit = this.f112364b.edit();
        editorEdit.clear();
        if (z11) {
            editorEdit.apply();
        } else {
            editorEdit.commit();
        }
    }

    /* renamed from: a */
    private <T> void m120064a(String str, T t11, boolean z11) {
        SharedPreferences.Editor editorEdit = this.f112364b.edit();
        m120063a(editorEdit, str, (String) t11);
        if (z11) {
            editorEdit.apply();
        } else {
            editorEdit.commit();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <T> void m120063a(SharedPreferences.Editor editor, String str, T t11) {
        if (t11 instanceof Integer) {
            editor.putInt(str, ((Integer) t11).intValue());
            return;
        }
        if (t11 instanceof Long) {
            editor.putLong(str, ((Long) t11).longValue());
            return;
        }
        if (t11 instanceof String) {
            editor.putString(str, (String) t11);
            return;
        }
        if (t11 instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t11).booleanValue());
            return;
        }
        if (t11 instanceof Float) {
            editor.putFloat(str, ((Float) t11).floatValue());
            return;
        }
        Logger.warning(f112363a, "value type is:" + t11.getClass().getName());
        editor.putString(str, t11.toString());
    }
}
