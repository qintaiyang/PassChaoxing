package cn.fly.commons.p030c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import cn.fly.commons.C2789o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.c.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2737i extends AbstractC2736h {

    /* renamed from: c */
    private a f2977c;

    /* renamed from: d */
    private BroadcastReceiver f2978d;

    /* renamed from: cn.fly.commons.c.i$a */
    public static class a {

        /* renamed from: a */
        private String f2980a;

        /* renamed from: b */
        private long f2981b;

        /* renamed from: c */
        private String f2982c;

        /* renamed from: a */
        public void m3055a(long j2) {
            this.f2981b = j2;
        }

        public a(String str) {
            this.f2980a = str;
        }

        /* renamed from: a */
        public void m3056a(String str) {
            this.f2982c = str;
        }

        /* renamed from: a */
        public boolean m3057a() {
            return this.f2981b > System.currentTimeMillis();
        }
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: d */
    public synchronized String mo3048d() {
        Context context = this.f2968a;
        if (context == null) {
            return null;
        }
        return m3051a(context.getApplicationContext(), this.f2977c, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0081 A[EXC_TOP_SPLITTER, PHI: r9
  0x0081: PHI (r9v3 android.database.Cursor) = (r9v2 android.database.Cursor), (r9v5 android.database.Cursor) binds: [B:36:0x008f, B:30:0x007f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m3051a(Context context, a aVar, boolean z) {
        Throwable th;
        Cursor cursorQuery;
        String string;
        if (aVar == null) {
            return null;
        }
        if (!z && aVar.m3057a()) {
            return aVar.f2982c;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse(C2789o.m3336a("036c]dkAeifeikllc;dkdfdldf%fVdigddgdlef1gLecdf0f*dldk3jfe+didcfidceh+l")), null, null, new String[]{aVar.f2980a}, null);
        } catch (Throwable th2) {
            th = th2;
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
            int columnIndex = cursorQuery.getColumnIndex(C2789o.m3336a("005Hdd'dg'dgNf"));
            if (columnIndex >= 0) {
                string = cursorQuery.getString(columnIndex);
                aVar.m3056a(string);
            } else {
                string = null;
            }
            if (!z) {
                int columnIndex2 = cursorQuery.getColumnIndex(C2789o.m3336a("007f+eiJj5didj!f]dc"));
                if (columnIndex2 >= 0) {
                    aVar.m3055a(cursorQuery.getLong(columnIndex2));
                }
                int columnIndex3 = cursorQuery.getColumnIndex(C2789o.m3336a("004cTdkdc,f"));
                if (columnIndex3 >= 0 && cursorQuery.getInt(columnIndex3) != 1000) {
                    m3052e();
                }
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused2) {
            }
            return string;
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().d(th);
                if (cursorQuery != null) {
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: e */
    private void m3052e() {
        try {
            if (this.f2978d == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(C2789o.m3336a("044c6dkdfdldf?f0digddgdlef,g(ecdf9f7dldkBjfe,didcdlfdedfceeghegdhghglgiegdheefldhedfkfdegidgi"));
                this.f2978d = new BroadcastReceiver() { // from class: cn.fly.commons.c.i.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra;
                        ArrayList<String> stringArrayListExtra;
                        if (context == null || intent == null) {
                            return;
                        }
                        try {
                            boolean zContains = false;
                            if (intent.getIntExtra(C2789o.m3336a("016)dk.jfe+eedcegdkGiNdiefecgc<gd5ej"), 0) == 2 && (stringArrayListExtra = intent.getStringArrayListExtra(C2789o.m3336a("017=dk]jfe)eedcgl^dcQehSdSej6fVfedifi9i"))) != null) {
                                zContains = stringArrayListExtra.contains(context.getPackageName());
                            }
                            if (zContains && (stringExtra = intent.getStringExtra(C2789o.m3336a("010Hdk8jfe)eedcfcecOjf"))) != null && stringExtra.equals(C2789o.m3336a("0048dk!d.didc"))) {
                                C2737i.this.f2977c.m3055a(0L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                if (DH.SyncMtd.getOSVersionIntForFly() < 33) {
                    this.f2968a.registerReceiver(this.f2978d, intentFilter, C2789o.m3336a("048c1dkdfdldf2f:digddgdlefYgCecdf*f(dldk$jfeDdidcdlWjfVdjdfdififididk6e0dlghglgiegdheefldhedfkfdegidgi"), null);
                } else {
                    this.f2968a.registerReceiver(this.f2978d, intentFilter, C2789o.m3336a("048c=dkdfdldfWf%digddgdlef5gCecdf7f5dldkSjfe:didcdl_jf@djdfdififididk_e!dlghglgiegdheefldhedfkfdegidgi"), null, 4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public C2737i(Context context) {
        super(context);
        this.f2977c = new a(C2789o.m3336a("004Pdk<d3didc"));
    }
}
