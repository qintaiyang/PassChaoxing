package com.baidu.mapsdkplatform.comapi.map;

import android.os.Bundle;
import com.baidu.mapapi.map.WinRound;
import com.baidu.platform.comapi.basestruct.Point;
import com.bumptech.glide.load.engine.executor.ExecutorServiceC5463a;
import com.chaoxing.fanya.common.model.StudyStatistics;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5002s {

    /* renamed from: m */
    public double f14128m;

    /* renamed from: n */
    public double f14129n;

    /* renamed from: o */
    public int f14130o;

    /* renamed from: p */
    public String f14131p;

    /* renamed from: q */
    public float f14132q;

    /* renamed from: r */
    public boolean f14133r;

    /* renamed from: s */
    public int f14134s;

    /* renamed from: a */
    public float f14116a = 12.0f;

    /* renamed from: b */
    public int f14117b = 0;

    /* renamed from: c */
    public int f14118c = 0;

    /* renamed from: d */
    public double f14119d = 1.2958162E7d;

    /* renamed from: e */
    public double f14120e = 4825907.0d;

    /* renamed from: h */
    public float f14123h = 0.0f;

    /* renamed from: i */
    public float f14124i = 0.0f;

    /* renamed from: f */
    public int f14121f = -1;

    /* renamed from: g */
    public int f14122g = -1;

    /* renamed from: j */
    public WinRound f14125j = new WinRound();

    /* renamed from: k */
    public a f14126k = new a();

    /* renamed from: l */
    public boolean f14127l = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.s$a */
    public class a {

        /* renamed from: a */
        public long f14135a = 0;

        /* renamed from: b */
        public long f14136b = 0;

        /* renamed from: c */
        public long f14137c = 0;

        /* renamed from: d */
        public long f14138d = 0;

        /* renamed from: e */
        public Point f14139e = new Point(0, 0);

        /* renamed from: f */
        public Point f14140f = new Point(0, 0);

        /* renamed from: g */
        public Point f14141g = new Point(0, 0);

        /* renamed from: h */
        public Point f14142h = new Point(0, 0);

        public a() {
        }
    }

    /* renamed from: a */
    public void m15111a(Bundle bundle) {
        int i11;
        if (bundle == null) {
            return;
        }
        this.f14116a = (float) bundle.getDouble("level");
        this.f14117b = (int) bundle.getDouble("rotation");
        this.f14118c = (int) bundle.getDouble("overlooking");
        this.f14119d = bundle.getDouble("centerptx");
        this.f14120e = bundle.getDouble("centerpty");
        this.f14125j.left = bundle.getInt(StudyStatistics.LEFT);
        this.f14125j.right = bundle.getInt(StudyStatistics.RIGHT);
        this.f14125j.f152658top = bundle.getInt("top");
        this.f14125j.bottom = bundle.getInt("bottom");
        this.f14123h = bundle.getFloat("xoffset");
        float f11 = bundle.getFloat("yoffset");
        this.f14124i = f11;
        WinRound winRound = this.f14125j;
        int i12 = winRound.right;
        if (i12 != 0 && (i11 = winRound.bottom) != 0) {
            int i13 = (i12 - winRound.left) / 2;
            int i14 = (i11 - winRound.f152658top) / 2;
            this.f14121f = ((int) this.f14123h) + i13;
            this.f14122g = ((int) (-f11)) + i14;
        }
        this.f14126k.f14135a = bundle.getLong("gleft");
        this.f14126k.f14136b = bundle.getLong("gright");
        this.f14126k.f14137c = bundle.getLong("gtop");
        this.f14126k.f14138d = bundle.getLong("gbottom");
        a aVar = this.f14126k;
        if (aVar.f14135a <= -20037508) {
            aVar.f14135a = -20037508L;
        }
        if (aVar.f14136b >= 20037508) {
            aVar.f14136b = 20037508L;
        }
        if (aVar.f14137c >= 20037508) {
            aVar.f14137c = 20037508L;
        }
        if (aVar.f14138d <= -20037508) {
            aVar.f14138d = -20037508L;
        }
        Point point = aVar.f14139e;
        double d11 = aVar.f14135a;
        point.doubleX = d11;
        double d12 = aVar.f14138d;
        point.doubleY = d12;
        Point point2 = aVar.f14140f;
        point2.doubleX = d11;
        double d13 = aVar.f14137c;
        point2.doubleY = d13;
        Point point3 = aVar.f14141g;
        double d14 = aVar.f14136b;
        point3.doubleX = d14;
        point3.doubleY = d13;
        Point point4 = aVar.f14142h;
        point4.doubleX = d14;
        point4.doubleY = d12;
        this.f14127l = bundle.getInt("bfpp") == 1;
        this.f14128m = bundle.getFloat("adapterZoomUnits");
        this.f14129n = bundle.getDouble("zoomunit");
        this.f14131p = bundle.getString("panoid");
        this.f14132q = bundle.getFloat("siangle");
        this.f14133r = bundle.getInt("isbirdeye") != 0;
        this.f14134s = bundle.getInt("ssext");
    }

    /* renamed from: a */
    public Bundle m15110a(C4985b c4985b) {
        int i11;
        int i12;
        WinRound winRound;
        int i13;
        int i14;
        float f11 = this.f14116a;
        float f12 = c4985b.f14021e;
        if (f11 < f12) {
            this.f14116a = f12;
        }
        float f13 = this.f14116a;
        float f14 = c4985b.f14020d;
        if (f13 > f14) {
            if (f13 != 1096.0f && C4985b.f13996a != 26.0f) {
                this.f14116a = f14;
            } else {
                this.f14116a = 26.0f;
                C4985b.f13996a = 26.0f;
            }
        }
        while (true) {
            i11 = this.f14117b;
            if (i11 >= 0) {
                break;
            }
            this.f14117b = i11 + 360;
        }
        this.f14117b = i11 % 360;
        if (this.f14118c > 0) {
            this.f14118c = 0;
        }
        if (this.f14118c < -45) {
            this.f14118c = -45;
        }
        Bundle bundle = new Bundle();
        bundle.putDouble("level", this.f14116a);
        bundle.putDouble("rotation", this.f14117b);
        bundle.putDouble("overlooking", this.f14118c);
        bundle.putDouble("centerptx", this.f14119d);
        bundle.putDouble("centerpty", this.f14120e);
        bundle.putInt(StudyStatistics.LEFT, this.f14125j.left);
        bundle.putInt(StudyStatistics.RIGHT, this.f14125j.right);
        bundle.putInt("top", this.f14125j.f152658top);
        bundle.putInt("bottom", this.f14125j.bottom);
        int i15 = this.f14121f;
        if (i15 >= 0 && (i12 = this.f14122g) >= 0 && i15 <= (i13 = (winRound = this.f14125j).right) && i12 <= (i14 = winRound.bottom) && i13 > 0 && i14 > 0) {
            int i16 = (i13 - winRound.left) / 2;
            int i17 = i12 - ((i14 - winRound.f152658top) / 2);
            float f15 = i15 - i16;
            this.f14123h = f15;
            this.f14124i = -i17;
            bundle.putFloat("xoffset", f15);
            bundle.putFloat("yoffset", this.f14124i);
        }
        bundle.putInt("lbx", this.f14126k.f14139e.getIntX());
        bundle.putInt("lby", this.f14126k.f14139e.getIntY());
        bundle.putInt("ltx", this.f14126k.f14140f.getIntX());
        bundle.putInt("lty", this.f14126k.f14140f.getIntY());
        bundle.putInt("rtx", this.f14126k.f14141g.getIntX());
        bundle.putInt("rty", this.f14126k.f14141g.getIntY());
        bundle.putInt("rbx", this.f14126k.f14142h.getIntX());
        bundle.putInt("rby", this.f14126k.f14142h.getIntY());
        bundle.putLong("gleft", this.f14126k.f14135a);
        bundle.putLong("gbottom", this.f14126k.f14138d);
        bundle.putLong("gtop", this.f14126k.f14137c);
        bundle.putLong("gright", this.f14126k.f14136b);
        bundle.putInt("bfpp", this.f14127l ? 1 : 0);
        bundle.putInt(ExecutorServiceC5463a.f15950g, 1);
        bundle.putInt("animatime", this.f14130o);
        bundle.putString("panoid", this.f14131p);
        bundle.putInt("autolink", 0);
        bundle.putFloat("siangle", this.f14132q);
        bundle.putInt("isbirdeye", this.f14133r ? 1 : 0);
        bundle.putInt("ssext", this.f14134s);
        return bundle;
    }
}
