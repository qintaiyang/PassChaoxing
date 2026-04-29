package com.baidu.mapsdkplatform.comapi.map;

import android.os.Bundle;
import com.baidu.mapapi.map.WinRound;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC4937a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4476s {

    /* renamed from: m */
    public double f12401m;

    /* renamed from: n */
    public double f12402n;

    /* renamed from: o */
    public int f12403o;

    /* renamed from: p */
    public String f12404p;

    /* renamed from: q */
    public float f12405q;

    /* renamed from: r */
    public boolean f12406r;

    /* renamed from: s */
    public int f12407s;

    /* renamed from: a */
    public float f12389a = 12.0f;

    /* renamed from: b */
    public int f12390b = 0;

    /* renamed from: c */
    public int f12391c = 0;

    /* renamed from: d */
    public double f12392d = 1.2958162E7d;

    /* renamed from: e */
    public double f12393e = 4825907.0d;

    /* renamed from: h */
    public float f12396h = 0.0f;

    /* renamed from: i */
    public float f12397i = 0.0f;

    /* renamed from: f */
    public int f12394f = -1;

    /* renamed from: g */
    public int f12395g = -1;

    /* renamed from: j */
    public WinRound f12398j = new WinRound();

    /* renamed from: k */
    public a f12399k = new a();

    /* renamed from: l */
    public boolean f12400l = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.s$a */
    public class a {

        /* renamed from: a */
        public long f12408a = 0;

        /* renamed from: b */
        public long f12409b = 0;

        /* renamed from: c */
        public long f12410c = 0;

        /* renamed from: d */
        public long f12411d = 0;

        /* renamed from: e */
        public Point f12412e = new Point(0, 0);

        /* renamed from: f */
        public Point f12413f = new Point(0, 0);

        /* renamed from: g */
        public Point f12414g = new Point(0, 0);

        /* renamed from: h */
        public Point f12415h = new Point(0, 0);

        public a() {
        }
    }

    /* renamed from: a */
    public void m11830a(Bundle bundle) {
        int i9;
        if (bundle == null) {
            return;
        }
        this.f12389a = (float) bundle.getDouble(MapBundleKey.MapObjKey.OBJ_LEVEL);
        this.f12390b = (int) bundle.getDouble("rotation");
        this.f12391c = (int) bundle.getDouble("overlooking");
        this.f12392d = bundle.getDouble("centerptx");
        this.f12393e = bundle.getDouble("centerpty");
        this.f12398j.left = bundle.getInt("left");
        this.f12398j.right = bundle.getInt("right");
        this.f12398j.f24894top = bundle.getInt("top");
        this.f12398j.bottom = bundle.getInt("bottom");
        this.f12396h = bundle.getFloat("xoffset");
        float f10 = bundle.getFloat("yoffset");
        this.f12397i = f10;
        WinRound winRound = this.f12398j;
        int i10 = winRound.right;
        if (i10 != 0 && (i9 = winRound.bottom) != 0) {
            int i11 = (i10 - winRound.left) / 2;
            int i12 = (i9 - winRound.f24894top) / 2;
            this.f12394f = ((int) this.f12396h) + i11;
            this.f12395g = ((int) (-f10)) + i12;
        }
        this.f12399k.f12408a = bundle.getLong("gleft");
        this.f12399k.f12409b = bundle.getLong("gright");
        this.f12399k.f12410c = bundle.getLong("gtop");
        this.f12399k.f12411d = bundle.getLong("gbottom");
        a aVar = this.f12399k;
        if (aVar.f12408a <= -20037508) {
            aVar.f12408a = -20037508L;
        }
        if (aVar.f12409b >= 20037508) {
            aVar.f12409b = 20037508L;
        }
        if (aVar.f12410c >= 20037508) {
            aVar.f12410c = 20037508L;
        }
        if (aVar.f12411d <= -20037508) {
            aVar.f12411d = -20037508L;
        }
        Point point = aVar.f12412e;
        double d10 = aVar.f12408a;
        point.doubleX = d10;
        double d11 = aVar.f12411d;
        point.doubleY = d11;
        Point point2 = aVar.f12413f;
        point2.doubleX = d10;
        double d12 = aVar.f12410c;
        point2.doubleY = d12;
        Point point3 = aVar.f12414g;
        double d13 = aVar.f12409b;
        point3.doubleX = d13;
        point3.doubleY = d12;
        Point point4 = aVar.f12415h;
        point4.doubleX = d13;
        point4.doubleY = d11;
        this.f12400l = bundle.getInt("bfpp") == 1;
        this.f12401m = bundle.getFloat("adapterZoomUnits");
        this.f12402n = bundle.getDouble("zoomunit");
        this.f12404p = bundle.getString("panoid");
        this.f12405q = bundle.getFloat("siangle");
        this.f12406r = bundle.getInt("isbirdeye") != 0;
        this.f12407s = bundle.getInt("ssext");
    }

    /* renamed from: a */
    public Bundle m11829a(C4459b c4459b) {
        int i9;
        int i10;
        WinRound winRound;
        int i11;
        int i12;
        float f10 = this.f12389a;
        float f11 = c4459b.f12294e;
        if (f10 < f11) {
            this.f12389a = f11;
        }
        float f12 = this.f12389a;
        float f13 = c4459b.f12293d;
        if (f12 > f13) {
            if (f12 != 1096.0f && C4459b.f12269a != 26.0f) {
                this.f12389a = f13;
            } else {
                this.f12389a = 26.0f;
                C4459b.f12269a = 26.0f;
            }
        }
        while (true) {
            i9 = this.f12390b;
            if (i9 >= 0) {
                break;
            }
            this.f12390b = i9 + 360;
        }
        this.f12390b = i9 % 360;
        if (this.f12391c > 0) {
            this.f12391c = 0;
        }
        if (this.f12391c < -45) {
            this.f12391c = -45;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble(MapBundleKey.MapObjKey.OBJ_LEVEL, this.f12389a);
        bundle.putDouble("rotation", this.f12390b);
        bundle.putDouble("overlooking", this.f12391c);
        bundle.putDouble("centerptx", this.f12392d);
        bundle.putDouble("centerpty", this.f12393e);
        bundle.putInt("left", this.f12398j.left);
        bundle.putInt("right", this.f12398j.right);
        bundle.putInt("top", this.f12398j.f24894top);
        bundle.putInt("bottom", this.f12398j.bottom);
        int i13 = this.f12394f;
        if (i13 >= 0 && (i10 = this.f12395g) >= 0 && i13 <= (i11 = (winRound = this.f12398j).right) && i10 <= (i12 = winRound.bottom) && i11 > 0 && i12 > 0) {
            int i14 = (i11 - winRound.left) / 2;
            int i15 = i10 - ((i12 - winRound.f24894top) / 2);
            float f14 = i13 - i14;
            this.f12396h = f14;
            this.f12397i = -i15;
            bundle.putFloat("xoffset", f14);
            bundle.putFloat("yoffset", this.f12397i);
        }
        bundle.putInt("lbx", this.f12399k.f12412e.getIntX());
        bundle.putInt("lby", this.f12399k.f12412e.getIntY());
        bundle.putInt("ltx", this.f12399k.f12413f.getIntX());
        bundle.putInt("lty", this.f12399k.f12413f.getIntY());
        bundle.putInt("rtx", this.f12399k.f12414g.getIntX());
        bundle.putInt("rty", this.f12399k.f12414g.getIntY());
        bundle.putInt("rbx", this.f12399k.f12415h.getIntX());
        bundle.putInt("rby", this.f12399k.f12415h.getIntY());
        bundle.putLong("gleft", this.f12399k.f12408a);
        bundle.putLong("gbottom", this.f12399k.f12411d);
        bundle.putLong("gtop", this.f12399k.f12410c);
        bundle.putLong("gright", this.f12399k.f12409b);
        bundle.putInt("bfpp", this.f12400l ? 1 : 0);
        bundle.putInt(ExecutorServiceC4937a.f14223g, 1);
        bundle.putInt("animatime", this.f12403o);
        bundle.putString("panoid", this.f12404p);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", this.f12405q);
        bundle.putInt("isbirdeye", this.f12406r ? 1 : 0);
        bundle.putInt("ssext", this.f12407s);
        return bundle;
    }
}
