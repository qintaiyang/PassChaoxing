package com.baidu.mshield.p181x6.p186f;

import android.text.TextUtils;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5123d {
    /* renamed from: a */
    public static int m15945a(int i11, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return -1;
            }
            if (jSONArray.length() == 1) {
                return jSONArray.optInt(0);
            }
            if (i11 == 1) {
                return m15946a(jSONArray);
            }
            if (i11 == 2) {
                return m15949d(jSONArray);
            }
            if (i11 == 3) {
                return m15950e(jSONArray);
            }
            if (i11 == 4) {
                return m15947b(jSONArray);
            }
            if (i11 != 5) {
                return -1;
            }
            return m15948c(jSONArray);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return -1;
        }
    }

    /* renamed from: b */
    public static int m15947b(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                        iOptInt <<= jSONArray.optInt(i11);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return 0;
    }

    /* renamed from: c */
    public static int m15948c(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                        iOptInt >>= jSONArray.optInt(i11);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return 0;
    }

    /* renamed from: d */
    public static int m15949d(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                        iOptInt |= jSONArray.optInt(i11);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return 0;
    }

    /* renamed from: e */
    public static int m15950e(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                        iOptInt ^= jSONArray.optInt(i11);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m15946a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                        iOptInt &= jSONArray.optInt(i11);
                    }
                    return iOptInt;
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
        return 0;
    }
}
