package p607gx;

import com.chaoxing.mobile.office.utils.C20074a;
import com.google.zxing.client.result.ParsedResultType;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gx.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33432g extends AbstractC33446q {

    /* renamed from: m */
    public static final Pattern f128099m = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");

    /* renamed from: n */
    public static final long[] f128100n = {C20074a.f73703d, 86400000, 3600000, 60000, 1000};

    /* renamed from: o */
    public static final Pattern f128101o = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");

    /* renamed from: b */
    public final String f128102b;

    /* renamed from: c */
    public final long f128103c;

    /* renamed from: d */
    public final boolean f128104d;

    /* renamed from: e */
    public final long f128105e;

    /* renamed from: f */
    public final boolean f128106f;

    /* renamed from: g */
    public final String f128107g;

    /* renamed from: h */
    public final String f128108h;

    /* renamed from: i */
    public final String[] f128109i;

    /* renamed from: j */
    public final String f128110j;

    /* renamed from: k */
    public final double f128111k;

    /* renamed from: l */
    public final double f128112l;

    public C33432g(String str, String str2, String str3, String str4, String str5, String str6, String[] strArr, String str7, double d11, double d12) {
        super(ParsedResultType.CALENDAR);
        this.f128102b = str;
        try {
            long jM135446s = m135446s(str2);
            this.f128103c = jM135446s;
            if (str3 == null) {
                long jM135448u = m135448u(str4);
                this.f128105e = jM135448u < 0 ? -1L : jM135446s + jM135448u;
            } else {
                try {
                    this.f128105e = m135446s(str3);
                } catch (ParseException e11) {
                    throw new IllegalArgumentException(e11.toString());
                }
            }
            int length = str2.length();
            boolean z11 = false;
            this.f128104d = length == 8;
            if (str3 != null && str3.length() == 8) {
                z11 = true;
            }
            this.f128106f = z11;
            this.f128107g = str5;
            this.f128108h = str6;
            this.f128109i = strArr;
            this.f128110j = str7;
            this.f128111k = d11;
            this.f128112l = d12;
        } catch (ParseException e12) {
            throw new IllegalArgumentException(e12.toString());
        }
    }

    /* renamed from: e */
    public static String m135445e(boolean z11, long j11) {
        if (j11 < 0) {
            return null;
        }
        return (z11 ? DateFormat.getDateInstance(2) : DateFormat.getDateTimeInstance(2, 2)).format(Long.valueOf(j11));
    }

    /* renamed from: s */
    public static long m135446s(String str) throws ParseException {
        if (!f128101o.matcher(str).matches()) {
            throw new ParseException(str, 0);
        }
        if (str.length() == 8) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        }
        if (str.length() != 16 || str.charAt(15) != 'Z') {
            return m135447t(str);
        }
        long jM135447t = m135447t(str.substring(0, 15));
        long j11 = jM135447t + r5.get(15);
        new GregorianCalendar().setTime(new Date(j11));
        return j11 + r5.get(16);
    }

    /* renamed from: t */
    public static long m135447t(String str) throws ParseException {
        return new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH).parse(str).getTime();
    }

    /* renamed from: u */
    public static long m135448u(CharSequence charSequence) {
        if (charSequence == null) {
            return -1L;
        }
        Matcher matcher = f128099m.matcher(charSequence);
        if (!matcher.matches()) {
            return -1L;
        }
        long j11 = 0;
        int i11 = 0;
        while (true) {
            long[] jArr = f128100n;
            if (i11 >= jArr.length) {
                return j11;
            }
            int i12 = i11 + 1;
            if (matcher.group(i12) != null) {
                j11 += jArr[i11] * Integer.parseInt(r5);
            }
            i11 = i12;
        }
    }

    @Override // p607gx.AbstractC33446q
    /* renamed from: a */
    public String mo135393a() {
        StringBuilder sb2 = new StringBuilder(100);
        AbstractC33446q.m135523c(this.f128102b, sb2);
        AbstractC33446q.m135523c(m135445e(this.f128104d, this.f128103c), sb2);
        AbstractC33446q.m135523c(m135445e(this.f128106f, this.f128105e), sb2);
        AbstractC33446q.m135523c(this.f128107g, sb2);
        AbstractC33446q.m135523c(this.f128108h, sb2);
        AbstractC33446q.m135524d(this.f128109i, sb2);
        AbstractC33446q.m135523c(this.f128110j, sb2);
        return sb2.toString();
    }

    /* renamed from: f */
    public String[] m135449f() {
        return this.f128109i;
    }

    /* renamed from: g */
    public String m135450g() {
        return this.f128110j;
    }

    @Deprecated
    /* renamed from: h */
    public Date m135451h() {
        if (this.f128105e < 0) {
            return null;
        }
        return new Date(this.f128105e);
    }

    /* renamed from: i */
    public long m135452i() {
        return this.f128105e;
    }

    /* renamed from: j */
    public double m135453j() {
        return this.f128111k;
    }

    /* renamed from: k */
    public String m135454k() {
        return this.f128107g;
    }

    /* renamed from: l */
    public double m135455l() {
        return this.f128112l;
    }

    /* renamed from: m */
    public String m135456m() {
        return this.f128108h;
    }

    @Deprecated
    /* renamed from: n */
    public Date m135457n() {
        return new Date(this.f128103c);
    }

    /* renamed from: o */
    public long m135458o() {
        return this.f128103c;
    }

    /* renamed from: p */
    public String m135459p() {
        return this.f128102b;
    }

    /* renamed from: q */
    public boolean m135460q() {
        return this.f128106f;
    }

    /* renamed from: r */
    public boolean m135461r() {
        return this.f128104d;
    }
}
