package com.tencent.open.p451b;

import android.content.Context;
import com.tencent.open.utils.C30420h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30395g {
    /* renamed from: a */
    public static void m123082a(String str) {
    }

    /* renamed from: a */
    public static void m123083a(String str, List<Serializable> list) {
    }

    /* renamed from: b */
    public static List<Serializable> m123084b(String str) {
        return Collections.synchronizedList(new ArrayList());
    }

    /* renamed from: a */
    public static void m123081a() {
        Context contextM123213a = C30420h.m123213a();
        if (contextM123213a == null) {
            return;
        }
        contextM123213a.deleteDatabase("sdk_report.db");
    }
}
