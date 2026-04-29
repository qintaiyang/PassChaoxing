package p1098xt;

import b10.C2852g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xt.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41480h {

    /* renamed from: j */
    public static int f150796j;

    /* renamed from: a */
    public String f150797a;

    /* renamed from: b */
    public String f150798b;

    /* renamed from: c */
    public String f150799c;

    /* renamed from: d */
    public String f150800d;

    /* renamed from: e */
    public String f150801e;

    /* renamed from: f */
    public String f150802f;

    /* renamed from: g */
    public boolean f150803g;

    /* renamed from: h */
    public boolean f150804h;

    /* renamed from: i */
    public boolean f150805i;

    public C41480h(String styleName) {
        this.f150802f = "";
        this.f150797a = styleName;
    }

    /* renamed from: a */
    public static String m167888a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("default");
        int i11 = f150796j;
        f150796j = i11 + 1;
        sb2.append(i11);
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m167889b(String format, String value) {
        if (format.equalsIgnoreCase("name")) {
            if (value.equals("transparent")) {
                return "00000000";
            }
            if (value.equals(C2852g.f2830a)) {
                return "000000ff";
            }
            if (value.equals("silver")) {
                return "c0c0c0ff";
            }
            if (value.equals("gray")) {
                return "808080ff";
            }
            if (value.equals(C2852g.f2831b)) {
                return "ffffffff";
            }
            if (value.equals("maroon")) {
                return "800000ff";
            }
            if (value.equals("red")) {
                return "ff0000ff";
            }
            if (value.equals("purple")) {
                return "800080ff";
            }
            if (value.equals("fuchsia")) {
                return "ff00ffff";
            }
            if (value.equals("magenta")) {
                return "ff00ffff ";
            }
            if (value.equals("green")) {
                return "008000ff";
            }
            if (value.equals("lime")) {
                return "00ff00ff";
            }
            if (value.equals("olive")) {
                return "808000ff";
            }
            if (value.equals("yellow")) {
                return "ffff00ff";
            }
            if (value.equals("navy")) {
                return "000080ff";
            }
            if (value.equals("blue")) {
                return "0000ffff";
            }
            if (value.equals("teal")) {
                return "008080ff";
            }
            if (value.equals("aqua")) {
                return "00ffffff";
            }
            if (value.equals("cyan")) {
                return "00ffffff ";
            }
            return null;
        }
        if (format.equalsIgnoreCase("&HBBGGRR")) {
            return value.substring(6) + value.substring(4, 5) + value.substring(2, 3) + "ff";
        }
        if (format.equalsIgnoreCase("&HAABBGGRR")) {
            return value.substring(8) + value.substring(6, 7) + value.substring(4, 5) + value.substring(2, 3);
        }
        if (format.equalsIgnoreCase("decimalCodedBBGGRR")) {
            String hexString = Integer.toHexString(Integer.parseInt(value));
            while (hexString.length() < 6) {
                hexString = "0" + hexString;
            }
            return hexString.substring(4) + hexString.substring(2, 4) + hexString.substring(0, 2) + "ff";
        }
        if (!format.equalsIgnoreCase("decimalCodedAABBGGRR")) {
            return null;
        }
        String hexString2 = Long.toHexString(Long.parseLong(value));
        while (hexString2.length() < 8) {
            hexString2 = "0" + hexString2;
        }
        return hexString2.substring(6) + hexString2.substring(4, 6) + hexString2.substring(2, 4) + hexString2.substring(0, 2);
    }

    public C41480h(String styleName, C41480h style) {
        this.f150802f = "";
        this.f150797a = styleName;
        this.f150798b = style.f150798b;
        this.f150799c = style.f150799c;
        this.f150800d = style.f150800d;
        this.f150801e = style.f150801e;
        this.f150802f = style.f150802f;
        this.f150803g = style.f150803g;
        this.f150805i = style.f150805i;
        this.f150804h = style.f150804h;
    }
}
