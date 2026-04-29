package com.baidu.mshield.p136x0.p140e;

import android.text.TextUtils;
import com.baidu.mshield.p136x0.p138d.C4555d;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4563a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public static C4563a f12683a = new C4563a();

    /* renamed from: b */
    public Thread.UncaughtExceptionHandler f12684b;

    /* renamed from: c */
    public boolean f12685c;

    /* renamed from: d */
    public InterfaceC4564b f12686d;

    /* renamed from: a */
    public static C4563a m12364a() {
        return f12683a;
    }

    /* renamed from: b */
    public synchronized void m12367b() {
        try {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f12684b;
            if (uncaughtExceptionHandler != null) {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                this.f12684b = null;
            }
        } finally {
        }
    }

    /* renamed from: a */
    public synchronized void m12366a(InterfaceC4564b interfaceC4564b) {
        this.f12686d = interfaceC4564b;
        if (interfaceC4564b == null) {
            return;
        }
        if (interfaceC4564b.mo12345a()) {
            if (this.f12685c) {
                return;
            }
            this.f12685c = true;
            this.f12684b = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            String strM12365a = m12365a(th);
            if (!TextUtils.isEmpty(strM12365a) && (strM12365a.contains("mshield") || strM12365a.contains("WebViewProvider") || strM12365a.contains("createWebView"))) {
                InterfaceC4564b interfaceC4564b = this.f12686d;
                if (interfaceC4564b != null) {
                    interfaceC4564b.mo12344a(strM12365a);
                }
            }
        } catch (Throwable th2) {
            C4555d.m12313a(th2);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f12684b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* renamed from: a */
    public final String m12365a(Throwable th) {
        PrintWriter printWriter;
        try {
            StringWriter stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                String string = stringWriter.toString();
                printWriter.close();
                return string;
            } catch (Throwable unused) {
                if (printWriter == null) {
                    return "";
                }
                printWriter.close();
                return "";
            }
        } catch (Throwable unused2) {
            printWriter = null;
        }
    }
}
