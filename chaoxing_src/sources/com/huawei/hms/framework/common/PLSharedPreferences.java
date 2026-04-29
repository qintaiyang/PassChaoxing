package com.huawei.hms.framework.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PLSharedPreferences {
    private static final String MOVE_TO_DE_RECORDS = "grs_move2DE_records";
    private static final String TAG = "PLSharedPreferences";

    /* renamed from: sp */
    private final SharedPreferences f103036sp;

    public String getString(String str) {
        return getString(str, "");
    }

    private SharedPreferences getSharedPreferences(Context context, String str) {
        if (context == null) {
            Logger.m109875e(TAG, "context is null, must call init method to set context");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences(MOVE_TO_DE_RECORDS, 0);
            if (sharedPreferences.getBoolean(str, false)) {
                context = contextCreateDeviceProtectedStorageContext;
            } else if (contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(str, true);
                editorEdit.apply();
                context = contextCreateDeviceProtectedStorageContext;
            }
        }
        return context.getSharedPreferences(str, 0);
    }

    public void clear() {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().clear().apply();
    }

    public SharedPreferences.Editor edit() {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.edit();
    }

    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return null;
        }
        Map<String, ?> all = sharedPreferences.getAll();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("sp size ");
        sb2.append(all == null ? 0 : all.size());
        Logger.m109878i(TAG, sb2.toString());
        return all;
    }

    public Map<String, String> getHashMap(String str) {
        HashMap map = new HashMap();
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences != null) {
            try {
                JSONArray jSONArray = new JSONArray(sharedPreferences.getString(str, ""));
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    JSONArray jSONArrayNames = jSONObject.names();
                    if (jSONArrayNames != null) {
                        for (int i12 = 0; i12 < jSONArrayNames.length(); i12++) {
                            String string = jSONArrayNames.getString(i12);
                            map.put(string, jSONObject.getString(string));
                        }
                    }
                }
            } catch (JSONException e11) {
                Logger.m109884w(TAG, "getHashMap parse Json to map error: %s", StringUtils.anonymizeMessage(e11.getMessage()));
                return map;
            }
        }
        return map;
    }

    public long getLong(String str, long j11) {
        SharedPreferences sharedPreferences = this.f103036sp;
        return sharedPreferences == null ? j11 : sharedPreferences.getLong(str, j11);
    }

    public String getString(String str, String str2) {
        SharedPreferences sharedPreferences = this.f103036sp;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }

    public void putHashMap(String str, Map<String, String> map) {
        if (this.f103036sp == null || map == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e11) {
                Logger.m109884w(TAG, "putHashMap one object error: %s", StringUtils.anonymizeMessage(e11.getMessage()));
            }
        }
        jSONArray.put(jSONObject);
        this.f103036sp.edit().putString(str, jSONArray.toString()).apply();
    }

    public void putLong(String str, long j11) {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putLong(str, j11).apply();
    }

    public void putString(String str, String str2) {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putString(str, str2).apply();
    }

    public void remove(String str) {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().remove(str).apply();
    }

    public void removeKeyValue(String str) {
        SharedPreferences sharedPreferences = this.f103036sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().remove(str).apply();
    }

    public PLSharedPreferences(Context context, String str) {
        this.f103036sp = getSharedPreferences(context, str);
    }
}
