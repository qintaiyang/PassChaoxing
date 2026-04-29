package com.chaoxing.mobile.intelligentclassroom;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageButton;
import androidx.lifecycle.Observer;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C13476g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import org.easydarwin.video.EasyPlayerClient;
import org.json.JSONException;
import org.json.JSONObject;
import p628hi.InterfaceC33637a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ShareScreenActivity extends BaseIcActivity {

    /* renamed from: j */
    public static final String f57613j = "share_screen_rtsp_url";

    /* renamed from: k */
    public static final String f57614k = "share_screen_rtsp_ip";

    /* renamed from: l */
    public static final String f57615l = "type";

    /* renamed from: m */
    @SuppressLint({"StaticFieldLeak"})
    public static ShareScreenActivity f57616m;

    /* renamed from: b */
    public String f57617b;

    /* renamed from: c */
    public String f57618c;

    /* renamed from: d */
    public int f57619d;

    /* renamed from: e */
    public TextureView f57620e;

    /* renamed from: f */
    public EasyPlayerClient f57621f;

    /* renamed from: g */
    public ResultReceiver f57622g;

    /* renamed from: h */
    public int f57623h;

    /* renamed from: i */
    public int f57624i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.ShareScreenActivity$a */
    public class TextureViewSurfaceTextureListenerC16092a implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC16092a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            ShareScreenActivity.this.m62387t5(surface);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            ShareScreenActivity.this.m62389v5();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m62373X4(ShareScreenActivity shareScreenActivity) {
        int i11;
        int i12 = shareScreenActivity.f57623h;
        if (i12 == 0 || (i11 = shareScreenActivity.f57624i) == 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i11, Bitmap.Config.ARGB_8888);
        shareScreenActivity.f57620e.getBitmap(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b5 */
    public static /* synthetic */ void m62375b5(ShareScreenActivity shareScreenActivity, C32518b c32518b) {
        if (c32518b == null) {
            shareScreenActivity.m62388u5();
            return;
        }
        shareScreenActivity.getClass();
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                shareScreenActivity.m62388u5();
                return;
            }
            return;
        }
        String str = (String) c32518b.f125855c;
        if (TextUtils.isEmpty(str)) {
            shareScreenActivity.m62388u5();
            return;
        }
        try {
            if (new JSONObject(str).optInt("status") != 1) {
                shareScreenActivity.m62388u5();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: q5 */
    public final void m62386q5() {
        this.f57620e.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroom.q1
            @Override // java.lang.Runnable
            public final void run() {
                ShareScreenActivity.m62373X4(this.f57767a);
            }
        });
    }

    /* renamed from: t5 */
    public final void m62387t5(SurfaceTexture surface) {
        EasyPlayerClient easyPlayerClient = new EasyPlayerClient(this, C13476g.f46368j, new Surface(surface), this.f57622g);
        this.f57621f = easyPlayerClient;
        try {
            easyPlayerClient.start(this.f57617b, this.f57619d, 3, 1, "", "");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: v5 */
    public final void m62389v5() {
        EasyPlayerClient easyPlayerClient = this.f57621f;
        if (easyPlayerClient != null) {
            easyPlayerClient.stop();
            this.f57621f = null;
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m62371U4(ShareScreenActivity shareScreenActivity, DialogInterface dialogInterface, int i11) {
        shareScreenActivity.getClass();
        dialogInterface.dismiss();
        shareScreenActivity.m62384n5();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m62372W4(ShareScreenActivity shareScreenActivity, DialogInterface dialogInterface, int i11) {
        shareScreenActivity.getClass();
        dialogInterface.dismiss();
        shareScreenActivity.m62384n5();
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m62374a5(ShareScreenActivity shareScreenActivity, DialogInterface dialogInterface, int i11) {
        shareScreenActivity.getClass();
        dialogInterface.dismiss();
        shareScreenActivity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    /* renamed from: c5 */
    public static /* synthetic */ void m62376c5(ShareScreenActivity shareScreenActivity, View view) {
        shareScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        shareScreenActivity.m62384n5();
        NBSActionInstrumentation.onClickEventExit();
    }

    private void init() {
        this.f57617b = getIntent().getStringExtra("share_screen_rtsp_url");
        this.f57618c = getIntent().getStringExtra("share_screen_rtsp_ip");
        this.f57619d = 1;
        TextureView textureView = (TextureView) findViewById(C8207R.id.player);
        this.f57620e = textureView;
        textureView.setKeepScreenOn(true);
        this.f57620e.setOpaque(false);
        this.f57620e.setTransform(new Matrix());
        this.f57620e.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC16092a());
        ((ImageButton) findViewById(C8207R.id.close)).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareScreenActivity.m62376c5(this.f57781a, view);
            }
        });
        this.f57622g = new ResultReceiver(new Handler()) { // from class: com.chaoxing.mobile.intelligentclassroom.ShareScreenActivity.2
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) {
                super.onReceiveResult(resultCode, resultData);
                if (resultCode == 1) {
                    ShareScreenActivity.this.m62386q5();
                    return;
                }
                if (resultCode == 2) {
                    ShareScreenActivity.this.f57623h = resultData.getInt(EasyPlayerClient.EXTRA_VIDEO_WIDTH);
                    ShareScreenActivity.this.f57624i = resultData.getInt(EasyPlayerClient.EXTRA_VIDEO_HEIGHT);
                    return;
                }
                if ((resultCode == 3 || resultCode == 6 || resultCode == 5 || resultCode == 4) && resultData.getInt("errorcode") == -115) {
                    ShareScreenActivity.this.m62384n5();
                }
            }
        };
    }

    /* renamed from: l5 */
    private void m62383l5(final String ip2) {
        ((InterfaceC33637a) C32535s.m132429a().m135171f(C23470c.f86893b).m135168c("http://" + ip2 + ":8123/").m160426g(InterfaceC33637a.class)).m136002c().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroom.r1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareScreenActivity.m62375b5(this.f57769a, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m62384n5() {
        m62389v5();
        finish();
    }

    /* renamed from: s5 */
    private void m62385s5() {
        if (!isFinishing()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24878u(C8207R.string.common_dialog_title);
            customerDialog.m24883z(C8207R.string.ic_network_interrupt);
            customerDialog.setCancelable(false);
            customerDialog.m24862G(C8207R.string.pcenter_contents_button_hint3, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.o1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ShareScreenActivity.m62371U4(this.f57758a, dialogInterface, i11);
                }
            });
            customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.p1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ShareScreenActivity.m62374a5(this.f57765a, dialogInterface, i11);
                }
            });
            customerDialog.show();
        }
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity
    /* renamed from: T4 */
    public void mo62280T4(boolean isConnected, boolean isMobileNetwork) {
        super.mo62280T4(isConnected, isMobileNetwork);
        if (!isConnected) {
            m62385s5();
        }
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_share_screen);
        C8121c.m31110c(this).m31129n(false);
        f57616m = this;
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m62389v5();
        f57616m = null;
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        NBSActionInstrumentation.onKeyDownAction(keyCode);
        if (keyCode == 4) {
            return true;
        }
        return false;
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        m62383l5(this.f57618c);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.intelligentclassroom.BaseIcActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: u5 */
    public void m62388u5() {
        if (!isFinishing()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24878u(C8207R.string.common_dialog_title);
            customerDialog.m24883z(C8207R.string.ic_finish);
            customerDialog.setCancelable(false);
            customerDialog.m24867L(C8207R.string.sure, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.s1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ShareScreenActivity.m62372W4(this.f57771a, dialogInterface, i11);
                }
            });
            customerDialog.show();
        }
    }
}
