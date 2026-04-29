package com.coralline.sea01;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.bangcle.everisk.core.ActivityC5393c;
import com.bangcle.everisk.core.Type;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogInterfaceOnClickListenerC25295b implements DialogInterface.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ ActivityC5393c f96306a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ActivityC5393c activityC5393c = DialogInterfaceOnClickListenerC25295b.this.f96306a;
            activityC5393c.m17188a(activityC5393c.getApplicationContext());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public DialogInterfaceOnClickListenerC25295b(ActivityC5393c activityC5393c) {
        this.f96306a = activityC5393c;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        String string;
        Bundle extras = this.f96306a.getIntent().getExtras();
        if (extras != null && (string = extras.getString("alertDialogId")) != null) {
            ActivityC5393c.f15524m.remove(string);
        }
        ActivityC5393c activityC5393c = this.f96306a;
        int i12 = activityC5393c.f15530f;
        if (i12 == 1 || i12 == 2) {
            new Handler().postDelayed(new a(), 100L);
            return;
        }
        if (i12 != 3) {
            if (i12 != 4) {
                return;
            }
            activityC5393c.onDestroy();
            return;
        }
        if (activityC5393c.f15532h && !TextUtils.isEmpty(activityC5393c.f15528d)) {
            Type type = C25369y.f96557e.get(activityC5393c.f15528d);
            if (("checkType：" + type) != null) {
                type.name();
            }
            if (type != null) {
                activityC5393c.f15531g.execute(new RunnableC25315g(activityC5393c, type));
            }
        }
        activityC5393c.onDestroy();
    }
}
