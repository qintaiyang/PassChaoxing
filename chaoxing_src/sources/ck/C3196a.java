package ck;

import android.content.Context;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.schedule.ScheduleInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ck.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3196a {
    /* renamed from: a */
    public static ScheduleInfo m5551a(Context context) {
        ScheduleInfo scheduleInfo = new ScheduleInfo();
        scheduleInfo.setFlag(1);
        scheduleInfo.setTitle(context.getResources().getString(C8207R.string.schedule_has_done));
        scheduleInfo.setDonestate(1);
        return scheduleInfo;
    }
}
