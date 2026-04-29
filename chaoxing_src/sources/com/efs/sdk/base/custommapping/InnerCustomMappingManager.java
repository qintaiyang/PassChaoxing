package com.efs.sdk.base.custommapping;

import android.text.TextUtils;
import android.util.Log;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InnerCustomMappingManager {
    private static final int MAX_SIZE = 10;
    private static final int MAX_VALUE_LENGTH = 100;
    private static final String TAG = "CustomMappingManager";
    private static final JSONObject sCustomMappingObj = new JSONObject();
    private static final List<String> STRING_PARAMS_LIST = new ArrayList(Arrays.asList(UAPMCustomMapping.STRING_PARAM_1, UAPMCustomMapping.STRING_PARAM_2, UAPMCustomMapping.STRING_PARAM_3, UAPMCustomMapping.STRING_PARAM_4, UAPMCustomMapping.STRING_PARAM_5, UAPMCustomMapping.STRING_PARAM_6, UAPMCustomMapping.STRING_PARAM_7, UAPMCustomMapping.STRING_PARAM_8, UAPMCustomMapping.STRING_PARAM_9, UAPMCustomMapping.STRING_PARAM_10));

    public static String getCustomMappingJsonStr() {
        String string;
        synchronized (InnerCustomMappingManager.class) {
            try {
                try {
                    string = sCustomMappingObj.toString();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return "";
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return string;
    }

    public static String getStringParam(String str) {
        String str2;
        if (!TextUtils.isEmpty(str) && STRING_PARAMS_LIST.contains(str)) {
            synchronized (InnerCustomMappingManager.class) {
                try {
                    try {
                        str2 = (String) sCustomMappingObj.opt(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return str2;
        }
        Log.e(TAG, "illegal parameter in getStringParam(String key): key/value can't be empty and key must be UAPMCustomMapping.java.");
        return null;
    }

    public static boolean putStringParam(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && STRING_PARAMS_LIST.contains(str)) {
            if (str2.length() > 100) {
                Log.e(TAG, "illegal parameter in putStringParam(String key, String value): value's length must be less than 100.");
                return false;
            }
            synchronized (InnerCustomMappingManager.class) {
                try {
                    try {
                        sCustomMappingObj.put(str, str2);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        return false;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return true;
        }
        Log.e(TAG, "illegal parameter in putStringParam(String key, String value): key/value can't be empty and key must be UAPMCustomMapping.java.");
        return false;
    }
}
