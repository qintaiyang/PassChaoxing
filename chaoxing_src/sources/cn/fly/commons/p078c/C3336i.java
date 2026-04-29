package cn.fly.commons.p078c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import cn.fly.commons.C3388o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.c.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3336i extends AbstractC3335h {

    /* renamed from: c */
    private a f4926c;

    /* renamed from: d */
    private BroadcastReceiver f4927d;

    /* renamed from: cn.fly.commons.c.i$a */
    public static class a {

        /* renamed from: a */
        private String f4929a;

        /* renamed from: b */
        private long f4930b;

        /* renamed from: c */
        private String f4931c;

        /* renamed from: a */
        public void m6625a(long j11) {
            this.f4930b = j11;
        }

        public a(String str) {
            this.f4929a = str;
        }

        /* renamed from: a */
        public void m6626a(String str) {
            this.f4931c = str;
        }

        /* renamed from: a */
        public boolean m6627a() {
            return this.f4930b > System.currentTimeMillis();
        }
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: d */
    public synchronized String mo6618d() {
        Context context = this.f4917a;
        if (context == null) {
            return null;
        }
        return m6621a(context.getApplicationContext(), this.f4926c, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0081 A[EXC_TOP_SPLITTER, PHI: r9
  0x0081: PHI (r9v3 android.database.Cursor) = (r9v2 android.database.Cursor), (r9v5 android.database.Cursor) binds: [B:36:0x008f, B:30:0x007f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m6621a(Context context, a aVar, boolean z11) {
        Throwable th2;
        Cursor cursorQuery;
        String string;
        if (aVar == null) {
            return null;
        }
        if (!z11 && aVar.m6627a()) {
            return aVar.f4931c;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse(C3388o.m6899a("036c]dkAeifeikllc;dkdfdldf%fVdigddgdlef1gLecdf0f*dldk3jfe+didcfidceh+l")), null, null, new String[]{aVar.f4929a}, null);
        } catch (Throwable th3) {
            th2 = th3;
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Throwable unused) {
                }
            }
            return null;
        }
        try {
            cursorQuery.moveToFirst();
            int columnIndex = cursorQuery.getColumnIndex(C3388o.m6899a("005Hdd'dg'dgNf"));
            if (columnIndex >= 0) {
                string = cursorQuery.getString(columnIndex);
                aVar.m6626a(string);
            } else {
                string = null;
            }
            if (!z11) {
                int columnIndex2 = cursorQuery.getColumnIndex(C3388o.m6899a("007f+eiJj5didj!f]dc"));
                if (columnIndex2 >= 0) {
                    aVar.m6625a(cursorQuery.getLong(columnIndex2));
                }
                int columnIndex3 = cursorQuery.getColumnIndex(C3388o.m6899a("004cTdkdc,f"));
                if (columnIndex3 >= 0 && cursorQuery.getInt(columnIndex3) != 1000) {
                    m6622e();
                }
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused2) {
            }
            return string;
        } catch (Throwable th4) {
            th2 = th4;
            try {
                FlyLog.getInstance().m7920d(th2);
                if (cursorQuery != null) {
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: e */
    private void m6622e() {
        try {
            if (this.f4927d == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(C3388o.m6899a("044c6dkdfdldf?f0digddgdlef,g(ecdf9f7dldkBjfe,didcdlfdedfceeghegdhghglgiegdheefldhedfkfdegidgi"));
                this.f4927d = new BroadcastReceiver() { // from class: cn.fly.commons.c.i.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra;
                        ArrayList<String> stringArrayListExtra;
                        if (context == null || intent == null) {
                            return;
                        }
                        try {
                            boolean zContains = false;
                            if (intent.getIntExtra(C3388o.m6899a("016)dk.jfe+eedcegdkGiNdiefecgc<gd5ej"), 0) == 2 && (stringArrayListExtra = intent.getStringArrayListExtra(C3388o.m6899a("017=dk]jfe)eedcgl^dcQehSdSej6fVfedifi9i"))) != null) {
                                zContains = stringArrayListExtra.contains(context.getPackageName());
                            }
                            if (zContains && (stringExtra = intent.getStringExtra(C3388o.m6899a("010Hdk8jfe)eedcfcecOjf"))) != null && stringExtra.equals(C3388o.m6899a("0048dk!d.didc"))) {
                                C3336i.this.f4926c.m6625a(0L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                if (C3479DH.SyncMtd.getOSVersionIntForFly() < 33) {
                    this.f4917a.registerReceiver(this.f4927d, intentFilter, C3388o.m6899a("048c1dkdfdldf2f:digddgdlefYgCecdf*f(dldk$jfeDdidcdlWjfVdjdfdififididk6e0dlghglgiegdheefldhedfkfdegidgi"), null);
                } else {
                    this.f4917a.registerReceiver(this.f4927d, intentFilter, C3388o.m6899a("048c=dkdfdldfWf%digddgdlef5gCecdf7f5dldkSjfe:didcdl_jf@djdfdififididk_e!dlghglgiegdheefldhedfkfdegidgi"), null, 4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public C3336i(Context context) {
        super(context);
        this.f4926c = new a(C3388o.m6899a("004Pdk<d3didc"));
    }
}
