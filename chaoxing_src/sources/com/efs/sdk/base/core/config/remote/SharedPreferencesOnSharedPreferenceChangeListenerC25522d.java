package com.efs.sdk.base.core.config.remote;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p281b.C25499h;
import com.efs.sdk.base.core.p281b.HandlerC25494c;
import com.efs.sdk.base.core.util.C25535a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.config.remote.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC25522d implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a */
    volatile SharedPreferences f97205a;

    /* renamed from: a */
    public final boolean m104333a(@NonNull RemoteConfig remoteConfig) {
        m104334c();
        if (this.f97205a == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = this.f97205a.edit();
        editorEdit.clear();
        editorEdit.putInt("cver", remoteConfig.mConfigVersion);
        editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
        for (Map.Entry<String, String> entry : remoteConfig.mSDKConfigMap.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.putString("sign", remoteConfig.f97183a);
        editorEdit.apply();
        return true;
    }

    /* renamed from: d */
    private void m104332d() {
        if (this.f97205a == null) {
            synchronized (HandlerC25494c.class) {
                try {
                    if (this.f97205a == null) {
                        this.f97205a = SharedPreferencesUtils.getSharedPreferences(ControllerCenter.getGlobalEnvStruct().mAppContext, EncodeUtil.base64EncodeToStr(("config_" + ControllerCenter.getGlobalEnvStruct().getAppid().toLowerCase()).getBytes()));
                        this.f97205a.registerOnSharedPreferenceChangeListener(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public static void m104331b() {
        File fileM104371a = C25535a.m104371a(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM104371a.exists()) {
            fileM104371a.delete();
        }
    }

    /* renamed from: c */
    public final void m104334c() {
        try {
            m104332d();
        } catch (Throwable th2) {
            Log.m104356e("efs.config", "init sharedpreferences error", th2);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (C25499h.a.f97137a.m104273a()) {
            return;
        }
        C25520b.m104308a().m104324b();
    }

    /* renamed from: a */
    public static boolean m104330a() {
        GlobalEnvStruct globalEnvStruct = ControllerCenter.getGlobalEnvStruct();
        File fileM104373b = C25535a.m104373b(globalEnvStruct.mAppContext, globalEnvStruct.getAppid());
        if (!fileM104373b.exists()) {
            return false;
        }
        FileUtil.delete(fileM104373b);
        return true;
    }
}
