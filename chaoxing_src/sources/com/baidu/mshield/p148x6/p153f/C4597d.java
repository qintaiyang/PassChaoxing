package com.baidu.mshield.p148x6.p153f;

import android.text.TextUtils;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4597d {
    /* renamed from: a */
    public static int m12664a(int i9, String str) {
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
            if (i9 == 1) {
                return m12665a(jSONArray);
            }
            if (i9 == 2) {
                return m12668d(jSONArray);
            }
            if (i9 == 3) {
                return m12669e(jSONArray);
            }
            if (i9 == 4) {
                return m12666b(jSONArray);
            }
            if (i9 != 5) {
                return -1;
            }
            return m12667c(jSONArray);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return -1;
        }
    }

    /* renamed from: b */
    public static int m12666b(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i9 = 1; i9 < jSONArray.length(); i9++) {
                        iOptInt <<= jSONArray.optInt(i9);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return 0;
    }

    /* renamed from: c */
    public static int m12667c(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i9 = 1; i9 < jSONArray.length(); i9++) {
                        iOptInt >>= jSONArray.optInt(i9);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return 0;
    }

    /* renamed from: d */
    public static int m12668d(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i9 = 1; i9 < jSONArray.length(); i9++) {
                        iOptInt |= jSONArray.optInt(i9);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return 0;
    }

    /* renamed from: e */
    public static int m12669e(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i9 = 1; i9 < jSONArray.length(); i9++) {
                        iOptInt ^= jSONArray.optInt(i9);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m12665a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i9 = 1; i9 < jSONArray.length(); i9++) {
                        iOptInt &= jSONArray.optInt(i9);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
        return 0;
    }
}
