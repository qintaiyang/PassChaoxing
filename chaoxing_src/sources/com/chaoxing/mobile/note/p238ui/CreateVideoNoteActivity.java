package com.chaoxing.mobile.note.p238ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.live.DanmakuModel;
import com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment;
import com.chaoxing.mobile.player.C20657f;
import com.chaoxing.mobile.player.attachment.AttachmentVideoFragment;
import com.chaoxing.mobile.player.danmu.VideoChatFragment;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p791nt.InterfaceC38017j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateVideoNoteActivity extends BaseActivity implements CreateNoteEditorFragment.InterfaceC17561c1 {

    /* renamed from: i */
    public static String f63541i = "tag_note";

    /* renamed from: j */
    public static final String f63542j = "tag_message";

    /* renamed from: a */
    public ImageView f63543a;

    /* renamed from: b */
    public AttachmentVideoFragment f63544b;

    /* renamed from: c */
    public CreateVideoNoteFragment f63545c;

    /* renamed from: d */
    public VideoChatFragment f63546d;

    /* renamed from: f */
    public Attachment f63548f;

    /* renamed from: e */
    public String f63547e = f63541i;

    /* renamed from: g */
    public long f63549g = -1;

    /* renamed from: h */
    public AttachmentVideoFragment.InterfaceC20376v f63550h = new C17696d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteActivity$a */
    public class ViewOnClickListenerC17693a implements View.OnClickListener {
        public ViewOnClickListenerC17693a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            CreateVideoNoteActivity.this.m69064b5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteActivity$b */
    public class C17694b extends C20657f {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteActivity$b$a */
        public class a implements InterfaceC38017j {
            public a() {
            }

            @Override // p791nt.InterfaceC38017j
            /* renamed from: a */
            public void mo69072a(Bitmap bitmap) {
                CreateVideoNoteActivity.this.f63545c.m69078hd(bitmap);
            }
        }

        public C17694b() {
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: a */
        public long mo69067a() {
            if (CreateVideoNoteActivity.this.f63544b != null) {
                return CreateVideoNoteActivity.this.f63544b.m80697T9();
            }
            return 0L;
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: c */
        public boolean mo69068c() {
            if (CreateVideoNoteActivity.this.f63544b != null) {
                return CreateVideoNoteActivity.this.f63544b.m80699Z9();
            }
            return false;
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: d */
        public void mo69069d(int time, String cid) {
            if (CreateVideoNoteActivity.this.f63544b != null) {
                CreateVideoNoteActivity.this.f63544b.m80702ia(time * 1000);
            }
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: e */
        public Attachment mo69070e() {
            if (CreateVideoNoteActivity.this.f63544b != null) {
                return CreateVideoNoteActivity.this.f63544b.m80698V9();
            }
            return null;
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: f */
        public void mo69071f() {
            if (CreateVideoNoteActivity.this.f63544b != null) {
                CreateVideoNoteActivity.this.f63544b.m80704ka(new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteActivity$c */
    public class C17695c extends C20657f {
        public C17695c() {
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: a */
        public long mo69067a() {
            if (CreateVideoNoteActivity.this.f63544b != null) {
                return CreateVideoNoteActivity.this.f63544b.m80697T9();
            }
            return 0L;
        }

        @Override // com.chaoxing.mobile.player.C20657f, com.chaoxing.mobile.player.InterfaceC20656e
        /* renamed from: b */
        public void mo69073b(DanmakuModel danmuItem) {
            if (CreateVideoNoteActivity.this.f63544b == null || danmuItem == null) {
                return;
            }
            CreateVideoNoteActivity.this.f63544b.m80702ia(danmuItem.getTime());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateVideoNoteActivity$d */
    public class C17696d implements AttachmentVideoFragment.InterfaceC20376v {
        public C17696d() {
        }

        @Override // com.chaoxing.mobile.player.attachment.AttachmentVideoFragment.InterfaceC20376v
        /* renamed from: a */
        public void mo69074a() {
            if (CreateVideoNoteActivity.this.f63544b == null || CreateVideoNoteActivity.this.f63548f != null) {
                return;
            }
            CreateVideoNoteActivity createVideoNoteActivity = CreateVideoNoteActivity.this;
            createVideoNoteActivity.f63548f = createVideoNoteActivity.f63544b.m80698V9();
            if (CreateVideoNoteActivity.this.f63545c != null) {
                CreateVideoNoteActivity.this.f63545c.m69080jd(CreateVideoNoteActivity.this.f63548f);
            }
        }

        @Override // com.chaoxing.mobile.player.attachment.AttachmentVideoFragment.InterfaceC20376v
        public void onProgress(long curTime, long duration) {
            CreateVideoNoteActivity createVideoNoteActivity = CreateVideoNoteActivity.this;
            long j11 = curTime / 1000;
            if (createVideoNoteActivity.f63549g == j11) {
                return;
            }
            createVideoNoteActivity.f63549g = j11;
            if (createVideoNoteActivity.f63548f == null || CreateVideoNoteActivity.this.f63545c == null) {
                return;
            }
            CreateVideoNoteActivity.this.f63545c.m69079id(CreateVideoNoteActivity.this.f63548f.getCid(), CreateVideoNoteActivity.this.f63549g);
        }
    }

    /* renamed from: b5 */
    public final void m69064b5() {
        if (C26117w.m106852d(this.f63547e, f63541i)) {
            m69065c5();
            this.f63543a.setImageResource(C8207R.drawable.ic_video_note);
            this.f63547e = f63542j;
        } else {
            m69063e5();
            this.f63543a.setImageResource(C8207R.drawable.ic_video_chat);
            this.f63547e = f63541i;
        }
    }

    /* renamed from: f5 */
    public final void m69066f5() {
        AttachmentVideoFragment attachmentVideoFragment = new AttachmentVideoFragment();
        this.f63544b = attachmentVideoFragment;
        attachmentVideoFragment.setArguments(getIntent().getExtras());
        this.f63544b.m80703ja(this.f63550h);
        getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_video, this.f63544b).commitAllowingStateLoss();
    }

    @Override // com.chaoxing.mobile.note.p238ui.CreateNoteEditorFragment.InterfaceC17561c1
    /* renamed from: i0 */
    public void mo68697i0() {
        C6518a.m23606k(this, "保存成功").m23623s();
        CreateVideoNoteFragment createVideoNoteFragment = this.f63545c;
        if (createVideoNoteFragment != null) {
            createVideoNoteFragment.m68668Ac();
            this.f63545c.m68674Lc(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CreateVideoNoteFragment createVideoNoteFragment = this.f63545c;
        if (createVideoNoteFragment != null) {
            createVideoNoteFragment.onBackPressed();
        }
    }

    /* renamed from: e5 */
    private void m69063e5() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f63541i);
        if (fragmentFindFragmentByTag == null) {
            this.f63545c = new CreateVideoNoteFragment();
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putBoolean("canRecord", false);
            this.f63545c.setArguments(extras);
            this.f63545c.m68674Lc(this);
            this.f63545c.m69081kd(new C17694b());
            Attachment attachment = this.f63548f;
            if (attachment != null) {
                this.f63545c.m69080jd(attachment);
            }
            getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_write_note, this.f63545c, f63541i).commitAllowingStateLoss();
            return;
        }
        getSupportFragmentManager().beginTransaction().hide(this.f63546d).show(fragmentFindFragmentByTag).commitAllowingStateLoss();
    }

    private void initView() {
        FrameLayout frameLayout = (FrameLayout) findViewById(C8207R.id.fl_video);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((int) (C6515e.m23596a(this).getWidth() / 16.0f)) * 9;
        frameLayout.setLayoutParams(layoutParams);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_interact);
        this.f63543a = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC17693a());
        m69066f5();
        m69063e5();
    }

    /* renamed from: c5 */
    public final void m69065c5() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f63542j);
        if (fragmentFindFragmentByTag == null) {
            VideoChatFragment videoChatFragment = new VideoChatFragment();
            this.f63546d = videoChatFragment;
            videoChatFragment.m81629m9(new C17695c());
            CreateVideoNoteFragment createVideoNoteFragment = this.f63545c;
            if (createVideoNoteFragment != null && createVideoNoteFragment.isAdded()) {
                getSupportFragmentManager().beginTransaction().hide(this.f63545c).add(C8207R.id.fl_write_note, this.f63546d, f63542j).commitAllowingStateLoss();
                return;
            } else {
                getSupportFragmentManager().beginTransaction().add(C8207R.id.fl_write_note, this.f63546d, f63542j).commitAllowingStateLoss();
                return;
            }
        }
        getSupportFragmentManager().beginTransaction().hide(this.f63545c).show(fragmentFindFragmentByTag).commitAllowingStateLoss();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_write_video_note);
        Attachment attachment = (Attachment) getIntent().getParcelableExtra("videoAttachment");
        if (attachment != null && attachment.getAttachmentType() == 51) {
            this.f63548f = attachment;
        }
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
