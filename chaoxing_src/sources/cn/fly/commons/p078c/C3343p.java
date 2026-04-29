package cn.fly.commons.p078c;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.fly.commons.C3388o;
import cn.fly.commons.C3397x;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.c.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3343p extends AbstractC3335h {

    /* renamed from: c */
    private a f4936c;

    /* renamed from: d */
    private String f4937d;

    /* renamed from: cn.fly.commons.c.p$a */
    public static class a extends ContentObserver {

        /* renamed from: a */
        private int f4938a;

        /* renamed from: b */
        private C3343p f4939b;

        public a(C3343p c3343p, int i11) {
            super(null);
            this.f4938a = i11;
            this.f4939b = c3343p;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            C3343p c3343p = this.f4939b;
            if (c3343p != null) {
                c3343p.m6633a(z11, this.f4938a);
            }
        }
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: b */
    public AbstractC3335h.b mo6597b() {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6636a(0);
        return bVar;
    }

    /* renamed from: c */
    private void m6635c(int i11) {
        if (i11 == 0 && this.f4936c == null) {
            this.f4936c = new a(this, 0);
            this.f4917a.getContentResolver().registerContentObserver(Uri.parse(m6634b(0)), true, this.f4936c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003c A[EXC_TOP_SPLITTER, PHI: r2
  0x003c: PHI (r2v2 android.database.Cursor) = (r2v1 android.database.Cursor), (r2v4 android.database.Cursor) binds: [B:22:0x004c, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m6636a(int i11) {
        Cursor cursorQuery;
        String strM6634b = m6634b(i11);
        if (strM6634b == null) {
            return null;
        }
        try {
            cursorQuery = this.f4917a.getContentResolver().query(Uri.parse(strM6634b), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(C3388o.m6899a("005]dd?dgQdg=f")));
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            m6635c(i11);
                        } catch (Throwable unused2) {
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        FlyLog.getInstance().m7920d(th);
                        if (cursorQuery != null) {
                        }
                        m6635c(i11);
                        return null;
                    } finally {
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        try {
            m6635c(i11);
        } catch (Throwable unused4) {
        }
        return null;
    }

    public C3343p(Context context) {
        super(context);
        this.f4936c = null;
        this.f4937d = "100215079";
        if (!TextUtils.isEmpty(C3397x.f5184l)) {
            this.f4937d = C3397x.f5184l;
        }
        FlyLog.getInstance().m7919d("oamt vivo appid: " + this.f4937d, new Object[0]);
    }

    /* renamed from: b */
    private String m6634b(int i11) {
        if (i11 == 0) {
            return C3388o.m6899a("051cKdk-eifeikllcZdkdfdldddidddkdldddffidleedcgldjdkdddidc?f=djOl;eedc$fei@diefdi=fKdjeedcClZghfdeefl");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6633a(boolean z11, int i11) {
        try {
            String strM6636a = m6636a(i11);
            if (i11 == 0) {
                m6616a(strM6636a);
            }
        } catch (Throwable unused) {
        }
    }
}
