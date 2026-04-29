package com.efs.sdk.p290pa.p291a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.p290pa.InterfaceC25711PA;
import com.efs.sdk.p290pa.PAANRListener;
import com.efs.sdk.p290pa.PAMsgListener;
import com.efs.sdk.p290pa.p291a.C25715b;
import com.efs.sdk.p290pa.p291a.C25720g;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.pa.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25716c implements InterfaceC25711PA {

    /* renamed from: a */
    private boolean f98402a;

    /* renamed from: c */
    private C25718e f98404c;

    /* renamed from: d */
    private C25719f f98405d;

    /* renamed from: e */
    private C25714a f98406e;

    /* renamed from: h */
    private boolean f98409h;

    /* renamed from: i */
    private boolean f98410i;

    /* renamed from: b */
    private Looper f98403b = Looper.myLooper();

    /* renamed from: f */
    private C25715b f98407f = new C25715b();

    /* renamed from: g */
    private C25720g f98408g = new C25720g();

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener) {
        registerPAANRListener(context, pAANRListener, C23470c.f86893b);
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void stop() {
        this.f98409h = false;
        this.f98403b.setMessageLogging(null);
        C25714a c25714a = this.f98406e;
        if (c25714a != null) {
            c25714a.f98382f = true;
            c25714a.f98383g.removeCallbacksAndMessages(null);
            c25714a.f98377a = true;
        }
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void enableDumpToFile(String str) throws IOException {
        FileOutputStream fileOutputStream;
        C25719f c25719f = this.f98405d;
        if (c25719f == null || str == null || str.trim().length() == 0) {
            return;
        }
        c25719f.f98419c = str;
        if (c25719f.f98420d == null) {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Exception unused) {
                fileOutputStream = null;
            }
            try {
                c25719f.f98420d = new BufferedOutputStream(fileOutputStream);
            } catch (Exception unused2) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception unused3) {
                    }
                }
            }
        }
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void enableLog(boolean z11) {
        this.f98402a = z11;
        this.f98407f.f98396b = z11;
        this.f98408g.f98422b = z11;
        C25719f c25719f = this.f98405d;
        if (c25719f != null) {
            c25719f.f98418b = z11;
        }
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final int endCalFPS(String str) {
        if (!this.f98409h) {
            return -1;
        }
        C25715b c25715b = this.f98407f;
        if (str != null && str.trim().length() != 0) {
            C25715b.a aVar = c25715b.f98395a.get(str);
            if (aVar == null) {
                return 0;
            }
            View view = aVar.f98400d;
            if (view != null && aVar.f98399c != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(aVar.f98399c);
            }
            c25715b.f98395a.remove(str);
            int iCurrentTimeMillis = (int) (aVar.f98398b / ((System.currentTimeMillis() - aVar.f98397a) / 1000.0f));
            i = iCurrentTimeMillis > 0 ? iCurrentTimeMillis : 0;
            if (c25715b.f98396b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",fps=" + i);
            }
        }
        return i;
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final long endCalTime(String str) {
        if (!this.f98409h) {
            return -1L;
        }
        C25720g c25720g = this.f98408g;
        long jCurrentTimeMillis = 0;
        if (str != null && str.trim().length() != 0) {
            C25720g.a aVar = c25720g.f98421a.get(str);
            if (aVar == null) {
                return 0L;
            }
            c25720g.f98421a.remove(str);
            jCurrentTimeMillis = System.currentTimeMillis() - aVar.f98423a;
            if (c25720g.f98422b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",consumeTime=" + jCurrentTimeMillis);
            }
        }
        return jCurrentTimeMillis;
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j11) {
        registerPAANRListener(context, pAANRListener, j11, Looper.getMainLooper().getThread());
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void registerPAMsgListener(PAMsgListener pAMsgListener) {
        if (this.f98404c == null) {
            this.f98404c = new C25718e();
        }
        this.f98403b.setMessageLogging(this.f98404c);
        if (this.f98405d == null) {
            this.f98405d = new C25719f();
        }
        C25719f c25719f = this.f98405d;
        c25719f.f98418b = this.f98402a;
        c25719f.f98417a = pAMsgListener;
        this.f98404c.f98411a.add(c25719f);
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void start() {
        if (this.f98410i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            this.f98409h = true;
            C25718e c25718e = this.f98404c;
            if (c25718e != null) {
                this.f98403b.setMessageLogging(c25718e);
            }
            C25714a c25714a = this.f98406e;
            if (c25714a == null || !c25714a.f98382f) {
                return;
            }
            c25714a.f98382f = false;
            c25714a.f98383g.post(c25714a.f98389m);
            c25714a.f98386j = SystemClock.uptimeMillis();
        }
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void startCalFPS(String str, View view) {
        if (this.f98409h) {
            C25715b c25715b = this.f98407f;
            if (str == null || str.trim().length() == 0 || view == null || c25715b.f98395a.get(str) != null) {
                return;
            }
            C25715b.a aVar = new C25715b.a((byte) 0);
            aVar.f98400d = view;
            C25715b.a.AnonymousClass1 anonymousClass1 = new ViewTreeObserver.OnPreDrawListener() { // from class: com.efs.sdk.pa.a.b.a.1
                public AnonymousClass1() {
                }

                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    a.this.f98398b++;
                    return true;
                }
            };
            aVar.f98399c = anonymousClass1;
            aVar.f98400d.getViewTreeObserver().addOnPreDrawListener(anonymousClass1);
            aVar.f98397a = System.currentTimeMillis();
            c25715b.f98395a.put(str, aVar);
        }
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void startCalTime(String str) {
        if (this.f98409h) {
            C25720g c25720g = this.f98408g;
            if (str == null || str.trim().length() == 0 || c25720g.f98421a.get(str) != null) {
                return;
            }
            C25720g.a aVar = new C25720g.a((byte) 0);
            aVar.f98423a = System.currentTimeMillis();
            c25720g.f98421a.put(str, aVar);
        }
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void unRegisterPAMsgListener() {
        C25719f c25719f = this.f98405d;
        if (c25719f != null) {
            c25719f.f98417a = null;
        }
        C25718e c25718e = this.f98404c;
        if (c25718e != null) {
            c25718e.f98411a.remove(c25719f);
        }
    }

    public C25716c(boolean z11) {
        this.f98410i = z11;
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j11, Thread thread) {
        if (this.f98406e == null) {
            if (thread != null) {
                this.f98406e = new C25714a((Application) context.getApplicationContext(), j11);
            } else {
                this.f98406e = new C25714a((Application) context.getApplicationContext(), j11, false);
            }
        }
        this.f98406e.f98384h = pAANRListener;
    }

    @Override // com.efs.sdk.p290pa.InterfaceC25711PA
    public final void unregisterPAANRListener() {
    }
}
