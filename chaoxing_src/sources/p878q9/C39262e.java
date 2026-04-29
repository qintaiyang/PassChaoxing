package p878q9;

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
/* renamed from: q9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39262e {

    /* renamed from: a */
    public static final String f142700a = "text/plain";

    /* renamed from: b */
    public static final String f142701b = "text/css";

    /* renamed from: c */
    public static final String f142702c = "text/html";

    /* renamed from: d */
    public static final String f142703d = "text/javascript";

    /* renamed from: e */
    public static final String f142704e = "text/xml";

    /* renamed from: f */
    public static final String f142705f = "text/csv";

    /* renamed from: g */
    public static final String f142706g = "image/webp";

    /* renamed from: h */
    public static final String f142707h = "image/jpeg";

    /* renamed from: i */
    public static final String f142708i = "image/png";

    /* renamed from: j */
    public static final String f142709j = "image/gif";

    /* renamed from: k */
    public static final String f142710k = "image/svg+xml";

    /* renamed from: l */
    public static final String f142711l = "image/bmp";

    /* renamed from: m */
    public static final String f142712m = "image/tiff";

    /* renamed from: n */
    public static final String f142713n = "image/ico";

    /* renamed from: o */
    public static final String f142714o = "audio/mpeg";

    /* renamed from: p */
    public static final String f142715p = "audio/ogg";

    /* renamed from: q */
    public static final String f142716q = "audio/vnd.wave";

    /* renamed from: r */
    public static final String f142717r = "audio/webm";

    /* renamed from: s */
    public static final String f142718s = "audio/flac";

    /* renamed from: t */
    public static final String f142719t = "application/octet-stream";

    /* renamed from: u */
    public static final String f142720u = "application/json";

    /* renamed from: v */
    public static final String f142721v = "application/pdf";

    /* renamed from: w */
    public static final String f142722w = "application/zip";

    /* renamed from: x */
    public static final Map<String, String> f142723x = new HashMap();

    /* renamed from: y */
    public static final Map<String, String> f142724y = new HashMap();

    static {
        m159739a("application/andrew-inset", "ez");
        m159739a("application/dsptype", "tsp");
        m159739a("application/futuresplash", "spl");
        m159739a("application/hta", "hta");
        m159739a("application/mac-binhex40", "hqx");
        m159739a("application/mac-compactpro", "cpt");
        m159739a("application/mathematica", "nb");
        m159739a("application/msaccess", "mdb");
        m159739a("application/oda", "oda");
        m159739a("application/ogg", "ogg");
        m159739a("application/pdf", "pdf");
        m159739a("application/pgp-keys", "key");
        m159739a("application/pgp-signature", "pgp");
        m159739a("application/pics-rules", "prf");
        m159739a("application/rar", "rar");
        m159739a("application/rdf+xml", "rdf");
        m159739a("application/rss+xml", NewRssArticleFragment.f80521Q);
        m159739a("application/zip", "zip");
        m159739a("application/vnd.android.package-archive", "apk");
        m159739a("application/vnd.cinderella", "cdy");
        m159739a("application/vnd.ms-pki.stl", "stl");
        m159739a("application/vnd.oasis.opendocument.database", "odb");
        m159739a("application/vnd.oasis.opendocument.formula", "odf");
        m159739a("application/vnd.oasis.opendocument.graphics", "odg");
        m159739a("application/vnd.oasis.opendocument.graphics-template", "otg");
        m159739a("application/vnd.oasis.opendocument.image", "odi");
        m159739a("application/vnd.oasis.opendocument.spreadsheet", "ods");
        m159739a("application/vnd.oasis.opendocument.spreadsheet-template", "ots");
        m159739a("application/vnd.oasis.opendocument.text", "odt");
        m159739a("application/vnd.oasis.opendocument.text-master", "odm");
        m159739a("application/vnd.oasis.opendocument.text-template", "ott");
        m159739a("application/vnd.oasis.opendocument.text-web", "oth");
        m159739a("application/vnd.google-earth.kml+xml", "kml");
        m159739a("application/vnd.google-earth.kmz", "kmz");
        m159739a("application/msword", "doc");
        m159739a("application/msword", "dot");
        m159739a("application/vnd.openxmlformats-officedocument.wordprocessingml.document", "docx");
        m159739a("application/vnd.openxmlformats-officedocument.wordprocessingml.template", "dotx");
        m159739a("application/vnd.ms-excel", "xls");
        m159739a("application/vnd.ms-excel", "xlt");
        m159739a("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx");
        m159739a("application/vnd.openxmlformats-officedocument.spreadsheetml.template", "xltx");
        m159739a("application/vnd.ms-powerpoint", "ppt");
        m159739a("application/vnd.ms-powerpoint", "pot");
        m159739a("application/vnd.ms-powerpoint", "pps");
        m159739a("application/vnd.openxmlformats-officedocument.presentationml.presentation", "pptx");
        m159739a("application/vnd.openxmlformats-officedocument.presentationml.template", "potx");
        m159739a("application/vnd.openxmlformats-officedocument.presentationml.slideshow", "ppsx");
        m159739a("application/vnd.rim.cod", "cod");
        m159739a("application/vnd.smaf", "mmf");
        m159739a("application/vnd.stardivision.calc", "sdc");
        m159739a("application/vnd.stardivision.draw", "sda");
        m159739a("application/vnd.stardivision.impress", "sdd");
        m159739a("application/vnd.stardivision.impress", "sdp");
        m159739a("application/vnd.stardivision.math", "smf");
        m159739a("application/vnd.stardivision.writer", "sdw");
        m159739a("application/vnd.stardivision.writer", "vor");
        m159739a("application/vnd.stardivision.writer-global", "sgl");
        m159739a("application/vnd.sun.xml.calc", "sxc");
        m159739a("application/vnd.sun.xml.calc.template", "stc");
        m159739a("application/vnd.sun.xml.draw", "sxd");
        m159739a("application/vnd.sun.xml.draw.template", "std");
        m159739a("application/vnd.sun.xml.impress", "sxi");
        m159739a("application/vnd.sun.xml.impress.template", "sti");
        m159739a("application/vnd.sun.xml.math", "sxm");
        m159739a("application/vnd.sun.xml.writer", "sxw");
        m159739a("application/vnd.sun.xml.writer.global", "sxg");
        m159739a("application/vnd.sun.xml.writer.template", "stw");
        m159739a("application/vnd.visio", "vsd");
        m159739a("application/x-abiword", "abw");
        m159739a("application/x-apple-diskimage", "dmg");
        m159739a("application/x-bcpio", "bcpio");
        m159739a("application/x-bittorrent", "torrent");
        m159739a("application/x-cdf", "cdf");
        m159739a("application/x-cdlink", "vcd");
        m159739a("application/x-chess-pgn", "pgn");
        m159739a("application/x-cpio", "cpio");
        m159739a("application/x-debian-package", "deb");
        m159739a("application/x-debian-package", "udeb");
        m159739a("application/x-director", "dcr");
        m159739a("application/x-director", "dir");
        m159739a("application/x-director", "dxr");
        m159739a("application/x-dms", "dms");
        m159739a("application/x-doom", "wad");
        m159739a("application/x-dvi", "dvi");
        m159739a("application/x-flac", "flac");
        m159739a("application/x-font", "pfa");
        m159739a("application/x-font", "pfb");
        m159739a("application/x-font", "gsf");
        m159739a("application/x-font", "pcf");
        m159739a("application/x-font", "pcf.Z");
        m159739a("application/x-freemind", "mm");
        m159739a("application/x-futuresplash", "spl");
        m159739a("application/x-gnumeric", "gnumeric");
        m159739a("application/x-go-sgf", "sgf");
        m159739a("application/x-graphing-calculator", "gcf");
        m159739a("application/x-gtar", "gtar");
        m159739a("application/x-gtar", "tgz");
        m159739a("application/x-gtar", "taz");
        m159739a("application/x-hdf", "hdf");
        m159739a("application/x-ica", "ica");
        m159739a("application/x-internet-signup", "ins");
        m159739a("application/x-internet-signup", "isp");
        m159739a("application/x-iphone", "iii");
        m159739a("application/x-iso9660-image", "iso");
        m159739a("application/x-jmol", "jmz");
        m159739a("application/x-kchart", "chrt");
        m159739a("application/x-killustrator", "kil");
        m159739a("application/x-koan", "skp");
        m159739a("application/x-koan", "skd");
        m159739a("application/x-koan", "skt");
        m159739a("application/x-koan", "skm");
        m159739a("application/x-kpresenter", "kpr");
        m159739a("application/x-kpresenter", "kpt");
        m159739a("application/x-kspread", "ksp");
        m159739a("application/x-kword", "kwd");
        m159739a("application/x-kword", "kwt");
        m159739a("application/x-latex", "latex");
        m159739a("application/x-lha", "lha");
        m159739a("application/x-lzh", "lzh");
        m159739a("application/x-lzx", "lzx");
        m159739a("application/x-maker", "frm");
        m159739a("application/x-maker", "maker");
        m159739a("application/x-maker", TypedValues.AttributesType.S_FRAME);
        m159739a("application/x-maker", "fb");
        m159739a("application/x-maker", C6606a.f20459a);
        m159739a("application/x-maker", "fbdoc");
        m159739a("application/x-mif", "mif");
        m159739a("application/x-ms-wmd", "wmd");
        m159739a("application/x-ms-wmz", "wmz");
        m159739a("application/x-msi", "msi");
        m159739a("application/x-ns-proxy-autoconfig", "pac");
        m159739a("application/x-nwc", "nwc");
        m159739a("application/x-object", C26024o.f99856g);
        m159739a("application/x-oz-application", "oza");
        m159739a("application/x-pkcs12", "p12");
        m159739a("application/x-pkcs12", "pfx");
        m159739a("application/x-pkcs7-certreqresp", "p7r");
        m159739a("application/x-pkcs7-crl", "crl");
        m159739a("application/x-quicktimeplayer", "qtl");
        m159739a("application/x-shar", "shar");
        m159739a("application/x-shockwave-flash", "swf");
        m159739a("application/x-stuffit", "sit");
        m159739a("application/x-sv4cpio", "sv4cpio");
        m159739a("application/x-sv4crc", "sv4crc");
        m159739a("application/x-tar", "tar");
        m159739a("application/x-texinfo", "texinfo");
        m159739a("application/x-texinfo", "texi");
        m159739a("application/x-troff", "t");
        m159739a("application/x-troff", "roff");
        m159739a("application/x-troff-man", "man");
        m159739a("application/x-ustar", "ustar");
        m159739a("application/x-wais-source", MapBundleKey.MapObjKey.OBJ_SRC);
        m159739a("application/x-wingz", "wz");
        m159739a("application/x-webarchive", "webarchive");
        m159739a("application/x-webarchive-xml", "webarchivexml");
        m159739a("application/x-x509-ca-cert", "crt");
        m159739a("application/x-x509-user-cert", "crt");
        m159739a("application/x-xcf", "xcf");
        m159739a("application/x-xfig", "fig");
        m159739a("application/xhtml+xml", "xhtml");
        m159739a("audio/3gpp", "3gpp");
        m159739a("audio/amr", "amr");
        m159739a("audio/basic", "snd");
        m159739a("audio/midi", "mid");
        m159739a("audio/midi", "midi");
        m159739a("audio/midi", "kar");
        m159739a("audio/midi", "xmf");
        m159739a("audio/mobile-xmf", "mxmf");
        m159739a("audio/mpeg", "mpga");
        m159739a("audio/mpeg", "mpega");
        m159739a("audio/mpeg", "mp2");
        m159739a("audio/mpeg", "mp3");
        m159739a("audio/mpeg", "m4a");
        m159739a("audio/mpegurl", "m3u");
        m159739a("audio/prs.sid", "sid");
        m159739a("audio/x-aiff", "aif");
        m159739a("audio/x-aiff", "aiff");
        m159739a("audio/x-aiff", "aifc");
        m159739a("audio/x-gsm", "gsm");
        m159739a("audio/x-mpegurl", "m3u");
        m159739a("audio/x-ms-wma", "wma");
        m159739a("audio/x-ms-wax", "wax");
        m159739a("audio/x-pn-realaudio", "ra");
        m159739a("audio/x-pn-realaudio", "rm");
        m159739a("audio/x-pn-realaudio", "ram");
        m159739a("audio/x-realaudio", "ra");
        m159739a("audio/x-scpls", "pls");
        m159739a("audio/x-sd2", "sd2");
        m159739a("audio/x-wav", "wav");
        m159739a("image/bmp", "bmp");
        m159739a("image/gif", "gif");
        m159739a("image/ico", "ico");
        m159739a("image/ico", "cur");
        m159739a("image/ief", "ief");
        m159739a("image/webp", "webp");
        m159739a("image/jpeg", "jpeg");
        m159739a("image/jpeg", "jpg");
        m159739a("image/jpeg", "jpe");
        m159739a("image/pcx", "pcx");
        m159739a("image/png", "png");
        m159739a("image/svg+xml", "svg");
        m159739a("image/svg+xml", "svgz");
        m159739a("image/tiff", "tiff");
        m159739a("image/tiff", "tif");
        m159739a("image/vnd.djvu", "djvu");
        m159739a("image/vnd.djvu", "djv");
        m159739a(C5539v.f16299l, "wbmp");
        m159739a("image/x-cmu-raster", "ras");
        m159739a("image/x-coreldraw", "cdr");
        m159739a("image/x-coreldrawpattern", "pat");
        m159739a("image/x-coreldrawtemplate", "cdt");
        m159739a("image/x-corelphotopaint", "cpt");
        m159739a("image/x-icon", "ico");
        m159739a("image/x-jg", "art");
        m159739a("image/x-jng", "jng");
        m159739a("image/x-ms-bmp", "bmp");
        m159739a("image/x-photoshop", "psd");
        m159739a("image/x-portable-anymap", "pnm");
        m159739a("image/x-portable-bitmap", "pbm");
        m159739a("image/x-portable-graymap", "pgm");
        m159739a("image/x-portable-pixmap", "ppm");
        m159739a("image/x-rgb", "rgb");
        m159739a("image/x-xbitmap", "xbm");
        m159739a("image/x-xpixmap", "xpm");
        m159739a("image/x-xwindowdump", "xwd");
        m159739a("model/iges", "igs");
        m159739a("model/iges", "iges");
        m159739a("model/mesh", "msh");
        m159739a("model/mesh", "mesh");
        m159739a("model/mesh", "silo");
        m159739a("text/calendar", "ics");
        m159739a("text/calendar", "icz");
        m159739a("text/comma-separated-values", "csv");
        m159739a("text/css", "css");
        m159739a("text/html", "htm");
        m159739a("text/html", "html");
        m159739a("text/h323", "323");
        m159739a("text/iuls", "uls");
        m159739a("text/mathml", "mml");
        m159739a("text/plain", "txt");
        m159739a("text/plain", "asc");
        m159739a("text/plain", "text");
        m159739a("text/plain", "diff");
        m159739a("text/plain", "po");
        m159739a("text/richtext", "rtx");
        m159739a("text/rtf", "rtf");
        m159739a("text/texmacs", "ts");
        m159739a("text/text", "phps");
        m159739a("text/tab-separated-values", "tsv");
        m159739a("text/xml", "xml");
        m159739a("text/x-bibtex", "bib");
        m159739a("text/x-boo", "boo");
        m159739a("text/x-c++hdr", "h++");
        m159739a("text/x-c++hdr", "hpp");
        m159739a("text/x-c++hdr", "hxx");
        m159739a("text/x-c++hdr", "hh");
        m159739a("text/x-c++src", "c++");
        m159739a("text/x-c++src", "cpp");
        m159739a("text/x-c++src", "cxx");
        m159739a("text/x-chdr", "h");
        m159739a("text/x-component", "htc");
        m159739a("text/x-csh", "csh");
        m159739a("text/x-csrc", "c");
        m159739a("text/x-dsrc", "d");
        m159739a("text/x-haskell", "hs");
        m159739a("text/x-java", "java");
        m159739a("text/x-literate-haskell", "lhs");
        m159739a("text/x-moc", "moc");
        m159739a("text/x-pascal", "p");
        m159739a("text/x-pascal", "pas");
        m159739a("text/x-pcs-gcd", "gcd");
        m159739a("text/x-setext", "etx");
        m159739a("text/x-tcl", "tcl");
        m159739a("text/x-tex", "tex");
        m159739a("text/x-tex", "ltx");
        m159739a("text/x-tex", "sty");
        m159739a("text/x-tex", "cls");
        m159739a("text/x-vcalendar", "vcs");
        m159739a("text/x-vcard", "vcf");
        m159739a("video/3gpp", "3gpp");
        m159739a("video/3gpp", "3gp");
        m159739a("video/3gpp", "3g2");
        m159739a("video/dl", "dl");
        m159739a("video/dv", "dif");
        m159739a("video/dv", "dv");
        m159739a("video/fli", "fli");
        m159739a("video/m4v", "m4v");
        m159739a("video/mpeg", "mpeg");
        m159739a("video/mpeg", "mpg");
        m159739a("video/mpeg", "mpe");
        m159739a("video/mp4", "mp4");
        m159739a("video/mpeg", "vob");
        m159739a("video/quicktime", "qt");
        m159739a("video/quicktime", "mov");
        m159739a("video/vnd.mpegurl", "mxu");
        m159739a("video/x-la-asf", "lsf");
        m159739a("video/x-la-asf", "lsx");
        m159739a("video/x-mng", "mng");
        m159739a("video/x-ms-asf", "asf");
        m159739a("video/x-ms-asf", "asx");
        m159739a("video/x-ms-wm", "wm");
        m159739a("video/x-ms-wmv", "wmv");
        m159739a("video/x-ms-wmx", "wmx");
        m159739a("video/x-ms-wvx", "wvx");
        m159739a("video/x-msvideo", "avi");
        m159739a("video/x-sgi-movie", "movie");
        m159739a("x-conference/x-cooltalk", "ice");
        m159739a("x-epoc/x-sisx-app", "sisx");
        m159740b();
    }

    /* renamed from: a */
    public static void m159739a(String mimeType, String extension) {
        Map<String, String> map = f142723x;
        if (!map.containsKey(mimeType)) {
            map.put(mimeType, extension);
        }
        f142724y.put(extension, mimeType);
    }

    /* renamed from: c */
    public static InputStream m159741c() {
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
    public static String m159742d(String mimetype) {
        if (mimetype == null || mimetype.length() == 0) {
            return null;
        }
        return f142723x.get(mimetype.toLowerCase());
    }

    @Nullable
    /* renamed from: e */
    public static String m159743e(String extension) {
        if (extension == null || extension.length() == 0) {
            return null;
        }
        return f142724y.get(extension.toLowerCase());
    }

    @Nullable
    /* renamed from: f */
    public static String m159744f(Context context, Uri uri) {
        if ("content".equals(uri.getScheme())) {
            return context.getApplicationContext().getContentResolver().getType(uri);
        }
        String strM159709b = "file".equals(uri.getScheme()) ? C39260c.m159709b(new File(uri.getPath())) : MimeTypeMap.getFileExtensionFromUrl(uri.toString());
        if (strM159709b == null || strM159709b.isEmpty()) {
            return null;
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strM159709b.toLowerCase());
        return (mimeTypeFromExtension == null || !mimeTypeFromExtension.isEmpty()) ? m159743e(strM159709b) : mimeTypeFromExtension;
    }

    /* renamed from: b */
    public static void m159740b() throws IOException {
        InputStream inputStreamM159741c = m159741c();
        if (inputStreamM159741c != null) {
            try {
                try {
                    Properties properties = new Properties();
                    properties.load(inputStreamM159741c);
                    for (Map.Entry entry : properties.entrySet()) {
                        m159739a((String) entry.getValue(), (String) entry.getKey());
                    }
                } finally {
                    inputStreamM159741c.close();
                }
            } catch (IOException unused) {
            }
        }
    }
}
