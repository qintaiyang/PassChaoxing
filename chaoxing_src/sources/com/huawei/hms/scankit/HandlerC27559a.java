package com.huawei.hms.scankit;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p319p.C27662i8;
import com.huawei.hms.scankit.p319p.C27664j0;
import com.huawei.hms.scankit.p319p.C27718o4;
import com.huawei.hms.scankit.p319p.C27776u6;
import com.huawei.hms.scankit.p319p.C27784v5;
import com.huawei.hms.scankit.p319p.EnumC27685l1;
import com.huawei.hms.scankit.p319p.InterfaceC27619e5;
import com.huawei.hms.scankit.p319p.InterfaceC27629f5;
import com.huawei.hms.scankit.p319p.InterfaceC27785v6;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.scankit.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HandlerC27559a extends Handler implements InterfaceC27785v6 {

    /* renamed from: a */
    private final InterfaceC27629f5 f103651a;

    /* renamed from: b */
    private C27563d f103652b;

    /* renamed from: c */
    private final int f103653c;

    /* renamed from: d */
    private a f103654d;

    /* renamed from: e */
    private Context f103655e;

    /* renamed from: f */
    private final C27664j0 f103656f;

    /* renamed from: g */
    private final ViewfinderView f103657g;

    /* renamed from: h */
    private boolean f103658h;

    /* renamed from: i */
    private boolean f103659i;

    /* renamed from: j */
    private boolean f103660j;

    /* renamed from: k */
    private InterfaceC27619e5 f103661k;

    /* renamed from: l */
    private boolean f103662l;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.a$a */
    public enum a {
        PREVIEW,
        SUCCESS,
        DONE
    }

    public HandlerC27559a(Context context, ViewfinderView viewfinderView, InterfaceC27629f5 interfaceC27629f5, Collection<BarcodeFormat> collection, Map<EnumC27685l1, ?> map, String str, C27664j0 c27664j0, Rect rect, int i11, boolean z11, boolean z12) {
        this.f103657g = viewfinderView;
        this.f103651a = interfaceC27629f5;
        this.f103653c = i11;
        this.f103655e = context;
        C27563d c27563d = new C27563d(context, c27664j0, this, collection, map, str, this);
        this.f103652b = c27563d;
        c27563d.m110922a(rect);
        this.f103652b.m110923a(z12);
        this.f103652b.start();
        this.f103662l = z11;
        c27664j0.m111513a(new C27572j(this.f103652b));
        this.f103654d = a.SUCCESS;
        this.f103656f = c27664j0;
        c27664j0.m111533p();
        C27718o4.m111789a("scan-time", "start preview time:" + System.currentTimeMillis());
        m110865f();
        C27784v5.m112187a(null);
    }

    /* renamed from: a */
    public void m110855a(InterfaceC27619e5 interfaceC27619e5) {
        this.f103661k = interfaceC27619e5;
    }

    /* renamed from: b */
    public int m110859b() {
        return this.f103653c;
    }

    /* renamed from: c */
    public void m110861c(boolean z11) {
        this.f103658h = z11;
    }

    /* renamed from: b */
    private C27776u6 m110854b(C27776u6 c27776u6) {
        float fM112153b;
        float fM112154c;
        int iMax;
        Point pointM111504b = C27662i8.m111504b(this.f103655e);
        Point pointM111522e = this.f103656f.m111522e();
        int i11 = pointM111504b.x;
        int i12 = pointM111504b.y;
        if (i11 < i12) {
            fM112153b = (c27776u6.m112153b() * ((i11 * 1.0f) / pointM111522e.y)) - (Math.max(pointM111504b.x, pointM111522e.y) / 2.0f);
            fM112154c = c27776u6.m112154c() * ((i12 * 1.0f) / pointM111522e.x);
            iMax = Math.min(pointM111504b.y, pointM111522e.x);
        } else {
            fM112153b = (c27776u6.m112153b() * ((i11 * 1.0f) / pointM111522e.x)) - (Math.min(pointM111504b.y, pointM111522e.y) / 2.0f);
            fM112154c = c27776u6.m112154c() * ((i12 * 1.0f) / pointM111522e.y);
            iMax = Math.max(pointM111504b.x, pointM111522e.x);
        }
        return new C27776u6(fM112153b, fM112154c - (iMax / 2.0f));
    }

    /* renamed from: a */
    public boolean m110858a() {
        InterfaceC27619e5 interfaceC27619e5 = this.f103661k;
        if (interfaceC27619e5 != null) {
            return interfaceC27619e5.mo110950a();
        }
        return false;
    }

    /* renamed from: c */
    public boolean m110862c() {
        return this.f103659i;
    }

    /* renamed from: d */
    public boolean m110863d() {
        return this.f103660j;
    }

    /* renamed from: e */
    public void m110864e() throws InterruptedException {
        this.f103654d = a.DONE;
        this.f103656f.m111534q();
        Message.obtain(this.f103652b.m110921a(), C27555R.id.scankit_quit).sendToTarget();
        try {
            this.f103652b.m110924b();
            this.f103652b.join(50L);
        } catch (InterruptedException unused) {
            C27718o4.m111795e("CaptureHandler", "quitSynchronously   wait interrupt");
        }
        this.f103652b = null;
        removeMessages(C27555R.id.scankit_decode_succeeded);
        removeMessages(C27555R.id.scankit_decode_failed);
    }

    /* renamed from: f */
    public void m110865f() {
        if (this.f103654d == a.SUCCESS) {
            this.f103654d = a.PREVIEW;
            this.f103656f.m111532o();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        HmsScan hmsScan;
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = message.what;
        if (i11 == C27555R.id.scankit_restart_preview) {
            m110865f();
        } else if (i11 == C27555R.id.scankit_decode_succeeded) {
            this.f103654d = a.SUCCESS;
            Object obj = message.obj;
            if (obj instanceof HmsScan[]) {
                HmsScan[] hmsScanArr = (HmsScan[]) obj;
                if (hmsScanArr.length > 0 && (hmsScan = hmsScanArr[0]) != null && !TextUtils.isEmpty(hmsScan.originalValue)) {
                    C27718o4.m111794d("CaptureHandler", "scan successful");
                    Bitmap bitmapDecodeByteArray = null;
                    float f11 = 0.0f;
                    if (this.f103659i) {
                        C27718o4.m111794d("CaptureHandler", "scan successful & return bitmap");
                        Bundle data = message.getData();
                        if (data != null) {
                            byte[] byteArray = data.getByteArray("barcode_bitmap");
                            f11 = data.getFloat("barcode_scaled_factor", 0.0f);
                            if (byteArray != null && byteArray.length > 0) {
                                bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(byteArray, 0, byteArray.length);
                            }
                        }
                        this.f103651a.mo110901a(hmsScanArr, bitmapDecodeByteArray, f11);
                    } else {
                        this.f103651a.mo110901a(hmsScanArr, null, 0.0f);
                    }
                    if (!this.f103662l) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else {
                    C27718o4.m111794d("CaptureHandler", "retrieve  HmsScan lenth is 0");
                }
                m110865f();
            }
        } else if (i11 == C27555R.id.scankit_decode_failed) {
            this.f103654d = a.PREVIEW;
            this.f103656f.m111532o();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27785v6
    /* renamed from: a */
    public void mo110856a(C27776u6 c27776u6) {
        if (this.f103657g != null) {
            this.f103657g.m110848a(m110854b(c27776u6));
        }
    }

    /* renamed from: a */
    public void m110857a(boolean z11) {
        this.f103659i = z11;
    }

    /* renamed from: b */
    public void m110860b(boolean z11) {
        this.f103660j = z11;
    }
}
