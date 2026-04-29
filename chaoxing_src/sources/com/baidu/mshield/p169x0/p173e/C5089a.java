package com.baidu.mshield.p169x0.p173e;

import android.text.TextUtils;
import com.baidu.mshield.p169x0.p171d.C5081d;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5089a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public static C5089a f14410a = new C5089a();

    /* renamed from: b */
    public Thread.UncaughtExceptionHandler f14411b;

    /* renamed from: c */
    public boolean f14412c;

    /* renamed from: d */
    public InterfaceC5090b f14413d;

    /* renamed from: a */
    public static C5089a m15645a() {
        return f14410a;
    }

    /* renamed from: b */
    public synchronized void m15648b() {
        try {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f14411b;
            if (uncaughtExceptionHandler != null) {
                Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
                this.f14411b = null;
            }
        } finally {
        }
    }

    /* renamed from: a */
    public synchronized void m15647a(InterfaceC5090b interfaceC5090b) {
        this.f14413d = interfaceC5090b;
        if (interfaceC5090b == null) {
            return;
        }
        if (interfaceC5090b.mo15626a()) {
            if (this.f14412c) {
                return;
            }
            this.f14412c = true;
            this.f14411b = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        try {
            String strM15646a = m15646a(th2);
            if (!TextUtils.isEmpty(strM15646a) && (strM15646a.contains("mshield") || strM15646a.contains("WebViewProvider") || strM15646a.contains("createWebView"))) {
                InterfaceC5090b interfaceC5090b = this.f14413d;
                if (interfaceC5090b != null) {
                    interfaceC5090b.mo15625a(strM15646a);
                }
            }
        } catch (Throwable th3) {
            C5081d.m15594a(th3);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f14411b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        }
    }

    /* renamed from: a */
    public final String m15646a(Throwable th2) {
        PrintWriter printWriter;
        try {
            StringWriter stringWriter = new StringWriter();
            printWriter = new PrintWriter(stringWriter);
            try {
                th2.printStackTrace(printWriter);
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
