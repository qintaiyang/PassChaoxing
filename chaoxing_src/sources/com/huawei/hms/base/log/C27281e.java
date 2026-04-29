package com.huawei.hms.base.log;

import android.os.Process;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import io.noties.markwon.ext.latex.C34207e;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.base.log.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27281e {

    /* renamed from: b */
    private String f102729b;

    /* renamed from: c */
    private String f102730c;

    /* renamed from: d */
    private int f102731d;

    /* renamed from: g */
    private String f102734g;

    /* renamed from: h */
    private int f102735h;

    /* renamed from: i */
    private int f102736i;

    /* renamed from: j */
    private int f102737j;

    /* renamed from: a */
    private final StringBuilder f102728a = new StringBuilder();

    /* renamed from: e */
    private long f102732e = 0;

    /* renamed from: f */
    private long f102733f = 0;

    /* renamed from: a */
    public static String m109640a(int i11) {
        return i11 != 3 ? i11 != 4 ? i11 != 5 ? i11 != 6 ? String.valueOf(i11) : ExifInterface.LONGITUDE_EAST : ExifInterface.LONGITUDE_WEST : "I" : "D";
    }

    /* renamed from: b */
    private C27281e m109642b() {
        this.f102732e = System.currentTimeMillis();
        Thread threadCurrentThread = Thread.currentThread();
        this.f102733f = threadCurrentThread.getId();
        this.f102735h = Process.myPid();
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        int length = stackTrace.length;
        int i11 = this.f102737j;
        if (length > i11) {
            StackTraceElement stackTraceElement = stackTrace[i11];
            this.f102734g = stackTraceElement.getFileName();
            this.f102736i = stackTraceElement.getLineNumber();
        }
        return this;
    }

    /* renamed from: c */
    public String m109647c() {
        StringBuilder sb2 = new StringBuilder();
        m109643b(sb2);
        return sb2.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        m109643b(sb2);
        m109641a(sb2);
        return sb2.toString();
    }

    public C27281e(int i11, String str, int i12, String str2) {
        this.f102730c = "HMS";
        this.f102737j = i11;
        this.f102729b = str;
        this.f102731d = i12;
        if (str2 != null) {
            this.f102730c = str2;
        }
        m109642b();
    }

    /* renamed from: a */
    public <T> C27281e m109644a(T t11) {
        this.f102728a.append(t11);
        return this;
    }

    /* renamed from: a */
    public C27281e m109645a(Throwable th2) {
        m109644a((C27281e) '\n').m109644a((C27281e) Log.getStackTraceString(th2));
        return this;
    }

    /* renamed from: a */
    public String m109646a() {
        StringBuilder sb2 = new StringBuilder();
        m109641a(sb2);
        return sb2.toString();
    }

    /* renamed from: b */
    private StringBuilder m109643b(StringBuilder sb2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());
        sb2.append('[');
        sb2.append(simpleDateFormat.format(Long.valueOf(this.f102732e)));
        String strM109640a = m109640a(this.f102731d);
        sb2.append(C34207e.f129636e);
        sb2.append(strM109640a);
        sb2.append('/');
        sb2.append(this.f102730c);
        sb2.append('/');
        sb2.append(this.f102729b);
        sb2.append(C34207e.f129636e);
        sb2.append(this.f102735h);
        sb2.append(':');
        sb2.append(this.f102733f);
        sb2.append(C34207e.f129636e);
        sb2.append(this.f102734g);
        sb2.append(':');
        sb2.append(this.f102736i);
        sb2.append(']');
        return sb2;
    }

    /* renamed from: a */
    private StringBuilder m109641a(StringBuilder sb2) {
        sb2.append(C34207e.f129636e);
        sb2.append(this.f102728a.toString());
        return sb2;
    }
}
