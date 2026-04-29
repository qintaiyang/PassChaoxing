package com.chaoxing.mobile.intelligentclassroomfeitu;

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
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import org.easydarwin.video.EasyPlayerClient;
import org.json.JSONException;
import org.json.JSONObject;
import p815oi.InterfaceC38150a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ShareScreenActivity extends FeiTuBaseActivity {

    /* renamed from: k */
    public static final String f57910k = "share_screen_rtsp_url";

    /* renamed from: l */
    public static final String f57911l = "share_screen_rtsp_ip";

    /* renamed from: m */
    public static final String f57912m = "type";

    /* renamed from: n */
    @SuppressLint({"StaticFieldLeak"})
    public static ShareScreenActivity f57913n;

    /* renamed from: c */
    public String f57914c;

    /* renamed from: d */
    public String f57915d;

    /* renamed from: e */
    public int f57916e;

    /* renamed from: f */
    public TextureView f57917f;

    /* renamed from: g */
    public EasyPlayerClient f57918g;

    /* renamed from: h */
    public ResultReceiver f57919h;

    /* renamed from: i */
    public int f57920i;

    /* renamed from: j */
    public int f57921j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.ShareScreenActivity$a */
    public class TextureViewSurfaceTextureListenerC16197a implements TextureView.SurfaceTextureListener {
        public TextureViewSurfaceTextureListenerC16197a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            ShareScreenActivity.this.m62659y5(surface);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            ShareScreenActivity.this.m62643A5();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return keyCode == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m62643A5() {
        EasyPlayerClient easyPlayerClient = this.f57918g;
        if (easyPlayerClient != null) {
            easyPlayerClient.stop();
            this.f57918g = null;
        }
    }

    /* renamed from: f5 */
    public static /* synthetic */ void m62645f5(ShareScreenActivity shareScreenActivity) {
        int i11;
        int i12 = shareScreenActivity.f57920i;
        if (i12 == 0 || (i11 = shareScreenActivity.f57921j) == 0) {
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i11, Bitmap.Config.ARGB_8888);
        shareScreenActivity.f57917f.getBitmap(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h5 */
    public static /* synthetic */ void m62647h5(ShareScreenActivity shareScreenActivity, C32518b c32518b) {
        if (c32518b == null) {
            shareScreenActivity.m62660z5();
            return;
        }
        shareScreenActivity.getClass();
        if (!c32518b.m132376g()) {
            if (c32518b.m132373d()) {
                shareScreenActivity.m62660z5();
                return;
            }
            return;
        }
        String str = (String) c32518b.f125855c;
        if (TextUtils.isEmpty(str)) {
            shareScreenActivity.m62660z5();
            return;
        }
        try {
            if (new JSONObject(str).optInt("status") != 1) {
                shareScreenActivity.m62660z5();
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m62658x5() {
        this.f57917f.post(new Runnable() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.t1
            @Override // java.lang.Runnable
            public final void run() {
                ShareScreenActivity.m62645f5(this.f58348a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m62659y5(SurfaceTexture surface) {
        EasyPlayerClient easyPlayerClient = new EasyPlayerClient(this, C13476g.f46368j, new Surface(surface), this.f57919h);
        this.f57918g = easyPlayerClient;
        try {
            easyPlayerClient.start(this.f57914c, this.f57916e, 3, 1, "", "");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m62644e5(ShareScreenActivity shareScreenActivity, DialogInterface dialogInterface, int i11) {
        shareScreenActivity.getClass();
        dialogInterface.dismiss();
        shareScreenActivity.m62657w5();
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m62646g5(ShareScreenActivity shareScreenActivity, DialogInterface dialogInterface, int i11) {
        shareScreenActivity.getClass();
        dialogInterface.dismiss();
        shareScreenActivity.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m62648i5(ShareScreenActivity shareScreenActivity, DialogInterface dialogInterface, int i11) {
        shareScreenActivity.getClass();
        dialogInterface.dismiss();
        shareScreenActivity.m62657w5();
    }

    private void init() {
        this.f57914c = getIntent().getStringExtra("share_screen_rtsp_url");
        this.f57915d = getIntent().getStringExtra("share_screen_rtsp_ip");
        this.f57916e = 1;
        TextureView textureView = (TextureView) findViewById(C8207R.id.player);
        this.f57917f = textureView;
        textureView.setKeepScreenOn(true);
        this.f57917f.setOpaque(false);
        this.f57917f.setTransform(new Matrix());
        this.f57917f.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC16197a());
        ((ImageButton) findViewById(C8207R.id.close)).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareScreenActivity.m62649j5(this.f58343a, view);
            }
        });
        this.f57919h = new ResultReceiver(new Handler()) { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.ShareScreenActivity.2
            @Override // android.os.ResultReceiver
            public void onReceiveResult(int resultCode, Bundle resultData) {
                super.onReceiveResult(resultCode, resultData);
                if (resultCode == 1) {
                    ShareScreenActivity.this.m62658x5();
                    return;
                }
                if (resultCode == 2) {
                    ShareScreenActivity.this.f57920i = resultData.getInt(EasyPlayerClient.EXTRA_VIDEO_WIDTH);
                    ShareScreenActivity.this.f57921j = resultData.getInt(EasyPlayerClient.EXTRA_VIDEO_HEIGHT);
                    return;
                }
                if ((resultCode == 3 || resultCode == 6 || resultCode == 5 || resultCode == 4) && resultData.getInt("errorcode") == -115) {
                    ShareScreenActivity.this.m62657w5();
                }
            }
        };
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m62649j5(ShareScreenActivity shareScreenActivity, View view) {
        shareScreenActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        shareScreenActivity.m62657w5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v5 */
    private void m62656v5(final String ip2) {
        ((InterfaceC38150a) C32535s.m132429a().m135171f(C23470c.f86893b).m135168c("http://" + ip2 + ":8123/").m160426g(InterfaceC38150a.class)).m157072c().observe(this, new Observer() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.u1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ShareScreenActivity.m62647h5(this.f58351a, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m62657w5() {
        m62643A5();
        finish();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity
    /* renamed from: b5 */
    public void mo62550b5(boolean isConnected, boolean isMobileNetwork) {
        super.mo62550b5(isConnected, isMobileNetwork);
        if (!isConnected) {
            mo62551c5();
        }
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity
    /* renamed from: c5 */
    public void mo62551c5() {
        if (!isFinishing()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24878u(C8207R.string.common_dialog_title);
            customerDialog.m24883z(C8207R.string.ic_network_interrupt);
            customerDialog.setCancelable(false);
            customerDialog.m24862G(C8207R.string.pcenter_contents_button_hint3, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.w1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ShareScreenActivity.m62644e5(this.f58376a, dialogInterface, i11);
                }
            });
            customerDialog.m24867L(C8207R.string.course_teacher_student_setting, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.x1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ShareScreenActivity.m62646g5(this.f58385a, dialogInterface, i11);
                }
            });
            customerDialog.show();
        }
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_share_screen);
        C8121c.m31110c(this).m31129n(false);
        f57913n = this;
        init();
    }

    @Override // com.chaoxing.mobile.intelligentclassroomfeitu.FeiTuBaseActivity, com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m62643A5();
        f57913n = null;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m62656v5(this.f57915d);
    }

    /* renamed from: z5 */
    public void m62660z5() {
        if (!isFinishing()) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24878u(C8207R.string.common_dialog_title);
            customerDialog.m24883z(C8207R.string.ic_finish);
            customerDialog.setCancelable(false);
            customerDialog.m24867L(C8207R.string.sure, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.v1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    ShareScreenActivity.m62648i5(this.f58361a, dialogInterface, i11);
                }
            });
            customerDialog.show();
        }
    }
}
