package com.efs.sdk.base.core.p280a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p286a.C25537b;
import com.efs.sdk.base.core.util.p286a.C25539d;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25488a {

    /* renamed from: b */
    private static volatile long f97087b = -1;

    /* renamed from: a */
    public boolean f97088a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.efs.sdk.base.core.a.a$a */
    public static class a {

        /* renamed from: a */
        private static final C25488a f97089a = new C25488a(0);
    }

    public /* synthetic */ C25488a(byte b11) {
        this();
    }

    /* renamed from: a */
    public static C25488a m104239a() {
        return a.f97089a;
    }

    private C25488a() {
        this.f97088a = true;
    }

    /* renamed from: b */
    public static long m104242b() {
        return f97087b == -1 ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + f97087b;
    }

    @NonNull
    /* renamed from: a */
    public final HttpResponse m104243a(String str, C25490c c25490c, File file, boolean z11) {
        String strM104252b = c25490c.m104252b();
        String strM104240a = m104240a(str, c25490c);
        if (this.f97088a) {
            Log.m104359i("efs.px.api", "Upload file, url is ".concat(String.valueOf(strM104240a)));
        }
        HashMap map = new HashMap(1);
        map.put("wpk-header", strM104252b);
        C25539d c25539dM104393a = new C25539d(strM104240a).m104393a(map);
        c25539dM104393a.f97276a.f97271d = file;
        C25539d c25539dM104392a = c25539dM104393a.m104392a("type", c25490c.f97098h);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c25490c.f97105o);
        return c25539dM104392a.m104392a("size", sb2.toString()).m104392a("flow_limit", Boolean.toString(z11)).m104391a(C25491d.m104253a()).m104390a().m104389b();
    }

    @NonNull
    /* renamed from: a */
    public final HttpResponse m104244a(@NonNull String str, @NonNull C25490c c25490c, @NonNull byte[] bArr, boolean z11) {
        String strM104252b = c25490c.m104252b();
        String strM104240a = m104240a(str, c25490c);
        if (this.f97088a) {
            Log.m104359i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(strM104240a)));
        }
        HashMap map = new HashMap(1);
        map.put("wpk-header", strM104252b);
        C25539d c25539dM104393a = new C25539d(strM104240a).m104393a(map);
        C25537b c25537b = c25539dM104393a.f97276a;
        c25537b.f97270c = bArr;
        c25537b.f97274g = true;
        C25539d c25539dM104392a = c25539dM104393a.m104392a("type", c25490c.f97098h);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c25490c.f97105o);
        return c25539dM104392a.m104392a("size", sb2.toString()).m104392a("flow_limit", Boolean.toString(z11)).m104391a(C25491d.m104253a()).m104390a().m104389b();
    }

    /* renamed from: a */
    private static String m104240a(@NonNull String str, @NonNull C25490c c25490c) {
        String str2;
        byte b11 = c25490c.f97097g;
        if (b11 == 1) {
            str2 = "/apm_logs";
        } else if (b11 == 2) {
            str2 = "/perf_upload";
        } else if (b11 != 3) {
            str2 = "/api/v1/raw/upload";
        } else {
            str2 = "/api/v1/mix/upload";
        }
        return str + str2;
    }

    /* renamed from: a */
    public static void m104241a(@Nullable HttpResponse httpResponse) {
        if (httpResponse == null || !httpResponse.succ || TextUtils.isEmpty(httpResponse.data)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(httpResponse.data);
            String strOptString = jSONObject.optString("code", "-1");
            httpResponse.setBizCode(strOptString);
            if (!"0".equals(strOptString)) {
                httpResponse.succ = false;
            }
            if (jSONObject.has("cver")) {
                ((Map) httpResponse.extra).put("cver", jSONObject.getString("cver"));
            }
            long j11 = jSONObject.getLong("stm") * 1000;
            if (Math.abs(j11 - m104242b()) > 1500000) {
                f97087b = j11 - SystemClock.elapsedRealtime();
            }
        } catch (Throwable th2) {
            Log.m104356e("efs.px.api", "checkPxReturn error", th2);
        }
    }
}
