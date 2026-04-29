package p772n0;

import com.alibaba.fastjson.AbstractC3746g;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson2.JSONReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37829d extends AbstractC37828c {

    /* renamed from: j */
    public final JSONReader f139669j;

    /* renamed from: k */
    public boolean f139670k;

    /* renamed from: l */
    public String f139671l;

    public C37829d(JSONReader jSONReader) {
        this.f139669j = jSONReader;
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: a */
    public final void mo155610a(int i11) {
        boolean zMo10139p1;
        this.f139671l = null;
        if (i11 == 8) {
            zMo10139p1 = this.f139669j.mo10139p1();
        } else if (i11 == 17) {
            zMo10139p1 = this.f139669j.mo10119k1(':');
        } else if (i11 != 21) {
            switch (i11) {
                case 12:
                    zMo10139p1 = this.f139669j.mo10119k1('{');
                    break;
                case 13:
                    zMo10139p1 = this.f139669j.mo10119k1('}');
                    break;
                case 14:
                    zMo10139p1 = this.f139669j.mo10119k1('[');
                    break;
                case 15:
                    zMo10139p1 = this.f139669j.mo10119k1(']');
                    break;
                default:
                    throw new JSONException("not support operation");
            }
        } else {
            zMo10139p1 = this.f139669j.mo10150s1();
        }
        if (!zMo10139p1) {
            throw new JSONException("not support operation");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // p772n0.InterfaceC37827b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void nextToken() {
        this.f139671l = null;
        char cM10126m0 = this.f139669j.m10126m0();
        switch (cM10126m0) {
            case '\"':
            case '\'':
                this.f139671l = this.f139669j.mo10101e3();
                return;
            case '+':
            case '-':
                this.f139669j.mo10075W2();
                return;
            case '[':
            case ']':
            case '{':
            case '}':
                this.f139669j.mo10106g1();
                return;
            case 'f':
            case 't':
                this.f139669j.mo10117j2();
                return;
            case 'n':
                this.f139669j.mo10069U2();
                return;
            default:
                switch (cM10126m0) {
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
                        if (!this.f139669j.mo10139p1()) {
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
        public static final /* synthetic */ int[] f139672a;

        static {
            int[] iArr = new int[Feature.values().length];
            f139672a = iArr;
            try {
                iArr[Feature.AllowUnQuotedFieldNames.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f139672a[Feature.SupportArrayToBean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f139672a[Feature.DisableFieldSmartMatch.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f139672a[Feature.SupportAutoType.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f139672a[Feature.NonStringKeyAsString.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f139672a[Feature.ErrorOnEnumNotMatch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f139672a[Feature.SupportClassForName.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f139672a[Feature.ErrorOnNotSupportAutoType.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f139672a[Feature.UseNativeJavaObject.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f139672a[Feature.UseBigDecimal.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f139672a[Feature.OrderedField.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: b */
    public long mo155611b() {
        return this.f139669j.m10166x0();
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: c */
    public int mo155612c() {
        return this.f139669j.m10160v0();
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: d */
    public JSONReader mo155613d() {
        return this.f139669j;
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: e */
    public char mo155614e() {
        return this.f139669j.m10126m0();
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: f */
    public boolean mo155615f() {
        return this.f139669j.m10055O0();
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: g */
    public String mo155616g() {
        return this.f139671l;
    }

    @Override // p772n0.InterfaceC37827b
    /* renamed from: h */
    public boolean mo155617h() {
        return this.f139669j.m10055O0();
    }

    /* renamed from: i */
    public void m155618i(Feature feature, boolean z11) {
        JSONReader.Feature feature2;
        boolean z12 = true;
        switch (a.f139672a[feature.ordinal()]) {
            case 1:
                feature2 = JSONReader.Feature.AllowUnQuotedFieldNames;
                z12 = false;
                break;
            case 2:
                feature2 = JSONReader.Feature.SupportArrayToBean;
                z12 = false;
                break;
            case 3:
                feature2 = JSONReader.Feature.SupportSmartMatch;
                break;
            case 4:
                feature2 = JSONReader.Feature.SupportAutoType;
                z12 = false;
                break;
            case 5:
                feature2 = JSONReader.Feature.NonStringKeyAsString;
                z12 = false;
                break;
            case 6:
                feature2 = JSONReader.Feature.ErrorOnEnumNotMatch;
                z12 = false;
                break;
            case 7:
                feature2 = JSONReader.Feature.SupportClassForName;
                z12 = false;
                break;
            case 8:
                feature2 = JSONReader.Feature.ErrorOnNotSupportAutoType;
                z12 = false;
                break;
            case 9:
                feature2 = JSONReader.Feature.UseNativeObject;
                z12 = false;
                break;
            case 10:
                feature2 = JSONReader.Feature.UseBigDecimalForDoubles;
                break;
            case 11:
                this.f139670k = z11;
            default:
                feature2 = null;
                z12 = false;
                break;
        }
        if (feature2 == null) {
            return;
        }
        if (z12) {
            z11 = !z11;
        }
        this.f139669j.m10153t0().m10176b(feature2, z11);
    }

    /* renamed from: j */
    public boolean m155619j(Feature feature) {
        JSONReader.Feature feature2;
        switch (a.f139672a[feature.ordinal()]) {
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
                return !this.f139669j.m10053N0(JSONReader.Feature.UseBigDecimalForDoubles);
            default:
                feature2 = null;
                break;
        }
        if (feature2 == null) {
            return true;
        }
        return this.f139669j.m10053N0(feature2);
    }

    /* renamed from: k */
    public boolean m155620k() {
        return this.f139670k;
    }

    public C37829d(String str) {
        this.f139669j = JSONReader.m9991A1(str);
    }

    public C37829d(String str, int i11) {
        this.f139669j = JSONReader.m9994D1(str, AbstractC3746g.createReadContext(i11, new Feature[0]));
    }
}
