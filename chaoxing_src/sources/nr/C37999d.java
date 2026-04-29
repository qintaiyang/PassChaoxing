package nr;

import android.content.Context;
import com.chaoxing.reminder.C23932R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nr.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37999d {
    /* renamed from: a */
    public static String m156513a(Long l11) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM月dd日");
        Date date = new Date(l11.longValue());
        String[] strArr = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i11 = calendar.get(7) - 1;
        if (i11 < 0) {
            i11 = 0;
        }
        return simpleDateFormat.format(date) + "   " + strArr[i11];
    }

    /* renamed from: b */
    public static String m156514b(Context context, Long l11) {
        if (0 == l11.longValue()) {
            return context.getResources().getString(C23932R.string.remind_never);
        }
        Long l12 = C37996a.f140407b;
        return l12.intValue() == l11.intValue() ? context.getResources().getString(C23932R.string.remind_everyday) : l12.intValue() * 7 == l11.intValue() ? context.getResources().getString(C23932R.string.remind_one_week) : l12.intValue() * 14 == l11.intValue() ? context.getResources().getString(C23932R.string.remind_two_weeks) : l12.intValue() * 30 == l11.intValue() ? context.getResources().getString(C23932R.string.remind_one_mounth) : l12.intValue() * 365 == l11.intValue() ? context.getResources().getString(C23932R.string.remind_one_year) : "";
    }
}
