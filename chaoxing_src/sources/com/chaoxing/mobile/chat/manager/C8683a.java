package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8683a extends C10880b {

    /* renamed from: b */
    public static final String f28429b = "11889";

    /* renamed from: c */
    public static final String f28430c = "openai";

    /* renamed from: d */
    public static final String f28431d = "超星AI助手";

    /* renamed from: e */
    public static final String f28432e = "238826618";

    /* renamed from: f */
    public static final String f28433f = "285088387";

    /* renamed from: g */
    public static final String f28434g = "https://gpt.chaoxing.com/parse/html/chartStreamHtml";

    /* renamed from: h */
    public static List<String> f28435h;

    static {
        ArrayList arrayList = new ArrayList();
        f28435h = arrayList;
        arrayList.add("22330326");
        f28435h.add("104929590");
        f28435h.add("104929827");
        f28435h.add("103385817");
        f28435h.add("29721113");
        f28435h.add("50427655");
        f28435h.add("104700814");
        f28435h.add("61139218");
        f28435h.add("87516528");
        f28435h.add("75085879");
        f28435h.add("104929302");
        f28435h.add("105585100");
        f28435h.add("33300619");
        f28435h.add("82300209");
        f28435h.add("290516189");
        f28435h.add("58960338");
        f28435h.add("61774317");
        f28435h.add("96735306");
        f28435h.add("211038356");
        f28435h.add("79916141");
        f28435h.add("146170465");
        f28435h.add("66004449");
        f28435h.add("149425426");
        f28435h.add("60915665");
        f28435h.add("26934295");
        f28435h.add("294442926");
        f28435h.add("138025909");
        f28435h.add("48336305");
        f28435h.add("104979768");
        f28435h.add("63039367");
        f28435h.add("81244548");
        f28435h.add("237762917");
        f28435h.add("288391859");
        f28435h.add("56458526");
        f28435h.add("63175759");
        f28435h.add("7664900");
        f28435h.add("285701390");
        f28435h.add("148324740");
        f28435h.add("147206805");
        f28435h.add("63996135");
        f28435h.add("105299577");
        f28435h.add("231910153");
        f28435h.add("124409895");
        f28435h.add("288584941");
        f28435h.add("132956366");
        f28435h.add("126689356");
        f28435h.add("213398455");
        f28435h.add("85486126");
        f28435h.add("68816910");
        f28435h.add("60241862");
        f28435h.add("289052406");
        f28435h.add("145274877");
        f28435h.add("102110789");
        f28435h.add("80958511");
        f28435h.add("135493424");
        f28435h.add("98571511");
        f28435h.add("286044167");
        f28435h.add("117038103");
        f28435h.add("99020177");
        f28435h.add("155626206");
        f28435h.add("285701383");
        f28435h.add("142200079");
        f28435h.add("63175727");
        f28435h.add("298601678");
        f28435h.add("105587738");
        f28435h.add("240754229");
        f28435h.add("293280650");
        f28435h.add("290829992");
        f28435h.add("106371576");
        f28435h.add("235085830");
        f28435h.add("21024745");
        f28435h.add("142950137");
        f28435h.add("97120514");
        f28435h.add("150208524");
        f28435h.add("86281809");
        f28435h.add("104979618");
        f28435h.add("141411955");
        f28435h.add("297211652");
        f28435h.add("262289151");
        f28435h.add("103834110");
        f28435h.add("57552895");
        f28435h.add("72411869");
        f28435h.add("21024824");
        f28435h.add("21024964");
        f28435h.add("21025272");
        f28435h.add("21025259");
        f28435h.add("22712004");
        f28435h.add("21203764");
        f28435h.add("22329839");
        f28435h.add("22340131");
        f28435h.add("33350210");
        f28435h.add("47174913");
        f28435h.add("51791115");
        f28435h.add("33549640");
        f28435h.add("33549438");
        f28435h.add("51897925");
        f28435h.add("44677393");
        f28435h.add("29801260");
        f28435h.add("77107071");
        f28435h.add("53260486");
        f28435h.add("38838212");
        f28435h.add("64200021");
        f28435h.add("70501535");
        f28435h.add("96266791");
        f28435h.add("21662561");
        f28435h.add("25418810");
        f28435h.add("100507140");
        f28435h.add("98308808");
        f28435h.add("20736335");
        f28435h.add("41346076");
        f28435h.add("21441374");
        f28435h.add("46884785");
        f28435h.add("53973264");
        f28435h.add("74691304");
        f28435h.add("48249236");
        f28435h.add("48187746");
        f28435h.add("99949089");
        f28435h.add("49592646");
        f28435h.add("59789456");
        f28435h.add("70458705");
        f28435h.add("68142300");
        f28435h.add("76649000");
        f28435h.add("78448689");
        f28435h.add("18218856");
        f28435h.add("22651870");
        f28435h.add("20970448");
        f28435h.add("21024990");
        f28435h.add("22073104");
        f28435h.add("22328615");
        f28435h.add("22329841");
        f28435h.add("22688144");
        f28435h.add("29721112");
        f28435h.add("45587257");
        f28435h.add("45688419");
        f28435h.add("22053404");
        f28435h.add("22651885");
        f28435h.add("22651866");
        f28435h.add("22073086");
        f28435h.add("22577580");
        f28435h.add("26691608");
        f28435h.add("25702181");
        f28435h.add("59044502");
        f28435h.add("100904793");
        f28435h.add("85373531");
        f28435h.add("87242867");
        f28435h.add("22531272");
        f28435h.add("85994351");
        f28435h.add("100753305");
        f28435h.add("47218838");
        f28435h.add("128242571");
        f28435h.add("64849785");
        f28435h.add("21480759");
        f28435h.add("22703503");
        f28435h.add("22184457");
        f28435h.add("22330483");
        f28435h.add("27444265");
        f28435h.add("75268862");
        f28435h.add("146333006");
        f28435h.add("147139295");
        f28435h.add("48114985");
        f28435h.add("43656355");
        f28435h.add("163002285");
        f28435h.add("53681381");
        f28435h.add("96839691");
        f28435h.add("87152762");
        f28435h.add("48252958");
        f28435h.add("132574623");
        f28435h.add("172395664");
        f28435h.add("79022046");
        f28435h.add("173808984");
        f28435h.add("53130589");
        f28435h.add("141585391");
        f28435h.add("22329826");
        f28435h.add("43859139");
        f28435h.add("53144946");
        f28435h.add("58180726");
        f28435h.add("58180761");
        f28435h.add("83251102");
        f28435h.add("188853553");
        f28435h.add("143313692");
        f28435h.add("63037457");
        f28435h.add("53150990");
        f28435h.add("58178404");
        f28435h.add("175749305");
        f28435h.add("189841206");
        f28435h.add("49261746");
        f28435h.add("196642664");
        f28435h.add("49538281");
        f28435h.add("21662638");
        f28435h.add("97685859");
        f28435h.add("47867823");
        f28435h.add("85120572");
        f28435h.add("138377202");
        f28435h.add("83184198");
        f28435h.add("212085994");
        f28435h.add("231743353");
        f28435h.add("228639467");
        f28435h.add("148639572");
        f28435h.add("227258664");
        f28435h.add("85956592");
        f28435h.add("95214657");
        f28435h.add("71087324");
        f28435h.add("81464284");
        f28435h.add("27450959");
        f28435h.add("59004747");
        f28435h.add("106371411");
        f28435h.add("101326827");
        f28435h.add("233100305");
        f28435h.add("96240509");
        f28435h.add("84293417");
        f28435h.add("130876975");
        f28435h.add("107420866");
        f28435h.add("250873650");
        f28435h.add("187503176");
        f28435h.add("187502324");
        f28435h.add("263967971");
        f28435h.add("115372771");
        f28435h.add("124410117");
        f28435h.add("135083285");
        f28435h.add("188818710");
        f28435h.add("80302357");
        f28435h.add("82652911");
        f28435h.add("21662639");
        f28435h.add("17327127");
        f28435h.add("171283038");
        f28435h.add("80298268");
        f28435h.add("55290187");
        f28435h.add("35123486");
        f28435h.add("111225976");
        f28435h.add("111240258");
        f28435h.add("214833388");
        f28435h.add("124410130");
        f28435h.add("276533843");
        f28435h.add("277924664");
        f28435h.add("22073594");
        f28435h.add("143434518");
        f28435h.add("15684428");
        f28435h.add("21662633");
        f28435h.add("14692124");
    }

    public C8683a(Context mContext) {
        super(mContext);
    }

    /* renamed from: a */
    public static boolean m32906a() {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (unitConfigInfo != null && 1385 == unitConfigInfo.getFid()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m32907b() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(puid) && f28435h.contains(puid)) {
            return true;
        }
        return false;
    }
}
