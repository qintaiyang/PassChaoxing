package com.chaoxing.pathserver;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.pathserver.LoadingActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;
import p571fa.HandlerC33023b;
import p622hc.C33620b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class LoadingActivity extends DefaultActivity {

    /* renamed from: a */
    public Executor f86932a = C33620b.m135941a();

    /* renamed from: b */
    public Handler f86933b = new HandlerC33023b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.pathserver.LoadingActivity$b */
    public class RunnableC23481b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC23481b() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m94255a(RunnableC23481b runnableC23481b, int i11, Intent intent) {
            Activity parent = LoadingActivity.this.getParent();
            if (parent == null) {
                LoadingActivity.this.setResult(i11, intent);
            } else {
                parent.setResult(i11, intent);
            }
            LoadingActivity.this.finish();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            final Intent intent = new Intent();
            final int iMo65939U4 = LoadingActivity.this.mo65939U4(intent);
            LoadingActivity.this.f86933b.post(new Runnable() { // from class: com.chaoxing.pathserver.b
                @Override // java.lang.Runnable
                public final void run() {
                    LoadingActivity.RunnableC23481b.m94255a(this.f86965a, iMo65939U4, intent);
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: U4 */
    public abstract int mo65939U4(Intent response);

    /* renamed from: T4 */
    public void m94254T4() {
        this.f86932a.execute(new RunnableC23481b());
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.loading_path);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
