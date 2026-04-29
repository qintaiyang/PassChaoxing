package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C32039gi;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32217w;
import com.xiaomi.push.EnumC32046gp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.az */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32172az {

    /* renamed from: a */
    private static String f124092a;

    /* renamed from: a */
    private static SimpleDateFormat f124093a;

    /* renamed from: a */
    private static AtomicLong f124094a = new AtomicLong(0);

    /* renamed from: a */
    public static synchronized String m130922a() {
        String str;
        try {
            str = f124093a.format(Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.equals(f124092a, str)) {
                f124094a.set(0L);
                f124092a = str;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return str + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f124094a.incrementAndGet();
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f124093a = simpleDateFormat;
        f124092a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<C32062he> m130923a(List<C32040gj> list, String str, String str2, int i11) throws NumberFormatException {
        int length;
        if (list == null) {
            AbstractC31818b.m128241d("requests can not be null in TinyDataHelper.transToThriftObj().");
            return null;
        }
        if (list.size() == 0) {
            AbstractC31818b.m128241d("requests.length is 0 in TinyDataHelper.transToThriftObj().");
            return null;
        }
        ArrayList<C32062he> arrayList = new ArrayList<>();
        C32039gi c32039gi = new C32039gi();
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            C32040gj c32040gj = list.get(i13);
            if (c32040gj != null) {
                if (c32040gj.m129866a() == null || !c32040gj.m129866a().containsKey("item_size")) {
                    length = 0;
                } else {
                    String str3 = c32040gj.m129866a().get("item_size");
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            length = Integer.parseInt(str3);
                        } catch (Exception unused) {
                        }
                        if (c32040gj.m129866a().size() == 1) {
                            c32040gj.m129866a().remove("item_size");
                        } else {
                            c32040gj.m129863a((Map<String, String>) null);
                        }
                    } else {
                        length = 0;
                        if (c32040gj.m129866a().size() == 1) {
                        }
                    }
                }
                if (length <= 0) {
                    length = C32073hp.m130448a(c32040gj).length;
                }
                if (length > i11) {
                    AbstractC31818b.m128241d("TinyData is too big, ignore upload request item:" + c32040gj.m129882d());
                } else {
                    if (i12 + length > i11) {
                        arrayList.add(m130921a(str, str2, c32039gi));
                        c32039gi = new C32039gi();
                        i12 = 0;
                    }
                    c32039gi.m129856a(c32040gj);
                    i12 += length;
                }
            }
        }
        if (c32039gi.m129853a() != 0) {
            arrayList.add(m130921a(str, str2, c32039gi));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static C32062he m130921a(String str, String str2, C32039gi c32039gi) {
        return new C32062he("-1", false).m130203d(str).m130195b(str2).m130186a(C32217w.m131255a(C32073hp.m130448a(c32039gi))).m130199c(EnumC32046gp.UploadTinyData.f123192a);
    }

    /* renamed from: a */
    public static boolean m130925a(C32040gj c32040gj, boolean z11) {
        if (c32040gj == null) {
            AbstractC31818b.m128227a("item is null, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (!z11 && TextUtils.isEmpty(c32040gj.f122961a)) {
            AbstractC31818b.m128227a("item.channel is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (TextUtils.isEmpty(c32040gj.f122968d)) {
            AbstractC31818b.m128227a("item.category is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (TextUtils.isEmpty(c32040gj.f122967c)) {
            AbstractC31818b.m128227a("item.name is null or empty, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (!C31897bb.m128767a(c32040gj.f122968d)) {
            AbstractC31818b.m128227a("item.category can only contain ascii char, verfiy ClientUploadDataItem failed.");
            return true;
        }
        if (!C31897bb.m128767a(c32040gj.f122967c)) {
            AbstractC31818b.m128227a("item.name can only contain ascii char, verfiy ClientUploadDataItem failed.");
            return true;
        }
        String str = c32040gj.f122966b;
        if (str == null || str.length() <= 30720) {
            return false;
        }
        AbstractC31818b.m128227a("item.data is too large(" + c32040gj.f122966b.length() + "), max size for data is " + CreateSubjectActivity.f78502A + " , verfiy ClientUploadDataItem failed.");
        return true;
    }

    /* renamed from: a */
    public static void m130924a(Context context, String str, String str2, long j11, String str3) {
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d(str);
        c32040gj.m129877c(str2);
        c32040gj.m129861a(j11);
        c32040gj.m129873b(str3);
        c32040gj.m129862a("push_sdk_channel");
        c32040gj.m129889g(context.getPackageName());
        c32040gj.m129884e(context.getPackageName());
        c32040gj.m129864a(true);
        c32040gj.m129872b(System.currentTimeMillis());
        c32040gj.m129887f(m130922a());
        C32175ba.m130935a(context, c32040gj);
    }

    /* renamed from: a */
    public static boolean m130926a(String str) {
        return !C32106r.m130603b() || Constants.HYBRID_PACKAGE_NAME.equals(str);
    }
}
