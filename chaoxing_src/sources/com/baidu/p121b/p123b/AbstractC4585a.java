package com.baidu.p121b.p123b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.p121b.C4624h;
import com.baidu.p121b.p130e.C4618a;
import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.b.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4585a {

    /* renamed from: a */
    public static Comparator f10006a = new C4586b();

    /* renamed from: b */
    protected a f10007b;

    /* renamed from: c */
    protected C4618a.a f10008c;

    /* renamed from: d */
    private final String f10009d;

    /* renamed from: e */
    private long f10010e;

    /* renamed from: com.baidu.b.b.a$a */
    public static class a {

        /* renamed from: a */
        public Context f10011a;

        /* renamed from: b */
        public C4618a f10012b;
    }

    /* renamed from: com.baidu.b.b.a$b */
    public static abstract class b {

        /* renamed from: a */
        private C4618a.a f10013a;

        /* renamed from: b */
        private String f10014b;

        /* renamed from: c */
        private String f10015c;

        /* renamed from: d */
        private boolean f10016d = true;

        /* renamed from: a */
        public abstract void mo12410a(JSONObject jSONObject) throws JSONException;

        /* renamed from: a */
        public void m12411a(boolean z11) {
            this.f10016d = z11;
        }

        /* renamed from: b */
        public abstract void mo12413b(JSONObject jSONObject) throws JSONException;

        /* renamed from: b */
        public boolean m12414b() {
            if (this.f10016d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    mo12413b(jSONObject);
                    this.f10013a.m12564a(this.f10015c, jSONObject.toString(), true);
                    m12411a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        /* renamed from: a */
        public boolean m12412a() {
            String strM12562a = this.f10013a.m12562a(this.f10015c, true);
            if (!TextUtils.isEmpty(strM12562a)) {
                try {
                    mo12410a(new JSONObject(strM12562a));
                    m12411a(false);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public b(C4618a.a aVar, String str) {
            this.f10013a = aVar;
            this.f10014b = str;
            this.f10015c = "target-pkg-" + Base64.encodeToString(str.getBytes(), 3);
        }
    }

    /* renamed from: com.baidu.b.b.a$c */
    public static class c {
    }

    /* renamed from: com.baidu.b.b.a$d */
    public static class d {

        /* renamed from: a */
        public boolean f10017a;
    }

    /* renamed from: com.baidu.b.b.a$e */
    public static class e {

        /* renamed from: a */
        public C4624h.a f10018a;

        /* renamed from: b */
        public int f10019b;

        /* renamed from: c */
        public Exception f10020c;

        /* renamed from: a */
        public static e m12415a() {
            return new e(-1, null, null);
        }

        /* renamed from: a */
        public static e m12416a(int i11) {
            return new e(i11, null, null);
        }

        /* renamed from: b */
        public boolean m12418b() {
            return this.f10019b == 0;
        }

        public e(int i11, C4624h.a aVar, Exception exc) {
            this.f10019b = i11;
            this.f10018a = aVar;
            this.f10020c = exc;
        }

        /* renamed from: a */
        public static e m12417a(C4624h.a aVar) {
            return new e(0, aVar, null);
        }
    }

    /* renamed from: a */
    public abstract e mo12405a(String str, d dVar);

    /* renamed from: a */
    public String m12406a() {
        return this.f10009d;
    }

    /* renamed from: a */
    public abstract void mo12408a(c cVar);

    /* renamed from: a */
    public final void m12407a(a aVar) {
        this.f10007b = aVar;
        this.f10008c = aVar.f10012b.m12559b().m12561a("cs");
    }

    /* renamed from: b */
    public long m12409b() {
        return this.f10010e;
    }

    public AbstractC4585a(String str, long j11) {
        this.f10009d = str;
        this.f10010e = j11;
    }
}
