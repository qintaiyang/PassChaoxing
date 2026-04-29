package cn.fly.commons.p045c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import cn.fly.commons.C2872o;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;
import java.util.ArrayList;

/* renamed from: cn.fly.commons.c.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2820i extends AbstractC2819h {

    /* renamed from: c */
    private a f3219c;

    /* renamed from: d */
    private BroadcastReceiver f3220d;

    /* renamed from: cn.fly.commons.c.i$a */
    public static class a {

        /* renamed from: a */
        private String f3222a;

        /* renamed from: b */
        private long f3223b;

        /* renamed from: c */
        private String f3224c;

        /* renamed from: a */
        public void m3334a(long j9) {
            this.f3223b = j9;
        }

        public a(String str) {
            this.f3222a = str;
        }

        /* renamed from: a */
        public void m3335a(String str) {
            this.f3224c = str;
        }

        /* renamed from: a */
        public boolean m3336a() {
            return this.f3223b > System.currentTimeMillis();
        }
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: d */
    public synchronized String mo3327d() {
        Context context = this.f3210a;
        if (context == null) {
            return null;
        }
        return m3330a(context.getApplicationContext(), this.f3219c, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0081 A[EXC_TOP_SPLITTER, PHI: r9
  0x0081: PHI (r9v3 android.database.Cursor) = (r9v2 android.database.Cursor), (r9v5 android.database.Cursor) binds: [B:36:0x008f, B:30:0x007f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m3330a(Context context, a aVar, boolean z9) {
        Throwable th;
        Cursor cursorQuery;
        String string;
        if (aVar == null) {
            return null;
        }
        if (!z9 && aVar.m3336a()) {
            return aVar.f3224c;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse(C2872o.m3608a("036c]dkAeifeikllc;dkdfdldf%fVdigddgdlef1gLecdf0f*dldk3jfe+didcfidceh+l")), null, null, new String[]{aVar.f3222a}, null);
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
            int columnIndex = cursorQuery.getColumnIndex(C2872o.m3608a("005Hdd'dg'dgNf"));
            if (columnIndex >= 0) {
                string = cursorQuery.getString(columnIndex);
                aVar.m3335a(string);
            } else {
                string = null;
            }
            if (!z9) {
                int columnIndex2 = cursorQuery.getColumnIndex(C2872o.m3608a("007f+eiJj5didj!f]dc"));
                if (columnIndex2 >= 0) {
                    aVar.m3334a(cursorQuery.getLong(columnIndex2));
                }
                int columnIndex3 = cursorQuery.getColumnIndex(C2872o.m3608a("004cTdkdc,f"));
                if (columnIndex3 >= 0 && cursorQuery.getInt(columnIndex3) != 1000) {
                    m3331e();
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
                FlyLog.getInstance().m4629d(th);
                if (cursorQuery != null) {
                }
                return null;
            } finally {
            }
        }
    }

    /* renamed from: e */
    private void m3331e() {
        try {
            if (this.f3220d == null) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(C2872o.m3608a("044c6dkdfdldf?f0digddgdlef,g(ecdf9f7dldkBjfe,didcdlfdedfceeghegdhghglgiegdheefldhedfkfdegidgi"));
                this.f3220d = new BroadcastReceiver() { // from class: cn.fly.commons.c.i.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra;
                        ArrayList<String> stringArrayListExtra;
                        if (context == null || intent == null) {
                            return;
                        }
                        try {
                            boolean zContains = false;
                            if (intent.getIntExtra(C2872o.m3608a("016)dk.jfe+eedcegdkGiNdiefecgc<gd5ej"), 0) == 2 && (stringArrayListExtra = intent.getStringArrayListExtra(C2872o.m3608a("017=dk]jfe)eedcgl^dcQehSdSej6fVfedifi9i"))) != null) {
                                zContains = stringArrayListExtra.contains(context.getPackageName());
                            }
                            if (zContains && (stringExtra = intent.getStringExtra(C2872o.m3608a("010Hdk8jfe)eedcfcecOjf"))) != null && stringExtra.equals(C2872o.m3608a("0048dk!d.didc"))) {
                                C2820i.this.f3219c.m3334a(0L);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                if (C2963DH.SyncMtd.getOSVersionIntForFly() < 33) {
                    this.f3210a.registerReceiver(this.f3220d, intentFilter, C2872o.m3608a("048c1dkdfdldf2f:digddgdlefYgCecdf*f(dldk$jfeDdidcdlWjfVdjdfdififididk6e0dlghglgiegdheefldhedfkfdegidgi"), null);
                } else {
                    this.f3210a.registerReceiver(this.f3220d, intentFilter, C2872o.m3608a("048c=dkdfdldfWf%digddgdlef5gCecdf7f5dldkSjfe:didcdl_jf@djdfdififididk_e!dlghglgiegdheefldhedfkfdegidgi"), null, 4);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public C2820i(Context context) {
        super(context);
        this.f3219c = new a(C2872o.m3608a("004Pdk<d3didc"));
    }
}
