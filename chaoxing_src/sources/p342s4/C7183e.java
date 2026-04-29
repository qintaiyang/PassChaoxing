package p342s4;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import anet.channel.strategy.dispatch.DispatchConstants;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.load.resource.bitmap.C5013v;
import com.chaoxing.aicore.request.CozeBaseRequester;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import pl.droidsonroids.relinker.C6661e;
import xcrash.C7790k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7183e {

    /* renamed from: a */
    public static final String f22573a = "text/plain";

    /* renamed from: b */
    public static final String f22574b = "text/css";

    /* renamed from: c */
    public static final String f22575c = "text/html";

    /* renamed from: d */
    public static final String f22576d = "text/javascript";

    /* renamed from: e */
    public static final String f22577e = "text/xml";

    /* renamed from: f */
    public static final String f22578f = "text/csv";

    /* renamed from: g */
    public static final String f22579g = "image/webp";

    /* renamed from: h */
    public static final String f22580h = "image/jpeg";

    /* renamed from: i */
    public static final String f22581i = "image/png";

    /* renamed from: j */
    public static final String f22582j = "image/gif";

    /* renamed from: k */
    public static final String f22583k = "image/svg+xml";

    /* renamed from: l */
    public static final String f22584l = "image/bmp";

    /* renamed from: m */
    public static final String f22585m = "image/tiff";

    /* renamed from: n */
    public static final String f22586n = "image/ico";

    /* renamed from: o */
    public static final String f22587o = "audio/mpeg";

    /* renamed from: p */
    public static final String f22588p = "audio/ogg";

    /* renamed from: q */
    public static final String f22589q = "audio/vnd.wave";

    /* renamed from: r */
    public static final String f22590r = "audio/webm";

    /* renamed from: s */
    public static final String f22591s = "audio/flac";

    /* renamed from: t */
    public static final String f22592t = "application/octet-stream";

    /* renamed from: u */
    public static final String f22593u = "application/json";

    /* renamed from: v */
    public static final String f22594v = "application/pdf";

    /* renamed from: w */
    public static final String f22595w = "application/zip";

    /* renamed from: x */
    public static final String f22596x = "application/epub+zip";

    /* renamed from: y */
    public static final String f22597y = "application/x-mobipocket-ebook";

    /* renamed from: z */
    public static final Map<String, String> f22598z = new HashMap();

    /* renamed from: A */
    public static final Map<String, String> f22572A = new HashMap();

    static {
        m24096a("application/andrew-inset", "ez");
        m24096a("application/dsptype", "tsp");
        m24096a("application/futuresplash", "spl");
        m24096a("application/hta", "hta");
        m24096a("application/mac-binhex40", "hqx");
        m24096a("application/mac-compactpro", "cpt");
        m24096a("application/mathematica", "nb");
        m24096a("application/msaccess", "mdb");
        m24096a("application/oda", "oda");
        m24096a("application/ogg", C7181c.f22518E);
        m24096a(f22594v, C7181c.f22534a);
        m24096a(f22596x, C7181c.f22528O);
        m24096a(f22597y, "mobi");
        m24096a("application/pgp-keys", "key");
        m24096a("application/pgp-signature", "pgp");
        m24096a("application/pics-rules", "prf");
        m24096a("application/rar", C7181c.f22526M);
        m24096a("application/rdf+xml", "rdf");
        m24096a("application/rss+xml", "rss");
        m24096a(f22595w, C7181c.f22525L);
        m24096a("application/vnd.android.package-archive", C7181c.f22527N);
        m24096a("application/vnd.cinderella", "cdy");
        m24096a("application/vnd.ms-pki.stl", "stl");
        m24096a("application/vnd.oasis.opendocument.database", "odb");
        m24096a("application/vnd.oasis.opendocument.formula", "odf");
        m24096a("application/vnd.oasis.opendocument.graphics", "odg");
        m24096a("application/vnd.oasis.opendocument.graphics-template", "otg");
        m24096a("application/vnd.oasis.opendocument.image", "odi");
        m24096a("application/vnd.oasis.opendocument.spreadsheet", "ods");
        m24096a("application/vnd.oasis.opendocument.spreadsheet-template", "ots");
        m24096a("application/vnd.oasis.opendocument.text", "odt");
        m24096a("application/vnd.oasis.opendocument.text-master", "odm");
        m24096a("application/vnd.oasis.opendocument.text-template", "ott");
        m24096a("application/vnd.oasis.opendocument.text-web", "oth");
        m24096a("application/vnd.google-earth.kml+xml", "kml");
        m24096a("application/vnd.google-earth.kmz", "kmz");
        m24096a("application/msword", C7181c.f22536c);
        m24096a("application/msword", "dot");
        m24096a("application/vnd.openxmlformats-officedocument.wordprocessingml.document", C7181c.f22537d);
        m24096a("application/vnd.openxmlformats-officedocument.wordprocessingml.template", "dotx");
        m24096a("application/vnd.ms-excel", C7181c.f22538e);
        m24096a("application/vnd.ms-excel", "xlt");
        m24096a("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", C7181c.f22539f);
        m24096a("application/vnd.openxmlformats-officedocument.spreadsheetml.template", "xltx");
        m24096a("application/vnd.ms-powerpoint", C7181c.f22540g);
        m24096a("application/vnd.ms-powerpoint", "pot");
        m24096a("application/vnd.ms-powerpoint", "pps");
        m24096a("application/vnd.openxmlformats-officedocument.presentationml.presentation", C7181c.f22541h);
        m24096a("application/vnd.openxmlformats-officedocument.presentationml.template", "potx");
        m24096a("application/vnd.openxmlformats-officedocument.presentationml.slideshow", "ppsx");
        m24096a("application/vnd.rim.cod", "cod");
        m24096a("application/vnd.smaf", "mmf");
        m24096a("application/vnd.stardivision.calc", "sdc");
        m24096a("application/vnd.stardivision.draw", "sda");
        m24096a("application/vnd.stardivision.impress", "sdd");
        m24096a("application/vnd.stardivision.impress", "sdp");
        m24096a("application/vnd.stardivision.math", "smf");
        m24096a("application/vnd.stardivision.writer", "sdw");
        m24096a("application/vnd.stardivision.writer", "vor");
        m24096a("application/vnd.stardivision.writer-global", "sgl");
        m24096a("application/vnd.sun.xml.calc", "sxc");
        m24096a("application/vnd.sun.xml.calc.template", "stc");
        m24096a("application/vnd.sun.xml.draw", "sxd");
        m24096a("application/vnd.sun.xml.draw.template", "std");
        m24096a("application/vnd.sun.xml.impress", "sxi");
        m24096a("application/vnd.sun.xml.impress.template", "sti");
        m24096a("application/vnd.sun.xml.math", "sxm");
        m24096a("application/vnd.sun.xml.writer", "sxw");
        m24096a("application/vnd.sun.xml.writer.global", "sxg");
        m24096a("application/vnd.sun.xml.writer.template", "stw");
        m24096a("application/vnd.visio", "vsd");
        m24096a("application/x-abiword", "abw");
        m24096a("application/x-apple-diskimage", "dmg");
        m24096a("application/x-bcpio", "bcpio");
        m24096a("application/x-bittorrent", "torrent");
        m24096a("application/x-cdf", "cdf");
        m24096a("application/x-cdlink", "vcd");
        m24096a("application/x-chess-pgn", "pgn");
        m24096a("application/x-cpio", "cpio");
        m24096a("application/x-debian-package", "deb");
        m24096a("application/x-debian-package", "udeb");
        m24096a("application/x-director", "dcr");
        m24096a("application/x-director", MapBundleKey.MapObjKey.OBJ_DIR);
        m24096a("application/x-director", "dxr");
        m24096a("application/x-dms", "dms");
        m24096a("application/x-doom", "wad");
        m24096a("application/x-dvi", "dvi");
        m24096a("application/x-flac", C7181c.f22523J);
        m24096a("application/x-font", "pfa");
        m24096a("application/x-font", "pfb");
        m24096a("application/x-font", "gsf");
        m24096a("application/x-font", "pcf");
        m24096a("application/x-font", "pcf.Z");
        m24096a("application/x-freemind", "mm");
        m24096a("application/x-futuresplash", "spl");
        m24096a("application/x-gnumeric", "gnumeric");
        m24096a("application/x-go-sgf", "sgf");
        m24096a("application/x-graphing-calculator", "gcf");
        m24096a("application/x-gtar", "gtar");
        m24096a("application/x-gtar", "tgz");
        m24096a("application/x-gtar", "taz");
        m24096a("application/x-hdf", "hdf");
        m24096a("application/x-ica", "ica");
        m24096a("application/x-internet-signup", "ins");
        m24096a("application/x-internet-signup", "isp");
        m24096a("application/x-iphone", "iii");
        m24096a("application/x-iso9660-image", "iso");
        m24096a("application/x-jmol", "jmz");
        m24096a("application/x-kchart", "chrt");
        m24096a("application/x-killustrator", "kil");
        m24096a("application/x-koan", "skp");
        m24096a("application/x-koan", "skd");
        m24096a("application/x-koan", "skt");
        m24096a("application/x-koan", "skm");
        m24096a("application/x-kpresenter", "kpr");
        m24096a("application/x-kpresenter", "kpt");
        m24096a("application/x-kspread", "ksp");
        m24096a("application/x-kword", "kwd");
        m24096a("application/x-kword", "kwt");
        m24096a("application/x-latex", "latex");
        m24096a("application/x-lha", "lha");
        m24096a("application/x-lzh", "lzh");
        m24096a("application/x-lzx", "lzx");
        m24096a("application/x-maker", "frm");
        m24096a("application/x-maker", "maker");
        m24096a("application/x-maker", TypedValues.AttributesType.S_FRAME);
        m24096a("application/x-maker", "fb");
        m24096a("application/x-maker", "book");
        m24096a("application/x-maker", "fbdoc");
        m24096a("application/x-mif", "mif");
        m24096a("application/x-ms-wmd", "wmd");
        m24096a("application/x-ms-wmz", "wmz");
        m24096a("application/x-msi", "msi");
        m24096a("application/x-ns-proxy-autoconfig", "pac");
        m24096a("application/x-nwc", "nwc");
        m24096a("application/x-object", "o");
        m24096a("application/x-oz-application", "oza");
        m24096a("application/x-pkcs12", "p12");
        m24096a("application/x-pkcs12", "pfx");
        m24096a("application/x-pkcs7-certreqresp", "p7r");
        m24096a("application/x-pkcs7-crl", "crl");
        m24096a("application/x-quicktimeplayer", "qtl");
        m24096a("application/x-shar", "shar");
        m24096a("application/x-shockwave-flash", "swf");
        m24096a("application/x-stuffit", "sit");
        m24096a("application/x-sv4cpio", "sv4cpio");
        m24096a("application/x-sv4crc", "sv4crc");
        m24096a("application/x-tar", "tar");
        m24096a("application/x-texinfo", "texinfo");
        m24096a("application/x-texinfo", "texi");
        m24096a("application/x-troff", DispatchConstants.TIMESTAMP);
        m24096a("application/x-troff", "roff");
        m24096a("application/x-troff-man", "man");
        m24096a("application/x-ustar", "ustar");
        m24096a("application/x-wais-source", MapBundleKey.MapObjKey.OBJ_SRC);
        m24096a("application/x-wingz", "wz");
        m24096a("application/x-webarchive", "webarchive");
        m24096a("application/x-webarchive-xml", "webarchivexml");
        m24096a("application/x-x509-ca-cert", "crt");
        m24096a("application/x-x509-user-cert", "crt");
        m24096a("application/x-xcf", "xcf");
        m24096a("application/x-xfig", "fig");
        m24096a("application/xhtml+xml", "xhtml");
        m24096a("audio/3gpp", "3gpp");
        m24096a("audio/amr", C7181c.f22522I);
        m24096a("audio/basic", "snd");
        m24096a("audio/midi", "mid");
        m24096a("audio/midi", "midi");
        m24096a("audio/midi", "kar");
        m24096a("audio/midi", "xmf");
        m24096a("audio/mobile-xmf", "mxmf");
        m24096a(f22587o, "mpga");
        m24096a(f22587o, "mpega");
        m24096a(f22587o, "mp2");
        m24096a(f22587o, C7181c.f22516C);
        m24096a(f22587o, C7181c.f22517D);
        m24096a("audio/mpegurl", "m3u");
        m24096a("audio/prs.sid", DispatchConstants.SID);
        m24096a("audio/x-aiff", "aif");
        m24096a("audio/x-aiff", "aiff");
        m24096a("audio/x-aiff", "aifc");
        m24096a("audio/x-gsm", "gsm");
        m24096a("audio/x-mpegurl", "m3u");
        m24096a("audio/x-ms-wma", C7181c.f22520G);
        m24096a("audio/x-ms-wax", "wax");
        m24096a("audio/x-pn-realaudio", "ra");
        m24096a("audio/x-pn-realaudio", C7181c.f22558y);
        m24096a("audio/x-pn-realaudio", "ram");
        m24096a("audio/x-realaudio", "ra");
        m24096a("audio/x-scpls", "pls");
        m24096a("audio/x-sd2", "sd2");
        m24096a("audio/x-wav", C7181c.f22519F);
        m24096a(f22584l, C7181c.f22547n);
        m24096a(f22582j, C7181c.f22546m);
        m24096a(f22586n, "ico");
        m24096a(f22586n, "cur");
        m24096a("image/ief", "ief");
        m24096a(f22579g, C7181c.f22549p);
        m24096a(f22580h, C7181c.f22544k);
        m24096a(f22580h, C7181c.f22543j);
        m24096a(f22580h, "jpe");
        m24096a("image/pcx", "pcx");
        m24096a(f22581i, C7181c.f22545l);
        m24096a(f22583k, C7181c.f22548o);
        m24096a(f22583k, "svgz");
        m24096a(f22585m, "tiff");
        m24096a(f22585m, "tif");
        m24096a("image/vnd.djvu", "djvu");
        m24096a("image/vnd.djvu", "djv");
        m24096a(C5013v.f14572l, "wbmp");
        m24096a("image/x-cmu-raster", "ras");
        m24096a("image/x-coreldraw", "cdr");
        m24096a("image/x-coreldrawpattern", "pat");
        m24096a("image/x-coreldrawtemplate", "cdt");
        m24096a("image/x-corelphotopaint", "cpt");
        m24096a("image/x-icon", "ico");
        m24096a("image/x-jg", "art");
        m24096a("image/x-jng", "jng");
        m24096a("image/x-ms-bmp", C7181c.f22547n);
        m24096a("image/x-photoshop", C7181c.f22550q);
        m24096a("image/x-portable-anymap", "pnm");
        m24096a("image/x-portable-bitmap", "pbm");
        m24096a("image/x-portable-graymap", "pgm");
        m24096a("image/x-portable-pixmap", "ppm");
        m24096a("image/x-rgb", "rgb");
        m24096a("image/x-xbitmap", "xbm");
        m24096a("image/x-xpixmap", "xpm");
        m24096a("image/x-xwindowdump", "xwd");
        m24096a("model/iges", "igs");
        m24096a("model/iges", "iges");
        m24096a("model/mesh", "msh");
        m24096a("model/mesh", "mesh");
        m24096a("model/mesh", "silo");
        m24096a("text/calendar", "ics");
        m24096a("text/calendar", "icz");
        m24096a("text/comma-separated-values", "csv");
        m24096a(f22574b, "css");
        m24096a(f22575c, "htm");
        m24096a(f22575c, "html");
        m24096a("text/h323", "323");
        m24096a("text/iuls", "uls");
        m24096a("text/mathml", "mml");
        m24096a("text/plain", C7181c.f22535b);
        m24096a("text/plain", "asc");
        m24096a("text/plain", CozeBaseRequester.f15481s);
        m24096a("text/plain", "diff");
        m24096a("text/plain", "po");
        m24096a("text/richtext", "rtx");
        m24096a("text/rtf", "rtf");
        m24096a("text/texmacs", MapBundleKey.MapObjKey.OBJ_SL_TIME);
        m24096a("text/text", "phps");
        m24096a("text/tab-separated-values", "tsv");
        m24096a(f22577e, "xml");
        m24096a("text/x-bibtex", "bib");
        m24096a("text/x-boo", "boo");
        m24096a("text/x-c++hdr", "h++");
        m24096a("text/x-c++hdr", "hpp");
        m24096a("text/x-c++hdr", "hxx");
        m24096a("text/x-c++hdr", "hh");
        m24096a("text/x-c++src", "c++");
        m24096a("text/x-c++src", "cpp");
        m24096a("text/x-c++src", "cxx");
        m24096a("text/x-chdr", "h");
        m24096a("text/x-component", "htc");
        m24096a("text/x-csh", "csh");
        m24096a("text/x-csrc", "c");
        m24096a("text/x-dsrc", C2706d.f2295l);
        m24096a("text/x-haskell", "hs");
        m24096a("text/x-java", C7790k.f24138h);
        m24096a("text/x-literate-haskell", "lhs");
        m24096a("text/x-moc", "moc");
        m24096a("text/x-pascal", "p");
        m24096a("text/x-pascal", "pas");
        m24096a("text/x-pcs-gcd", "gcd");
        m24096a("text/x-setext", "etx");
        m24096a("text/x-tcl", "tcl");
        m24096a("text/x-tex", "tex");
        m24096a("text/x-tex", "ltx");
        m24096a("text/x-tex", "sty");
        m24096a("text/x-tex", "cls");
        m24096a("text/x-vcalendar", "vcs");
        m24096a("text/x-vcard", "vcf");
        m24096a("video/3gpp", "3gpp");
        m24096a("video/3gpp", C7181c.f22554u);
        m24096a("video/3gpp", "3g2");
        m24096a("video/dl", "dl");
        m24096a("video/dv", "dif");
        m24096a("video/dv", "dv");
        m24096a("video/fli", "fli");
        m24096a("video/m4v", C7181c.f22553t);
        m24096a("video/mpeg", "mpeg");
        m24096a("video/mpeg", "mpg");
        m24096a("video/mpeg", "mpe");
        m24096a("video/mp4", C7181c.f22551r);
        m24096a("video/mpeg", "vob");
        m24096a("video/quicktime", "qt");
        m24096a("video/quicktime", C7181c.f22555v);
        m24096a("video/vnd.mpegurl", "mxu");
        m24096a("video/x-la-asf", "lsf");
        m24096a("video/x-la-asf", "lsx");
        m24096a("video/x-mng", "mng");
        m24096a("video/x-ms-asf", C7181c.f22515B);
        m24096a("video/x-ms-asf", "asx");
        m24096a("video/x-ms-wm", "wm");
        m24096a("video/x-ms-wmv", C7181c.f22514A);
        m24096a("video/x-ms-wmx", "wmx");
        m24096a("video/x-ms-wvx", "wvx");
        m24096a("video/x-msvideo", C7181c.f22556w);
        m24096a("video/x-sgi-movie", "movie");
        m24096a("x-conference/x-cooltalk", "ice");
        m24096a("x-epoc/x-sisx-app", "sisx");
        m24097b();
    }

    /* renamed from: a */
    public static void m24096a(String mimeType, String extension) {
        Map<String, String> map = f22598z;
        if (!map.containsKey(mimeType)) {
            map.put(mimeType, extension);
        }
        f22572A.put(extension, mimeType);
    }

    /* renamed from: c */
    public static InputStream m24098c() {
        String property = System.getProperty("content.types.user.table");
        if (property != null) {
            File file = new File(property);
            if (file.exists()) {
                try {
                    return new FileInputStream(file);
                } catch (IOException unused) {
                }
            }
        }
        File file2 = new File(System.getProperty("java.home"), C6661e.f20095g + File.separator + "content-types.properties");
        if (!file2.exists()) {
            return null;
        }
        try {
            return new FileInputStream(file2);
        } catch (IOException unused2) {
            return null;
        }
    }

    @Nullable
    /* renamed from: d */
    public static String m24099d(String mimetype) {
        if (mimetype == null || mimetype.length() == 0) {
            return null;
        }
        return f22598z.get(mimetype.toLowerCase());
    }

    @Nullable
    /* renamed from: e */
    public static String m24100e(String extension) {
        if (extension == null || extension.length() == 0) {
            return null;
        }
        return f22572A.get(extension.toLowerCase());
    }

    @Nullable
    /* renamed from: f */
    public static String m24101f(Context context, Uri uri) {
        if ("content".equals(uri.getScheme())) {
            return context.getApplicationContext().getContentResolver().getType(uri);
        }
        String strM24081b = "file".equals(uri.getScheme()) ? C7182d.m24081b(new File(uri.getPath())) : MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (strM24081b == null || strM24081b.isEmpty()) {
            return null;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strM24081b.toLowerCase());
        return (mimeTypeFromExtension == null || !mimeTypeFromExtension.isEmpty()) ? m24100e(strM24081b) : mimeTypeFromExtension;
    }

    /* renamed from: b */
    public static void m24097b() throws IOException {
        InputStream inputStreamM24098c = m24098c();
        if (inputStreamM24098c != null) {
            try {
                try {
                    Properties properties = new Properties();
                    properties.load(inputStreamM24098c);
                    for (Map.Entry entry : properties.entrySet()) {
                        m24096a((String) entry.getValue(), (String) entry.getKey());
                    }
                } finally {
                    inputStreamM24098c.close();
                }
            } catch (IOException unused) {
            }
        }
    }
}
