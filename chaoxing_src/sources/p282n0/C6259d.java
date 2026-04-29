package p282n0;

import com.alibaba.fastjson.AbstractC3221g;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.JSONReader;
import p179d1.InterfaceC5687r;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6259d extends AbstractC6258c {

    /* renamed from: j */
    public final JSONReader f19230j;

    /* renamed from: k */
    public boolean f19231k;

    /* renamed from: l */
    public String f19232l;

    public C6259d(JSONReader jSONReader) {
        this.f19230j = jSONReader;
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: a */
    public final void mo20811a(int i9) {
        boolean zMo6857p1;
        this.f19232l = null;
        if (i9 == 8) {
            zMo6857p1 = this.f19230j.mo6857p1();
        } else if (i9 == 17) {
            zMo6857p1 = this.f19230j.mo6837k1(':');
        } else if (i9 != 21) {
            switch (i9) {
                case 12:
                    zMo6857p1 = this.f19230j.mo6837k1('{');
                    break;
                case 13:
                    zMo6857p1 = this.f19230j.mo6837k1('}');
                    break;
                case 14:
                    zMo6857p1 = this.f19230j.mo6837k1('[');
                    break;
                case 15:
                    zMo6857p1 = this.f19230j.mo6837k1(']');
                    break;
                default:
                    throw new JSONException("not support operation");
            }
        } else {
            zMo6857p1 = this.f19230j.mo6868s1();
        }
        if (!zMo6857p1) {
            throw new JSONException("not support operation");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // p282n0.InterfaceC6257b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void nextToken() {
        this.f19232l = null;
        char cM6844m0 = this.f19230j.m6844m0();
        switch (cM6844m0) {
            case '\"':
            case '\'':
                this.f19232l = this.f19230j.mo6819e3();
                return;
            case '+':
            case '-':
                this.f19230j.mo6793W2();
                return;
            case '[':
            case ']':
            case InterfaceC5687r.f17558k0 /* 123 */:
            case '}':
                this.f19230j.mo6824g1();
                return;
            case 'f':
            case InterfaceC5687r.f17537d0 /* 116 */:
                this.f19230j.mo6835j2();
                return;
            case IjkMediaMeta.FF_PROFILE_H264_HIGH_10 /* 110 */:
                this.f19230j.mo6787U2();
                return;
            default:
                switch (cM6844m0) {
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        break;
                    case ':':
                        break;
                    default:
                        if (!this.f19230j.mo6857p1()) {
                            throw new JSONException("not support operation");
                        }
                        return;
                }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: n0.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19233a;

        static {
            int[] iArr = new int[Feature.values().length];
            f19233a = iArr;
            try {
                iArr[Feature.AllowUnQuotedFieldNames.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19233a[Feature.SupportArrayToBean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19233a[Feature.DisableFieldSmartMatch.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19233a[Feature.SupportAutoType.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19233a[Feature.NonStringKeyAsString.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19233a[Feature.ErrorOnEnumNotMatch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19233a[Feature.SupportClassForName.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19233a[Feature.ErrorOnNotSupportAutoType.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19233a[Feature.UseNativeJavaObject.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19233a[Feature.UseBigDecimal.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19233a[Feature.OrderedField.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: b */
    public long mo20812b() {
        return this.f19230j.m6884x0();
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: c */
    public int mo20813c() {
        return this.f19230j.m6878v0();
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: d */
    public JSONReader mo20814d() {
        return this.f19230j;
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: e */
    public char mo20815e() {
        return this.f19230j.m6844m0();
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: f */
    public boolean mo20816f() {
        return this.f19230j.m6773O0();
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: g */
    public String mo20817g() {
        return this.f19232l;
    }

    @Override // p282n0.InterfaceC6257b
    /* renamed from: h */
    public boolean mo20818h() {
        return this.f19230j.m6773O0();
    }

    /* renamed from: i */
    public void m20819i(Feature feature, boolean z9) {
        JSONReader.Feature feature2;
        boolean z10 = true;
        switch (a.f19233a[feature.ordinal()]) {
            case 1:
                feature2 = JSONReader.Feature.AllowUnQuotedFieldNames;
                z10 = false;
                break;
            case 2:
                feature2 = JSONReader.Feature.SupportArrayToBean;
                z10 = false;
                break;
            case 3:
                feature2 = JSONReader.Feature.SupportSmartMatch;
                break;
            case 4:
                feature2 = JSONReader.Feature.SupportAutoType;
                z10 = false;
                break;
            case 5:
                feature2 = JSONReader.Feature.NonStringKeyAsString;
                z10 = false;
                break;
            case 6:
                feature2 = JSONReader.Feature.ErrorOnEnumNotMatch;
                z10 = false;
                break;
            case 7:
                feature2 = JSONReader.Feature.SupportClassForName;
                z10 = false;
                break;
            case 8:
                feature2 = JSONReader.Feature.ErrorOnNotSupportAutoType;
                z10 = false;
                break;
            case 9:
                feature2 = JSONReader.Feature.UseNativeObject;
                z10 = false;
                break;
            case 10:
                feature2 = JSONReader.Feature.UseBigDecimalForDoubles;
                break;
            case 11:
                this.f19231k = z9;
            default:
                feature2 = null;
                z10 = false;
                break;
        }
        if (feature2 == null) {
            return;
        }
        if (z10) {
            z9 = !z9;
        }
        this.f19230j.m6871t0().m6894b(feature2, z9);
    }

    /* renamed from: j */
    public boolean m20820j(Feature feature) {
        JSONReader.Feature feature2;
        switch (a.f19233a[feature.ordinal()]) {
            case 1:
                feature2 = JSONReader.Feature.AllowUnQuotedFieldNames;
                break;
            case 2:
                feature2 = JSONReader.Feature.SupportArrayToBean;
                break;
            case 3:
                feature2 = JSONReader.Feature.SupportSmartMatch;
                break;
            case 4:
                feature2 = JSONReader.Feature.SupportAutoType;
                break;
            case 5:
                feature2 = JSONReader.Feature.NonStringKeyAsString;
                break;
            case 6:
                feature2 = JSONReader.Feature.ErrorOnEnumNotMatch;
                break;
            case 7:
                feature2 = JSONReader.Feature.SupportClassForName;
                break;
            case 8:
                feature2 = JSONReader.Feature.ErrorOnNotSupportAutoType;
                break;
            case 9:
                feature2 = JSONReader.Feature.UseNativeObject;
                break;
            case 10:
                return !this.f19230j.m6771N0(JSONReader.Feature.UseBigDecimalForDoubles);
            default:
                feature2 = null;
                break;
        }
        if (feature2 == null) {
            return true;
        }
        return this.f19230j.m6771N0(feature2);
    }

    /* renamed from: k */
    public boolean m20821k() {
        return this.f19231k;
    }

    public C6259d(String str) {
        this.f19230j = JSONReader.m6709A1(str);
    }

    public C6259d(String str, int i9) {
        this.f19230j = JSONReader.m6712D1(str, AbstractC3221g.createReadContext(i9, new Feature[0]));
    }
}
