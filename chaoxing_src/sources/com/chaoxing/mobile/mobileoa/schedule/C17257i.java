package com.chaoxing.mobile.mobileoa.schedule;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17257i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.i$a */
    public class a implements Comparator<ScheduleInfo> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ScheduleInfo info1, ScheduleInfo info2) {
            if (info1.getHappentime() == 0) {
                return 1;
            }
            if (info2.getHappentime() == 0 || info1.getHappentime() < info2.getHappentime()) {
                return -1;
            }
            if (info1.getHappentime() > info2.getHappentime()) {
                return 1;
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static List<ScheduleInfo> m66847a(List<ScheduleInfo> infos) {
        Collections.sort(infos, new a());
        return infos;
    }
}
