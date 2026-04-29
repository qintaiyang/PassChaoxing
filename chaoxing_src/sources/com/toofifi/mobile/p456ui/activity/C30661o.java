package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.widget.SeekBar;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30661o implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a */
    public final /* synthetic */ PlayVideoActivity f117277a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.activity.o$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C30661o.this.f117277a.f117012J = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C30661o(PlayVideoActivity playVideoActivity) {
        this.f117277a = playVideoActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        this.f117277a.f117004B.setText(this.f117277a.f117005C.format(Integer.valueOf(i11)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        PlayVideoActivity playVideoActivity = this.f117277a;
        playVideoActivity.f117006D = playVideoActivity.f117009G;
        this.f117277a.f117012J = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) throws IOException {
        this.f117277a.f117007E = seekBar.getProgress();
        int iAbs = Math.abs(this.f117277a.f117007E - this.f117277a.f117006D);
        C30685a.m124436f("changedPreValue=%s,changedAfterValue=%s,offest=%s", Integer.valueOf(this.f117277a.f117006D), Integer.valueOf(this.f117277a.f117007E), Integer.valueOf(iAbs));
        if (iAbs > 1000) {
            C30685a.m124438h("changedAfterValue=" + this.f117277a.f117007E, new Object[0]);
            ApplicationC0064a.m247b().f216a.m123800n0(this.f117277a.f117007E);
            this.f117277a.m123586s5(new a(), 1000L);
        }
    }
}
