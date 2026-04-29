package com.baidu.platform.comapi.map;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class OverlayItem {
    public static final int ALIGN_BOTTON = 2;
    public static final int ALIGN_TOP = 3;
    public static final int ALING_CENTER = 1;

    /* renamed from: b */
    private int f14965b;

    /* renamed from: c */
    private int f14966c;

    /* renamed from: d */
    protected GeoPoint f14967d;

    /* renamed from: e */
    protected String f14968e;

    /* renamed from: f */
    protected String f14969f;

    /* renamed from: m */
    private Bundle f14976m;

    /* renamed from: n */
    private Bundle f14977n;

    /* renamed from: o */
    private float f14978o;

    /* renamed from: p */
    private byte[] f14979p;

    /* renamed from: q */
    private float f14980q;

    /* renamed from: s */
    private int f14982s;

    /* renamed from: i */
    private CoordType f14972i = CoordType.CoordType_BD09;

    /* renamed from: g */
    private Drawable f14970g = null;

    /* renamed from: r */
    private int f14981r = 0;

    /* renamed from: a */
    private int f14964a = 2;

    /* renamed from: h */
    private String f14971h = "";

    /* renamed from: j */
    private float f14973j = 0.5f;

    /* renamed from: k */
    private float f14974k = 1.0f;

    /* renamed from: l */
    private ArrayList<Bundle> f14975l = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimEffect {
        NONE,
        GROWTH,
        WAVE,
        SHRINK,
        FADE_OUT,
        FADE_IN,
        GROWTH_FADE_IN,
        SHRINK_FADE_OUT,
        GROWTH_REBOUND,
        ALPHA,
        ANCHOR_GROUTH,
        ROTATE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AnimationSubType {
        NONE,
        RADAR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CoordType {
        CoordType_BD09LL,
        CoordType_BD09
    }

    public void setAnchor(float f11, float f12) {
        this.f14973j = f11;
        this.f14974k = f12;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.map.OverlayItem$a */
    public static /* synthetic */ class C5183a {

        /* renamed from: a */
        static final /* synthetic */ int[] f14983a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14984b;

        static {
            int[] iArr = new int[AnimationSubType.values().length];
            f14984b = iArr;
            try {
                iArr[AnimationSubType.RADAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14984b[AnimationSubType.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[AnimEffect.values().length];
            f14983a = iArr2;
            try {
                iArr2[AnimEffect.GROWTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14983a[AnimEffect.WAVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14983a[AnimEffect.SHRINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14983a[AnimEffect.FADE_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14983a[AnimEffect.FADE_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14983a[AnimEffect.GROWTH_FADE_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14983a[AnimEffect.SHRINK_FADE_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14983a[AnimEffect.GROWTH_REBOUND.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14983a[AnimEffect.ALPHA.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14983a[AnimEffect.ANCHOR_GROUTH.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14983a[AnimEffect.ROTATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14983a[AnimEffect.NONE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public void addClickRect(Bundle bundle) {
        if (this.f14975l == null) {
            this.f14975l = new ArrayList<>();
        }
        this.f14975l.add(bundle);
    }

    public float getAnchorX() {
        return this.f14973j;
    }

    public float getAnchorY() {
        return this.f14974k;
    }

    public Bundle getAnimate() {
        return this.f14976m;
    }

    public int getBound() {
        return this.f14964a;
    }

    public ArrayList<Bundle> getClickRect() {
        return this.f14975l;
    }

    public CoordType getCoordType() {
        return this.f14972i;
    }

    public Bundle getDelay() {
        return this.f14977n;
    }

    public float getGeoZ() {
        return this.f14978o;
    }

    public byte[] getGifData() {
        return this.f14979p;
    }

    public String getId() {
        return this.f14971h;
    }

    public int getIndoorPoi() {
        return this.f14982s;
    }

    public int getLevel() {
        return this.f14965b;
    }

    public final Drawable getMarker() {
        return this.f14970g;
    }

    public int getMask() {
        return this.f14966c;
    }

    public float getMultiplyDpi() {
        return this.f14981r;
    }

    public GeoPoint getPoint() {
        return this.f14967d;
    }

    public float getScale() {
        return this.f14980q;
    }

    public String getSnippet() {
        return this.f14969f;
    }

    public String getTitle() {
        return this.f14968e;
    }

    public void setAnimate(Bundle bundle) {
        this.f14976m = bundle;
    }

    public void setAnimateDuration(int i11) {
        if (this.f14976m == null) {
            this.f14976m = new Bundle();
        }
        this.f14976m.putInt("dur", i11);
    }

    public void setAnimateEffect(AnimEffect animEffect) {
        if (this.f14976m == null) {
            this.f14976m = new Bundle();
        }
        switch (C5183a.f14983a[animEffect.ordinal()]) {
            case 1:
                this.f14976m.putInt("type", 1);
                break;
            case 2:
                this.f14976m.putInt("type", 2);
                break;
            case 3:
                this.f14976m.putInt("type", 3);
                break;
            case 4:
                this.f14976m.putInt("type", 4);
                break;
            case 5:
                this.f14976m.putInt("type", 5);
                break;
            case 6:
                this.f14976m.putInt("type", 6);
                break;
            case 7:
                this.f14976m.putInt("type", 7);
                break;
            case 8:
                this.f14976m.putInt("type", 8);
                break;
            case 9:
                this.f14976m.putInt("type", 9);
                break;
            case 10:
                this.f14976m.putInt("type", 10);
                break;
            case 11:
                this.f14976m.putInt("type", 11);
                break;
            default:
                this.f14976m.putInt("type", 0);
                break;
        }
    }

    public void setAnimateEndSize(int i11, int i12) {
        if (this.f14976m == null) {
            this.f14976m = new Bundle();
        }
        this.f14976m.putInt("en_w", i11);
        this.f14976m.putInt("en_h", i12);
    }

    public void setAnimateStartSize(int i11, int i12) {
        if (this.f14976m == null) {
            this.f14976m = new Bundle();
        }
        this.f14976m.putInt("st_w", i11);
        this.f14976m.putInt("st_h", i12);
    }

    public void setBound(int i11) {
        this.f14964a = i11;
    }

    public void setClickRect(ArrayList<Bundle> arrayList) {
        this.f14975l = arrayList;
    }

    public void setCoordType(CoordType coordType) {
        this.f14972i = coordType;
    }

    public void setDelay(Bundle bundle) {
        this.f14977n = bundle;
    }

    public void setGeoPoint(GeoPoint geoPoint) {
        this.f14967d = geoPoint;
    }

    public void setGeoZ(float f11) {
        this.f14978o = f11;
    }

    public void setGifData(byte[] bArr) {
        this.f14979p = bArr;
    }

    public void setId(String str) {
        this.f14971h = str;
    }

    public void setIndoorPoi(int i11) {
        this.f14982s = i11;
    }

    public void setLevel(int i11) {
        this.f14965b = i11;
    }

    public void setMarker(Drawable drawable) {
        this.f14970g = drawable;
    }

    public void setMask(int i11) {
        this.f14966c = i11;
    }

    public void setMultiplyDpi(int i11) {
        this.f14981r = i11;
    }

    public void setScale(float f11) {
        this.f14980q = f11;
    }

    public void setSnippet(String str) {
        this.f14969f = str;
    }

    public void setSubAnimateEffect(AnimationSubType animationSubType) {
        if (this.f14976m == null) {
            this.f14976m = new Bundle();
        }
        if (C5183a.f14984b[animationSubType.ordinal()] != 1) {
            this.f14976m.putInt("sub_type", 0);
        } else {
            this.f14976m.putInt("sub_type", 1);
        }
    }

    public void setTitle(String str) {
        this.f14968e = str;
    }

    public OverlayItem(GeoPoint geoPoint, String str, String str2) {
        this.f14967d = geoPoint;
        this.f14968e = str;
        this.f14969f = str2;
    }

    public int getResId() {
        if (getMarker() == null) {
            return -1;
        }
        return getMarker().hashCode();
    }

    public void setAnchor(int i11) {
        if (i11 == 1) {
            setAnchor(0.5f, 0.5f);
        } else if (i11 == 2) {
            setAnchor(0.5f, 1.0f);
        } else {
            if (i11 != 3) {
                return;
            }
            setAnchor(0.5f, 0.0f);
        }
    }
}
