package cn.fly.commons.p030c;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.fly.commons.C2789o;
import cn.fly.commons.C2798x;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.c.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2744p extends AbstractC2736h {

    /* renamed from: c */
    private a f2987c;

    /* renamed from: d */
    private String f2988d;

    /* renamed from: cn.fly.commons.c.p$a */
    public static class a extends ContentObserver {

        /* renamed from: a */
        private int f2989a;

        /* renamed from: b */
        private C2744p f2990b;

        public a(C2744p c2744p, int i2) {
            super(null);
            this.f2989a = i2;
            this.f2990b = c2744p;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            C2744p c2744p = this.f2990b;
            if (c2744p != null) {
                c2744p.m3063a(z, this.f2989a);
            }
        }
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: b */
    public AbstractC2736h.b mo3027b() {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3066a(0);
        return bVar;
    }

    /* renamed from: c */
    private void m3065c(int i2) {
        if (i2 == 0 && this.f2987c == null) {
            this.f2987c = new a(this, 0);
            this.f2968a.getContentResolver().registerContentObserver(Uri.parse(m3064b(0)), true, this.f2987c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003c A[EXC_TOP_SPLITTER, PHI: r2
  0x003c: PHI (r2v2 android.database.Cursor) = (r2v1 android.database.Cursor), (r2v4 android.database.Cursor) binds: [B:22:0x004c, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m3066a(int i2) {
        Cursor cursorQuery;
        String strM3064b = m3064b(i2);
        if (strM3064b == null) {
            return null;
        }
        try {
            cursorQuery = this.f2968a.getContentResolver().query(Uri.parse(strM3064b), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(C2789o.m3336a("005]dd?dgQdg=f")));
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            m3065c(i2);
                        } catch (Throwable unused2) {
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        FlyLog.getInstance().d(th);
                        if (cursorQuery != null) {
                        }
                        m3065c(i2);
                        return null;
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
        }
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        try {
            m3065c(i2);
        } catch (Throwable unused4) {
        }
        return null;
    }

    public C2744p(Context context) {
        super(context);
        this.f2987c = null;
        this.f2988d = "100215079";
        if (!TextUtils.isEmpty(C2798x.f3235l)) {
            this.f2988d = C2798x.f3235l;
        }
        FlyLog.getInstance().d("oamt vivo appid: " + this.f2988d, new Object[0]);
    }

    /* renamed from: b */
    private String m3064b(int i2) {
        if (i2 == 0) {
            return C2789o.m3336a("051cKdk-eifeikllcZdkdfdldddidddkdldddffidleedcgldjdkdddidc?f=djOl;eedc$fei@diefdi=fKdjeedcClZghfdeefl");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3063a(boolean z, int i2) {
        try {
            String strM3066a = m3066a(i2);
            if (i2 == 0) {
                m3046a(strM3066a);
            }
        } catch (Throwable unused) {
        }
    }
}
