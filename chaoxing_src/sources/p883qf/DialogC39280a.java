package p883qf;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.p219ui.CloudDownCenterActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DialogC39280a extends Dialog {

    /* renamed from: a */
    public Context f142771a;

    /* renamed from: b */
    public CloudDiskFile1 f142772b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: qf.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DialogC39280a.this.f142772b != null) {
                CloudDownCenterActivity.m40207g5(DialogC39280a.this.getContext(), DialogC39280a.this.f142772b.getResid(), new MirrorConfig(DialogC39280a.this.f142772b.getFid(), DialogC39280a.this.f142772b.getIsMirror(), DialogC39280a.this.f142772b.getMirrorConfig()));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public DialogC39280a(Context context) {
        super(context, C8207R.style.dialogTheme);
        this.f142771a = context;
        m159855c();
    }

    /* renamed from: b */
    public final void m159854b() {
        findViewById(C8207R.id.tv_tip2).setOnClickListener(new a());
    }

    /* renamed from: c */
    public final void m159855c() {
        super.setContentView(C8207R.layout.dialog_add_download);
        m159854b();
    }

    public DialogC39280a(Context context, CloudDiskFile1 cloudFile) {
        super(context, C8207R.style.dialogTheme);
        this.f142771a = context;
        this.f142772b = cloudFile;
        m159855c();
    }
}
