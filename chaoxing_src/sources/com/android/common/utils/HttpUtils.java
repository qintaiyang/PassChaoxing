package com.android.common.utils;

import com.alibaba.fastjson2.util.C4281z;
import com.fanzhou.util.C26104j;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpUtils {
    public static String getCourseEncode() {
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C4281z.f8982g));
        return C26104j.m106658d("fanyaapiaccess" + simpleDateFormat.format(date));
    }

    public static String getEncode() {
        Date time = Calendar.getInstance().getTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C4281z.f8982g));
        return C26104j.m106658d("TongJiYiJianDaoChu" + simpleDateFormat.format(time) + "TongJiYiJianDaoChu");
    }
}
