package com.baidu.mapsdkplatform.comapi.p117a.p118a;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.a.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4443a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static int f12133a = 10240;

    /* renamed from: b */
    private static volatile boolean f12134b;

    /* renamed from: c */
    private String f12135c;

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f12136d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.a.a.a$b */
    public static class b {

        /* renamed from: a */
        private static final C4443a f12137a = new C4443a();
    }

    /* renamed from: a */
    public static C4443a m11531a() {
        return b.f12137a;
    }

    private C4443a() {
        this.f12135c = "";
        this.f12136d = Thread.getDefaultUncaughtExceptionHandler();
    }

    /* renamed from: a */
    public void m11533a(String str) {
        this.f12135c = str;
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof C4443a) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (f12134b) {
            return;
        }
        f12134b = true;
        m11532a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f12136d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* renamed from: a */
    private void m11532a(Throwable th) {
        String str;
        if (th == null) {
            return;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            Throwable cause = th.getCause();
            if (cause != null) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            String string = stringWriter.toString();
            if (string.isEmpty()) {
                return;
            }
            int length = string.length();
            int i9 = f12133a;
            if (length > i9) {
                string = string.substring(0, i9);
            }
            if (string.contains("BDMapSDKException")) {
                return;
            }
            if ((string.contains("com.baidu.platform") || string.contains("com.baidu.mapsdkplatform") || string.contains("com.baidu.baidunavis") || string.contains("com.baidu.navisdk") || string.contains("com.baidu.navcore")) && (str = this.f12135c) != null && !str.isEmpty()) {
                C4444b.m11544c().m11550a(this.f12135c + (System.currentTimeMillis() / 1000) + ".txt", string);
            }
        } catch (Exception unused) {
        }
    }
}
