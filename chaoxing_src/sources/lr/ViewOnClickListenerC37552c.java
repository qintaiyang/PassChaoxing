package lr;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.activity.AddRemindActivity;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import nr.C37996a;
import nr.C38002g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: lr.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC37552c implements View.OnClickListener {

    /* renamed from: a */
    public Activity f138511a;

    /* renamed from: b */
    public Dialog f138512b;

    /* renamed from: c */
    public RemindBean f138513c;

    /* renamed from: d */
    public TextView f138514d;

    /* renamed from: e */
    public TextView f138515e;

    /* renamed from: f */
    public TextView f138516f;

    /* renamed from: g */
    public TextView f138517g;

    /* renamed from: h */
    public TextView f138518h;

    /* renamed from: i */
    public TextView f138519i;

    public ViewOnClickListenerC37552c(Activity activity, RemindBean remindBean) {
        this.f138511a = activity;
        this.f138513c = remindBean;
        Dialog dialog = new Dialog(activity);
        this.f138512b = dialog;
        dialog.requestWindowFeature(1);
        this.f138512b.setContentView(C23932R.layout.dialog_reminder_delay);
        this.f138512b.setCanceledOnTouchOutside(false);
        this.f138514d = (TextView) this.f138512b.findViewById(C23932R.id.dialog_content);
        this.f138515e = (TextView) this.f138512b.findViewById(C23932R.id.delay_15);
        this.f138516f = (TextView) this.f138512b.findViewById(C23932R.id.delay_30);
        this.f138517g = (TextView) this.f138512b.findViewById(C23932R.id.delay_60);
        this.f138518h = (TextView) this.f138512b.findViewById(C23932R.id.delay_more);
        this.f138519i = (TextView) this.f138512b.findViewById(C23932R.id.delay_cancle);
        this.f138514d.setText(remindBean.getRemindContent());
        this.f138515e.setOnClickListener(this);
        this.f138516f.setOnClickListener(this);
        this.f138517g.setOnClickListener(this);
        this.f138518h.setOnClickListener(this);
        this.f138519i.setOnClickListener(this);
        this.f138512b.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Long lValueOf;
        NBSActionInstrumentation.onClickEventEnter(view);
        C38002g c38002g = new C38002g(this.f138511a);
        int id2 = view.getId();
        if (id2 == C23932R.id.delay_15) {
            lValueOf = Long.valueOf(C37996a.f140408c.longValue() * 15);
        } else if (id2 == C23932R.id.delay_30) {
            lValueOf = Long.valueOf(C37996a.f140408c.longValue() * 30);
        } else if (id2 == C23932R.id.delay_60) {
            lValueOf = Long.valueOf(C37996a.f140408c.longValue() * 60);
        } else {
            if (id2 == C23932R.id.delay_more) {
                c38002g.m156522f(this.f138513c, 1);
                Intent intent = new Intent(this.f138511a, (Class<?>) AddRemindActivity.class);
                Bundle bundle = new Bundle();
                bundle.putParcelable("remind", this.f138513c);
                intent.putExtras(bundle);
                intent.putExtra("fromFlag", 2);
                this.f138511a.startActivity(intent);
                this.f138511a.finish();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (id2 == C23932R.id.delay_cancle) {
                if (this.f138513c.getRemindTime().longValue() > 0) {
                    RemindBean remindBean = this.f138513c;
                    remindBean.happenTime = Long.valueOf(remindBean.happenTime.longValue() + this.f138513c.getRemindTime().longValue());
                    c38002g.m156531o(this.f138513c);
                } else {
                    c38002g.m156522f(this.f138513c, 1);
                }
                this.f138511a.finish();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            lValueOf = 0L;
        }
        if (this.f138513c.getRemindTime().longValue() > 0) {
            c38002g.m156529m(new RemindBean(0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.f138513c.getHappenTime().longValue() + lValueOf.longValue()), 0L, this.f138513c.getRemindContent(), 0));
            RemindBean remindBean2 = this.f138513c;
            remindBean2.happenTime = Long.valueOf(remindBean2.happenTime.longValue() + this.f138513c.getRemindTime().longValue());
            c38002g.m156531o(this.f138513c);
        } else {
            RemindBean remindBean3 = this.f138513c;
            remindBean3.happenTime = Long.valueOf(remindBean3.happenTime.longValue() + lValueOf.longValue());
            c38002g.m156531o(this.f138513c);
        }
        this.f138512b.dismiss();
        this.f138511a.finish();
        NBSActionInstrumentation.onClickEventExit();
    }
}
