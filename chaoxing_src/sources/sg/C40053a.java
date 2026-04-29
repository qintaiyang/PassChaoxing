package sg;

import android.content.Context;
import com.chaoxing.mobile.courseschedule.bean.ScheduleInfo;
import com.chaoxing.mobile.courseschedule.bean.WeekInfo;
import com.chaoxing.mobile.courseschedule.datarepository.ScheduleDataBase;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: sg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40053a {

    /* renamed from: b */
    public static C40053a f145993b;

    /* renamed from: a */
    public ScheduleDataBase f145994a;

    /* renamed from: d */
    public static C40053a m162789d(Context context) {
        if (f145993b == null) {
            synchronized (C40053a.class) {
                try {
                    if (f145993b == null) {
                        f145993b = new C40053a(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f145993b;
    }

    /* renamed from: a */
    public void m162790a(ScheduleInfo scheduleInfo) {
        this.f145994a.mo46312i().mo160517b(scheduleInfo);
    }

    /* renamed from: b */
    public void m162791b(List<WeekInfo> weekInfos) {
        this.f145994a.mo46313j().mo160523a(weekInfos);
    }

    /* renamed from: c */
    public List<WeekInfo> m162792c(String puid) {
        return this.f145994a.mo46313j().mo160526d(puid);
    }

    /* renamed from: e */
    public ScheduleInfo m162793e(String puid) {
        return this.f145994a.mo46312i().mo160519d(puid);
    }

    /* renamed from: f */
    public WeekInfo m162794f(String puid, String week) {
        return this.f145994a.mo46313j().mo160527e(puid, week);
    }

    public C40053a(Context context) {
        this.f145994a = ScheduleDataBase.m46311h(context);
    }
}
