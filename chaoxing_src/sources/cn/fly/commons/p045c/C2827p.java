package cn.fly.commons.p045c;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import cn.fly.commons.C2872o;
import cn.fly.commons.C2881x;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.FlyLog;

/* renamed from: cn.fly.commons.c.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2827p extends AbstractC2819h {

    /* renamed from: c */
    private a f3229c;

    /* renamed from: d */
    private String f3230d;

    /* renamed from: cn.fly.commons.c.p$a */
    public static class a extends ContentObserver {

        /* renamed from: a */
        private int f3231a;

        /* renamed from: b */
        private C2827p f3232b;

        public a(C2827p c2827p, int i9) {
            super(null);
            this.f3231a = i9;
            this.f3232b = c2827p;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z9) {
            C2827p c2827p = this.f3232b;
            if (c2827p != null) {
                c2827p.m3342a(z9, this.f3231a);
            }
        }
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: b */
    public AbstractC2819h.b mo3306b() {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3345a(0);
        return bVar;
    }

    /* renamed from: c */
    private void m3344c(int i9) {
        if (i9 == 0 && this.f3229c == null) {
            this.f3229c = new a(this, 0);
            this.f3210a.getContentResolver().registerContentObserver(Uri.parse(m3343b(0)), true, this.f3229c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x003c A[EXC_TOP_SPLITTER, PHI: r2
  0x003c: PHI (r2v2 android.database.Cursor) = (r2v1 android.database.Cursor), (r2v4 android.database.Cursor) binds: [B:22:0x004c, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m3345a(int i9) {
        Cursor cursorQuery;
        String strM3343b = m3343b(i9);
        if (strM3343b == null) {
            return null;
        }
        try {
            cursorQuery = this.f3210a.getContentResolver().query(Uri.parse(strM3343b), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex(C2872o.m3608a("005]dd?dgQdg=f")));
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused) {
                        }
                        try {
                            m3344c(i9);
                        } catch (Throwable unused2) {
                        }
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        FlyLog.getInstance().m4629d(th);
                        if (cursorQuery != null) {
                        }
                        m3344c(i9);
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
            m3344c(i9);
        } catch (Throwable unused4) {
        }
        return null;
    }

    public C2827p(Context context) {
        super(context);
        this.f3229c = null;
        this.f3230d = "100215079";
        if (!TextUtils.isEmpty(C2881x.f3477l)) {
            this.f3230d = C2881x.f3477l;
        }
        FlyLog.getInstance().m4628d("oamt vivo appid: " + this.f3230d, new Object[0]);
    }

    /* renamed from: b */
    private String m3343b(int i9) {
        if (i9 == 0) {
            return C2872o.m3608a("051cKdk-eifeikllcZdkdfdldddidddkdldddffidleedcgldjdkdddidc?f=djOl;eedc$fei@diefdi=fKdjeedcClZghfdeefl");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3342a(boolean z9, int i9) {
        try {
            String strM3345a = m3345a(i9);
            if (i9 == 0) {
                m3325a(strM3345a);
            }
        } catch (Throwable unused) {
        }
    }
}
