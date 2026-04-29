package com.chaoxing.mobile.contentcenter.p222ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.contentcenter.p222ui.C11485b;
import com.chaoxing.mobile.rss.RssCataInfo;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssCloudService;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.fanzhou.widget.GestureRelativeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;
import p577fg.C33057a;
import p577fg.C33058b;
import p577fg.InterfaceC33062f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ContentCenterMainActivity extends DefaultActivity implements View.OnClickListener, AbsListView.OnScrollListener, GestureDetector.OnGestureListener, ServiceConnection, C11485b.e {

    /* renamed from: D */
    public static final int f39196D = 50;

    /* renamed from: E */
    public static final int f39197E = 50;

    /* renamed from: B */
    public InterfaceC33062f f39199B;

    /* renamed from: a */
    public Context f39201a;

    /* renamed from: b */
    public View f39202b;

    /* renamed from: c */
    public TextView f39203c;

    /* renamed from: d */
    public ImageView f39204d;

    /* renamed from: e */
    public ListView f39205e;

    /* renamed from: f */
    public View f39206f;

    /* renamed from: g */
    public C11486c f39207g;

    /* renamed from: h */
    public C11485b f39208h;

    /* renamed from: i */
    public Animation f39209i;

    /* renamed from: j */
    public Animation f39210j;

    /* renamed from: k */
    public Animation f39211k;

    /* renamed from: l */
    public Animation f39212l;

    /* renamed from: m */
    public C33057a f39213m;

    /* renamed from: n */
    public List<RssCataInfo> f39214n;

    /* renamed from: o */
    public List<RssChannelInfo> f39215o;

    /* renamed from: p */
    public C41951d f39216p;

    /* renamed from: q */
    public RssCataInfo f39217q;

    /* renamed from: s */
    public RssCloudService.BinderC21835c f39219s;

    /* renamed from: u */
    public ArrayList<View> f39221u;

    /* renamed from: v */
    public GestureRelativeLayout f39222v;

    /* renamed from: x */
    public boolean f39224x;

    /* renamed from: y */
    public GestureDetector f39225y;

    /* renamed from: z */
    public boolean f39226z;

    /* renamed from: r */
    public final int f39218r = 0;

    /* renamed from: t */
    public int f39220t = 1;

    /* renamed from: w */
    public final String f39223w = ContentCenterMainActivity.class.getSimpleName();

    /* renamed from: A */
    public C33058b f39198A = null;

    /* renamed from: C */
    public C25836a f39200C = C25836a.m105597h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$a */
    public class C11461a extends AnimationAnimationListenerC23400a {

        /* renamed from: a */
        public final /* synthetic */ View f39227a;

        public C11461a(final View val$vSubContent) {
            this.f39227a = val$vSubContent;
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterMainActivity.this.m44040z5(this.f39227a);
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterMainActivity.this.f39224x = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$b */
    public class RunnableC11462b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ View val$vSubContent;

        public RunnableC11462b(final View val$vSubContent) {
            this.val$vSubContent = val$vSubContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentCenterMainActivity.this.f39222v.removeView(this.val$vSubContent);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$c */
    public class C11463c implements InterfaceC41779f {

        /* renamed from: a */
        public final /* synthetic */ String f39229a;

        public C11463c(final String val$path) {
            this.f39229a = val$path;
        }

        @Override // p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f39229a);
                ContentCenterMainActivity.this.f39208h.notifyDataSetChanged();
            }
        }

        @Override // p1135yv.InterfaceC41779f
        public void onCancelled(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onStarted(String imageUri, View view) {
        }

        @Override // p1135yv.InterfaceC41779f
        public void onFailed(String imageUri, View view, LoadingException loadingException) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$d */
    public class C11464d implements AbsListView.OnScrollListener {
        public C11464d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (firstVisibleItem == 0) {
                ContentCenterMainActivity.this.f39226z = true;
            } else {
                ContentCenterMainActivity.this.f39226z = false;
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$e */
    public class C11465e implements AdapterView.OnItemClickListener {
        public C11465e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (ContentCenterMainActivity.this.m44039y5()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            ContentCenterMainActivity contentCenterMainActivity = ContentCenterMainActivity.this;
            if (!contentCenterMainActivity.f39224x) {
                contentCenterMainActivity.f39217q = (RssCataInfo) contentCenterMainActivity.f39214n.get(position);
                if (ContentCenterMainActivity.this.f39217q.getResourceType() == 5) {
                    ContentCenterMainActivity contentCenterMainActivity2 = ContentCenterMainActivity.this;
                    contentCenterMainActivity2.m44036v5(contentCenterMainActivity2.m44034t5(5));
                }
                if (ContentCenterMainActivity.this.m44033s5() != null && ContentCenterMainActivity.this.m44033s5().f39248f != null) {
                    ContentCenterMainActivity.this.m44033s5().f39248f.setText(ContentCenterMainActivity.this.f39207g.getItem(position).getCataName());
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$f */
    public class C11466f extends GestureDetectorOnGestureListenerC26105k {
        public C11466f(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: f */
        public boolean mo44041f() {
            if (ContentCenterMainActivity.this.f39221u.size() > 1) {
                ContentCenterMainActivity.this.m44031C5(false);
            }
            return super.mo44041f();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$g */
    public class C11467g extends C26058b {
        public C11467g() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterMainActivity.this.f39206f.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterMainActivity.this.f39207g.m44124b();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterMainActivity.this.f39207g.m44123a((RssCataInfo) obj);
            ContentCenterMainActivity.this.f39207g.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$h */
    public class C11468h extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11473m f39235a;

        public C11468h(final C11473m val$holder) {
            this.f39235a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterMainActivity.this.f39208h.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11473m c11473m = this.f39235a;
            if (iM168784e > c11473m.f39245c) {
                c11473m.f39246d = false;
            } else {
                c11473m.f39249g.removeFooterView(c11473m.f39252j);
            }
            View view = this.f39235a.f39247e;
            if (view != null) {
                view.setVisibility(8);
            }
            this.f39235a.f39251i = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ContentCenterMainActivity.this.f39208h.m44114s();
            this.f39235a.f39249g.setFooterDividersEnabled(false);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterMainActivity.this.m44030A5(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$i */
    public class C11469i implements InterfaceC33062f {

        /* renamed from: a */
        public final /* synthetic */ C11473m f39237a;

        public C11469i(final C11473m val$holder) {
            this.f39237a = val$holder;
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: a */
        public void mo44042a() {
            ContentCenterMainActivity contentCenterMainActivity = ContentCenterMainActivity.this;
            contentCenterMainActivity.f39198A.m106456f(C21883s.m86796N7(contentCenterMainActivity.f39217q.getCataId(), 5, this.f39237a.f39245c));
        }

        @Override // p577fg.InterfaceC33062f
        /* renamed from: b */
        public void mo44043b() {
            ContentCenterMainActivity.this.f39198A.m106455d(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$j */
    public class C11470j implements AdapterView.OnItemClickListener {
        public C11470j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {
            NBSActionInstrumentation.onItemClickEnter(arg1, position);
            if (position >= ContentCenterMainActivity.this.f39215o.size()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            RssChannelInfo rssChannelInfo = (RssChannelInfo) ContentCenterMainActivity.this.f39215o.get(position);
            Intent intent = new Intent(ContentCenterMainActivity.this.f39201a, (Class<?>) RssChannelContentActivity.class);
            intent.putExtra("channelInfo", rssChannelInfo);
            intent.putExtra("from", "contentCenter");
            intent.putExtra("position", position);
            intent.putExtra("cataId", ContentCenterMainActivity.this.f39217q.getCataId());
            ContentCenterMainActivity.this.startActivityForResult(intent, 0);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$k */
    public class C11471k extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ C11473m f39240a;

        public C11471k(final C11473m val$holder) {
            this.f39240a = val$holder;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ContentCenterMainActivity.this.f39208h.notifyDataSetChanged();
            C41663s c41663s = (C41663s) obj;
            int iM168784e = c41663s.m168784e();
            C11473m c11473m = this.f39240a;
            if (iM168784e > c11473m.f39245c) {
                c11473m.f39246d = false;
            }
            RelativeLayout relativeLayout = c11473m.f39250h;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            this.f39240a.f39251i = c41663s.m168782c();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            ContentCenterMainActivity.this.m44030A5(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$l */
    public class C11472l extends AnimationAnimationListenerC23400a {
        public C11472l() {
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            ContentCenterMainActivity contentCenterMainActivity = ContentCenterMainActivity.this;
            contentCenterMainActivity.f39224x = false;
            if (contentCenterMainActivity.f39199B != null) {
                ContentCenterMainActivity.this.f39199B.mo44042a();
            }
        }

        @Override // com.chaoxing.mobile.widget.AnimationAnimationListenerC23400a, android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            ContentCenterMainActivity.this.f39224x = true;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        return false;
    }

    /* renamed from: q5 */
    public void m44032q5(C11473m holder) {
        holder.f39246d = false;
        holder.f39247e = null;
        holder.f39250h = null;
        holder.f39244b = true;
    }

    private void injectViews() {
        this.f39222v = (GestureRelativeLayout) findViewById(C8207R.id.subscriptionContentConter);
        this.f39202b = findViewById(C8207R.id.llContentCenter);
        this.f39203c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f39205e = (ListView) findViewById(C8207R.id.lvContent);
        this.f39204d = (ImageView) findViewById(C8207R.id.btnDone);
        this.f39206f = findViewById(C8207R.id.pbContentWait);
    }

    /* renamed from: A5 */
    public final void m44030A5(Object obj) {
        RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
        this.f39208h.m44113r(rssChannelInfo);
        if (rssChannelInfo.getImgUrl() == null || rssChannelInfo.getImgUrl().equals("") || rssChannelInfo.getUuid() == null || rssChannelInfo.getUuid().equals("")) {
            return;
        }
        String strM4694c = C3030c.m4694c(rssChannelInfo.getImgUrl());
        if (C26117w.m106865q(strM4694c) || new File(strM4694c).exists()) {
            return;
        }
        this.f39200C.m105607l(rssChannelInfo.getImgUrl(), new C11463c(strM4694c));
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: B0 */
    public void mo43947B0(RssChannelInfo channelInfo, long folderId) {
        RssCloudService.BinderC21835c binderC21835c = this.f39219s;
        if (binderC21835c != null) {
            binderC21835c.m86338b(this.f39217q.getCataId(), channelInfo.getUuid(), channelInfo.getChannel(), channelInfo.getResourceType());
        }
        C26112r.m106749c(this.f39201a);
    }

    /* renamed from: C5 */
    public final void m44031C5(boolean show) {
        if (this.f39224x) {
            return;
        }
        View view = this.f39221u.get(r0.size() - 1);
        View view2 = this.f39221u.get(r1.size() - 2);
        if (show) {
            view.setVisibility(0);
            view.startAnimation(this.f39209i);
            this.f39209i.setAnimationListener(new C11472l());
            view2.startAnimation(this.f39212l);
            return;
        }
        view.clearAnimation();
        view.startAnimation(this.f39210j);
        this.f39210j.setAnimationListener(new C11461a(view));
        view2.startAnimation(this.f39211k);
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: d0 */
    public void mo43948d0(RssChannelInfo channelInfo) {
        RssCloudService.BinderC21835c binderC21835c = this.f39219s;
        if (binderC21835c == null || channelInfo == null) {
            return;
        }
        binderC21835c.m86340d(channelInfo.getCataId(), channelInfo.getUuid(), channelInfo.getResourceType());
        String strM4697f = C3030c.m4697f(channelInfo.getImgUrl());
        if (C26117w.m106867s(strM4697f)) {
            return;
        }
        File file = new File(strM4697f);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (this.f39226z && this.f39221u.size() == 1) {
            this.f39225y.onTouchEvent(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 0 || data == null) {
            return;
        }
        boolean booleanExtra = data.getBooleanExtra("isAdded", false);
        int intExtra = data.getIntExtra("position", -1);
        RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
        if (booleanExtra) {
            if (intExtra > -1) {
                this.f39215o.get(intExtra).setAddState(2);
            } else if (rssChannelInfo != null) {
                String uuid = rssChannelInfo.getUuid();
                for (int i11 = 0; i11 < this.f39215o.size(); i11++) {
                    RssChannelInfo rssChannelInfo2 = this.f39215o.get(i11);
                    if (rssChannelInfo2.getUuid() == uuid || rssChannelInfo2.getUuid().equals(uuid)) {
                        rssChannelInfo2.setAddState(2);
                        break;
                    }
                }
            }
            this.f39208h.m44107A(true);
            this.f39208h.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f39221u.size() <= 1) {
            super.onBackPressed();
            return;
        }
        InterfaceC33062f interfaceC33062f = this.f39199B;
        if (interfaceC33062f != null) {
            interfaceC33062f.mo44043b();
        }
        m44031C5(false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
        if (this.f39221u.size() > 0 && e12 != null && e22 != null) {
            boolean z11 = e22.getX() - e12.getX() > Math.abs(e22.getY() - e12.getY());
            if (e22.getX() - e12.getX() > 50.0f && Math.abs(velocityX) > 50.0f && z11) {
                onBackPressed();
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        C11473m c11473m = (C11473m) view.getTag();
        if (totalItemCount > 1) {
            if ((firstVisibleItem > 0 || totalItemCount - 1 == c11473m.f39251i) && visibleItemCount + firstVisibleItem == totalItemCount && !c11473m.f39246d) {
                c11473m.f39246d = true;
                m44037w5(c11473m);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f39219s = (RssCloudService.BinderC21835c) service;
    }

    /* renamed from: s5 */
    public final C11473m m44033s5() {
        return (C11473m) this.f39221u.get(r0.size() - 1).getTag();
    }

    /* renamed from: t5 */
    public final C11473m m44034t5(int channel) {
        this.f39215o = new ArrayList();
        C11485b c11485b = new C11485b(this.f39201a, this.f39215o);
        this.f39208h = c11485b;
        c11485b.m44108B(channel);
        this.f39208h.m44109C(this.f39216p);
        this.f39208h.m44112F(this);
        C11473m c11473mM44035u5 = m44035u5();
        c11473mM44035u5.f39249g.setAdapter((ListAdapter) this.f39208h);
        c11473mM44035u5.f39249g.setOnItemClickListener(new C11470j());
        return c11473mM44035u5;
    }

    /* renamed from: u5 */
    public final C11473m m44035u5() {
        C11473m c11473m = new C11473m(this, null);
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.content_center_sublist, (ViewGroup) null);
        c11473m.f39248f = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
        c11473m.f39249g = (ListView) viewInflate.findViewById(C8207R.id.lvContent);
        c11473m.f39243a = (Button) viewInflate.findViewById(C8207R.id.addLibrary);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.pbSubContentWait);
        c11473m.f39247e = viewFindViewById;
        viewFindViewById.setVisibility(0);
        View viewInflate2 = LayoutInflater.from(this).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        c11473m.f39252j = viewInflate2;
        c11473m.f39250h = (RelativeLayout) viewInflate2.findViewById(C8207R.id.rlWaitMore);
        ((Button) c11473m.f39252j.findViewById(C8207R.id.btnMore)).setVisibility(8);
        c11473m.f39250h.setVisibility(8);
        c11473m.f39249g.addFooterView(c11473m.f39252j);
        c11473m.f39249g.setTag(c11473m);
        c11473m.f39249g.setFooterDividersEnabled(false);
        c11473m.f39249g.setOnScrollListener(this);
        viewInflate.setTag(c11473m);
        this.f39222v.addView(viewInflate);
        this.f39221u.add(viewInflate);
        return c11473m;
    }

    /* renamed from: v5 */
    public void m44036v5(final C11473m holder) {
        C33058b c33058b = this.f39198A;
        if (c33058b != null) {
            c33058b.m106455d(true);
        }
        C33058b c33058b2 = new C33058b(this.f39201a);
        this.f39198A = c33058b2;
        c33058b2.mo890t(new C11468h(holder));
        this.f39198A.m134322x(this.f39216p);
        this.f39199B = new C11469i(holder);
        m44031C5(true);
    }

    /* renamed from: w5 */
    public final void m44037w5(C11473m holder) {
        RssCataInfo rssCataInfo = this.f39217q;
        if (rssCataInfo == null || rssCataInfo.getResourceType() != 5) {
            return;
        }
        m44038x5(holder);
    }

    /* renamed from: x5 */
    public void m44038x5(final C11473m holder) {
        holder.f39250h.setVisibility(0);
        C33058b c33058b = new C33058b(this.f39201a);
        c33058b.m134322x(this.f39216p);
        c33058b.mo890t(new C11471k(holder));
        holder.f39245c++;
        c33058b.m106456f(this.f39217q.getResourceType() != 9 ? C21883s.m86796N7(this.f39217q.getCataId(), 5, holder.f39245c) : C8510b0.f27876J);
    }

    /* renamed from: y5 */
    public boolean m44039y5() {
        boolean zM137136l = C33960f.m137136l(this.f39201a);
        if (!zM137136l) {
            C6518a.m23605j(this.f39201a, C25727R.string.message_no_network).m23623s();
        }
        return !zM137136l;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnDone) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.content_center_main);
        this.f39201a = this;
        injectViews();
        this.f39216p = C41951d.m169865o(getApplicationContext());
        this.f39209i = AnimationUtils.loadAnimation(this, C8207R.anim.slide_in_right);
        this.f39210j = AnimationUtils.loadAnimation(this, C25727R.anim.slide_out_right);
        this.f39211k = AnimationUtils.loadAnimation(this, C25727R.anim.scale_in_left);
        this.f39212l = AnimationUtils.loadAnimation(this, C25727R.anim.scale_out_left);
        this.f39203c.setText("内容中心");
        this.f39204d.setOnClickListener(this);
        ArrayList<View> arrayList = new ArrayList<>();
        this.f39221u = arrayList;
        arrayList.add(this.f39202b);
        this.f39214n = new ArrayList();
        C11486c c11486c = new C11486c(this, this.f39214n);
        this.f39207g = c11486c;
        this.f39205e.setAdapter((ListAdapter) c11486c);
        this.f39205e.setOnScrollListener(new C11464d());
        this.f39205e.setOnItemClickListener(new C11465e());
        GestureDetector gestureDetector = new GestureDetector(this, new C11466f(this));
        this.f39225y = gestureDetector;
        this.f39222v.setGestureDetector(gestureDetector);
        C33057a c33057a = new C33057a(this);
        this.f39213m = c33057a;
        c33057a.mo890t(new C11467g());
        this.f39213m.m106456f(new Void[0]);
        bindService(new Intent(this, (Class<?>) RssCloudService.class), this, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unbindService(this);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C26112r.m106754e0(this.f39201a);
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C26112r.m106774o0(this.f39201a);
    }

    /* renamed from: z5 */
    public final void m44040z5(final View vSubContent) {
        m44032q5((C11473m) vSubContent.getTag());
        new Handler().post(new RunnableC11462b(vSubContent));
        this.f39224x = false;
        this.f39221u.remove(vSubContent);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.ui.ContentCenterMainActivity$m */
    public class C11473m {

        /* renamed from: a */
        public Button f39243a;

        /* renamed from: b */
        public boolean f39244b;

        /* renamed from: c */
        public int f39245c;

        /* renamed from: d */
        public boolean f39246d;

        /* renamed from: e */
        public View f39247e;

        /* renamed from: f */
        public TextView f39248f;

        /* renamed from: g */
        public ListView f39249g;

        /* renamed from: h */
        public RelativeLayout f39250h;

        /* renamed from: i */
        public int f39251i;

        /* renamed from: j */
        public View f39252j;

        public C11473m() {
            this.f39244b = false;
            this.f39245c = 1;
            this.f39246d = true;
        }

        public /* synthetic */ C11473m(ContentCenterMainActivity contentCenterMainActivity, C11464d c11464d) {
            this();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e11) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e11) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
