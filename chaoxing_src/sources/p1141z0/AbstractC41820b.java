package p1141z0;

import java.time.format.DateTimeFormatter;
import java.util.Locale;
import l30.C37316a;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41820b {

    /* renamed from: b */
    public final String f151775b;

    /* renamed from: c */
    public final boolean f151776c;

    /* renamed from: d */
    public final boolean f151777d;

    /* renamed from: e */
    public final boolean f151778e;

    /* renamed from: f */
    public final boolean f151779f;

    /* renamed from: g */
    public final boolean f151780g;

    /* renamed from: h */
    public final boolean f151781h;

    /* renamed from: i */
    public final Locale f151782i;

    /* renamed from: j */
    public final boolean f151783j;

    /* renamed from: k */
    public final boolean f151784k;

    /* renamed from: l */
    public final boolean f151785l;

    /* renamed from: m */
    public final boolean f151786m;

    /* renamed from: n */
    public DateTimeFormatter f151787n;

    public AbstractC41820b(String str) {
        this(str, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC41820b(String str, Locale locale) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        str = str != null ? str.replaceAll("aa", "a") : str;
        this.f151775b = str;
        this.f151782i = locale;
        this.f151784k = C37316a.f137891a.equals(str);
        this.f151783j = "yyyy-MM-dd HH:mm:ss".equals(str);
        this.f151785l = C37317b.f137893b.equals(str);
        this.f151786m = "yyyyMMdd".equals(str);
        boolean z15 = false;
        if (str != null) {
            z12 = true;
            switch (str) {
                case "millis":
                    z11 = false;
                    z13 = false;
                    z14 = false;
                    break;
                case "unixtime":
                    z15 = true;
                    z11 = false;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    break;
                case "iso8601":
                    z11 = true;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    break;
                default:
                    boolean z16 = str.indexOf(100) != -1;
                    if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                        z12 = false;
                    }
                    z13 = z16;
                    z14 = z12;
                    z11 = false;
                    z12 = false;
                    break;
            }
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        this.f151776c = z15;
        this.f151777d = z12;
        this.f151778e = z11;
        this.f151779f = z13;
        this.f151780g = z14;
        this.f151781h = "yyyyMMddHHmmssSSSZ".equals(str);
    }

    /* renamed from: T */
    public DateTimeFormatter m169105T() {
        String str;
        if (this.f151787n == null && (str = this.f151775b) != null && !this.f151777d && !this.f151778e && !this.f151776c) {
            Locale locale = this.f151782i;
            if (locale == null) {
                this.f151787n = DateTimeFormatter.ofPattern(str);
            } else {
                this.f151787n = DateTimeFormatter.ofPattern(str, locale);
            }
        }
        return this.f151787n;
    }

    /* renamed from: U */
    public DateTimeFormatter m169106U(Locale locale) {
        Locale locale2;
        if (this.f151775b == null || this.f151777d || this.f151778e || this.f151776c) {
            return null;
        }
        if (this.f151787n != null && ((this.f151782i == null && (locale == null || locale == Locale.getDefault())) || ((locale2 = this.f151782i) != null && locale2.equals(locale)))) {
            return this.f151787n;
        }
        if (locale != null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(this.f151775b, locale);
            this.f151787n = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        Locale locale3 = this.f151782i;
        if (locale3 == null) {
            DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(this.f151775b);
            this.f151787n = dateTimeFormatterOfPattern2;
            return dateTimeFormatterOfPattern2;
        }
        DateTimeFormatter dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern(this.f151775b, locale3);
        this.f151787n = dateTimeFormatterOfPattern3;
        return dateTimeFormatterOfPattern3;
    }
}
