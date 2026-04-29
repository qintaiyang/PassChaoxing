package com.chaoxing.reserveseat.p265ui;

import com.android.common.utils.DateUtils;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.reserveseat.model.ReserveInfo;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reserveseat.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24017a {
    /* renamed from: b */
    public static String m97926b(long j11) {
        return new SimpleDateFormat(C17202j.f61501f).format(new Date()).toString().equals(new SimpleDateFormat(C17202j.f61501f).format(new Date(j11)).toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(j11)).toString() : new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j11)).toString();
    }

    /* renamed from: c */
    public static String m97927c(long j11, long j12) {
        if (new SimpleDateFormat(C37317b.f137893b).format(Long.valueOf(j11)).toString().equals(new SimpleDateFormat(C37317b.f137893b).format(new Date(j12)).toString())) {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j11)).toString() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(Long.valueOf(j12)).toString();
        }
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j11)).toString() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(j11)).toString();
    }

    /* renamed from: a */
    public static String m97925a(ReserveInfo reserveInfo) {
        String str = "";
        if (!C26117w.m106865q(reserveInfo.getCname())) {
            str = "" + reserveInfo.getCname();
        }
        if (!C26117w.m106865q(reserveInfo.getLname())) {
            str = str + reserveInfo.getLname();
        }
        if (!C26117w.m106865q(reserveInfo.getCname())) {
            return str + reserveInfo.getRname();
        }
        return str;
    }
}
