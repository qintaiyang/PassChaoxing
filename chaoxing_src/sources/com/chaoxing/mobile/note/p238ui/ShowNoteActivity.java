package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;
import androidx.core.util.Consumer;
import androidx.profileinstaller.ExecutorC1856c;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.C2582a;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.app.swipeback.C8123e;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShowNoteActivity extends BaseActivity {

    /* renamed from: a */
    public ShowNoteFragmentNew2 f65624a;

    /* renamed from: b */
    public ShowNoteFragmentNew f65625b;

    /* renamed from: c */
    public WindowInfoTrackerCallbackAdapter f65626c;

    /* renamed from: d */
    public final C18219a f65627d = new C18219a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(api = 24)
    /* renamed from: com.chaoxing.mobile.note.ui.ShowNoteActivity$a */
    public class C18219a implements Consumer<WindowLayoutInfo> {
        public C18219a() {
        }

        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo newLayoutInfo) {
            newLayoutInfo.getDisplayFeatures().size();
        }
    }

    /* renamed from: T4 */
    private void m71379T4() {
        ShowNoteFragmentNew2 showNoteFragmentNew2 = this.f65624a;
        if (showNoteFragmentNew2 == null) {
            ShowNoteFragmentNew showNoteFragmentNew = this.f65625b;
            if (showNoteFragmentNew == null) {
                super.onBackPressed();
            } else {
                if (!showNoteFragmentNew.onBackPressed()) {
                    return;
                }
                this.f65625b.m71801lf();
                if (this.f65625b.m71820vf()) {
                    setResult(-1, this.f65625b.m71740Be());
                } else if (!this.f65625b.m71821wf()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isDeleted", this.f65625b.m71817tf());
                    bundle.putBoolean("isUpdate", this.f65625b.m71738Af());
                    bundle.putBoolean("isStrik", this.f65625b.m71827yf());
                    Intent intent = new Intent();
                    intent.putExtra("args", bundle);
                    setResult(-1, intent);
                }
            }
        } else {
            if (!showNoteFragmentNew2.onBackPressed()) {
                return;
            }
            this.f65624a.m72203be();
            if (this.f65624a.m72222ie()) {
                setResult(-1, this.f65624a.m72263xd());
            } else if (!this.f65624a.m72224je()) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isDeleted", this.f65624a.m72219he());
                bundle2.putBoolean("isUpdate", this.f65624a.m72239ne());
                bundle2.putBoolean("isStrik", this.f65624a.m72231le());
                Intent intent2 = new Intent();
                intent2.putExtra("args", bundle2);
                setResult(-1, intent2);
            }
        }
        finish();
    }

    /* renamed from: U4 */
    private boolean m71380U4(FoldingFeature foldFeature) {
        return foldFeature != null && foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.VERTICAL;
    }

    /* renamed from: W4 */
    private boolean m71381W4(FoldingFeature foldFeature) {
        return foldFeature != null && foldFeature.getState() == FoldingFeature.State.FLAT && foldFeature.isSeparating();
    }

    /* renamed from: X4 */
    private boolean m71382X4(FoldingFeature foldFeature) {
        return foldFeature != null && foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.HORIZONTAL;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m71379T4();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_common_fragment);
        this.f65626c = new WindowInfoTrackerCallbackAdapter(C2582a.m2323b(this));
        Bundle extras = getIntent().getExtras();
        boolean z11 = false;
        if (extras != null) {
            z11 = extras.getBoolean(NewCommonHtmlEditorFragment.f25548R1, false);
        }
        if (z11) {
            this.f65625b = ShowNoteFragmentNew.m71470Lf(extras);
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f65625b).commitAllowingStateLoss();
        } else {
            this.f65624a = ShowNoteFragmentNew2.m72129ze(extras);
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f65624a).commitAllowingStateLoss();
        }
        MobclickAgent.onEvent(this, "openNote");
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, com.chaoxing.library.app.swipeback.InterfaceC8124f
    public void onEdgeTouch() {
        C8123e c8123eM31110c = C8121c.m31110c(this);
        ShowNoteFragmentNew2 showNoteFragmentNew2 = this.f65624a;
        if (showNoteFragmentNew2 != null) {
            showNoteFragmentNew2.m72186Wc(c8123eM31110c);
            return;
        }
        ShowNoteFragmentNew showNoteFragmentNew = this.f65625b;
        if (showNoteFragmentNew != null) {
            showNoteFragmentNew.m71779Zd(c8123eM31110c);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        this.f65626c.addWindowLayoutInfoListener((Activity) this, (Executor) new ExecutorC1856c(), (Consumer<WindowLayoutInfo>) this.f65627d);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        this.f65626c.removeWindowLayoutInfoListener(this.f65627d);
    }
}
