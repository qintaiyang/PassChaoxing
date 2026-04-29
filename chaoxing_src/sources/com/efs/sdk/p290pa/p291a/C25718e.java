package com.efs.sdk.p290pa.p291a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.pa.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25718e implements Printer {

    /* renamed from: f */
    private long f98416f;

    /* renamed from: b */
    private boolean f98412b = false;

    /* renamed from: c */
    private String f98413c = null;

    /* renamed from: d */
    private long f98414d = -1;

    /* renamed from: e */
    private long f98415e = -1;

    /* renamed from: a */
    Vector<InterfaceC25717d> f98411a = new Vector<>();

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.f98414d = SystemClock.elapsedRealtime();
            this.f98415e = SystemClock.currentThreadTimeMillis();
            this.f98413c = str;
            this.f98412b = true;
            Iterator<InterfaceC25717d> it = this.f98411a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return;
        }
        if (this.f98412b && str.startsWith("<")) {
            this.f98412b = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f98414d;
            if (jElapsedRealtime > this.f98416f) {
                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.f98415e;
                Iterator<InterfaceC25717d> it2 = this.f98411a.iterator();
                while (it2.hasNext()) {
                    it2.next().mo105124a(this.f98413c, jElapsedRealtime, jCurrentThreadTimeMillis);
                }
            }
        }
    }
}
