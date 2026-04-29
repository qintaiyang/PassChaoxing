package com.baidu.platform.comapi.util;

import com.baidu.p201vi.VIContext;
import com.baidu.platform.comapi.util.p194a.C5232a;
import com.baidu.platform.comapi.util.p194a.C5233b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SysOSUtil {

    /* renamed from: a */
    private static SysOSUtil f15228a = new SysOSUtil();

    /* renamed from: b */
    private C5233b f15229b = null;

    /* renamed from: c */
    private C5232a f15230c = null;

    /* renamed from: d */
    private boolean f15231d = false;

    /* renamed from: e */
    private String f15232e = "";

    /* renamed from: f */
    private String f15233f = "";

    /* renamed from: g */
    private String f15234g = "";

    public static SysOSUtil getInstance() {
        return f15228a;
    }

    public String getCompatibleSdcardPath() {
        C5233b c5233b = this.f15229b;
        return c5233b != null ? c5233b.m16553a() : "";
    }

    public float getDensity() {
        C5232a c5232a = this.f15230c;
        if (c5232a != null) {
            return c5232a.m16548a();
        }
        return 1.0f;
    }

    public int getDensityDPI() {
        C5232a c5232a = this.f15230c;
        if (c5232a != null) {
            return c5232a.m16550b();
        }
        return 1;
    }

    public String getExternalFilesDir() {
        C5233b c5233b = this.f15229b;
        return c5233b != null ? c5233b.m16555b() : "";
    }

    public String getGLRenderer() {
        return this.f15234g;
    }

    public String getGLVersion() {
        return this.f15233f;
    }

    public String getNetType() {
        return this.f15232e;
    }

    public String getOutputCache() {
        C5233b c5233b = this.f15229b;
        return c5233b != null ? c5233b.m16556c() : "";
    }

    public String getOutputDirPath() {
        C5233b c5233b = this.f15229b;
        return c5233b != null ? c5233b.m16557d() : "";
    }

    public int getScreenHeight() {
        C5232a c5232a = this.f15230c;
        if (c5232a != null) {
            return c5232a.m16551c();
        }
        return 0;
    }

    public int getScreenWidth() {
        C5232a c5232a = this.f15230c;
        if (c5232a != null) {
            return c5232a.m16552d();
        }
        return 0;
    }

    public String getSdcardPath() {
        C5233b c5233b = this.f15229b;
        return c5233b != null ? c5233b.m16558e() : "";
    }

    public void init(C5233b c5233b, C5232a c5232a) {
        if (this.f15231d) {
            return;
        }
        this.f15229b = c5233b;
        this.f15230c = c5232a;
        if (c5233b == null) {
            this.f15229b = new C5233b();
        }
        if (this.f15230c == null) {
            this.f15230c = new C5232a();
        }
        this.f15229b.m16554a(VIContext.getContext());
        this.f15230c.m16549a(VIContext.getContext());
        NetworkUtil.registerNetwork(VIContext.getContext());
        this.f15231d = true;
    }

    public void setGLInfo(String str, String str2) {
        if (this.f15234g.equals(str2) && this.f15233f.equals(str)) {
            return;
        }
        this.f15233f = str;
        this.f15234g = str2;
    }

    public void updateNetType(String str) {
        this.f15232e = str;
    }

    private SysOSUtil() {
    }
}
