package com.baidu.platform.comapi.map;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.baidu.speech.utils.AsrError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4681g {

    /* renamed from: a */
    protected C4659a0 f13405a;

    /* renamed from: b */
    public boolean f13406b;

    /* renamed from: c */
    public boolean f13407c;

    /* renamed from: d */
    public boolean f13408d;

    /* renamed from: e */
    public boolean f13409e;

    /* renamed from: f */
    public boolean f13410f;

    /* renamed from: g */
    public boolean f13411g;

    /* renamed from: h */
    public boolean f13412h;

    /* renamed from: i */
    public String f13413i;

    /* renamed from: j */
    public boolean f13414j;

    /* renamed from: o */
    protected double[] f13419o;

    /* renamed from: p */
    protected double[] f13420p;

    /* renamed from: q */
    protected int[] f13421q;

    /* renamed from: u */
    protected JsonBuilder f13425u;

    /* renamed from: k */
    public float f13415k = 5.0f;

    /* renamed from: l */
    private boolean f13416l = false;

    /* renamed from: m */
    private int f13417m = 0;

    /* renamed from: n */
    private int f13418n = 0;

    /* renamed from: r */
    protected GeoPoint f13422r = new GeoPoint(0, 0);

    /* renamed from: s */
    protected GeoPoint f13423s = new GeoPoint(0, 0);

    /* renamed from: t */
    protected boolean f13424t = true;

    /* renamed from: v */
    protected int f13426v = -1;

    /* renamed from: w */
    protected int f13427w = 0;

    /* renamed from: a */
    public abstract String mo13201a();

    /* renamed from: a */
    public String m13202a(int i9) {
        JsonBuilder jsonBuilder = new JsonBuilder();
        this.f13425u = jsonBuilder;
        jsonBuilder.object();
        int i10 = 0;
        if (i9 == 0) {
            this.f13425u.key("path").arrayValue();
            if (this.f13419o != null) {
                int i11 = 0;
                while (true) {
                    double[] dArr = this.f13419o;
                    if (i11 >= dArr.length) {
                        break;
                    }
                    this.f13425u.value(dArr[i11]);
                    i11++;
                }
            }
            this.f13425u.endArrayValue();
            this.f13425u.key("arrColor").arrayValue();
            if (this.f13421q != null) {
                int i12 = 0;
                while (true) {
                    int[] iArr = this.f13421q;
                    if (i12 >= iArr.length) {
                        break;
                    }
                    this.f13425u.value(iArr[i12]);
                    i12++;
                }
            }
            this.f13425u.endArrayValue();
            this.f13425u.key("useColorArray").value(this.f13411g);
        } else if (i9 == 1) {
            this.f13425u.key("sgeo");
            this.f13425u.object();
            this.f13425u.key("bound").arrayValue();
            GeoPoint geoPoint = this.f13422r;
            if (geoPoint != null && this.f13423s != null) {
                this.f13425u.value(geoPoint.getLongitude());
                this.f13425u.value(this.f13422r.getLatitude());
                this.f13425u.value(this.f13423s.getLongitude());
                this.f13425u.value(this.f13423s.getLatitude());
            }
            this.f13425u.endArrayValue();
            if (this.f13427w == 4) {
                this.f13425u.key("type").value(3);
            } else {
                this.f13425u.key("type").value(this.f13427w);
            }
            this.f13425u.key("elements").arrayValue();
            this.f13425u.object();
            this.f13425u.key("points").arrayValue();
            if (this.f13419o != null) {
                int i13 = 0;
                while (true) {
                    double[] dArr2 = this.f13419o;
                    if (i13 >= dArr2.length) {
                        break;
                    }
                    this.f13425u.value(dArr2[i13]);
                    i13++;
                }
            }
            this.f13425u.endArrayValue();
            this.f13425u.endObject();
            this.f13425u.endArrayValue();
            this.f13425u.endObject();
        }
        this.f13425u.key("ud").value(String.valueOf(hashCode()));
        this.f13425u.key(MapBundleKey.MapObjKey.OBJ_DIR).value(0);
        C4659a0 c4659a0 = this.f13405a;
        if (c4659a0 == null || c4659a0.m13089c() == 0) {
            int i14 = this.f13427w;
            if (i14 == 3) {
                this.f13425u.key("ty").value(AsrError.ERROR_AUDIO_VAD_INCORRECT);
            } else if (i14 == 4) {
                this.f13425u.key("ty").value(3200);
            } else {
                this.f13425u.key("ty").value(-1);
            }
        } else {
            this.f13425u.key(MapBundleKey.MapObjKey.OBJ_NORMALSTYTLE).value(this.f13405a.m13089c());
            this.f13425u.key(MapBundleKey.MapObjKey.OBJ_FOCUSSTYTLE).value(this.f13405a.m13089c());
            this.f13425u.key("ty").value(32);
        }
        this.f13425u.key(MapBundleKey.MapObjKey.OBJ_OFFSET).value(0);
        this.f13425u.key("in").value(0);
        this.f13425u.key(MapBundleKey.MapObjKey.OBJ_TEXT).value("");
        this.f13425u.key(MapBundleKey.MapObjKey.OBJ_DIS).value(0);
        this.f13425u.key("align").value(0);
        if (this.f13406b) {
            this.f13425u.key("dash").value(1);
            this.f13425u.key("ty").value(this.f13427w);
        }
        if (this.f13407c) {
            this.f13425u.key("trackMove").object();
            this.f13425u.key("pointStyle").value(((C4661b0) this.f13405a).m13092e());
            this.f13425u.endObject();
        }
        if (this.f13409e) {
            this.f13425u.key("cancelDataReduction").value(1);
        } else {
            this.f13425u.key("cancelDataReduction").value(0);
        }
        if (this.f13410f) {
            this.f13425u.key("cancelSmooth").value(1);
        } else {
            this.f13425u.key("cancelSmooth").value(0);
        }
        if (this.f13414j) {
            this.f13425u.key("isTrackBloom").value(1);
            this.f13425u.key("bloomSpeed").value(this.f13415k);
        } else {
            this.f13425u.key("isTrackBloom").value(0);
        }
        if (this.f13408d) {
            this.f13425u.key("pointMove").object();
            if (this.f13412h) {
                this.f13425u.key("use3dPoint").value(1);
            } else {
                this.f13425u.key("use3dPoint").value(0);
            }
            if (this.f13416l) {
                this.f13425u.key("duration").value(this.f13417m);
                this.f13425u.key("easingCurve").value(this.f13418n);
                this.f13416l = false;
            } else {
                this.f13425u.key("duration").value(0);
                this.f13425u.key("easingCurve").value(0);
            }
            this.f13425u.key("pointArray").arrayValue();
            if (this.f13420p != null) {
                while (true) {
                    double[] dArr3 = this.f13420p;
                    if (i10 >= dArr3.length) {
                        break;
                    }
                    this.f13425u.value(dArr3[i10]);
                    i10++;
                }
            }
            this.f13425u.endArrayValue();
            if (!TextUtils.isEmpty(this.f13413i)) {
                this.f13425u.key("imagePath").value(this.f13413i);
            }
            this.f13425u.endObject();
        }
        this.f13425u.key("style").object();
        if (this.f13405a != null) {
            this.f13425u.key("width").value(this.f13405a.m13090d());
            this.f13425u.key(TypedValues.Custom.S_COLOR).value(C4659a0.m13084c(this.f13405a.m13085a()));
            int i15 = this.f13427w;
            if (i15 == 3 || i15 == 4) {
                this.f13425u.key("scolor").value(C4659a0.m13084c(this.f13405a.m13087b()));
            }
        }
        this.f13425u.endObject();
        this.f13425u.endObject();
        return this.f13425u.toString();
    }

    public AbstractC4681g(C4659a0 c4659a0) {
        this.f13405a = c4659a0;
    }

    /* renamed from: a */
    public void m13203a(boolean z9, int i9, int i10) {
        this.f13416l = z9;
        this.f13417m = i9;
        this.f13418n = i10;
    }
}
