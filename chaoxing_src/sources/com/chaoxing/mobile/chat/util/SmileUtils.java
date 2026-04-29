package com.chaoxing.mobile.chat.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Spannable;
import android.text.style.ImageSpan;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.chat.widget.gif.GifDatas;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p777n5.C37876b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SmileUtils {
    private static C10002a delSmileData;
    private static final LinkedHashMap<String, C10002a> mapAllSmile = new LinkedHashMap<>();
    public static final List<C10002a> listPanelSmile = new ArrayList();
    public static final Pattern patternSmile = Pattern.compile("\\[[^\\]]{1,6}\\]");
    private static final Spannable.Factory spannableFactory = Spannable.Factory.getInstance();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.SmileUtils$a */
    public static class C10002a {

        /* renamed from: a */
        public String f33455a;

        /* renamed from: b */
        public int f33456b;

        /* renamed from: c */
        public int f33457c;

        /* renamed from: d */
        public Pattern f33458d;

        /* renamed from: e */
        public Map<Integer, Bitmap> f33459e = new HashMap();

        /* renamed from: f */
        public GifDatas f33460f;

        /* renamed from: a */
        public GifDatas m38145a() {
            if (this.f33460f == null) {
                this.f33460f = new GifDatas(C6759c.m24570a().getResources().openRawResource(this.f33457c), (int) C6514d.m23592a(C6759c.m24570a(), 25.0f));
            }
            return this.f33460f;
        }
    }

    private static void addToSmileMap(String name, int resId, boolean toAllMap, boolean toPanelList) throws Resources.NotFoundException {
        String resourceEntryName = C6759c.m24570a().getResources().getResourceEntryName(resId);
        addToSmileMap(name, resId, getDrawableId(C6759c.m24570a(), resourceEntryName + "_gif"), toAllMap, toPanelList);
    }

    public static Spannable getSmiledText(Context context, CharSequence text) {
        return getSmiledText(context, text, false);
    }

    public static Spannable getSmiledTextByIconSize(Context context, CharSequence text, int iconSize) {
        if (text == null) {
            text = "";
        }
        Spannable spannableNewSpannable = spannableFactory.newSpannable(text);
        addSmiles(context, spannableNewSpannable, iconSize);
        return spannableNewSpannable;
    }

    private static void initSmileCache() throws Resources.NotFoundException {
        if (mapAllSmile.isEmpty()) {
            addToSmileMap("):", C25727R.drawable.ee_1, true, false);
            addToSmileMap(":D", C25727R.drawable.ee_2, true, false);
            addToSmileMap(";)", C25727R.drawable.ee_3, true, false);
            addToSmileMap(":-o", C25727R.drawable.ee_4, true, false);
            addToSmileMap(":p", C25727R.drawable.ee_5, true, false);
            addToSmileMap("(H)", C25727R.drawable.ee_6, true, false);
            addToSmileMap(":@", C25727R.drawable.ee_7, true, false);
            addToSmileMap(":s", C25727R.drawable.ee_8, true, false);
            addToSmileMap(":$", C25727R.drawable.ee_9, true, false);
            addToSmileMap(":(", C25727R.drawable.ee_10, true, false);
            addToSmileMap(":'(", C25727R.drawable.ee_11, true, false);
            addToSmileMap(":|", C25727R.drawable.ee_12, true, false);
            addToSmileMap("(a)", C25727R.drawable.ee_13, true, false);
            addToSmileMap("8o|", C25727R.drawable.ee_14, true, false);
            addToSmileMap("8-|", C25727R.drawable.ee_15, true, false);
            addToSmileMap("+o(", C25727R.drawable.ee_16, true, false);
            addToSmileMap("<o)", C25727R.drawable.ee_17, true, false);
            addToSmileMap("|-)", C25727R.drawable.ee_18, true, false);
            addToSmileMap("*-)", C25727R.drawable.ee_19, true, false);
            addToSmileMap(":-#", C25727R.drawable.ee_20, true, false);
            addToSmileMap(":-*", C25727R.drawable.ee_21, true, false);
            addToSmileMap("^o)", C25727R.drawable.ee_22, true, false);
            addToSmileMap("8-)", C25727R.drawable.ee_23, true, false);
            addToSmileMap("(|)", C25727R.drawable.ee_24, true, false);
            addToSmileMap("(u)", C25727R.drawable.ee_25, true, false);
            addToSmileMap("(S)", C25727R.drawable.ee_26, true, false);
            addToSmileMap("(*)", C25727R.drawable.ee_27, true, false);
            addToSmileMap("(#)", C25727R.drawable.ee_28, true, false);
            addToSmileMap("(R)", C25727R.drawable.ee_29, true, false);
            addToSmileMap("({)", C25727R.drawable.ee_30, true, false);
            addToSmileMap("(})", C25727R.drawable.ee_31, true, false);
            addToSmileMap("(k)", C25727R.drawable.ee_32, true, false);
            addToSmileMap("(F)", C25727R.drawable.ee_33, true, false);
            addToSmileMap("(W)", C25727R.drawable.ee_34, true, false);
            addToSmileMap("(D)", C25727R.drawable.ee_35, true, false);
            addToSmileMap("嘿嘿", C25727R.drawable.expression_120, true, false);
            addToSmileMap("会心一笑", C25727R.drawable.expression_120, true, true);
            addToSmileMap("微笑", C25727R.drawable.expression_001, true, true);
            addToSmileMap("天真的微笑", C25727R.drawable.expression_122, true, true);
            addToSmileMap("害羞", C25727R.drawable.expression_007, true, true);
            addToSmileMap("偷笑", C25727R.drawable.expression_021, true, true);
            addToSmileMap("调皮", C25727R.drawable.expression_144, true, true);
            addToSmileMap("奸笑", C25727R.drawable.expression_093, true, true);
            addToSmileMap("坏笑", C25727R.drawable.expression_149, true, true);
            addToSmileMap("期待", C25727R.drawable.expression_121, true, true);
            addToSmileMap("开心", C25727R.drawable.expression_141, true, true);
            addToSmileMap("笑哭", C25727R.drawable.expression_099, true, true);
            addToSmileMap("憨笑", C25727R.drawable.expression_124, true, true);
            addToSmileMap("老干部的微笑", C25727R.drawable.expression_124, true, false);
            addToSmileMap("呲牙", C25727R.drawable.expression_150, true, true);
            addToSmileMap("大笑", C25727R.drawable.expression_125, true, true);
            addToSmileMap("吃瓜", C25727R.drawable.expression_136, true, true);
            addToSmileMap("发呆", C25727R.drawable.expression_004, true, true);
            addToSmileMap("困", C25727R.drawable.expression_026, true, true);
            addToSmileMap("哈欠", C25727R.drawable.expression_048, true, true);
            addToSmileMap("晕", C25727R.drawable.expression_035, true, true);
            addToSmileMap("思考", C25727R.drawable.expression_147, true, true);
            addToSmileMap("疑问", C25727R.drawable.expression_033, true, true);
            addToSmileMap("一脸问号", C25727R.drawable.expression_151, true, true);
            addToSmileMap("奋斗", C25727R.drawable.expression_031, true, true);
            addToSmileMap("得意", C25727R.drawable.expression_152, true, true);
            addToSmileMap("社会", C25727R.drawable.expression_123, true, true);
            addToSmileMap("666", C25727R.drawable.expression_153, true, true);
            addToSmileMap("打call", C25727R.drawable.expression_154, true, true);
            addToSmileMap("亲亲", C25727R.drawable.expression_155, true, true);
            addToSmileMap("送心", C25727R.drawable.expression_156, true, true);
            addToSmileMap(C37876b.f139903c, C25727R.drawable.expression_145, true, true);
            addToSmileMap("收到", C25727R.drawable.expression_128, true, true);
            addToSmileMap("完成", C25727R.drawable.expression_129, true, true);
            addToSmileMap("皱眉", C25727R.drawable.expression_095, true, true);
            addToSmileMap("冷汗", C25727R.drawable.expression_018, true, true);
            addToSmileMap("撇嘴", C25727R.drawable.expression_002, true, true);
            addToSmileMap("傲慢", C25727R.drawable.expression_157, true, true);
            addToSmileMap("擦汗", C25727R.drawable.expression_041, true, true);
            addToSmileMap("叹气", C25727R.drawable.expression_127, true, true);
            addToSmileMap("委屈", C25727R.drawable.expression_137, true, true);
            addToSmileMap("快哭了", C25727R.drawable.expression_140, true, true);
            addToSmileMap("可怜", C25727R.drawable.expression_158, true, true);
            addToSmileMap("摸头", C25727R.drawable.expression_126, true, true);
            addToSmileMap("捂脸", C25727R.drawable.expression_092, true, true);
            addToSmileMap("捂嘴哭", C25727R.drawable.expression_138, true, true);
            addToSmileMap("泪奔", C25727R.drawable.expression_111, true, true);
            addToSmileMap("流泪", C25727R.drawable.expression_006, true, true);
            addToSmileMap("鄙视", C25727R.drawable.expression_049, true, true);
            addToSmileMap("敲打", C25727R.drawable.expression_146, true, true);
            addToSmileMap("折磨", C25727R.drawable.expression_036, true, true);
            addToSmileMap("大骂", C25727R.drawable.expression_159, true, true);
            addToSmileMap("吐血", C25727R.drawable.expression_148, true, true);
            addToSmileMap("doge", C25727R.drawable.expression_110, true, true);
            addToSmileMap("嘘...", C25727R.drawable.expression_160, true, true);
            addToSmileMap("闭嘴", C25727R.drawable.expression_142, true, true);
            addToSmileMap("沧桑", C25727R.drawable.expression_143, true, true);
            addToSmileMap("黑线", C25727R.drawable.expression_139, true, true);
            addToSmileMap("吓", C25727R.drawable.expression_054, true, true);
            addToSmileMap("爱心", C25727R.drawable.expression_067, true, true);
            addToSmileMap("玫瑰", C25727R.drawable.expression_064, true, true);
            addToSmileMap("太阳", C25727R.drawable.expression_161, true, true);
            addToSmileMap("强", C25727R.drawable.expression_080, true, true);
            addToSmileMap("OK", C25727R.drawable.expression_090, true, true);
            addToSmileMap("抱拳", C25727R.drawable.expression_084, true, true);
            addToSmileMap("握手", C25727R.drawable.expression_082, true, true);
            addToSmileMap("比心", C25727R.drawable.expression_130, true, true);
            addToSmileMap("鼓掌", C25727R.drawable.expression_043, true, true);
            addToSmileMap("拥抱", C25727R.drawable.expression_079, true, true);
            addToSmileMap("跪了", C25727R.drawable.expression_162, true, true);
            addToSmileMap("哭泣的狗子", C25727R.drawable.expression_163, true, true);
            addToSmileMap("牛", C25727R.drawable.expression_131, true, true);
            addToSmileMap("+1", C25727R.drawable.expression_132, true, true);
            addToSmileMap("Yes", C25727R.drawable.expression_133, true, true);
            addToSmileMap("NO", C25727R.drawable.expression_089, true, true);
            addToSmileMap("勾号", C25727R.drawable.expression_134, true, true);
            addToSmileMap("叉号", C25727R.drawable.expression_135, true, true);
            addToSmileMap("咖啡", C25727R.drawable.expression_164, true, true);
            addToSmileMap("色", C25727R.drawable.expression_003, true, false);
            addToSmileMap("睡觉", C25727R.drawable.expression_009, true, false);
            addToSmileMap("大哭", C25727R.drawable.expression_010, true, false);
            addToSmileMap("尴尬", C25727R.drawable.expression_011, true, false);
            addToSmileMap("发怒", C25727R.drawable.expression_012, true, false);
            addToSmileMap("惊讶", C25727R.drawable.expression_015, true, false);
            addToSmileMap("难过", C25727R.drawable.expression_016, true, false);
            addToSmileMap("酷", C25727R.drawable.expression_017, true, false);
            addToSmileMap("抓狂", C25727R.drawable.expression_019, true, false);
            addToSmileMap("吐", C25727R.drawable.expression_020, true, false);
            addToSmileMap("可爱", C25727R.drawable.expression_022, true, false);
            addToSmileMap("白眼", C25727R.drawable.expression_023, true, false);
            addToSmileMap("饥饿", C25727R.drawable.expression_025, true, false);
            addToSmileMap("惊恐", C25727R.drawable.expression_027, true, false);
            addToSmileMap("流汗", C25727R.drawable.expression_028, true, false);
            addToSmileMap("大兵", C25727R.drawable.expression_030, true, false);
            addToSmileMap("咒骂", C25727R.drawable.expression_032, true, false);
            addToSmileMap("衰", C25727R.drawable.expression_037, true, false);
            addToSmileMap("骷髅", C25727R.drawable.expression_038, true, false);
            addToSmileMap("再见", C25727R.drawable.expression_040, true, false);
            addToSmileMap("抠鼻", C25727R.drawable.expression_042, true, false);
            addToSmileMap("糗大了", C25727R.drawable.expression_044, true, false);
            addToSmileMap("左哼哼", C25727R.drawable.expression_046, true, false);
            addToSmileMap("右哼哼", C25727R.drawable.expression_047, true, false);
            addToSmileMap("阴险", C25727R.drawable.expression_052, true, false);
            addToSmileMap("无奈", C25727R.drawable.expression_112, true, false);
            addToSmileMap("托腮", C25727R.drawable.expression_113, true, false);
            addToSmileMap("惊喜", C25727R.drawable.expression_114, true, false);
            addToSmileMap("骚扰", C25727R.drawable.expression_115, true, false);
            addToSmileMap("我最美", C25727R.drawable.expression_116, true, false);
            addToSmileMap("卖萌", C25727R.drawable.expression_117, true, false);
            addToSmileMap("喷血", C25727R.drawable.expression_118, true, false);
            addToSmileMap("红包", C25727R.drawable.expression_119, true, false);
            addToSmileMap("嘿哈", C25727R.drawable.expression_091, true, false);
            addToSmileMap("机智", C25727R.drawable.expression_094, true, false);
            addToSmileMap("耶", C25727R.drawable.expression_096, true, false);
            addToSmileMap("菜刀", C25727R.drawable.expression_056, true, false);
            addToSmileMap("西瓜", C25727R.drawable.expression_057, true, false);
            addToSmileMap("啤酒", C25727R.drawable.expression_058, true, false);
            addToSmileMap("篮球", C25727R.drawable.expression_059, true, false);
            addToSmileMap("乒乓", C25727R.drawable.expression_060, true, false);
            addToSmileMap("饭", C25727R.drawable.expression_062, true, false);
            addToSmileMap("猪头", C25727R.drawable.expression_063, true, false);
            addToSmileMap("凋谢", C25727R.drawable.expression_065, true, false);
            addToSmileMap("示爱", C25727R.drawable.expression_066, true, false);
            addToSmileMap("心碎", C25727R.drawable.expression_068, true, false);
            addToSmileMap("蛋糕", C25727R.drawable.expression_069, true, false);
            addToSmileMap("闪电", C25727R.drawable.expression_070, true, false);
            addToSmileMap("炸弹", C25727R.drawable.expression_071, true, false);
            addToSmileMap("刀", C25727R.drawable.expression_072, true, false);
            addToSmileMap("足球", C25727R.drawable.expression_073, true, false);
            addToSmileMap("瓢虫", C25727R.drawable.expression_074, true, false);
            addToSmileMap("便便", C25727R.drawable.expression_075, true, false);
            addToSmileMap("月亮", C25727R.drawable.expression_076, true, false);
            addToSmileMap("礼物", C25727R.drawable.expression_078, true, false);
            addToSmileMap("弱", C25727R.drawable.expression_081, true, false);
            addToSmileMap("胜利", C25727R.drawable.expression_083, true, false);
            addToSmileMap("勾引", C25727R.drawable.expression_085, true, false);
            addToSmileMap("拳头", C25727R.drawable.expression_086, true, false);
            addToSmileMap("差劲", C25727R.drawable.expression_087, true, false);
            addToSmileMap("爱你", C25727R.drawable.expression_088, true, false);
            addToSmileMap("生病", C25727R.drawable.expression_098, true, false);
            addToSmileMap("吐舌头", C25727R.drawable.expression_100, true, false);
            addToSmileMap("无辜", C25727R.drawable.expression_101, true, false);
            addToSmileMap("惊吓", C25727R.drawable.expression_102, true, false);
            addToSmileMap("伤心", C25727R.drawable.expression_103, true, false);
            addToSmileMap("斜眼", C25727R.drawable.expression_104, true, false);
            addToSmileMap("开心鬼", C25727R.drawable.expression_105, true, false);
            addToSmileMap("祈祷", C25727R.drawable.expression_106, true, false);
            addToSmileMap("力量", C25727R.drawable.expression_107, true, false);
            addToSmileMap("喝彩", C25727R.drawable.expression_108, true, false);
            addToSmileMap("钱", C25727R.drawable.expression_109, true, false);
        }
    }

    static {
        initSmileCache();
    }

    private static void addSmiles(Context context, Spannable spannable, int imageSize) {
        Matcher matcher = patternSmile.matcher(spannable);
        while (matcher.find()) {
            String strGroup = matcher.group();
            Iterator<Map.Entry<String, C10002a>> it = mapAllSmile.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry<String, C10002a> next = it.next();
                    if (strGroup.equals(next.getKey())) {
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        ImageSpan[] imageSpanArr = (ImageSpan[]) spannable.getSpans(iStart, iEnd, ImageSpan.class);
                        int length = imageSpanArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                spannable.setSpan(getImageSpanBySize(context, next.getValue(), imageSize), iStart, iEnd, 33);
                                break;
                            }
                            ImageSpan imageSpan = imageSpanArr[i11];
                            if (spannable.getSpanStart(imageSpan) < iStart || spannable.getSpanEnd(imageSpan) > iEnd) {
                                break;
                            }
                            spannable.removeSpan(imageSpan);
                            i11++;
                        }
                    }
                }
            }
        }
    }

    public static boolean endIsSmile(CharSequence text) throws SecurityException {
        try {
            for (Field field : SmileUtils.class.getFields()) {
                if (field.getName().startsWith("ee_")) {
                    if (text.toString().endsWith((String) field.get(null))) {
                        return true;
                    }
                }
            }
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        }
        return false;
    }

    public static C10002a getDelSmileData() throws Resources.NotFoundException {
        if (delSmileData == null) {
            C10002a c10002a = new C10002a();
            c10002a.f33455a = "[del]";
            c10002a.f33458d = Pattern.compile(Pattern.quote("[del]"));
            c10002a.f33456b = C25727R.drawable.delete_expression;
            String resourceEntryName = C6759c.m24570a().getResources().getResourceEntryName(c10002a.f33456b);
            c10002a.f33457c = getDrawableId(C6759c.m24570a(), resourceEntryName + "_gif");
            delSmileData = c10002a;
        }
        return delSmileData;
    }

    private static C10005b getImageSpanBySize(Context context, C10002a smileData, int imageSize) {
        if (imageSize <= 0) {
            return new C10005b(context, smileData.f33456b);
        }
        Bitmap bitmap = smileData.f33459e.get(Integer.valueOf(imageSize));
        if (bitmap == null) {
            Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), smileData.f33456b);
            int iM23592a = (int) C6514d.m23592a(context, imageSize);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, iM23592a, iM23592a, true);
            bitmapDecodeResource.recycle();
            smileData.f33459e.put(Integer.valueOf(imageSize), bitmapCreateScaledBitmap);
            bitmap = bitmapCreateScaledBitmap;
        }
        return new C10005b(context, bitmap);
    }

    public static Spannable getSmiledText(Context context, CharSequence text, boolean littleImage) {
        return getSmiledText(context, text, littleImage ? 2 : 1);
    }

    private static void addPattern(Map<String, Integer> map, String smile, int resource) {
        map.put(smile, Integer.valueOf(resource));
    }

    public static final int getDrawableId(Context context, String name) {
        return context.getResources().getIdentifier(name, "drawable", context.getPackageName());
    }

    public static Spannable getSmiledText(Context context, CharSequence text, int imageSizeType) {
        return getSmiledTextByIconSize(context, text, imageSizeType == 1 ? 25 : imageSizeType == 2 ? 14 : 0);
    }

    private static void addToSmileMap(String name, int resId, int gifResId, boolean toAllMap, boolean toPanelList) {
        C10002a c10002a = new C10002a();
        String str = "[" + name + "]";
        c10002a.f33455a = str;
        c10002a.f33458d = Pattern.compile(Pattern.quote(str));
        c10002a.f33456b = resId;
        c10002a.f33457c = gifResId;
        if (toAllMap) {
            mapAllSmile.put(str, c10002a);
        }
        if (toPanelList) {
            listPanelSmile.add(c10002a);
        }
    }

    public static Spannable getSmiledText(Context context, C10002a smileData) {
        return getSmiledTextByIconSize(context, smileData, 0);
    }

    public static Spannable getSmiledTextByIconSize(Context context, C10002a smileData, int iconSize) {
        Spannable spannableNewSpannable = spannableFactory.newSpannable(smileData.f33455a);
        spannableNewSpannable.setSpan(getImageSpanBySize(context, smileData, iconSize), 0, smileData.f33455a.length(), 33);
        return spannableNewSpannable;
    }
}
