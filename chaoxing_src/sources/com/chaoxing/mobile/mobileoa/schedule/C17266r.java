package com.chaoxing.mobile.mobileoa.schedule;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.AlarmManagerCompat;
import androidx.core.app.NotificationCompat;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17266r {

    /* renamed from: a */
    public Context f61791a;

    /* renamed from: b */
    public C17255g f61792b;

    /* renamed from: e */
    public static C17266r m66897e(Context context) {
        return new C17266r(context);
    }

    /* renamed from: a */
    public void m66898a() throws Throwable {
        List<ScheduleInfo> listM66842x = this.f61792b.m66842x(0, "happentime");
        if (listM66842x != null || listM66842x.size() > 0) {
            Iterator<ScheduleInfo> it = listM66842x.iterator();
            while (it.hasNext()) {
                m66899b(it.next());
            }
        }
    }

    /* renamed from: b */
    public void m66899b(ScheduleInfo info) {
        try {
            ((AlarmManager) this.f61791a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(this.f61791a, info.getCid(), new Intent(this.f61791a, (Class<?>) ScheduleAlarmReceivr.class), 0));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m66902f(String account) throws Throwable {
        List<ScheduleInfo> listM66843y = this.f61792b.m66843y(0, "happentime", account);
        if (listM66843y != null || listM66843y.size() > 0) {
            for (ScheduleInfo scheduleInfo : listM66843y) {
                if (scheduleInfo.getRemindState() == 1 && scheduleInfo.getRemindtime() > System.currentTimeMillis()) {
                    m66903g(scheduleInfo);
                }
            }
        }
    }

    /* renamed from: h */
    public ScheduleInfo m66904h(Context context, ScheduleInfo info) {
        int iM66801K = this.f61792b.m66801K(info);
        info.setCid(iM66801K);
        if (iM66801K != -1 && info.getRemindState() == 1 && info.getRemindtime() != 0) {
            m66903g(info);
        }
        if (iM66801K != -1 && C33960f.m137136l(context) && info.getSid() == 0) {
            C17265q.m66890b(context, info);
        }
        return info;
    }

    /* renamed from: i */
    public void m66905i(ScheduleInfo info) {
        int iM66820b0 = this.f61792b.m66820b0(info);
        if (this.f61792b.m66840v(info.getCid()) == 0) {
            this.f61792b.m66818a0(info.getCid(), 2);
            if (C33960f.m137136l(this.f61791a)) {
                C17265q.m66896h(this.f61791a, info);
            }
        }
        if (iM66820b0 != -1) {
            if (info.getRemindState() == 1 && info.getDonestate() == 0) {
                m66903g(info);
            } else {
                m66899b(info);
            }
        }
    }

    /* renamed from: j */
    public void m66906j(ScheduleInfo info) {
        if (this.f61792b.m66820b0(info) != -1) {
            if (info.getRemindState() == 1 && info.getDonestate() == 0) {
                m66903g(info);
            } else {
                m66899b(info);
            }
        }
    }

    public C17266r(Context context) {
        this.f61791a = context;
        this.f61792b = C17255g.m66790i(context);
    }

    /* renamed from: c */
    public void m66900c(Context context, ScheduleInfo info) {
        m66899b(info);
        int iM66840v = this.f61792b.m66840v(info.getCid());
        ScheduleInfo scheduleInfoM66834p = this.f61792b.m66834p(info.getCid());
        if (scheduleInfoM66834p != null && scheduleInfoM66834p.getSid() == 0 && iM66840v == 1) {
            this.f61792b.m66824e(scheduleInfoM66834p.getCid());
            return;
        }
        if (scheduleInfoM66834p != null && scheduleInfoM66834p.getSid() != 0) {
            this.f61792b.m66818a0(scheduleInfoM66834p.getCid(), 3);
            if (C33960f.m137136l(context)) {
                C17265q.m66892d(context, scheduleInfoM66834p);
            }
        }
    }

    /* renamed from: d */
    public void m66901d(ScheduleInfo info) {
        m66899b(info);
        this.f61792b.m66825f(info.getSid());
    }

    /* renamed from: g */
    public void m66903g(ScheduleInfo info) {
        try {
            if (info.getRemindtime() > System.currentTimeMillis()) {
                AlarmManager alarmManager = (AlarmManager) this.f61791a.getSystemService(NotificationCompat.CATEGORY_ALARM);
                Intent intent = new Intent(this.f61791a, (Class<?>) ScheduleAlarmReceivr.class);
                intent.setFlags(32);
                intent.putExtra("scheduleRemindId", info.getCid());
                PendingIntent broadcast = PendingIntent.getBroadcast(this.f61791a, info.getCid(), intent, 0);
                AlarmManagerCompat.setAlarmClock(alarmManager, info.getRemindtime(), broadcast, broadcast);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
