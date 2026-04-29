package org.scilab.forge.jlatexmath;

import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.ccg.C30869a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import w80.InterfaceC41160f;
import y80.C41614c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class RotateBox extends Box {
    public static final int BBC = 8;
    public static final int BBL = 6;
    public static final int BBR = 7;

    /* renamed from: BC */
    public static final int f141539BC = 1;

    /* renamed from: BL */
    public static final int f141540BL = 0;

    /* renamed from: BR */
    public static final int f141541BR = 2;

    /* renamed from: CC */
    public static final int f141542CC = 10;

    /* renamed from: CL */
    public static final int f141543CL = 9;

    /* renamed from: CR */
    public static final int f141544CR = 11;

    /* renamed from: TC */
    public static final int f141545TC = 4;

    /* renamed from: TL */
    public static final int f141546TL = 3;

    /* renamed from: TR */
    public static final int f141547TR = 5;
    protected double angle;
    private Box box;
    private float shiftX;
    private float shiftY;
    private float xmax;
    private float xmin;
    private float ymax;
    private float ymin;

    public RotateBox(Box box, double d11, float f11, float f12) {
        this.box = box;
        double d12 = (3.141592653589793d * d11) / 180.0d;
        this.angle = d12;
        this.height = box.height;
        this.depth = box.depth;
        this.width = box.width;
        double dSin = Math.sin(d12);
        double dCos = Math.cos(this.angle);
        double d13 = f11;
        double d14 = 1.0d - dCos;
        double d15 = f12;
        this.shiftX = (float) ((d13 * d14) + (d15 * dSin));
        this.shiftY = (float) ((d15 * d14) - (d13 * dSin));
        float f13 = this.height;
        float f14 = this.depth;
        float f15 = this.width;
        this.xmax = ((float) Math.max((-f13) * dSin, Math.max(f14 * dSin, Math.max((f15 * dCos) + (f14 * dSin), (f15 * dCos) - (f13 * dSin))))) + this.shiftX;
        float f16 = this.height;
        float f17 = this.depth;
        float f18 = this.width;
        this.xmin = ((float) Math.min((-f16) * dSin, Math.min(f17 * dSin, Math.min((f18 * dCos) + (f17 * dSin), (f18 * dCos) - (f16 * dSin))))) + this.shiftX;
        float f19 = this.height;
        float f21 = this.depth;
        float f22 = this.width;
        this.ymax = (float) Math.max(f19 * dCos, Math.max((-f21) * dCos, Math.max((f22 * dSin) - (f21 * dCos), (f22 * dSin) + (f19 * dCos))));
        float f23 = this.height;
        float f24 = this.depth;
        float f25 = this.width;
        float fMin = (float) Math.min(f23 * dCos, Math.min((-f24) * dCos, Math.min((f25 * dSin) - (f24 * dCos), (f25 * dSin) + (f23 * dCos))));
        this.ymin = fMin;
        this.width = this.xmax - this.xmin;
        float f26 = this.ymax;
        float f27 = this.shiftY;
        this.height = f26 + f27;
        this.depth = (-fMin) - f27;
    }

    public static int getOrigin(String str) {
        if (str == null || str.length() == 0) {
            return 6;
        }
        if (str.length() == 1) {
            str = str + "c";
        }
        if (str.equals(C30761bd.f117881t) || str.equals("lb")) {
            return 0;
        }
        if (str.equals("bc") || str.equals("cb")) {
            return 1;
        }
        if (str.equals(BrightRemindSetting.BRIGHT_REMIND) || str.equals("rb")) {
            return 2;
        }
        if (str.equals("cl") || str.equals("lc")) {
            return 9;
        }
        if (str.equals(C30869a.f118750a)) {
            return 10;
        }
        if (str.equals("cr") || str.equals("cr")) {
            return 11;
        }
        if (str.equals("tl") || str.equals("lt")) {
            return 3;
        }
        if (str.equals("tc") || str.equals(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT)) {
            return 4;
        }
        if (str.equals("tr") || str.equals("rt")) {
            return 5;
        }
        if (str.equals("Bl") || str.equals("lB")) {
            return 6;
        }
        if (str.equals("Bc") || str.equals("cB")) {
            return 8;
        }
        return (str.equals("Br") || str.equals("rB")) ? 7 : 6;
    }

    private static C41614c.a calculateShift(Box box, int i11) {
        C41614c.a aVar = new C41614c.a(0.0f, -box.depth);
        switch (i11) {
            case 0:
                aVar.f151072a = 0.0f;
                aVar.f151073b = -box.depth;
                break;
            case 1:
                aVar.f151072a = box.width / 2.0f;
                aVar.f151073b = -box.depth;
                break;
            case 2:
                aVar.f151072a = box.width;
                aVar.f151073b = -box.depth;
                break;
            case 3:
                aVar.f151072a = 0.0f;
                aVar.f151073b = box.height;
                break;
            case 4:
                aVar.f151072a = box.width / 2.0f;
                aVar.f151073b = box.height;
                break;
            case 5:
                aVar.f151072a = box.width;
                aVar.f151073b = box.height;
                break;
            case 6:
                aVar.f151072a = 0.0f;
                aVar.f151073b = 0.0f;
                break;
            case 7:
                aVar.f151072a = box.width;
                aVar.f151073b = 0.0f;
                break;
            case 8:
                aVar.f151072a = box.width / 2.0f;
                aVar.f151073b = 0.0f;
                break;
            case 9:
                aVar.f151072a = 0.0f;
                aVar.f151073b = (box.height - box.depth) / 2.0f;
                break;
            case 10:
                aVar.f151072a = box.width / 2.0f;
                aVar.f151073b = (box.height - box.depth) / 2.0f;
                break;
            case 11:
                aVar.f151072a = box.width;
                aVar.f151073b = (box.height - box.depth) / 2.0f;
                break;
        }
        return aVar;
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public int getLastFontId() {
        return this.box.getLastFontId();
    }

    @Override // org.scilab.forge.jlatexmath.Box
    public void draw(InterfaceC41160f interfaceC41160f, float f11, float f12) {
        drawDebug(interfaceC41160f, f11, f12);
        this.box.drawDebug(interfaceC41160f, f11, f12, true);
        float f13 = f12 - this.shiftY;
        float f14 = f11 + (this.shiftX - this.xmin);
        double d11 = f14;
        double d12 = f13;
        interfaceC41160f.mo166527t(-this.angle, d11, d12);
        this.box.draw(interfaceC41160f, f14, f13);
        this.box.drawDebug(interfaceC41160f, f14, f13, true);
        interfaceC41160f.mo166527t(this.angle, d11, d12);
    }

    public RotateBox(Box box, double d11, C41614c.a aVar) {
        this(box, d11, aVar.f151072a, aVar.f151073b);
    }

    public RotateBox(Box box, double d11, int i11) {
        this(box, d11, calculateShift(box, i11));
    }
}
