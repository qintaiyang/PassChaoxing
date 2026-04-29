package com.umeng.message.proguard;

import com.umeng.analytics.pro.C30761bd;
import java.util.HashSet;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.h8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31118h8 {

    /* renamed from: c */
    public static volatile C31118h8 f119941c;

    /* renamed from: a */
    public final C31240s9 f119942a = new C31240s9();

    /* renamed from: b */
    public volatile HashSet f119943b;

    /* renamed from: a */
    public final HashSet m126747a() {
        C31240s9 c31240s9 = this.f119942a;
        HashSet hashSet = new HashSet();
        c31240s9.getClass();
        try {
            String strM126818a = C31240s9.m126818a(c31240s9.m126820a(C30761bd.f117881t), "");
            HashSet hashSet2 = new HashSet();
            JSONArray jSONArray = new JSONArray(strM126818a);
            int length = jSONArray.length();
            if (length > 0) {
                for (int i11 = 0; i11 < length; i11++) {
                    hashSet2.add(jSONArray.optString(i11));
                }
            }
            return hashSet2;
        } catch (Throwable unused) {
            return hashSet;
        }
    }

    /* renamed from: b */
    public static C31118h8 m126746b() {
        if (f119941c == null) {
            synchronized (C31118h8.class) {
                try {
                    if (f119941c == null) {
                        f119941c = new C31118h8();
                    }
                } finally {
                }
            }
        }
        return f119941c;
    }

    /* renamed from: a */
    public final boolean m126748a(Class cls) {
        HashSet hashSet = this.f119943b;
        if (hashSet == null) {
            synchronized (this) {
                try {
                    if (this.f119943b == null) {
                        this.f119943b = m126746b().m126747a();
                    }
                    hashSet = this.f119943b;
                } finally {
                }
            }
        }
        return hashSet != null && hashSet.contains(cls.getName());
    }
}
