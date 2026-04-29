package com.efs.sdk.base.newsharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SharedPreferencesUtils {
    private static final HashMap<String, SharedPreferencesWrapper> sSpCache = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SharedPreferencesWrapper {
        private volatile SharedPreferences mSharedPreferences;

        private SharedPreferencesWrapper() {
        }
    }

    private static SharedPreferences getNewSharedPreferences(Context context, String str, boolean z11) {
        return getNewSharedPreferences(context, str, z11, false);
    }

    public static SharedPreferences getSharedPreferences(Context context, String str) {
        return getSharedPreferences(context, str, false);
    }

    private static SharedPreferences getNewSharedPreferences(Context context, String str, boolean z11, boolean z12) {
        SharedPreferencesWrapper sharedPreferencesWrapper;
        HashMap<String, SharedPreferencesWrapper> map = sSpCache;
        synchronized (map) {
            try {
                sharedPreferencesWrapper = map.get(str);
                if (sharedPreferencesWrapper == null) {
                    sharedPreferencesWrapper = new SharedPreferencesWrapper();
                    map.put(str, sharedPreferencesWrapper);
                }
            } finally {
            }
        }
        if (sharedPreferencesWrapper.mSharedPreferences == null) {
            synchronized (sharedPreferencesWrapper) {
                try {
                    if (sharedPreferencesWrapper.mSharedPreferences == null && sharedPreferencesWrapper.mSharedPreferences == null) {
                        sharedPreferencesWrapper.mSharedPreferences = new SharedPreferencesNewImpl(getNewSharedPrefsFile(context, str), z11);
                    }
                } finally {
                }
            }
        }
        return sharedPreferencesWrapper.mSharedPreferences;
    }

    public static File getNewSharedPrefsFile(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir, "shared_prefs" + File.separatorChar + str + ".sp");
    }

    public static SharedPreferences getSharedPreferences(Context context, String str, boolean z11) {
        return getNewSharedPreferences(context, str, z11);
    }

    private static synchronized void handleReplace(Context context, String str, boolean z11) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences newSharedPreferences = getNewSharedPreferences(context, "sp_replace_flag", z11, true);
            if (!newSharedPreferences.contains(str)) {
                SharedPreferences newSharedPreferences2 = getNewSharedPreferences(context, str, z11, true);
                SharedPreferences.Editor editorEdit = newSharedPreferences2.edit();
                if (((SharedPreferencesNewImpl) newSharedPreferences2).getModifyID() <= 1) {
                    Map<String, ?> all = context.getSharedPreferences(str, 0).getAll();
                    Log.e("caisq", "replace " + str + "   " + all.size() + "   " + newSharedPreferences2.hashCode());
                    if (all.size() > 0) {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (key != null && key.trim().length() > 0 && value != null) {
                                if (value instanceof String) {
                                    editorEdit.putString(key, (String) value);
                                } else if (value instanceof Long) {
                                    editorEdit.putLong(key, ((Long) value).longValue());
                                } else if (value instanceof Integer) {
                                    editorEdit.putInt(key, ((Integer) value).intValue());
                                } else if (value instanceof Float) {
                                    editorEdit.putFloat(key, ((Float) value).floatValue());
                                } else if (value instanceof Boolean) {
                                    editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                                }
                            }
                        }
                        editorEdit.apply();
                    }
                }
                newSharedPreferences.edit().putBoolean(str, true).apply();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void onDestroy() {
        HashMap<String, SharedPreferencesWrapper> map = sSpCache;
        synchronized (map) {
            try {
                if (map.size() > 0) {
                    Iterator<SharedPreferencesWrapper> it = map.values().iterator();
                    while (it.hasNext()) {
                        SharedPreferences sharedPreferences = it.next().mSharedPreferences;
                        if (sharedPreferences != null) {
                            ((SharedPreferencesNewImpl) sharedPreferences).onDestroy();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static Object invokeObjectMethod(Object obj, String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        try {
            Method method = obj.getClass().getMethod(str, clsArr);
            method.setAccessible(true);
            return method.invoke(obj, objArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
