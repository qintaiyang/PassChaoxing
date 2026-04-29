package p408z0;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7864b {

    /* renamed from: b */
    public final String f24515b;

    /* renamed from: c */
    public final boolean f24516c;

    /* renamed from: d */
    public final boolean f24517d;

    /* renamed from: e */
    public final boolean f24518e;

    /* renamed from: f */
    public final boolean f24519f;

    /* renamed from: g */
    public final boolean f24520g;

    /* renamed from: h */
    public final boolean f24521h;

    /* renamed from: i */
    public final Locale f24522i;

    /* renamed from: j */
    public final boolean f24523j;

    /* renamed from: k */
    public final boolean f24524k;

    /* renamed from: l */
    public final boolean f24525l;

    /* renamed from: m */
    public final boolean f24526m;

    /* renamed from: n */
    public DateTimeFormatter f24527n;

    public AbstractC7864b(String str) {
        this(str, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC7864b(String str, Locale locale) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        str = str != null ? str.replaceAll("aa", "a") : str;
        this.f24515b = str;
        this.f24522i = locale;
        this.f24524k = "yyyyMMddHHmmss".equals(str);
        this.f24523j = "yyyy-MM-dd HH:mm:ss".equals(str);
        this.f24525l = "yyyy-MM-dd".equals(str);
        this.f24526m = "yyyyMMdd".equals(str);
        boolean z13 = false;
        if (str != null) {
            z10 = true;
            switch (str) {
                case "millis":
                    z9 = false;
                    z11 = false;
                    z12 = false;
                    break;
                case "unixtime":
                    z13 = true;
                    z9 = false;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    break;
                case "iso8601":
                    z9 = true;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    break;
                default:
                    boolean z14 = str.indexOf(100) != -1;
                    if (str.indexOf(72) == -1 && str.indexOf(104) == -1 && str.indexOf(75) == -1 && str.indexOf(107) == -1) {
                        z10 = false;
                    }
                    z11 = z14;
                    z12 = z10;
                    z9 = false;
                    z10 = false;
                    break;
            }
        } else {
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        this.f24516c = z13;
        this.f24517d = z10;
        this.f24518e = z9;
        this.f24519f = z11;
        this.f24520g = z12;
        this.f24521h = "yyyyMMddHHmmssSSSZ".equals(str);
    }

    /* renamed from: T */
    public DateTimeFormatter m25934T() {
        String str;
        if (this.f24527n == null && (str = this.f24515b) != null && !this.f24517d && !this.f24518e && !this.f24516c) {
            Locale locale = this.f24522i;
            if (locale == null) {
                this.f24527n = DateTimeFormatter.ofPattern(str);
            } else {
                this.f24527n = DateTimeFormatter.ofPattern(str, locale);
            }
        }
        return this.f24527n;
    }

    /* renamed from: U */
    public DateTimeFormatter m25935U(Locale locale) {
        Locale locale2;
        if (this.f24515b == null || this.f24517d || this.f24518e || this.f24516c) {
            return null;
        }
        if (this.f24527n != null && ((this.f24522i == null && (locale == null || locale == Locale.getDefault())) || ((locale2 = this.f24522i) != null && locale2.equals(locale)))) {
            return this.f24527n;
        }
        if (locale != null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(this.f24515b, locale);
            this.f24527n = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        Locale locale3 = this.f24522i;
        if (locale3 == null) {
            DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(this.f24515b);
            this.f24527n = dateTimeFormatterOfPattern2;
            return dateTimeFormatterOfPattern2;
        }
        DateTimeFormatter dateTimeFormatterOfPattern3 = DateTimeFormatter.ofPattern(this.f24515b, locale3);
        this.f24527n = dateTimeFormatterOfPattern3;
        return dateTimeFormatterOfPattern3;
    }
}
