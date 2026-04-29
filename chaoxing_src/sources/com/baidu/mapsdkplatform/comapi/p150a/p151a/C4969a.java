package com.baidu.mapsdkplatform.comapi.p150a.p151a;

import com.chaoxing.router.reader.bean.BookFormat;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4969a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static int f13860a = 10240;

    /* renamed from: b */
    private static volatile boolean f13861b;

    /* renamed from: c */
    private String f13862c;

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f13863d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.a.a.a$b */
    public static class b {

        /* renamed from: a */
        private static final C4969a f13864a = new C4969a();
    }

    /* renamed from: a */
    public static C4969a m14812a() {
        return b.f13864a;
    }

    private C4969a() {
        this.f13862c = "";
        this.f13863d = Thread.getDefaultUncaughtExceptionHandler();
    }

    /* renamed from: a */
    public void m14814a(String str) {
        this.f13862c = str;
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof C4969a) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        if (f13861b) {
            return;
        }
        f13861b = true;
        m14813a(th2);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f13863d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    /* renamed from: a */
    private void m14813a(Throwable th2) {
        String str;
        if (th2 == null) {
            return;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th2.printStackTrace(printWriter);
            Throwable cause = th2.getCause();
            if (cause != null) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            String string = stringWriter.toString();
            if (string.isEmpty()) {
                return;
            }
            int length = string.length();
            int i11 = f13860a;
            if (length > i11) {
                string = string.substring(0, i11);
            }
            if (string.contains("BDMapSDKException")) {
                return;
            }
            if ((string.contains("com.baidu.platform") || string.contains("com.baidu.mapsdkplatform") || string.contains("com.baidu.baidunavis") || string.contains("com.baidu.navisdk") || string.contains("com.baidu.navcore")) && (str = this.f13862c) != null && !str.isEmpty()) {
                C4970b.m14825c().m14831a(this.f13862c + (System.currentTimeMillis() / 1000) + BookFormat.FORMAT_TXT, string);
            }
        } catch (Exception unused) {
        }
    }
}
