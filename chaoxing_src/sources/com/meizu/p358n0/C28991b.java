package com.meizu.p358n0;

import android.content.Context;
import bf.C2967t;
import com.meizu.p348i0.C28954b;
import com.meizu.p362p0.C29003a;
import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29007e;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.n0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28991b {

    /* renamed from: k */
    private static final String f109099k = "b";

    /* renamed from: a */
    private String f109100a;

    /* renamed from: b */
    private String f109101b;

    /* renamed from: c */
    private String f109102c;

    /* renamed from: d */
    private int f109103d;

    /* renamed from: e */
    private final String f109104e = "SQLITE";

    /* renamed from: f */
    private final AtomicBoolean f109105f = new AtomicBoolean(false);

    /* renamed from: g */
    private long f109106g;

    /* renamed from: h */
    private final long f109107h;

    /* renamed from: i */
    private final long f109108i;

    /* renamed from: j */
    private final Context f109109j;

    /* renamed from: c */
    private Map m116040c() {
        return C29003a.m116077a("snowplow_session_vars", this.f109109j);
    }

    /* renamed from: g */
    private void m116043g() {
        this.f109102c = this.f109101b;
        this.f109101b = C29007e.m116092a();
        this.f109103d++;
        String str = f109099k;
        C29005c.m116084a(str, "Session information is updated:", new Object[0]);
        C29005c.m116084a(str, " + Session ID: %s", this.f109101b);
        C29005c.m116084a(str, " + Previous Session ID: %s", this.f109102c);
        C29005c.m116084a(str, " + Session Index: %s", Integer.valueOf(this.f109103d));
        m116041e();
    }

    /* renamed from: a */
    public void m116044a() {
        C29005c.m116084a(f109099k, "Checking and updating session information.", new Object[0]);
        if (C29007e.m116095a(this.f109106g, System.currentTimeMillis(), this.f109105f.get() ? this.f109108i : this.f109107h)) {
            return;
        }
        m116043g();
        m116042f();
    }

    /* renamed from: b */
    public C28954b m116045b() {
        C29005c.m116086c(f109099k, "Getting session context...", new Object[0]);
        m116042f();
        return new C28954b("client_session", m116046d());
    }

    /* renamed from: d */
    public Map m116046d() {
        HashMap map = new HashMap(8);
        map.put("userId", this.f109100a);
        map.put(C2967t.f3098i, this.f109101b);
        map.put("previousSessionId", this.f109102c);
        map.put("sessionIndex", Integer.valueOf(this.f109103d));
        map.put("storageMechanism", "SQLITE");
        return map;
    }

    public C28991b(long j11, long j12, TimeUnit timeUnit, Context context) {
        this.f109101b = null;
        this.f109103d = 0;
        this.f109107h = timeUnit.toMillis(j11);
        this.f109108i = timeUnit.toMillis(j12);
        this.f109109j = context;
        Map mapM116040c = m116040c();
        if (mapM116040c == null) {
            this.f109100a = C29007e.m116092a();
        } else {
            try {
                String string = mapM116040c.get("userId").toString();
                String string2 = mapM116040c.get(C2967t.f3098i).toString();
                int iIntValue = ((Integer) mapM116040c.get("sessionIndex")).intValue();
                this.f109100a = string;
                this.f109103d = iIntValue;
                this.f109101b = string2;
            } catch (Exception e11) {
                C29005c.m116085b(f109099k, "Exception occurred retrieving session info from file: %s", e11.getMessage());
            }
        }
        m116043g();
        m116042f();
        C29005c.m116086c(f109099k, "Tracker Session Object created.", new Object[0]);
    }

    /* renamed from: e */
    private boolean m116041e() {
        return C29003a.m116078a("snowplow_session_vars", m116046d(), this.f109109j);
    }

    /* renamed from: f */
    private void m116042f() {
        this.f109106g = System.currentTimeMillis();
    }
}
