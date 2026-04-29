package p670j1;

import androidx.core.app.NotificationCompat;
import androidx.core.text.util.LocalePreferences;
import androidx.room.FtsOptions;
import anet.channel.strategy.dispatch.DispatchConstants;
import b10.C2852g;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.chat.util.C10018h0;
import com.chaoxing.mobile.ocrnew.C19761d;
import com.chaoxing.mobile.study.home.config.C22119a;
import com.fanzhou.document.SpeechInfo;
import com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom;
import com.ksyun.media.streamer.util.device.DeviceInfo;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.notification.model.ActVideoSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.meizu.cloud.pushsdk.notification.model.NotificationStyle;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import com.tencent.connect.common.Constants;
import com.tencent.open.SocialConstants;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30836f;
import com.umeng.ccg.C30869a;
import com.umeng.socialize.common.SocializeConstants;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.net.IDN;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.C37737b;
import org.android.agoo.common.AgooConstants;
import p056c2.C3087b;
import p502d2.C32377b;
import p731l2.C37307a;
import p921rh.C39569b;
import p951t.C40111a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35015e {

    /* renamed from: a */
    public static final Pattern f132474a = Pattern.compile("^(?:\\p{Alnum}(?>[\\p{Alnum}-]{0,61}\\p{Alnum})?\\.)+(\\p{Alpha}(?>[\\p{Alnum}-]{0,61}\\p{Alnum})?)\\.?$");

    /* renamed from: b */
    public static final String[] f132475b = {"arpa"};

    /* renamed from: c */
    public static final String[] f132476c = {"aaa", "aarp", "abb", "abbott", "abogado", "academy", "accenture", "accountant", "accountants", "aco", "active", "actor", C22119a.f81590b, "adult", "aeg", "aero", "afl", "agency", "aig", "airforce", "airtel", "allfinanz", "alsace", "amica", "amsterdam", "android", "apartments", "app", "apple", "aquarelle", "aramco", "archi", "army", "arte", "asia", "associates", "attorney", "auction", "audio", "auto", "autos", "axa", "azure", DeviceInfo.BAND_VALUE, "bank", "bar", "barcelona", "barclaycard", "barclays", "bargains", "bauhaus", "bayern", "bbc", "bbva", "bcn", "beats", "beer", "bentley", "berlin", "best", "bet", "bharti", "bible", MapBundleKey.MapObjKey.OBJ_BID, "bike", "bing", "bingo", "bio", C3087b.f3582l, C2852g.f2830a, "blackfriday", "bloomberg", "blue", "bms", "bmw", "bnl", "bnpparibas", "boats", "bom", "bond", "boo", "boots", "boutique", "bradesco", "bridgestone", "broker", "brother", "brussels", "budapest", "build", "builders", "business", "buzz", "bzh", "cab", "cafe", "cal", "camera", "camp", "cancerresearch", "canon", "capetown", "capital", "car", "caravan", "cards", "care", "career", "careers", "cars", "cartier", "casa", "cash", "casino", "cat", "catering", "cba", "cbn", "ceb", "center", "ceo", "cern", "cfa", "cfd", "chanel", "channel", "chat", "cheap", "chloe", "christmas", "chrome", "church", "cipriani", "cisco", "citic", "city", "claims", "cleaning", "click", "clinic", "clothing", "cloud", "club", "clubmed", "coach", "codes", "coffee", "college", "cologne", "com", "commbank", "community", "company", "computer", "condos", "construction", "consulting", "contractors", "cooking", "cool", "coop", "corsica", C30777bt.f117938O, "coupons", "courses", "credit", "creditcard", "cricket", "crown", "crs", "cruises", "csc", "cuisinella", "cymru", "cyou", "dabur", "dad", "dance", "date", "dating", "datsun", "day", "dclk", "deals", "degree", "delivery", "dell", "delta", "democrat", "dental", "dentist", "desi", "design", SpeechConstant.DEV, "diamonds", "diet", "digital", "direct", "directory", "discount", "dnp", "docs", "dog", "doha", "domains", "doosan", "download", "drive", "durban", "dvag", "earth", "eat", "edu", "education", "email", "emerck", "energy", "engineer", "engineering", "enterprises", "epson", "equipment", "erni", "esq", "estate", "eurovision", "eus", C30836f.f118372ax, "everbank", "exchange", "expert", "exposed", "express", "fage", "fail", "faith", IjkMediaPlayer.OnNativeInvokeListener.ARG_FAMILIY, "fan", "fans", "farm", "fashion", "feedback", "ferrero", "film", "final", "finance", "financial", "firmdale", "fish", "fishing", "fit", "fitness", "flights", "florist", "flowers", "flsmidth", "fly", "foo", "football", "forex", "forsale", "forum", "foundation", "frl", "frogans", "fund", "furniture", "futbol", "fyi", "gal", C19761d.f72642A, "game", "garden", "gbiz", "gdn", "gea", "gent", "genting", "ggee", "gift", "gifts", "gives", "giving", "glass", "gle", "global", "globo", "gmail", "gmo", "gmx", "gold", "goldpoint", "golf", "goo", "goog", "google", "gop", "gov", "graphics", "gratis", "green", "gripe", "group", "gucci", "guge", "guide", "guitars", "guru", "hamburg", "hangout", "haus", "healthcare", "help", "here", "hermes", "hiphop", "hitachi", "hiv", "hockey", "holdings", "holiday", "homedepot", "homes", "honda", "horse", "host", "hosting", "hoteles", "hotmail", "house", "how", "hsbc", "hyundai", "ibm", "icbc", "ice", FtsOptions.TOKENIZER_ICU, "ifm", "iinet", "immo", "immobilien", "industries", "infiniti", C39569b.a.f143600m, "ing", "ink", "institute", "insure", "int", "international", "investments", "ipiranga", "irish", "ist", "istanbul", "itau", "iwc", "jaguar", "java", "jcb", "jetzt", "jewelry", "jlc", "jll", "jobs", "joburg", "jprs", "juegos", "kaufen", "kddi", "kia", "kim", "kinder", "kitchen", "kiwi", "koeln", "komatsu", "krd", "kred", "kyoto", "lacaixa", "lancaster", "land", "landrover", "lasalle", "lat", "latrobe", "law", "lawyer", "lds", "lease", "leclerc", "legal", "lexus", "lgbt", "liaison", "lidl", "life", "lighting", "limited", "limo", "linde", "link", "live", "lixil", "loan", "loans", "lol", "london", "lotte", "lotto", "love", "ltd", "ltda", "lupin", "luxe", "luxury", "madrid", "maif", "maison", "man", "management", "mango", "market", "marketing", "markets", "marriott", "mba", SocializeConstants.KEY_PLATFORM, "meet", "melbourne", "meme", "memorial", "men", "menu", "meo", "miami", "microsoft", "mil", "mini", "mma", "mobi", "moda", "moe", "moi", "mom", "monash", "money", "montblanc", "mormon", "mortgage", "moscow", "motorcycles", "mov", "movie", "movistar", "mtn", "mtpc", "mtr", "museum", "mutuelle", "nadex", "nagoya", "name", "navy", "nec", C3087b.f3580k, "netbank", Constant.NETWORK_KEY, "neustar", "new", "news", "nexus", "ngo", "nhk", "nico", "ninja", "nissan", "nokia", "nra", "nrw", "ntt", "nyc", "obi", "office", "okinawa", "omega", "one", "ong", "onl", C40111a.f146202l, "ooo", "oracle", "orange", "org", "organic", "osaka", "otsuka", "ovh", "page", "panerai", "paris", "partners", "parts", "party", "pet", "pharmacy", "philips", "photo", "photography", "photos", "physio", "piaget", SocialConstants.PARAM_IMAGE, "pictet", "pictures", "ping", "pink", "pizza", "place", "play", "playstation", "plumbing", com.iflytek.cloud.SpeechConstant.MODE_PLUS, "pohl", "poker", "porn", "post", "praxi", "press", "pro", "prod", "productions", TrackProductionApertureDimensionsAtom.TYPE, C37737b.f139187u, "property", "protection", "pub", "qpon", "quebec", "racing", "realtor", "realty", "recipes", "red", "redstone", "rehab", "reise", "reisen", "reit", "ren", "rent", "rentals", "repair", AgooConstants.MESSAGE_REPORT, "republican", "rest", "restaurant", ChapterDetailActivity.f21982S, "reviews", "rich", "ricoh", "rio", "rip", "rocher", "rocks", "rodeo", "rsvp", "ruhr", "run", "rwe", "ryukyu", "saarland", "sakura", "sale", AndroidReferenceMatchers.SAMSUNG, "sandvik", "sandvikcoromant", "sanofi", "sap", "sapo", "sarl", "saxo", "sbs", "sca", "scb", "schmidt", "scholarships", "school", "schule", "schwarz", "science", "scor", "scot", "seat", "security", "seek", "sener", "services", "seven", "sew", "sex", "sexy", "shiksha", "shoes", "show", "shriram", "singles", "site", "ski", "sky", "skype", "sncf", "soccer", NotificationCompat.CATEGORY_SOCIAL, "software", "sohu", "solar", "solutions", "sony", "soy", "space", "spiegel", "spreadbetting", "srl", "stada", "starhub", "statoil", "stc", "stcgroup", "stockholm", "studio", "study", "style", "sucks", "supplies", "supply", "support", "surf", "surgery", "suzuki", "swatch", "swiss", "sydney", "systems", "taipei", "tatamotors", "tatar", "tattoo", "tax", "taxi", "team", "tech", "technology", "tel", "telefonica", "temasek", "tennis", "thd", "theater", "theatre", "tickets", "tienda", "tips", "tires", "tirol", "today", "tokyo", "tools", "top", "toray", "toshiba", "tours", "town", "toyota", "toys", "trade", "trading", "training", "travel", "trust", "tui", "ubs", "university", "uno", "uol", "vacations", "vegas", "ventures", "versicherung", "vet", "viajes", "video", "villas", "vin", "virgin", "vision", "vista", "vistaprint", "viva", "vlaanderen", "vodka", "vote", "voting", "voto", "voyage", "wales", "walter", "wang", ChapterDetailActivity.f21981R, "webcam", "website", LocalePreferences.FirstDayOfWeek.WEDNESDAY, "wedding", "weir", "whoswho", "wien", "wiki", "williamhill", "win", "windows", "wine", "wme", "work", "works", "world", "wtc", "wtf", "xbox", "xerox", "xin", "xn--11b4c3d", "xn--1qqw23a", "xn--30rr7y", "xn--3bst00m", "xn--3ds443g", "xn--3pxu8k", "xn--42c2d9a", "xn--45q11c", "xn--4gbrim", "xn--55qw42g", "xn--55qx5d", "xn--6frz82g", "xn--6qq986b3xl", "xn--80adxhks", "xn--80asehdb", "xn--80aswg", "xn--9dbq2a", "xn--9et52u", "xn--b4w605ferd", "xn--c1avg", "xn--c2br7g", "xn--cg4bki", "xn--czr694b", "xn--czrs0t", "xn--czru2d", "xn--d1acj3b", "xn--efvy88h", "xn--estv75g", "xn--fhbei", "xn--fiq228c5hs", "xn--fiq64b", "xn--fjq720a", "xn--flw351e", "xn--hxt814e", "xn--i1b6b1a6a2e", "xn--imr513n", "xn--io0a7i", "xn--j1aef", "xn--kcrx77d1x4a", "xn--kput3i", "xn--mgba3a3ejt", "xn--mgbab2bd", "xn--mk1bu44c", "xn--mxtq1m", "xn--ngbc5azd", "xn--nqv7f", "xn--nqv7fs00ema", "xn--nyqy26a", "xn--p1acf", "xn--pssy2u", "xn--q9jyb4c", "xn--qcka1pmc", "xn--rhqv96g", "xn--ses554g", "xn--t60b56a", "xn--tckwe", "xn--unup4y", "xn--vermgensberater-ctb", "xn--vermgensberatung-pwb", "xn--vhquv", "xn--vuq861b", "xn--xhq521b", "xn--zfr164b", "xperia", "xxx", "xyz", "yachts", "yamaxun", "yandex", "yodobashi", "yoga", "yokohama", "youtube", "zara", "zip", "zone", "zuerich"};

    /* renamed from: d */
    public static final String[] f132477d = {"ac", "ad", "ae", "af", "ag", "ai", "al", CommonNetImpl.f120782AM, "ao", "aq", "ar", "as", "at", ActVideoSetting.ACT_URL, "aw", "ax", "az", "ba", "bb", "bd", "be", "bf", SpeechInfo.BEGIN, "bh", NotificationStyle.BANNER_IMAGE_URL, "bj", "bm", "bn", "bo", BrightRemindSetting.BRIGHT_REMIND, "bs", "bt", "bv", "bw", "by", "bz", "ca", C30869a.f118750a, "cd", "cf", "cg", "ch", "ci", "ck", "cl", SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_COUNT, AdvanceSetting.CLEAR_NOTIFICATION, "co", "cr", "cu", DispatchConstants.CONFIG_VERSION, SpeechInfo.CHINESE_WORD, "cx", "cy", "cz", SocializeProtocolConstants.PROTOCOL_KEY_DE, "dj", C30777bt.f118027bx, "dm", "do", "dz", "ec", "ee", "eg", "er", "es", "et", "eu", "fi", "fj", "fk", "fm", "fo", SocializeProtocolConstants.PROTOCOL_KEY_FR, "ga", "gb", "gd", "ge", "gf", "gg", "gh", "gi", "gl", "gm", "gn", "gp", "gq", "gr", "gs", "gt", "gu", "gw", "gy", "hk", "hm", AdvanceSetting.HEAD_UP_NOTIFICATION, "hr", "ht", "hu", "id", "ie", "il", "im", "in", "io", "iq", "ir", "is", AdvanceSetting.NETWORK_TYPE, "je", "jm", "jo", "jp", "ke", "kg", "kh", "ki", "km", "kn", "kp", "kr", "kw", "ky", "kz", "la", "lb", "lc", "li", SocializeProtocolConstants.PROTOCOL_KEY_LIKE_COUNT, "lr", SpeechInfo.IS_LAST_SENTENCE, "lt", "lu", "lv", "ly", "ma", C30777bt.f117924A, "md", "me", "mg", "mh", "mk", "ml", "mm", Constants.PARAM_MN, "mo", "mp", "mq", "mr", NBSSpanMetricUnit.Millisecond, "mt", "mu", "mv", "mw", "mx", "my", "mz", "na", "nc", "ne", "nf", "ng", "ni", "nl", "no", "np", "nr", "nu", "nz", "om", C32377b.f125357k, "pe", "pf", C30777bt.f117957aG, "ph", "pk", C30777bt.f117956aF, "pm", "pn", "pr", "ps", AdvertisementOption.PRIORITY_VALID_TIME, "pw", "py", "qa", "re", "ro", "rs", "ru", "rw", "sa", "sb", SpeechInfo.SCORE, "sd", "se", "sg", "sh", "si", "sj", "sk", "sl", CommonNetImpl.f120786SM, "sn", "so", "sr", "st", C10018h0.f33502a, C37307a.f137772q, "sx", "sy", "sz", "tc", TimeDisplaySetting.TIME_DISPLAY, "tf", "tg", "th", "tj", "tk", "tl", "tm", "tn", "to", "tr", PushConstants.PUSH_NOTIFICATION_CREATE_TIMES_TAMP, "tv", "tw", "tz", C30761bd.f117865d, "ug", "uk", "us", "uy", "uz", "va", "vc", "ve", "vg", "vi", "vn", "vu", "wf", "ws", "xn--3e0b707e", "xn--45brj9c", "xn--80ao21a", "xn--90a3ac", "xn--90ais", "xn--clchc0ea0b2g2a9gcd", "xn--d1alf", "xn--fiqs8s", "xn--fiqz9s", "xn--fpcrj9c3d", "xn--fzc2c9e2c", "xn--gecrj9c", "xn--h2brj9c", "xn--j1amh", "xn--j6w193g", "xn--kprw13d", "xn--kpry57d", "xn--l1acc", "xn--lgbbat1ad8j", "xn--mgb9awbf", "xn--mgba3a4f16a", "xn--mgbaam7a8h", "xn--mgbayh7gpa", "xn--mgbbh1a71e", "xn--mgbc0a9azcg", "xn--mgberp4a5d4ar", "xn--mgbpl2fh", "xn--mgbtx2b", "xn--mgbx4cd0ab", "xn--node", "xn--o3cw4h", "xn--ogbpf8fl", "xn--p1ai", "xn--pgbs0dh", "xn--qxam", "xn--s9brj9c", "xn--wgbh1c", "xn--wgbl6a", "xn--xkc2al3hye2a", "xn--xkc2dl3a5ee0h", "xn--y9a3aq", "xn--yfro4i67o", "xn--ygbi2ammx", "ye", "yt", "za", "zm", "zw"};

    /* renamed from: c */
    public static boolean m139028c(String str) {
        if (str == null) {
            return true;
        }
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) > 127) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m139029d(String str) {
        if (str == null) {
            return false;
        }
        String strM139034i = m139034i(str);
        if (strM139034i.length() > 253) {
            return false;
        }
        Matcher matcher = f132474a.matcher(strM139034i);
        if (!matcher.matches()) {
            return false;
        }
        int iGroupCount = matcher.groupCount();
        String[] strArr = new String[iGroupCount];
        int i11 = 0;
        while (i11 < iGroupCount) {
            int i12 = i11 + 1;
            strArr[i11] = matcher.group(i12);
            i11 = i12;
        }
        return m139033h(strArr[0]);
    }

    /* renamed from: b */
    public static String m139027b(String str) {
        return str.startsWith(C3734b.f7400h) ? str.substring(1) : str;
    }

    /* renamed from: a */
    public static boolean m139026a(String[] strArr, String str) {
        if (Arrays.binarySearch(strArr, str) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m139030e(String str) {
        return m139026a(f132477d, m139027b(m139034i(str).toLowerCase(Locale.ENGLISH)));
    }

    /* renamed from: f */
    public static boolean m139031f(String str) {
        return m139026a(f132476c, m139027b(m139034i(str).toLowerCase(Locale.ENGLISH)));
    }

    /* renamed from: g */
    public static boolean m139032g(String str) {
        return m139026a(f132475b, m139027b(m139034i(str).toLowerCase(Locale.ENGLISH)));
    }

    /* renamed from: h */
    public static boolean m139033h(String str) {
        String strM139034i = m139034i(str);
        if (!m139032g(strM139034i) && !m139031f(strM139034i) && !m139030e(strM139034i)) {
            return false;
        }
        return true;
    }

    /* renamed from: i */
    public static String m139034i(String str) {
        if (m139028c(str)) {
            return str;
        }
        return IDN.toASCII(str);
    }
}
