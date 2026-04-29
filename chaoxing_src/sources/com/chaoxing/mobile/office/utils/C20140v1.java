package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.res.Resources;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20140v1 {
    /* renamed from: g */
    public static int m79471g(String minute, List<String> minuteList) {
        for (int i11 = 0; i11 < minuteList.size(); i11++) {
            if (C26117w.m106852d(minuteList.get(i11), minute)) {
                return i11;
            }
        }
        return 0;
    }

    /* renamed from: l */
    public static String m79476l(Context context, boolean isAutoPunchCard, boolean start) throws Resources.NotFoundException {
        if (isAutoPunchCard) {
            if (start) {
                return m79475k(context).get(0);
            }
            return m79473i(context).get(r1.size() - 1);
        }
        if (start) {
            return m79469e(context).get(0);
        }
        return m79467c(context).get(r1.size() - 1);
    }

    @Deprecated
    /* renamed from: a */
    public static int[] m79465a(Context context, int[] currentHourMin, int position, boolean isAutoPunchCard, boolean isStart, boolean add) {
        new ArrayList();
        List<String> listM79475k = isAutoPunchCard ? isStart ? m79475k(context) : m79473i(context) : isStart ? m79469e(context) : m79467c(context);
        return C20143w1.m79504u(currentHourMin, (position < 0 || position > listM79475k.size() + (-1)) ? 0 : Integer.parseInt(listM79475k.get(position)), add);
    }

    /* renamed from: b */
    public static List<String> m79466b(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.off_work_after_time1);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static List<String> m79467c(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.off_work_after_minutes1);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: d */
    public static List<String> m79468d(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.off_work_after_time);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: e */
    public static List<String> m79469e(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.off_work_after_minutes);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static String m79470f(int position, List<String> timeList) {
        if (position < 0 || position > timeList.size() - 1) {
            return null;
        }
        return timeList.get(position);
    }

    /* renamed from: h */
    public static List<String> m79472h(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.work_after_time);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: i */
    public static List<String> m79473i(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.work_after_minutes);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: j */
    public static List<String> m79474j(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.work_before_time);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }

    /* renamed from: k */
    public static List<String> m79475k(Context context) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(C8207R.array.work_before_minutes);
        if (stringArray.length > 0) {
            arrayList.addAll(Arrays.asList(stringArray));
        }
        return arrayList;
    }
}
