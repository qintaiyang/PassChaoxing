package com.chaoxing.mobile.main.home.p233ui;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.bookshelf.GridView;
import com.chaoxing.core.widget.GLViewSwitcher;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.IResourceInfo;
import com.chaoxing.mobile.contentcenter.audio.p220ui.ContentCenterAudioActivity;
import com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.video.document.AudioChannelInfo;
import com.chaoxing.video.player.AudioPlayerActivity3;
import com.chaoxing.video.player.AudioPlayerService;
import com.chaoxing.video.player.C24935e;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26115u;
import com.fort.andjni.JniLib;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.Iterator;
import java.util.List;
import p1126yl.C41665u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MyAudios extends MySubscriptionActivity {

    /* renamed from: A */
    public ServiceConnectionC16973b f60398A;

    /* renamed from: B */
    public String f60399B;

    /* renamed from: F */
    public AudioChannelInfo f60403F;

    /* renamed from: z */
    public AudioPlayerService.BinderC24913b f60406z;

    /* renamed from: y */
    public int f60405y = 1;

    /* renamed from: C */
    public final int f60400C = 0;

    /* renamed from: D */
    public final int f60401D = 1;

    /* renamed from: E */
    public final int f60402E = 2;

    /* renamed from: G */
    public AudioPlayerService.InterfaceC24917f f60404G = new C16972a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MyAudios$a */
    public class C16972a implements AudioPlayerService.InterfaceC24917f {
        public C16972a() {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: C1 */
        public void mo65812C1() {
            MyAudios.this.m65809I5(0);
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: T3 */
        public void mo65814T3() {
            MyAudios.this.m65809I5(2);
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: f */
        public void mo65815f() {
            MyAudios.this.m65809I5(1);
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: r3 */
        public void mo65820r3() {
            MyAudios.this.m65809I5(2);
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: K2 */
        public void mo65813K2(int totalLength) {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: l1 */
        public void mo65817l1(int episode) {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        public void onProgress(int progress) {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: l0 */
        public void mo65816l0() {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: n3 */
        public void mo65818n3() {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        public void onCompleted() {
        }

        @Override // com.chaoxing.video.player.AudioPlayerService.InterfaceC24917f
        /* renamed from: p */
        public void mo65819p() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.home.ui.MyAudios$b */
    public class ServiceConnectionC16973b implements ServiceConnection {
        public ServiceConnectionC16973b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            MyAudios.this.f60406z = (AudioPlayerService.BinderC24913b) service;
            try {
                if (MyAudios.this.f60406z == null || !MyAudios.this.f60406z.isPlaying()) {
                    MyAudios.this.m65809I5(2);
                } else {
                    MyAudios.this.m65809I5(0);
                }
                MyAudios.this.f60406z.m101957a0(MyAudios.this.f60404G);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            if (MyAudios.this.f60406z != null) {
                MyAudios.this.f60406z.m101957a0(null);
            }
        }
    }

    /* renamed from: I5 */
    public final void m65809I5(int state) {
        if (state == 2) {
            ((C16982a) this.f60421e).m65850s(null);
            ((C16982a) this.f60421e).m65849r(false);
        } else if (state == 1) {
            ((C16982a) this.f60421e).m65850s(this.f60406z.mo101972y());
            ((C16982a) this.f60421e).m65849r(false);
        } else if (state == 0) {
            ((C16982a) this.f60421e).m65850s(this.f60406z.mo101972y());
            ((C16982a) this.f60421e).m65849r(true);
        }
        this.f60421e.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: f5 */
    public int mo65810f5() {
        return 4;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.fanzhou.p295ui.RightFlingFinishActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        JniLib.m107279cV(MyAudios.class, this, savedInstanceState, 50);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: s5 */
    public boolean mo65800s5() {
        return false;
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: v5 */
    public int[] mo65802v5() {
        return null;
    }

    /* renamed from: H5 */
    public final void m65808H5() {
        C24935e c24935e = new C24935e(this.f60399B);
        if (!C26115u.m106829l(this.f60406z.mo101972y())) {
            this.f60406z.m101948R();
        }
        this.f60406z.m101956Z(c24935e);
        this.f60406z.m101959c0(this.f60399B);
        this.f60406z.m101951U(this.f60403F);
        this.f60406z.m101949S();
        m65809I5(1);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: i5 */
    public void mo65797i5() {
        Intent intent = new Intent(this, (Class<?>) ContentCenterAudioActivity.class);
        RssCataInfo rssCataInfo = new RssCataInfo();
        rssCataInfo.setCataName("有声读物");
        rssCataInfo.setResourceType(4);
        rssCataInfo.setCataId("-4");
        intent.putExtra("cata", rssCataInfo);
        startActivity(intent);
        overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        C26112r.m106722I0(this);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: j5 */
    public void mo65798j5(IResourceInfo resourceInfo) {
        if (resourceInfo instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) resourceInfo;
            if (this.f60403F == null) {
                this.f60403F = new AudioChannelInfo();
            }
            this.f60403F.setDxid(rssChannelInfo.getUuid());
            this.f60403F.setName(rssChannelInfo.getChannel());
            Intent intent = new Intent(this, (Class<?>) AudioPlayerActivity3.class);
            intent.putExtra("audioInfo", this.f60403F);
            startActivityForResult(intent, this.f60405y);
            overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: n5 */
    public void mo65799n5() {
        this.f60421e = new C16982a(this, this.f60422f);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == this.f60405y && resultCode == -1) {
            String stringExtra = data.getStringExtra("uuid");
            int intExtra = data.getIntExtra("episode", 0);
            if (intExtra > 0) {
                this.f60425i.m169887w(intExtra, stringExtra);
                List<IResourceInfo> list = this.f60422f;
                if (list == null || list.size() <= 0) {
                    return;
                }
                Iterator<IResourceInfo> it = this.f60422f.iterator();
                while (it.hasNext()) {
                    RssChannelInfo rssChannelInfo = (RssChannelInfo) it.next();
                    if (rssChannelInfo.getUuid().equals(stringExtra)) {
                        rssChannelInfo.setEpisode(intExtra);
                        this.f60421e.notifyDataSetChanged();
                        return;
                    }
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (!this.f60406z.isPlaying()) {
            this.f60406z.stop();
            stopService(new Intent(this, (Class<?>) AudioPlayerService.class));
        }
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: u5 */
    public void mo65801u5() {
        C41665u c41665u = this.f60423g;
        if (c41665u != null && !c41665u.m106461l() && !this.f60423g.m106460k()) {
            this.f60423g.m106455d(true);
        }
        C41665u c41665u2 = new C41665u(this);
        this.f60423g = c41665u2;
        c41665u2.mo890t(new MySubscriptionActivity.C16981d());
        this.f60423g.m168800C(this.f60425i);
        this.f60423g.m106456f(4);
    }

    @Override // com.fanzhou.p295ui.RightFlingFinishActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    public void injectViews() {
        super.injectViews();
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.my_audio_grid, (ViewGroup) null);
        this.f60419c = viewInflate;
        this.f60418b = (GridView) viewInflate.findViewById(C8207R.id.gvAudio);
        this.f60420d = (GLViewSwitcher) findViewById(C8207R.id.bookSwitcher);
        this.f60432p.setText(C8207R.string.my_audio);
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity
    /* renamed from: l5 */
    public void mo65811l5(RssChannelInfo channelInfo) {
        this.f60399B = channelInfo.getUuid();
        if (this.f60403F == null) {
            this.f60403F = new AudioChannelInfo();
        }
        this.f60403F.setName(channelInfo.getChannel());
        this.f60403F.setDxid(this.f60399B);
        if (this.f60406z != null && !C26115u.m106829l(this.f60399B)) {
            if (!C26115u.m106829l(this.f60406z.mo101972y()) && this.f60406z.mo101972y().equals(this.f60399B)) {
                if (this.f60406z.isPlaying()) {
                    this.f60406z.m101948R();
                    m65809I5(2);
                    return;
                } else {
                    m65808H5();
                    return;
                }
            }
            m65808H5();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.main.home.p233ui.MySubscriptionActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        bindService(new Intent(this, (Class<?>) AudioPlayerService.class), this.f60398A, 0);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        unbindService(this.f60398A);
        super.onStop();
    }
}
