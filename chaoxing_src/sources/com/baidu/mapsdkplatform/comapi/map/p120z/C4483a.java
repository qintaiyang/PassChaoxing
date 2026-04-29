package com.baidu.mapsdkplatform.comapi.map.p120z;

import com.baidu.platform.comapi.map.AbstractC4681g;
import com.baidu.platform.comapi.map.InnerOverlay;
import com.baidu.platform.comapi.util.JsonBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4483a extends InnerOverlay {

    /* renamed from: d */
    private boolean f12432d;

    /* renamed from: e */
    private int f12433e;

    /* renamed from: f */
    private int f12434f;

    /* renamed from: g */
    private int f12435g;

    /* renamed from: h */
    private boolean f12436h;

    /* renamed from: i */
    private boolean f12437i;

    /* renamed from: j */
    private boolean f12438j;

    /* renamed from: k */
    public final List<AbstractC4681g> f12439k;

    /* renamed from: l */
    private boolean f12440l;

    /* renamed from: a */
    public boolean m11849a(AbstractC4681g abstractC4681g) {
        synchronized (this.f12439k) {
            try {
                if (this.f12439k.contains(abstractC4681g)) {
                    return false;
                }
                boolean zAdd = this.f12439k.add(abstractC4681g);
                this.f12440l = zAdd;
                return zAdd;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m11850b(boolean z9) {
        this.f12436h = z9;
    }

    /* renamed from: c */
    public boolean m11853c() {
        return this.f12438j;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void clear() {
        this.f12437i = false;
        this.f12438j = false;
        synchronized (this.f12439k) {
            this.f12439k.clear();
        }
        super.clear();
    }

    public C4483a() {
        super(36);
        this.f12432d = false;
        this.f12433e = 0;
        this.f12434f = 0;
        this.f12435g = 0;
        this.f12436h = true;
        this.f12437i = false;
        this.f12438j = false;
        this.f12439k = new ArrayList();
        this.f12440l = true;
    }

    /* renamed from: b */
    public boolean m11851b() {
        return this.f12437i;
    }

    /* renamed from: c */
    public void m11852c(boolean z9) {
        this.f12438j = z9;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getData() {
        if (this.f12440l) {
            synchronized (this.f12439k) {
                try {
                    if (this.f12439k.size() == 0) {
                        return "";
                    }
                    JsonBuilder jsonBuilder = new JsonBuilder();
                    jsonBuilder.object();
                    if (this.f12438j) {
                        jsonBuilder.key("statuschange").value(1);
                        jsonBuilder.key("onpause").value(this.f12437i ? 1 : 0);
                        jsonBuilder.endObject();
                        setData(jsonBuilder.getJson());
                        this.f12440l = false;
                        return super.getData();
                    }
                    jsonBuilder.key("dataset").arrayValue();
                    Iterator<AbstractC4681g> it = this.f12439k.iterator();
                    while (it.hasNext()) {
                        jsonBuilder.objectValue(it.next().mo13201a());
                    }
                    jsonBuilder.endArrayValue();
                    jsonBuilder.key("startValue").value(0);
                    jsonBuilder.key("endValue").value(1);
                    if (this.f12432d) {
                        jsonBuilder.key("isNeedRouteAnimate").value(1);
                        jsonBuilder.key("durationTime").value(this.f12433e);
                        jsonBuilder.key("delayTime").value(this.f12434f);
                        jsonBuilder.key("easingCurve").value(this.f12435g);
                        this.f12432d = false;
                    } else {
                        jsonBuilder.key("isNeedRouteAnimate").value(0);
                        jsonBuilder.key("durationTime").value(0);
                        jsonBuilder.key("delayTime").value(0);
                        jsonBuilder.key("easingCurve").value(0);
                    }
                    if (this.f12436h) {
                        jsonBuilder.key("isRotateWhenTrack").value(1);
                    } else {
                        jsonBuilder.key("isRotateWhenTrack").value(0);
                    }
                    jsonBuilder.endObject();
                    setData(jsonBuilder.getJson());
                    this.f12440l = false;
                } finally {
                }
            }
        }
        return super.getData();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void setData(String str) {
        super.setData(str);
        this.f12440l = true;
    }

    /* renamed from: a */
    public void m11846a() {
        this.f12440l = true;
        UpdateOverlay();
    }

    /* renamed from: a */
    public void m11848a(boolean z9, int i9, int i10, int i11) {
        this.f12432d = z9;
        this.f12433e = i9;
        this.f12434f = i10;
        this.f12435g = i11;
    }

    /* renamed from: a */
    public void m11847a(boolean z9) {
        this.f12437i = z9;
    }
}
