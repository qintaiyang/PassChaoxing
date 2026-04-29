package p941s4;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.mobile.rss.p248ui.NewRssArticleFragment;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s4.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39983e {

    /* renamed from: a */
    public static final String f145845a = "text/plain";

    /* renamed from: b */
    public static final String f145846b = "text/css";

    /* renamed from: c */
    public static final String f145847c = "text/html";

    /* renamed from: d */
    public static final String f145848d = "text/javascript";

    /* renamed from: e */
    public static final String f145849e = "text/xml";

    /* renamed from: f */
    public static final String f145850f = "text/csv";

    /* renamed from: g */
    public static final String f145851g = "image/webp";

    /* renamed from: h */
    public static final String f145852h = "image/jpeg";

    /* renamed from: i */
    public static final String f145853i = "image/png";

    /* renamed from: j */
    public static final String f145854j = "image/gif";

    /* renamed from: k */
    public static final String f145855k = "image/svg+xml";

    /* renamed from: l */
    public static final String f145856l = "image/bmp";

    /* renamed from: m */
    public static final String f145857m = "image/tiff";

    /* renamed from: n */
    public static final String f145858n = "image/ico";

    /* renamed from: o */
    public static final String f145859o = "audio/mpeg";

    /* renamed from: p */
    public static final String f145860p = "audio/ogg";

    /* renamed from: q */
    public static final String f145861q = "audio/vnd.wave";

    /* renamed from: r */
    public static final String f145862r = "audio/webm";

    /* renamed from: s */
    public static final String f145863s = "audio/flac";

    /* renamed from: t */
    public static final String f145864t = "application/octet-stream";

    /* renamed from: u */
    public static final String f145865u = "application/json";

    /* renamed from: v */
    public static final String f145866v = "application/pdf";

    /* renamed from: w */
    public static final String f145867w = "application/zip";

    /* renamed from: x */
    public static final String f145868x = "application/epub+zip";

    /* renamed from: y */
    public static final String f145869y = "application/x-mobipocket-ebook";

    /* renamed from: z */
    public static final Map<String, String> f145870z = new HashMap();

    /* renamed from: A */
    public static final Map<String, String> f145844A = new HashMap();

    static {
        m162608a("application/andrew-inset", "ez");
        m162608a("application/dsptype", "tsp");
        m162608a("application/futuresplash", "spl");
        m162608a("application/hta", "hta");
        m162608a("application/mac-binhex40", "hqx");
        m162608a("application/mac-compactpro", "cpt");
        m162608a("application/mathematica", "nb");
        m162608a("application/msaccess", "mdb");
        m162608a("application/oda", "oda");
        m162608a("application/ogg", "ogg");
        m162608a("application/pdf", "pdf");
        m162608a(f145868x, "epub");
        m162608a(f145869y, "mobi");
        m162608a("application/pgp-keys", "key");
        m162608a("application/pgp-signature", "pgp");
        m162608a("application/pics-rules", "prf");
        m162608a("application/rar", "rar");
        m162608a("application/rdf+xml", "rdf");
        m162608a("application/rss+xml", NewRssArticleFragment.f80521Q);
        m162608a("application/zip", "zip");
        m162608a("application/vnd.android.package-archive", "apk");
        m162608a("application/vnd.cinderella", "cdy");
        m162608a("application/vnd.ms-pki.stl", "stl");
        m162608a("application/vnd.oasis.opendocument.database", "odb");
        m162608a("application/vnd.oasis.opendocument.formula", "odf");
        m162608a("application/vnd.oasis.opendocument.graphics", "odg");
        m162608a("application/vnd.oasis.opendocument.graphics-template", "otg");
        m162608a("application/vnd.oasis.opendocument.image", "odi");
        m162608a("application/vnd.oasis.opendocument.spreadsheet", "ods");
        m162608a("application/vnd.oasis.opendocument.spreadsheet-template", "ots");
        m162608a("application/vnd.oasis.opendocument.text", "odt");
        m162608a("application/vnd.oasis.opendocument.text-master", "odm");
        m162608a("application/vnd.oasis.opendocument.text-template", "ott");
        m162608a("application/vnd.oasis.opendocument.text-web", "oth");
        m162608a("application/vnd.google-earth.kml+xml", "kml");
        m162608a("application/vnd.google-earth.kmz", "kmz");
        m162608a("application/msword", "doc");
        m162608a("application/msword", "dot");
        m162608a("application/vnd.openxmlformats-officedocument.wordprocessingml.document", "docx");
        m162608a("application/vnd.openxmlformats-officedocument.wordprocessingml.template", "dotx");
        m162608a("application/vnd.ms-excel", "xls");
        m162608a("application/vnd.ms-excel", "xlt");
        m162608a("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx");
        m162608a("application/vnd.openxmlformats-officedocument.spreadsheetml.template", "xltx");
        m162608a("application/vnd.ms-powerpoint", "ppt");
        m162608a("application/vnd.ms-powerpoint", "pot");
        m162608a("application/vnd.ms-powerpoint", "pps");
        m162608a("application/vnd.openxmlformats-officedocument.presentationml.presentation", "pptx");
        m162608a("application/vnd.openxmlformats-officedocument.presentationml.template", "potx");
        m162608a("application/vnd.openxmlformats-officedocument.presentationml.slideshow", "ppsx");
        m162608a("application/vnd.rim.cod", "cod");
        m162608a("application/vnd.smaf", "mmf");
        m162608a("application/vnd.stardivision.calc", "sdc");
        m162608a("application/vnd.stardivision.draw", "sda");
        m162608a("application/vnd.stardivision.impress", "sdd");
        m162608a("application/vnd.stardivision.impress", "sdp");
        m162608a("application/vnd.stardivision.math", "smf");
        m162608a("application/vnd.stardivision.writer", "sdw");
        m162608a("application/vnd.stardivision.writer", "vor");
        m162608a("application/vnd.stardivision.writer-global", "sgl");
        m162608a("application/vnd.sun.xml.calc", "sxc");
        m162608a("application/vnd.sun.xml.calc.template", "stc");
        m162608a("application/vnd.sun.xml.draw", "sxd");
        m162608a("application/vnd.sun.xml.draw.template", "std");
        m162608a("application/vnd.sun.xml.impress", "sxi");
        m162608a("application/vnd.sun.xml.impress.template", "sti");
        m162608a("application/vnd.sun.xml.math", "sxm");
        m162608a("application/vnd.sun.xml.writer", "sxw");
        m162608a("application/vnd.sun.xml.writer.global", "sxg");
        m162608a("application/vnd.sun.xml.writer.template", "stw");
        m162608a("application/vnd.visio", "vsd");
        m162608a("application/x-abiword", "abw");
        m162608a("application/x-apple-diskimage", "dmg");
        m162608a("application/x-bcpio", "bcpio");
        m162608a("application/x-bittorrent", "torrent");
        m162608a("application/x-cdf", "cdf");
        m162608a("application/x-cdlink", "vcd");
        m162608a("application/x-chess-pgn", "pgn");
        m162608a("application/x-cpio", "cpio");
        m162608a("application/x-debian-package", "deb");
        m162608a("application/x-debian-package", "udeb");
        m162608a("application/x-director", "dcr");
        m162608a("application/x-director", "dir");
        m162608a("application/x-director", "dxr");
        m162608a("application/x-dms", "dms");
        m162608a("application/x-doom", "wad");
        m162608a("application/x-dvi", "dvi");
        m162608a("application/x-flac", "flac");
        m162608a("application/x-font", "pfa");
        m162608a("application/x-font", "pfb");
        m162608a("application/x-font", "gsf");
        m162608a("application/x-font", "pcf");
        m162608a("application/x-font", "pcf.Z");
        m162608a("application/x-freemind", "mm");
        m162608a("application/x-futuresplash", "spl");
        m162608a("application/x-gnumeric", "gnumeric");
        m162608a("application/x-go-sgf", "sgf");
        m162608a("application/x-graphing-calculator", "gcf");
        m162608a("application/x-gtar", "gtar");
        m162608a("application/x-gtar", "tgz");
        m162608a("application/x-gtar", "taz");
        m162608a("application/x-hdf", "hdf");
        m162608a("application/x-ica", "ica");
        m162608a("application/x-internet-signup", "ins");
        m162608a("application/x-internet-signup", "isp");
        m162608a("application/x-iphone", "iii");
        m162608a("application/x-iso9660-image", "iso");
        m162608a("application/x-jmol", "jmz");
        m162608a("application/x-kchart", "chrt");
        m162608a("application/x-killustrator", "kil");
        m162608a("application/x-koan", "skp");
        m162608a("application/x-koan", "skd");
        m162608a("application/x-koan", "skt");
        m162608a("application/x-koan", "skm");
        m162608a("application/x-kpresenter", "kpr");
        m162608a("application/x-kpresenter", "kpt");
        m162608a("application/x-kspread", "ksp");
        m162608a("application/x-kword", "kwd");
        m162608a("application/x-kword", "kwt");
        m162608a("application/x-latex", "latex");
        m162608a("application/x-lha", "lha");
        m162608a("application/x-lzh", "lzh");
        m162608a("application/x-lzx", "lzx");
        m162608a("application/x-maker", "frm");
        m162608a("application/x-maker", "maker");
        m162608a("application/x-maker", TypedValues.AttributesType.S_FRAME);
        m162608a("application/x-maker", "fb");
        m162608a("application/x-maker", C6606a.f20459a);
        m162608a("application/x-maker", "fbdoc");
        m162608a("application/x-mif", "mif");
        m162608a("application/x-ms-wmd", "wmd");
        m162608a("application/x-ms-wmz", "wmz");
        m162608a("application/x-msi", "msi");
        m162608a("application/x-ns-proxy-autoconfig", "pac");
        m162608a("application/x-nwc", "nwc");
        m162608a("application/x-object", C26024o.f99856g);
        m162608a("application/x-oz-application", "oza");
        m162608a("application/x-pkcs12", "p12");
        m162608a("application/x-pkcs12", "pfx");
        m162608a("application/x-pkcs7-certreqresp", "p7r");
        m162608a("application/x-pkcs7-crl", "crl");
        m162608a("application/x-quicktimeplayer", "qtl");
        m162608a("application/x-shar", "shar");
        m162608a("application/x-shockwave-flash", "swf");
        m162608a("application/x-stuffit", "sit");
        m162608a("application/x-sv4cpio", "sv4cpio");
        m162608a("application/x-sv4crc", "sv4crc");
        m162608a("application/x-tar", "tar");
        m162608a("application/x-texinfo", "texinfo");
        m162608a("application/x-texinfo", "texi");
        m162608a("application/x-troff", "t");
        m162608a("application/x-troff", "roff");
        m162608a("application/x-troff-man", "man");
        m162608a("application/x-ustar", "ustar");
        m162608a("application/x-wais-source", MapBundleKey.MapObjKey.OBJ_SRC);
        m162608a("application/x-wingz", "wz");
        m162608a("application/x-webarchive", "webarchive");
        m162608a("application/x-webarchive-xml", "webarchivexml");
        m162608a("application/x-x509-ca-cert", "crt");
        m162608a("application/x-x509-user-cert", "crt");
        m162608a("application/x-xcf", "xcf");
        m162608a("application/x-xfig", "fig");
        m162608a("application/xhtml+xml", "xhtml");
        m162608a("audio/3gpp", "3gpp");
        m162608a("audio/amr", "amr");
        m162608a("audio/basic", "snd");
        m162608a("audio/midi", "mid");
        m162608a("audio/midi", "midi");
        m162608a("audio/midi", "kar");
        m162608a("audio/midi", "xmf");
        m162608a("audio/mobile-xmf", "mxmf");
        m162608a("audio/mpeg", "mpga");
        m162608a("audio/mpeg", "mpega");
        m162608a("audio/mpeg", "mp2");
        m162608a("audio/mpeg", "mp3");
        m162608a("audio/mpeg", "m4a");
        m162608a("audio/mpegurl", "m3u");
        m162608a("audio/prs.sid", "sid");
        m162608a("audio/x-aiff", "aif");
        m162608a("audio/x-aiff", "aiff");
        m162608a("audio/x-aiff", "aifc");
        m162608a("audio/x-gsm", "gsm");
        m162608a("audio/x-mpegurl", "m3u");
        m162608a("audio/x-ms-wma", "wma");
        m162608a("audio/x-ms-wax", "wax");
        m162608a("audio/x-pn-realaudio", "ra");
        m162608a("audio/x-pn-realaudio", "rm");
        m162608a("audio/x-pn-realaudio", "ram");
        m162608a("audio/x-realaudio", "ra");
        m162608a("audio/x-scpls", "pls");
        m162608a("audio/x-sd2", "sd2");
        m162608a("audio/x-wav", "wav");
        m162608a("image/bmp", "bmp");
        m162608a("image/gif", "gif");
        m162608a("image/ico", "ico");
        m162608a("image/ico", "cur");
        m162608a("image/ief", "ief");
        m162608a("image/webp", "webp");
        m162608a("image/jpeg", "jpeg");
        m162608a("image/jpeg", "jpg");
        m162608a("image/jpeg", "jpe");
        m162608a("image/pcx", "pcx");
        m162608a("image/png", "png");
        m162608a("image/svg+xml", "svg");
        m162608a("image/svg+xml", "svgz");
        m162608a("image/tiff", "tiff");
        m162608a("image/tiff", "tif");
        m162608a("image/vnd.djvu", "djvu");
        m162608a("image/vnd.djvu", "djv");
        m162608a(C5539v.f16299l, "wbmp");
        m162608a("image/x-cmu-raster", "ras");
        m162608a("image/x-coreldraw", "cdr");
        m162608a("image/x-coreldrawpattern", "pat");
        m162608a("image/x-coreldrawtemplate", "cdt");
        m162608a("image/x-corelphotopaint", "cpt");
        m162608a("image/x-icon", "ico");
        m162608a("image/x-jg", "art");
        m162608a("image/x-jng", "jng");
        m162608a("image/x-ms-bmp", "bmp");
        m162608a("image/x-photoshop", "psd");
        m162608a("image/x-portable-anymap", "pnm");
        m162608a("image/x-portable-bitmap", "pbm");
        m162608a("image/x-portable-graymap", "pgm");
        m162608a("image/x-portable-pixmap", "ppm");
        m162608a("image/x-rgb", "rgb");
        m162608a("image/x-xbitmap", "xbm");
        m162608a("image/x-xpixmap", "xpm");
        m162608a("image/x-xwindowdump", "xwd");
        m162608a("model/iges", "igs");
        m162608a("model/iges", "iges");
        m162608a("model/mesh", "msh");
        m162608a("model/mesh", "mesh");
        m162608a("model/mesh", "silo");
        m162608a("text/calendar", "ics");
        m162608a("text/calendar", "icz");
        m162608a("text/comma-separated-values", "csv");
        m162608a("text/css", "css");
        m162608a("text/html", "htm");
        m162608a("text/html", "html");
        m162608a("text/h323", "323");
        m162608a("text/iuls", "uls");
        m162608a("text/mathml", "mml");
        m162608a("text/plain", "txt");
        m162608a("text/plain", "asc");
        m162608a("text/plain", "text");
        m162608a("text/plain", "diff");
        m162608a("text/plain", "po");
        m162608a("text/richtext", "rtx");
        m162608a("text/rtf", "rtf");
        m162608a("text/texmacs", "ts");
        m162608a("text/text", "phps");
        m162608a("text/tab-separated-values", "tsv");
        m162608a("text/xml", "xml");
        m162608a("text/x-bibtex", "bib");
        m162608a("text/x-boo", "boo");
        m162608a("text/x-c++hdr", "h++");
        m162608a("text/x-c++hdr", "hpp");
        m162608a("text/x-c++hdr", "hxx");
        m162608a("text/x-c++hdr", "hh");
        m162608a("text/x-c++src", "c++");
        m162608a("text/x-c++src", "cpp");
        m162608a("text/x-c++src", "cxx");
        m162608a("text/x-chdr", "h");
        m162608a("text/x-component", "htc");
        m162608a("text/x-csh", "csh");
        m162608a("text/x-csrc", "c");
        m162608a("text/x-dsrc", "d");
        m162608a("text/x-haskell", "hs");
        m162608a("text/x-java", "java");
        m162608a("text/x-literate-haskell", "lhs");
        m162608a("text/x-moc", "moc");
        m162608a("text/x-pascal", "p");
        m162608a("text/x-pascal", "pas");
        m162608a("text/x-pcs-gcd", "gcd");
        m162608a("text/x-setext", "etx");
        m162608a("text/x-tcl", "tcl");
        m162608a("text/x-tex", "tex");
        m162608a("text/x-tex", "ltx");
        m162608a("text/x-tex", "sty");
        m162608a("text/x-tex", "cls");
        m162608a("text/x-vcalendar", "vcs");
        m162608a("text/x-vcard", "vcf");
        m162608a("video/3gpp", "3gpp");
        m162608a("video/3gpp", "3gp");
        m162608a("video/3gpp", "3g2");
        m162608a("video/dl", "dl");
        m162608a("video/dv", "dif");
        m162608a("video/dv", "dv");
        m162608a("video/fli", "fli");
        m162608a("video/m4v", "m4v");
        m162608a("video/mpeg", "mpeg");
        m162608a("video/mpeg", "mpg");
        m162608a("video/mpeg", "mpe");
        m162608a("video/mp4", "mp4");
        m162608a("video/mpeg", "vob");
        m162608a("video/quicktime", "qt");
        m162608a("video/quicktime", "mov");
        m162608a("video/vnd.mpegurl", "mxu");
        m162608a("video/x-la-asf", "lsf");
        m162608a("video/x-la-asf", "lsx");
        m162608a("video/x-mng", "mng");
        m162608a("video/x-ms-asf", "asf");
        m162608a("video/x-ms-asf", "asx");
        m162608a("video/x-ms-wm", "wm");
        m162608a("video/x-ms-wmv", "wmv");
        m162608a("video/x-ms-wmx", "wmx");
        m162608a("video/x-ms-wvx", "wvx");
        m162608a("video/x-msvideo", "avi");
        m162608a("video/x-sgi-movie", "movie");
        m162608a("x-conference/x-cooltalk", "ice");
        m162608a("x-epoc/x-sisx-app", "sisx");
        m162609b();
    }

    /* renamed from: a */
    public static void m162608a(String mimeType, String extension) {
        Map<String, String> map = f145870z;
        if (!map.containsKey(mimeType)) {
            map.put(mimeType, extension);
        }
        f145844A.put(extension, mimeType);
    }

    /* renamed from: c */
    public static InputStream m162610c() {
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
        File file2 = new File(System.getProperty("java.home"), "lib" + File.separator + "content-types.properties");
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
    public static String m162611d(String mimetype) {
        if (mimetype == null || mimetype.length() == 0) {
            return null;
        }
        return f145870z.get(mimetype.toLowerCase());
    }

    @Nullable
    /* renamed from: e */
    public static String m162612e(String extension) {
        if (extension == null || extension.length() == 0) {
            return null;
        }
        return f145844A.get(extension.toLowerCase());
    }

    @Nullable
    /* renamed from: f */
    public static String m162613f(Context context, Uri uri) {
        if ("content".equals(uri.getScheme())) {
            return context.getApplicationContext().getContentResolver().getType(uri);
        }
        String strM162593b = "file".equals(uri.getScheme()) ? C39982d.m162593b(new File(uri.getPath())) : MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (strM162593b == null || strM162593b.isEmpty()) {
            return null;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strM162593b.toLowerCase());
        return (mimeTypeFromExtension == null || !mimeTypeFromExtension.isEmpty()) ? m162612e(strM162593b) : mimeTypeFromExtension;
    }

    /* renamed from: b */
    public static void m162609b() throws IOException {
        InputStream inputStreamM162610c = m162610c();
        if (inputStreamM162610c != null) {
            try {
                try {
                    Properties properties = new Properties();
                    properties.load(inputStreamM162610c);
                    for (Map.Entry entry : properties.entrySet()) {
                        m162608a((String) entry.getValue(), (String) entry.getKey());
                    }
                } finally {
                    inputStreamM162610c.close();
                }
            } catch (IOException unused) {
            }
        }
    }
}
