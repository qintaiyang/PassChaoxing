package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.speech.utils.AsrError;
import com.chaoxing.mobile.settings.ImagePreviewActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5207g {

    /* renamed from: a */
    protected C5185a0 f15132a;

    /* renamed from: b */
    public boolean f15133b;

    /* renamed from: c */
    public boolean f15134c;

    /* renamed from: d */
    public boolean f15135d;

    /* renamed from: e */
    public boolean f15136e;

    /* renamed from: f */
    public boolean f15137f;

    /* renamed from: g */
    public boolean f15138g;

    /* renamed from: h */
    public boolean f15139h;

    /* renamed from: i */
    public String f15140i;

    /* renamed from: j */
    public boolean f15141j;

    /* renamed from: o */
    protected double[] f15146o;

    /* renamed from: p */
    protected double[] f15147p;

    /* renamed from: q */
    protected int[] f15148q;

    /* renamed from: u */
    protected JsonBuilder f15152u;

    /* renamed from: k */
    public float f15142k = 5.0f;

    /* renamed from: l */
    private boolean f15143l = false;

    /* renamed from: m */
    private int f15144m = 0;

    /* renamed from: n */
    private int f15145n = 0;

    /* renamed from: r */
    protected GeoPoint f15149r = new GeoPoint(0, 0);

    /* renamed from: s */
    protected GeoPoint f15150s = new GeoPoint(0, 0);

    /* renamed from: t */
    protected boolean f15151t = true;

    /* renamed from: v */
    protected int f15153v = -1;

    /* renamed from: w */
    protected int f15154w = 0;

    /* renamed from: a */
    public abstract String mo16482a();

    /* renamed from: a */
    public String m16483a(int i11) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        this.f15152u = jsonBuilder;
        jsonBuilder.object();
        int i12 = 0;
        if (i11 == 0) {
            this.f15152u.key("path").arrayValue();
            if (this.f15146o != null) {
                int i13 = 0;
                while (true) {
                    double[] dArr = this.f15146o;
                    if (i13 >= dArr.length) {
                        break;
                    }
                    this.f15152u.value(dArr[i13]);
                    i13++;
                }
            }
            this.f15152u.endArrayValue();
            this.f15152u.key("arrColor").arrayValue();
            if (this.f15148q != null) {
                int i14 = 0;
                while (true) {
                    int[] iArr = this.f15148q;
                    if (i14 >= iArr.length) {
                        break;
                    }
                    this.f15152u.value(iArr[i14]);
                    i14++;
                }
            }
            this.f15152u.endArrayValue();
            this.f15152u.key("useColorArray").value(this.f15138g);
        } else if (i11 == 1) {
            this.f15152u.key("sgeo");
            this.f15152u.object();
            this.f15152u.key("bound").arrayValue();
            GeoPoint geoPoint = this.f15149r;
            if (geoPoint != null && this.f15150s != null) {
                this.f15152u.value(geoPoint.getLongitude());
                this.f15152u.value(this.f15149r.getLatitude());
                this.f15152u.value(this.f15150s.getLongitude());
                this.f15152u.value(this.f15150s.getLatitude());
            }
            this.f15152u.endArrayValue();
            if (this.f15154w == 4) {
                this.f15152u.key("type").value(3);
            } else {
                this.f15152u.key("type").value(this.f15154w);
            }
            this.f15152u.key("elements").arrayValue();
            this.f15152u.object();
            this.f15152u.key("points").arrayValue();
            if (this.f15146o != null) {
                int i15 = 0;
                while (true) {
                    double[] dArr2 = this.f15146o;
                    if (i15 >= dArr2.length) {
                        break;
                    }
                    this.f15152u.value(dArr2[i15]);
                    i15++;
                }
            }
            this.f15152u.endArrayValue();
            this.f15152u.endObject();
            this.f15152u.endArrayValue();
            this.f15152u.endObject();
        }
        this.f15152u.key("ud").value(String.valueOf(hashCode()));
        this.f15152u.key("dir").value(0);
        C5185a0 c5185a0 = this.f15132a;
        if (c5185a0 == null || c5185a0.m16370c() == 0) {
            int i16 = this.f15154w;
            if (i16 == 3) {
                this.f15152u.key("ty").value(AsrError.ERROR_AUDIO_VAD_INCORRECT);
            } else if (i16 == 4) {
                this.f15152u.key("ty").value(3200);
            } else {
                this.f15152u.key("ty").value(-1);
            }
        } else {
            this.f15152u.key(MapBundleKey.MapObjKey.OBJ_NORMALSTYTLE).value(this.f15132a.m16370c());
            this.f15152u.key(MapBundleKey.MapObjKey.OBJ_FOCUSSTYTLE).value(this.f15132a.m16370c());
            this.f15152u.key("ty").value(32);
        }
        this.f15152u.key(MapBundleKey.MapObjKey.OBJ_OFFSET).value(0);
        this.f15152u.key("in").value(0);
        this.f15152u.key(MapBundleKey.MapObjKey.OBJ_TEXT).value("");
        this.f15152u.key(MapBundleKey.MapObjKey.OBJ_DIS).value(0);
        this.f15152u.key("align").value(0);
        if (this.f15133b) {
            this.f15152u.key("dash").value(1);
            this.f15152u.key("ty").value(this.f15154w);
        }
        if (this.f15134c) {
            this.f15152u.key("trackMove").object();
            this.f15152u.key("pointStyle").value(((C5187b0) this.f15132a).m16373e());
            this.f15152u.endObject();
        }
        if (this.f15136e) {
            this.f15152u.key("cancelDataReduction").value(1);
        } else {
            this.f15152u.key("cancelDataReduction").value(0);
        }
        if (this.f15137f) {
            this.f15152u.key("cancelSmooth").value(1);
        } else {
            this.f15152u.key("cancelSmooth").value(0);
        }
        if (this.f15141j) {
            this.f15152u.key("isTrackBloom").value(1);
            this.f15152u.key("bloomSpeed").value(this.f15142k);
        } else {
            this.f15152u.key("isTrackBloom").value(0);
        }
        if (this.f15135d) {
            this.f15152u.key("pointMove").object();
            if (this.f15139h) {
                this.f15152u.key("use3dPoint").value(1);
            } else {
                this.f15152u.key("use3dPoint").value(0);
            }
            if (this.f15143l) {
                this.f15152u.key("duration").value(this.f15144m);
                this.f15152u.key("easingCurve").value(this.f15145n);
                this.f15143l = false;
            } else {
                this.f15152u.key("duration").value(0);
                this.f15152u.key("easingCurve").value(0);
            }
            this.f15152u.key("pointArray").arrayValue();
            if (this.f15147p != null) {
                while (true) {
                    double[] dArr3 = this.f15147p;
                    if (i12 >= dArr3.length) {
                        break;
                    }
                    this.f15152u.value(dArr3[i12]);
                    i12++;
                }
            }
            this.f15152u.endArrayValue();
            if (!TextUtils.isEmpty(this.f15140i)) {
                this.f15152u.key(ImagePreviewActivity.f80936k).value(this.f15140i);
            }
            this.f15152u.endObject();
        }
        this.f15152u.key("style").object();
        if (this.f15132a != null) {
            this.f15152u.key("width").value(this.f15132a.m16371d());
            this.f15152u.key("color").value(C5185a0.m16365c(this.f15132a.m16366a()));
            int i17 = this.f15154w;
            if (i17 == 3 || i17 == 4) {
                this.f15152u.key("scolor").value(C5185a0.m16365c(this.f15132a.m16368b()));
            }
        }
        this.f15152u.endObject();
        this.f15152u.endObject();
        return this.f15152u.toString();
    }

    public AbstractC5207g(C5185a0 c5185a0) {
        this.f15132a = c5185a0;
    }

    /* renamed from: a */
    public void m16484a(boolean z11, int i11, int i12) {
        this.f15143l = z11;
        this.f15144m = i11;
        this.f15145n = i12;
    }
}
