package androidx.webkit.internal;

import io.noties.markwon.ext.latex.C34207e;
import java.net.URLConnection;
import kotlin.text.C36700v0;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class MimeUtil {
    public static String getMimeFromFileName(String str) {
        if (str == null) {
            return null;
        }
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        return strGuessContentTypeFromName != null ? strGuessContentTypeFromName : guessHardcodedMime(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String guessHardcodedMime(String str) {
        char c11 = '.';
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return null;
        }
        String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase();
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case 3315:
                if (!lowerCase.equals("gz")) {
                    c11 = 65535;
                    break;
                } else {
                    c11 = 0;
                    break;
                }
            case 3401:
                if (lowerCase.equals("js")) {
                    c11 = 1;
                    break;
                }
                break;
            case 97669:
                if (lowerCase.equals("bmp")) {
                    c11 = 2;
                    break;
                }
                break;
            case 98819:
                if (lowerCase.equals("css")) {
                    c11 = 3;
                    break;
                }
                break;
            case 102340:
                if (lowerCase.equals("gif")) {
                    c11 = 4;
                    break;
                }
                break;
            case 103649:
                if (lowerCase.equals("htm")) {
                    c11 = 5;
                    break;
                }
                break;
            case 104085:
                if (lowerCase.equals("ico")) {
                    c11 = 6;
                    break;
                }
                break;
            case 105441:
                if (lowerCase.equals("jpg")) {
                    c11 = 7;
                    break;
                }
                break;
            case 106458:
                if (lowerCase.equals("m4a")) {
                    c11 = '\b';
                    break;
                }
                break;
            case 106479:
                if (lowerCase.equals("m4v")) {
                    c11 = '\t';
                    break;
                }
                break;
            case 108089:
                if (lowerCase.equals("mht")) {
                    c11 = '\n';
                    break;
                }
                break;
            case 108150:
                if (lowerCase.equals("mjs")) {
                    c11 = 11;
                    break;
                }
                break;
            case 108272:
                if (lowerCase.equals("mp3")) {
                    c11 = '\f';
                    break;
                }
                break;
            case 108273:
                if (lowerCase.equals("mp4")) {
                    c11 = '\r';
                    break;
                }
                break;
            case 108324:
                if (lowerCase.equals("mpg")) {
                    c11 = 14;
                    break;
                }
                break;
            case 109961:
                if (lowerCase.equals("oga")) {
                    c11 = 15;
                    break;
                }
                break;
            case 109967:
                if (lowerCase.equals("ogg")) {
                    c11 = 16;
                    break;
                }
                break;
            case 109973:
                if (lowerCase.equals("ogm")) {
                    c11 = 17;
                    break;
                }
                break;
            case 109982:
                if (lowerCase.equals("ogv")) {
                    c11 = 18;
                    break;
                }
                break;
            case 110834:
                if (lowerCase.equals("pdf")) {
                    c11 = 19;
                    break;
                }
                break;
            case 111030:
                if (lowerCase.equals("pjp")) {
                    c11 = 20;
                    break;
                }
                break;
            case 111145:
                if (lowerCase.equals("png")) {
                    c11 = 21;
                    break;
                }
                break;
            case 114276:
                if (lowerCase.equals("svg")) {
                    c11 = 22;
                    break;
                }
                break;
            case 114791:
                if (lowerCase.equals("tgz")) {
                    c11 = 23;
                    break;
                }
                break;
            case 114833:
                if (lowerCase.equals("tif")) {
                    c11 = 24;
                    break;
                }
                break;
            case 117484:
                if (lowerCase.equals("wav")) {
                    c11 = 25;
                    break;
                }
                break;
            case 118660:
                if (lowerCase.equals("xht")) {
                    c11 = 26;
                    break;
                }
                break;
            case 118807:
                if (lowerCase.equals("xml")) {
                    c11 = 27;
                    break;
                }
                break;
            case 120609:
                if (lowerCase.equals("zip")) {
                    c11 = C38027b.f140452n;
                    break;
                }
                break;
            case 3000872:
                if (lowerCase.equals("apng")) {
                    c11 = C38027b.f140453o;
                    break;
                }
                break;
            case 3145576:
                if (lowerCase.equals("flac")) {
                    c11 = C38027b.f140454p;
                    break;
                }
                break;
            case 3213227:
                if (lowerCase.equals("html")) {
                    c11 = 31;
                    break;
                }
                break;
            case 3259225:
                if (lowerCase.equals("jfif")) {
                    c11 = C34207e.f129636e;
                    break;
                }
                break;
            case 3268712:
                if (lowerCase.equals("jpeg")) {
                    c11 = '!';
                    break;
                }
                break;
            case 3271912:
                if (lowerCase.equals("json")) {
                    c11 = C36700v0.f136558b;
                    break;
                }
                break;
            case 3358085:
                if (lowerCase.equals("mpeg")) {
                    c11 = '#';
                    break;
                }
                break;
            case 3418175:
                if (lowerCase.equals("opus")) {
                    c11 = '$';
                    break;
                }
                break;
            case 3529614:
                if (lowerCase.equals("shtm")) {
                    c11 = '%';
                    break;
                }
                break;
            case 3542678:
                if (lowerCase.equals("svgz")) {
                    c11 = C36700v0.f136560d;
                    break;
                }
                break;
            case 3559925:
                if (lowerCase.equals("tiff")) {
                    c11 = '\'';
                    break;
                }
                break;
            case 3642020:
                if (lowerCase.equals("wasm")) {
                    c11 = '(';
                    break;
                }
                break;
            case 3645337:
                if (lowerCase.equals("webm")) {
                    c11 = ')';
                    break;
                }
                break;
            case 3645340:
                if (lowerCase.equals("webp")) {
                    c11 = '*';
                    break;
                }
                break;
            case 3655064:
                if (lowerCase.equals("woff")) {
                    c11 = '+';
                    break;
                }
                break;
            case 3678569:
                if (lowerCase.equals("xhtm")) {
                    c11 = ',';
                    break;
                }
                break;
            case 96488848:
                if (lowerCase.equals("ehtml")) {
                    c11 = '-';
                    break;
                }
                break;
            case 103877016:
                if (!lowerCase.equals("mhtml")) {
                }
                break;
            case 106703064:
                if (lowerCase.equals("pjpeg")) {
                    c11 = '/';
                    break;
                }
                break;
            case 109418142:
                if (lowerCase.equals("shtml")) {
                    c11 = '0';
                    break;
                }
                break;
            case 114035747:
                if (lowerCase.equals("xhtml")) {
                    c11 = '1';
                    break;
                }
                break;
        }
        switch (c11) {
        }
        return null;
    }
}
