package p1014vb;

import b10.C2852g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vb.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40708h {

    /* renamed from: j */
    public static int f148312j;

    /* renamed from: a */
    public String f148313a;

    /* renamed from: b */
    public String f148314b;

    /* renamed from: c */
    public String f148315c;

    /* renamed from: d */
    public String f148316d;

    /* renamed from: e */
    public String f148317e;

    /* renamed from: f */
    public String f148318f;

    /* renamed from: g */
    public boolean f148319g;

    /* renamed from: h */
    public boolean f148320h;

    /* renamed from: i */
    public boolean f148321i;

    public C40708h(String styleName) {
        this.f148318f = "";
        this.f148313a = styleName;
    }

    /* renamed from: a */
    public static String m165565a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("default");
        int i11 = f148312j;
        f148312j = i11 + 1;
        sb2.append(i11);
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m165566b(String format, String value) {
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

    public C40708h(String styleName, C40708h style) {
        this.f148318f = "";
        this.f148313a = styleName;
        this.f148314b = style.f148314b;
        this.f148315c = style.f148315c;
        this.f148316d = style.f148316d;
        this.f148317e = style.f148317e;
        this.f148318f = style.f148318f;
        this.f148319g = style.f148319g;
        this.f148321i = style.f148321i;
        this.f148320h = style.f148320h;
    }
}
