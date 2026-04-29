package com.baidu.mapsdkplatform.comapi.map.p153z;

import com.baidu.platform.comapi.map.AbstractC5207g;
import com.baidu.platform.comapi.map.InnerOverlay;
import com.baidu.platform.comapi.util.JsonBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5009a extends InnerOverlay {

    /* renamed from: d */
    private boolean f14159d;

    /* renamed from: e */
    private int f14160e;

    /* renamed from: f */
    private int f14161f;

    /* renamed from: g */
    private int f14162g;

    /* renamed from: h */
    private boolean f14163h;

    /* renamed from: i */
    private boolean f14164i;

    /* renamed from: j */
    private boolean f14165j;

    /* renamed from: k */
    public final List<AbstractC5207g> f14166k;

    /* renamed from: l */
    private boolean f14167l;

    /* renamed from: a */
    public boolean m15130a(AbstractC5207g abstractC5207g) {
        synchronized (this.f14166k) {
            try {
                if (this.f14166k.contains(abstractC5207g)) {
                    return false;
                }
                boolean zAdd = this.f14166k.add(abstractC5207g);
                this.f14167l = zAdd;
                return zAdd;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m15131b(boolean z11) {
        this.f14163h = z11;
    }

    /* renamed from: c */
    public boolean m15134c() {
        return this.f14165j;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void clear() {
        this.f14164i = false;
        this.f14165j = false;
        synchronized (this.f14166k) {
            this.f14166k.clear();
        }
        super.clear();
    }

    public C5009a() {
        super(36);
        this.f14159d = false;
        this.f14160e = 0;
        this.f14161f = 0;
        this.f14162g = 0;
        this.f14163h = true;
        this.f14164i = false;
        this.f14165j = false;
        this.f14166k = new ArrayList();
        this.f14167l = true;
    }

    /* renamed from: b */
    public boolean m15132b() {
        return this.f14164i;
    }

    /* renamed from: c */
    public void m15133c(boolean z11) {
        this.f14165j = z11;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getData() {
        if (this.f14167l) {
            synchronized (this.f14166k) {
                try {
                    if (this.f14166k.size() == 0) {
                        return "";
                    }
                    JsonBuilder jsonBuilder = new JsonBuilder();
                    jsonBuilder.object();
                    if (this.f14165j) {
                        jsonBuilder.key("statuschange").value(1);
                        jsonBuilder.key("onpause").value(this.f14164i ? 1 : 0);
                        jsonBuilder.endObject();
                        setData(jsonBuilder.getJson());
                        this.f14167l = false;
                        return super.getData();
                    }
                    jsonBuilder.key("dataset").arrayValue();
                    Iterator<AbstractC5207g> it = this.f14166k.iterator();
                    while (it.hasNext()) {
                        jsonBuilder.objectValue(it.next().mo16482a());
                    }
                    jsonBuilder.endArrayValue();
                    jsonBuilder.key("startValue").value(0);
                    jsonBuilder.key("endValue").value(1);
                    if (this.f14159d) {
                        jsonBuilder.key("isNeedRouteAnimate").value(1);
                        jsonBuilder.key("durationTime").value(this.f14160e);
                        jsonBuilder.key("delayTime").value(this.f14161f);
                        jsonBuilder.key("easingCurve").value(this.f14162g);
                        this.f14159d = false;
                    } else {
                        jsonBuilder.key("isNeedRouteAnimate").value(0);
                        jsonBuilder.key("durationTime").value(0);
                        jsonBuilder.key("delayTime").value(0);
                        jsonBuilder.key("easingCurve").value(0);
                    }
                    if (this.f14163h) {
                        jsonBuilder.key("isRotateWhenTrack").value(1);
                    } else {
                        jsonBuilder.key("isRotateWhenTrack").value(0);
                    }
                    jsonBuilder.endObject();
                    setData(jsonBuilder.getJson());
                    this.f14167l = false;
                } finally {
                }
            }
        }
        return super.getData();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void setData(String str) {
        super.setData(str);
        this.f14167l = true;
    }

    /* renamed from: a */
    public void m15127a() {
        this.f14167l = true;
        UpdateOverlay();
    }

    /* renamed from: a */
    public void m15129a(boolean z11, int i11, int i12, int i13) {
        this.f14159d = z11;
        this.f14160e = i11;
        this.f14161f = i12;
        this.f14162g = i13;
    }

    /* renamed from: a */
    public void m15128a(boolean z11) {
        this.f14164i = z11;
    }
}
