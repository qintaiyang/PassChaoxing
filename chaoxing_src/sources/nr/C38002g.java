package nr;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.receiver.AlarmReceive;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nr.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38002g {

    /* renamed from: a */
    public Context f140412a;

    /* renamed from: b */
    public C38003h f140413b;

    /* renamed from: a */
    public void m156517a() {
        m156519c(this.f140413b.m156541j());
    }

    /* renamed from: b */
    public void m156518b(RemindBean remindBean) {
        ((AlarmManager) this.f140412a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(this.f140412a, remindBean.getId(), new Intent(this.f140412a, (Class<?>) AlarmReceive.class), 0));
    }

    /* renamed from: d */
    public void m156520d(RemindBean remindBean) {
        if (this.f140413b.m156532a(remindBean.getId()) != -1) {
            m156518b(remindBean);
        } else {
            C6518a.m23606k(this.f140412a, "删除失败").m23623s();
        }
    }

    /* renamed from: f */
    public void m156522f(RemindBean remindBean, int i11) {
        this.f140413b.m156547p(remindBean.getId(), i11);
        m156518b(remindBean);
    }

    /* renamed from: g */
    public void m156523g(String str) {
        m156524h(this.f140413b.m156534c(str, 0));
    }

    /* renamed from: j */
    public void m156526j(int i11, int i12) {
        this.f140413b.m156546o(i11, i12);
    }

    /* renamed from: k */
    public void m156527k(int i11, int i12) {
        this.f140413b.m156547p(i11, i12);
    }

    /* renamed from: l */
    public void m156528l(int i11, int i12) {
        this.f140413b.m156548q(i11, i12);
    }

    /* renamed from: m */
    public RemindBean m156529m(RemindBean remindBean) {
        int iM156542k = this.f140413b.m156542k(remindBean);
        remindBean.setId(iM156542k);
        if (iM156542k != -1 && remindBean.getNeedNoti() == 1) {
            m156525i(remindBean);
        }
        return remindBean;
    }

    /* renamed from: o */
    public void m156531o(RemindBean remindBean) {
        if (this.f140413b.m156549r(remindBean) == -1) {
            C6518a.m23606k(this.f140412a, "修改失败").m23623s();
        } else if (remindBean.getNeedNoti() == 1) {
            m156525i(remindBean);
        }
    }

    public C38002g(Context context) {
        this.f140412a = context;
        this.f140413b = new C38003h(context);
    }

    /* renamed from: c */
    public void m156519c(List<RemindBean> list) {
        Iterator<RemindBean> it = list.iterator();
        while (it.hasNext()) {
            m156518b(it.next());
        }
    }

    /* renamed from: e */
    public void m156521e(List<RemindBean> list) {
        Iterator<RemindBean> it = list.iterator();
        while (it.hasNext()) {
            m156520d(it.next());
        }
    }

    /* renamed from: h */
    public void m156524h(List<RemindBean> list) {
        for (RemindBean remindBean : list) {
            if (remindBean.getRemindTime().longValue() > 0 && remindBean.getHappenTime().longValue() < System.currentTimeMillis()) {
                remindBean.setHappenTime(Long.valueOf(remindBean.getHappenTime().longValue() + remindBean.getRemindTime().longValue()));
                m156531o(remindBean);
            } else if (remindBean.getRemindTime().longValue() <= 0 && remindBean.getHappenTime().longValue() > System.currentTimeMillis()) {
                m156531o(remindBean);
            } else if (remindBean.getRemindTime().longValue() > 0 && remindBean.getHappenTime().longValue() > System.currentTimeMillis()) {
                m156531o(remindBean);
            }
        }
    }

    /* renamed from: i */
    public void m156525i(RemindBean remindBean) {
        if (remindBean.getHappenTime().longValue() > System.currentTimeMillis()) {
            AlarmManager alarmManager = (AlarmManager) this.f140412a.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent(this.f140412a, (Class<?>) AlarmReceive.class);
            intent.setFlags(32);
            intent.putExtra("remindId", remindBean.getId());
            alarmManager.setExact(0, remindBean.getHappenTime().longValue(), PendingIntent.getBroadcast(this.f140412a, remindBean.getId(), intent, 0));
        }
    }

    /* renamed from: n */
    public void m156530n(List<RemindBean> list) {
        Iterator<RemindBean> it = list.iterator();
        while (it.hasNext()) {
            m156529m(it.next());
        }
    }
}
