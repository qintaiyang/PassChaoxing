package com.huawei.hms.p320ui;

import android.os.Bundle;
import com.huawei.hms.base.p306ui.LogUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SafeBundle {

    /* renamed from: a */
    private final Bundle f105080a;

    public SafeBundle() {
        this(new Bundle());
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public String getString(String str) {
        try {
            return this.f105080a.getString(str);
        } catch (Throwable th2) {
            LogUtil.m109651e("SafeBundle", "getString exception: " + th2.getMessage(), true);
            return "";
        }
    }

    public SafeBundle(Bundle bundle) {
        this.f105080a = bundle == null ? new Bundle() : bundle;
    }

    public boolean containsKey(String str) {
        try {
            return this.f105080a.containsKey(str);
        } catch (Throwable unused) {
            LogUtil.m109650e("SafeBundle", "containsKey exception. key:");
            return false;
        }
    }

    public Object get(String str) {
        try {
            return this.f105080a.get(str);
        } catch (Exception e11) {
            LogUtil.m109651e("SafeBundle", "get exception: " + e11.getMessage(), true);
            return null;
        }
    }

    public Bundle getBundle() {
        return this.f105080a;
    }

    public int getInt(String str, int i11) {
        try {
            return this.f105080a.getInt(str, i11);
        } catch (Throwable th2) {
            LogUtil.m109651e("SafeBundle", "getInt exception: " + th2.getMessage(), true);
            return i11;
        }
    }

    public boolean isEmpty() {
        try {
            return this.f105080a.isEmpty();
        } catch (Exception unused) {
            LogUtil.m109650e("SafeBundle", "isEmpty exception");
            return true;
        }
    }

    public int size() {
        try {
            return this.f105080a.size();
        } catch (Exception unused) {
            LogUtil.m109650e("SafeBundle", "size exception");
            return 0;
        }
    }

    public String toString() {
        return this.f105080a.toString();
    }

    public String getString(String str, String str2) {
        try {
            return this.f105080a.getString(str, str2);
        } catch (Exception e11) {
            LogUtil.m109651e("SafeBundle", "getString exception: " + e11.getMessage(), true);
            return str2;
        }
    }
}
