package lr;

import android.app.Activity;
import android.app.Dialog;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.TextView;
import com.android.common.utils.DateUtils;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.C23932R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import nr.C38002g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: lr.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ViewOnClickListenerC37551b implements View.OnClickListener {

    /* renamed from: a */
    public Activity f138503a;

    /* renamed from: b */
    public Dialog f138504b;

    /* renamed from: c */
    public TextView f138505c;

    /* renamed from: d */
    public TextView f138506d;

    /* renamed from: e */
    public TextView f138507e;

    /* renamed from: f */
    public TextView f138508f;

    /* renamed from: g */
    public RemindBean f138509g;

    /* renamed from: h */
    public MediaPlayer f138510h;

    public ViewOnClickListenerC37551b(Activity activity, RemindBean remindBean) throws IllegalStateException {
        this.f138503a = activity;
        this.f138509g = remindBean;
        Dialog dialog = new Dialog(activity);
        this.f138504b = dialog;
        dialog.requestWindowFeature(1);
        this.f138504b.setContentView(C23932R.layout.activity_exit_dialog);
        this.f138504b.setCanceledOnTouchOutside(false);
        this.f138505c = (TextView) this.f138504b.findViewById(C23932R.id.dialog_remind_content);
        this.f138506d = (TextView) this.f138504b.findViewById(C23932R.id.dialog_remind_time);
        this.f138507e = (TextView) this.f138504b.findViewById(C23932R.id.flag_done_tv);
        this.f138508f = (TextView) this.f138504b.findViewById(C23932R.id.delay_tv);
        this.f138507e.setOnClickListener(this);
        this.f138508f.setOnClickListener(this);
        this.f138505c.setText(remindBean.getRemindContent());
        this.f138506d.setText(new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(remindBean.getHappenTime().longValue())));
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(activity, C23932R.raw.remindcall);
        this.f138510h = mediaPlayerCreate;
        mediaPlayerCreate.start();
        this.f138504b.show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IllegalStateException {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C23932R.id.flag_done_tv) {
            C38002g c38002g = new C38002g(this.f138503a);
            if (this.f138509g.getRemindTime().longValue() > 0) {
                RemindBean remindBean = this.f138509g;
                remindBean.happenTime = Long.valueOf(remindBean.happenTime.longValue() + this.f138509g.getRemindTime().longValue());
                c38002g.m156531o(this.f138509g);
            } else {
                c38002g.m156522f(this.f138509g, 1);
            }
            this.f138504b.dismiss();
            this.f138503a.finish();
        } else if (id2 == C23932R.id.delay_tv) {
            this.f138504b.dismiss();
            this.f138503a.finish();
        }
        this.f138510h.stop();
        NBSActionInstrumentation.onClickEventExit();
    }
}
