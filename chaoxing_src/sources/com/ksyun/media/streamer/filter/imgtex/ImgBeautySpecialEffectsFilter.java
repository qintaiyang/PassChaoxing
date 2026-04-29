package com.ksyun.media.streamer.filter.imgtex;

import android.content.Context;
import com.ksyun.media.streamer.logstats.StatsLogReport;
import com.ksyun.media.streamer.util.gles.GLRender;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ImgBeautySpecialEffectsFilter extends ImgBeautyLookUpFilter {
    public static final int KSY_SPECIAL_EFFECT_AMATORKA = 14;
    public static final int KSY_SPECIAL_EFFECT_BEAUTY = 2;
    public static final int KSY_SPECIAL_EFFECT_BLUE = 5;
    public static final int KSY_SPECIAL_EFFECT_ELEGANCE = 15;
    public static final int KSY_SPECIAL_EFFECT_FRESHY = 1;
    public static final int KSY_SPECIAL_EFFECT_KTV = 17;
    public static final int KSY_SPECIAL_EFFECT_LIGHTING = 16;
    public static final int KSY_SPECIAL_EFFECT_NATURE = 13;
    public static final int KSY_SPECIAL_EFFECT_NOSTALGIA = 6;
    public static final int KSY_SPECIAL_EFFECT_RUDDY = 11;
    public static final int KSY_SPECIAL_EFFECT_RUDDY_NIGHT = 9;
    public static final int KSY_SPECIAL_EFFECT_SAKURA = 7;
    public static final int KSY_SPECIAL_EFFECT_SAKURA_NIGHT = 8;
    public static final int KSY_SPECIAL_EFFECT_SEPIA = 4;
    public static final int KSY_SPECIAL_EFFECT_SUNSHINE_NIGHT = 10;
    public static final int KSY_SPECIAL_EFFECT_SUSHINE = 12;
    public static final int KSY_SPECIAL_EFFECT_SWEETY = 3;

    /* renamed from: a */
    private static final String f107677a = "assets://KSYResource/";

    /* renamed from: b */
    private int f107678b;

    /* renamed from: c */
    private String f107679c;

    /* renamed from: d */
    private boolean f107680d;

    public ImgBeautySpecialEffectsFilter(GLRender gLRender, Context context, int i11) throws Throwable {
        super(gLRender, context);
        this.f107678b = 0;
        this.f107679c = null;
        this.f107680d = false;
        setSpecialEffect(i11);
    }

    /* renamed from: a */
    private void m114253a(String str) throws Throwable {
        setLookupBitmap("assets://KSYResource/" + str);
    }

    /* renamed from: a */
    private String m114252a(int i11) {
        String str;
        switch (i11) {
            case 1:
                str = "1_freshy";
                break;
            case 2:
                str = "2_beauty";
                break;
            case 3:
                str = "3_sweety";
                break;
            case 4:
                str = "4_sepia";
                break;
            case 5:
                str = "5_blue";
                break;
            case 6:
                str = "6_nostalgia";
                break;
            case 7:
                str = "7_sakura";
                break;
            case 8:
                str = "8_sakura_night";
                break;
            case 9:
                str = "9_ruddy_night";
                break;
            case 10:
                str = "10_sunshine_night";
                break;
            case 11:
                str = "11_ruddy";
                break;
            case 12:
                str = "12_sunshine";
                break;
            case 13:
                str = "13_nature";
                break;
            case 14:
                str = "14_amatorka";
                break;
            case 15:
                str = "15_elegance_1";
                break;
            case 16:
                str = "16_lighting";
                break;
            case 17:
                str = "17_ktv";
                break;
            default:
                str = null;
                break;
        }
        this.f107679c = str;
        return "assets://KSYResource/" + str + ".png";
    }

    public String getSpecialName() {
        return this.f107679c;
    }

    public void setSpecialEffect(int i11) throws Throwable {
        if (this.f107678b != i11) {
            this.f107678b = i11;
            setLookupBitmap(m114252a(i11));
            if (this.f107680d) {
                StatsLogReport.getInstance().updateBeautyType(getClass().getSimpleName(), this.f107679c);
            }
        }
    }

    public void setTakeEffect(boolean z11) {
        this.f107680d = z11;
    }

    @Override // com.ksyun.media.streamer.filter.imgtex.ImgBeautyLookUpFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilter, com.ksyun.media.streamer.filter.imgtex.ImgTexFilterBase
    public void onRelease() {
        super.onRelease();
        this.f107680d = false;
        this.f107678b = 0;
        this.f107679c = null;
    }

    public ImgBeautySpecialEffectsFilter(GLRender gLRender, Context context, String str) throws Throwable {
        super(gLRender, context);
        this.f107678b = 0;
        this.f107679c = null;
        this.f107680d = false;
        m114253a(str);
    }
}
