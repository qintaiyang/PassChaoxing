package com.chaoxing.android.cxfile;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.record.C23912c;
import com.chaoxing.router.reader.bean.BookFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MimeTypes {

    /* renamed from: a */
    public static final ArrayList<Pair<String, String>> f19181a;

    /* renamed from: b */
    public static final ArrayList<Pair<String, String>> f19182b;

    /* renamed from: c */
    public static final ArrayList<Pair<String, String>> f19183c;

    /* renamed from: d */
    public static final ArrayList<Pair<String, String>> f19184d;

    /* renamed from: e */
    public static final ArrayList<Pair<String, String>> f19185e;

    /* renamed from: f */
    public static final ArrayList<Pair<String, String>> f19186f;

    /* renamed from: g */
    public static final ArrayList<Pair<String, String>> f19187g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Category {
        ALL,
        IMAGE,
        VIDEO,
        AUDIO,
        DOCUMENT,
        ZIP,
        INSTALLATION_PACKAGE
    }

    static {
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        f19181a = arrayList;
        ArrayList<Pair<String, String>> arrayList2 = new ArrayList<>();
        f19182b = arrayList2;
        ArrayList<Pair<String, String>> arrayList3 = new ArrayList<>();
        f19183c = arrayList3;
        ArrayList<Pair<String, String>> arrayList4 = new ArrayList<>();
        f19184d = arrayList4;
        ArrayList<Pair<String, String>> arrayList5 = new ArrayList<>();
        f19185e = arrayList5;
        ArrayList<Pair<String, String>> arrayList6 = new ArrayList<>();
        f19186f = arrayList6;
        ArrayList<Pair<String, String>> arrayList7 = new ArrayList<>();
        f19187g = arrayList7;
        arrayList2.add(new Pair<>("image/jpeg", ".jpeg"));
        arrayList2.add(new Pair<>("image/jpeg", C19747o.f72588d));
        arrayList2.add(new Pair<>("image/jpeg", ".jpe"));
        arrayList2.add(new Pair<>("image/png", ".png"));
        arrayList2.add(new Pair<>("image/gif", ".gif"));
        arrayList2.add(new Pair<>("image/bmp", ".bmp"));
        arrayList2.add(new Pair<>("image/svg+xml", ".svg"));
        arrayList2.add(new Pair<>("image/webp", ".webp"));
        arrayList2.add(new Pair<>("image/tiff", ".tiff"));
        arrayList2.add(new Pair<>("image/tiff", ".tif"));
        arrayList2.add(new Pair<>("image/x-icon", ".ico"));
        arrayList2.add(new Pair<>("image/heif", ".heif"));
        arrayList2.add(new Pair<>("image/heif", ".heic"));
        arrayList2.add(new Pair<>("image/vnd.adobe.photoshop", ".psd"));
        arrayList2.add(new Pair<>("image/x-raw", ".raw"));
        arrayList2.add(new Pair<>("image/x-adobe-dng", ".dng"));
        arrayList3.add(new Pair<>("video/mpeg", ".mpeg"));
        arrayList3.add(new Pair<>("video/mpeg", ".mpg"));
        arrayList3.add(new Pair<>("video/mpeg", ".mpe"));
        arrayList3.add(new Pair<>("video/mp4", ".mp4"));
        arrayList3.add(new Pair<>("video/x-msvideo", ".avi"));
        arrayList3.add(new Pair<>("video/quicktime", ".mov"));
        arrayList3.add(new Pair<>("video/webm", ".webm"));
        arrayList3.add(new Pair<>("video/ogg", ".ogv"));
        arrayList3.add(new Pair<>("video/x-flv", ".flv"));
        arrayList3.add(new Pair<>("video/x-ms-wmv", ".wmv"));
        arrayList3.add(new Pair<>("video/3gpp", ".3gp"));
        arrayList3.add(new Pair<>("video/x-matroska", ".mkv"));
        arrayList3.add(new Pair<>("video/x-ms-asf", ".asf"));
        arrayList3.add(new Pair<>("video/x-ms-asf", ".asx"));
        arrayList3.add(new Pair<>("video/x-m4v", ".m4v"));
        arrayList3.add(new Pair<>("application/vnd.rn-realmedia-vbr", ".rmvb"));
        arrayList3.add(new Pair<>("application/x-shockwave-flash", ".swf"));
        arrayList3.add(new Pair<>("video/mp2t", ".mts"));
        arrayList3.add(new Pair<>("video/mp2t", ".m2ts"));
        arrayList4.add(new Pair<>("audio/mpeg", ".mp3"));
        arrayList4.add(new Pair<>("audio/wav", ".wav"));
        arrayList4.add(new Pair<>("audio/ogg", ".ogg"));
        arrayList4.add(new Pair<>("audio/midi", ".mid"));
        arrayList4.add(new Pair<>("audio/midi", ".midi"));
        arrayList4.add(new Pair<>("audio/aac", ".aac"));
        arrayList4.add(new Pair<>("audio/flac", ".flac"));
        arrayList4.add(new Pair<>("audio/amr", C23912c.f89897h));
        arrayList4.add(new Pair<>("audio/x-ms-wma", ".wma"));
        arrayList4.add(new Pair<>("audio/mp4", ".mp4a"));
        arrayList4.add(new Pair<>("audio/ape", ".ape"));
        arrayList4.add(new Pair<>("audio/x-aiff", ".aiff"));
        arrayList4.add(new Pair<>("audio/x-aiff", ".aif"));
        arrayList4.add(new Pair<>("audio/basic", ".au"));
        arrayList4.add(new Pair<>("audio/basic", ".snd"));
        arrayList4.add(new Pair<>("audio/x-m4a", ".m4a"));
        arrayList4.add(new Pair<>("audio/x-matroska", ".mka"));
        arrayList4.add(new Pair<>("audio/opus", ".opus"));
        arrayList4.add(new Pair<>("audio/ac3", ".ac3"));
        arrayList5.add(new Pair<>("application/pdf", BookFormat.FORMAT_PDF));
        arrayList5.add(new Pair<>("application/msword", ".doc"));
        arrayList5.add(new Pair<>("application/vnd.openxmlformats-officedocument.wordprocessingml.document", ".docx"));
        arrayList5.add(new Pair<>("application/vnd.ms-excel", ".xls"));
        arrayList5.add(new Pair<>("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", ".xlsx"));
        arrayList5.add(new Pair<>("application/vnd.ms-powerpoint", ".ppt"));
        arrayList5.add(new Pair<>("application/vnd.openxmlformats-officedocument.presentationml.presentation", ".pptx"));
        arrayList5.add(new Pair<>("text/plain", BookFormat.FORMAT_TXT));
        arrayList5.add(new Pair<>("text/html", ".html"));
        arrayList5.add(new Pair<>("text/html", ".htm"));
        arrayList5.add(new Pair<>("application/xml", ".xml"));
        arrayList5.add(new Pair<>("application/json", ".json"));
        arrayList5.add(new Pair<>("text/csv", ".csv"));
        arrayList5.add(new Pair<>("application/rtf", ".rtf"));
        arrayList5.add(new Pair<>("application/x-latex", ".tex"));
        arrayList5.add(new Pair<>("text/markdown", ".md"));
        arrayList5.add(new Pair<>("text/markdown", ".markdown"));
        arrayList5.add(new Pair<>(C39983e.f145868x, BookFormat.FORMAT_EPUB));
        arrayList5.add(new Pair<>("text/sgml", ".sgml"));
        arrayList5.add(new Pair<>("text/sgml", ".sgm"));
        arrayList5.add(new Pair<>("application/vnd.oasis.opendocument.text", ".odt"));
        arrayList5.add(new Pair<>("application/vnd.oasis.opendocument.spreadsheet", ".ods"));
        arrayList5.add(new Pair<>("application/vnd.oasis.opendocument.presentation", ".odp"));
        arrayList5.add(new Pair<>("application/oxps", ".oxps"));
        arrayList5.add(new Pair<>("application/vnd.ms-excel.sheet.binary.macroEnabled.12", ".xlsb"));
        arrayList6.add(new Pair<>("application/zip", ".zip"));
        arrayList6.add(new Pair<>("application/gzip", ".gz"));
        arrayList6.add(new Pair<>("application/x-tar", ".tar"));
        arrayList6.add(new Pair<>("application/x-7z-compressed", ".7z"));
        arrayList6.add(new Pair<>("application/x-rar-compressed", ".rar"));
        arrayList6.add(new Pair<>("application/x-bzip2", ".bz2"));
        arrayList6.add(new Pair<>("application/x-xz", ".xz"));
        arrayList6.add(new Pair<>("application/x-compress", ".Z"));
        arrayList6.add(new Pair<>("application/x-lz4", ".lz4"));
        arrayList6.add(new Pair<>("application/x-lzma", ".lzma"));
        arrayList7.add(new Pair<>("application/x-executable", ".exe"));
        arrayList7.add(new Pair<>("application/java-archive", ".jar"));
        arrayList7.add(new Pair<>("application/vnd.android.package-archive", ".apk"));
        arrayList7.add(new Pair<>("application/x-msdownload", ".msi"));
        arrayList7.add(new Pair<>("application/octet-stream", ".app"));
        arrayList7.add(new Pair<>("application/octet-stream", ".ipa"));
        arrayList7.add(new Pair<>("application/x-deb", ".deb"));
        arrayList7.add(new Pair<>("application/x-rpm", ".rpm"));
        arrayList7.add(new Pair<>("application/vnd.adobe.air-application-installer-package+zip", ".air"));
        arrayList7.add(new Pair<>("application/octet-stream", ".asar"));
        arrayList7.add(new Pair<>("application/x-apple-diskimage", ".dmg"));
        arrayList7.add(new Pair<>("application/appx", ".appx"));
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
        arrayList.addAll(arrayList4);
        arrayList.addAll(arrayList5);
        arrayList.addAll(arrayList6);
        arrayList.addAll(arrayList7);
    }

    @Nullable
    /* renamed from: a */
    public static Category m22553a(String str) {
        if (str == null) {
            return null;
        }
        Iterator<Pair<String, String>> it = f19182b.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().first, str)) {
                return Category.IMAGE;
            }
        }
        Iterator<Pair<String, String>> it2 = f19183c.iterator();
        while (it2.hasNext()) {
            if (Objects.equals(it2.next().first, str)) {
                return Category.VIDEO;
            }
        }
        Iterator<Pair<String, String>> it3 = f19184d.iterator();
        while (it3.hasNext()) {
            if (Objects.equals(it3.next().first, str)) {
                return Category.AUDIO;
            }
        }
        Iterator<Pair<String, String>> it4 = f19185e.iterator();
        while (it4.hasNext()) {
            if (Objects.equals(it4.next().first, str)) {
                return Category.DOCUMENT;
            }
        }
        Iterator<Pair<String, String>> it5 = f19186f.iterator();
        while (it5.hasNext()) {
            if (Objects.equals(it5.next().first, str)) {
                return Category.ZIP;
            }
        }
        Iterator<Pair<String, String>> it6 = f19187g.iterator();
        while (it6.hasNext()) {
            if (Objects.equals(it6.next().first, str)) {
                return Category.INSTALLATION_PACKAGE;
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static String m22555c(String str) {
        if (str != null && str.length() != 0) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                str = str.substring(iLastIndexOf);
            }
            Iterator<Pair<String, String>> it = f19181a.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                if (str.equalsIgnoreCase((String) next.second)) {
                    return (String) next.first;
                }
            }
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.MimeTypes$a */
    public static /* synthetic */ class C6230a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f19188a;

        static {
            int[] iArr = new int[Category.values().length];
            f19188a = iArr;
            try {
                iArr[Category.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19188a[Category.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19188a[Category.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19188a[Category.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19188a[Category.DOCUMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19188a[Category.ZIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19188a[Category.INSTALLATION_PACKAGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public static String[] m22554b(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            Iterator<Pair<String, String>> it = f19181a.iterator();
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                if (str.equalsIgnoreCase((String) next.first)) {
                    arrayList.add((String) next.second);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @NonNull
    /* renamed from: d */
    public static String[] m22556d(@NonNull Category category) {
        ArrayList<Pair<String, String>> arrayList;
        switch (C6230a.f19188a[category.ordinal()]) {
            case 1:
                arrayList = f19181a;
                break;
            case 2:
                arrayList = f19182b;
                break;
            case 3:
                arrayList = f19183c;
                break;
            case 4:
                arrayList = f19184d;
                break;
            case 5:
                arrayList = f19185e;
                break;
            case 6:
                arrayList = f19186f;
                break;
            case 7:
                arrayList = f19187g;
                break;
            default:
                arrayList = new ArrayList<>();
                break;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            if (!arrayList2.contains(pair.first)) {
                arrayList2.add((String) pair.first);
            }
        }
        return (String[]) arrayList2.toArray(new String[arrayList2.size()]);
    }
}
