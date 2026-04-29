package com.chaoxing.mobile.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p434rd.PageIndicatorView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PromotionActivity extends BaseActivity {

    /* renamed from: l */
    public static String f26907l = "promotionData";

    /* renamed from: m */
    public static final int f26908m = 8193;

    /* renamed from: a */
    public ViewPager f26909a;

    /* renamed from: b */
    public PageIndicatorView f26910b;

    /* renamed from: c */
    public View f26911c;

    /* renamed from: d */
    public TextView f26912d;

    /* renamed from: e */
    public C8214Ad f26913e;

    /* renamed from: f */
    public GestureDetector f26914f;

    /* renamed from: g */
    public boolean f26915g;

    /* renamed from: h */
    public List<Runnable> f26916h = new ArrayList();

    /* renamed from: i */
    public View.OnClickListener f26917i = new ViewOnClickListenerC8233c();

    /* renamed from: j */
    public GestureDetector.OnGestureListener f26918j = new C8234d();

    /* renamed from: k */
    public View.OnClickListener f26919k = new ViewOnClickListenerC8235e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PromotionActivity$a */
    public class RunnableC8231a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8231a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!PromotionActivity.this.isFinishing()) {
                PromotionActivity.this.f26911c.setVisibility(0);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PromotionActivity$b */
    public class RunnableC8232b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8232b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            PromotionActivity.this.m31576e5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PromotionActivity$c */
    public class ViewOnClickListenerC8233c implements View.OnClickListener {
        public ViewOnClickListenerC8233c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.jump_view) {
                PromotionActivity.this.m31576e5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionActivity$d */
    public class C8234d extends GestureDetector.SimpleOnGestureListener {
        public C8234d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            if (PromotionActivity.this.f26909a.getCurrentItem() == PromotionActivity.this.f26909a.getAdapter().getCount() - 1) {
                int iM23592a = (int) C6514d.m23592a(PromotionActivity.this, 20.0f);
                if (Math.abs(e12.getX() - e22.getX()) > Math.abs(e12.getY() - e22.getY()) && ((e12.getX() - e22.getX() <= (-iM23592a) || e12.getX() - e22.getX() >= iM23592a) && e12.getX() - e22.getX() >= iM23592a)) {
                    PromotionActivity.this.m31576e5();
                    return true;
                }
            }
            return super.onFling(e12, e22, velocityX, velocityY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PromotionActivity$e */
    public class ViewOnClickListenerC8235e implements View.OnClickListener {
        public ViewOnClickListenerC8235e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!CommonUtils.isFastClick()) {
                Intent intentM31577h5 = PromotionActivity.this.m31577h5();
                if (intentM31577h5 == null) {
                    PromotionActivity.this.m31576e5();
                } else {
                    PromotionActivity.this.getWeakHandler().removeCallbacksAndMessages(null);
                    if (AccountManager.m97946E().m98012c0()) {
                        PromotionActivity promotionActivity = PromotionActivity.this;
                        promotionActivity.startActivities(new Intent[]{promotionActivity.m31575g5(), PromotionActivity.this.m31574f5(), intentM31577h5});
                        PromotionActivity promotionActivity2 = PromotionActivity.this;
                        int i11 = C6447R.anim.cx_empty;
                        promotionActivity2.overridePendingTransition(i11, i11);
                    } else {
                        PromotionActivity promotionActivity3 = PromotionActivity.this;
                        promotionActivity3.startActivities(new Intent[]{promotionActivity3.m31575g5(), intentM31577h5});
                        PromotionActivity promotionActivity4 = PromotionActivity.this;
                        int i12 = C6447R.anim.cx_empty;
                        promotionActivity4.overridePendingTransition(i12, i12);
                    }
                    PromotionActivity.this.finish();
                }
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionActivity$f */
    public class C8236f extends PagerAdapter {

        /* renamed from: a */
        public Context f26923a;

        /* renamed from: b */
        public List<ImageView> f26924b;

        /* renamed from: c */
        public List<String> f26925c;

        public C8236f(Context context, List<ImageView> imageViewList, List<String> imageList) {
            this.f26923a = context;
            this.f26924b = imageViewList;
            this.f26925c = imageList;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView(this.f26924b.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f26924b.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            ImageView imageView = this.f26924b.get(position);
            container.addView(imageView);
            C26119y.m106940p(this.f26923a, this.f26925c.get(position), imageView);
            imageView.setOnClickListener(PromotionActivity.this.f26919k);
            return imageView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object object) {
            return view == object;
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public int getBaseStatusBarColor() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public Intent m31575g5() {
        return new Intent(this, (Class<?>) MainTabActivity.class);
    }

    private void initView() throws Resources.NotFoundException {
        this.f26909a = (ViewPager) findViewById(C8207R.id.vp_promotion);
        ArrayList arrayList = new ArrayList();
        List<String> splashImageList = this.f26913e.getSplashImageList(this);
        for (int i11 = 0; i11 < splashImageList.size(); i11++) {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            arrayList.add(imageView);
        }
        this.f26909a.setOffscreenPageLimit(arrayList.size());
        this.f26909a.setAdapter(new C8236f(this, arrayList, this.f26913e.getSplashImageList(this)));
        this.f26910b = (PageIndicatorView) findViewById(C8207R.id.page_indicator);
        if (splashImageList.size() <= 1) {
            this.f26910b.setVisibility(8);
        }
        this.f26912d = (TextView) findViewById(C8207R.id.btn_jump);
        View viewFindViewById = findViewById(C8207R.id.jump_view);
        this.f26911c = viewFindViewById;
        viewFindViewById.setVisibility(4);
        getWeakHandler().postDelayed(new RunnableC8231a(), 300L);
        this.f26911c.setOnClickListener(this.f26917i);
        m31578i5((int) ((this.f26913e.getExpire() <= System.currentTimeMillis() || this.f26913e.getDuration() <= 0) ? 3L : this.f26913e.getDuration() / 1000));
    }

    /* renamed from: h5 */
    public final Intent m31577h5() {
        int adType = this.f26913e.getAdType();
        Intent intent = null;
        if (adType == 0) {
            String link = this.f26913e.getLink();
            String title = this.f26913e.getTitle();
            if (!C26117w.m106865q(link)) {
                WebViewerParams webViewerParams = new WebViewerParams();
                webViewerParams.setUrl(link);
                if (!C26117w.m106867s(title)) {
                    webViewerParams.setTitle(title);
                }
                webViewerParams.setUseClientTool(1);
                Intent intent2 = new Intent(this, (Class<?>) WebAppViewerActivity.class);
                intent2.putExtra("webViewerParams", webViewerParams);
                return intent2;
            }
        } else if (adType == 1) {
            String groupId = this.f26913e.getGroupId();
            String topicId = this.f26913e.getTopicId();
            try {
                if (!C26117w.m106865q(groupId) && !C26117w.m106865q(topicId) && !AccountManager.m97946E().m98012c0()) {
                    Bundle bundle = new Bundle();
                    bundle.putString("groupId", groupId);
                    bundle.putLong("topicId", Long.parseLong(topicId));
                    bundle.putInt("from", 2);
                    Intent intent3 = new Intent(this, (Class<?>) TopicBodyActivity.class);
                    try {
                        intent3.putExtra("args", bundle);
                        return intent3;
                    } catch (Exception e11) {
                        e = e11;
                        intent = intent3;
                        e.printStackTrace();
                        return intent;
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
        } else if (adType == 2) {
            String noteUid = this.f26913e.getNoteUid();
            String noteCid = this.f26913e.getNoteCid();
            if (!C26117w.m106865q(noteUid) && !C26117w.m106865q(noteCid) && !AccountManager.m97946E().m98012c0()) {
                Intent intent4 = new Intent(this, (Class<?>) ShowNoteActivity.class);
                intent4.putExtra("uId", noteUid);
                intent4.putExtra("noteId", noteCid);
                intent4.putExtra("edit", 1);
                return intent4;
            }
        }
        return null;
    }

    /* renamed from: i5 */
    public final void m31578i5(int duration) {
        if (this.f26913e.getImgs().size() > 1) {
            this.f26912d.setText("跳过");
            return;
        }
        this.f26912d.setText("跳过" + duration + "s");
        if (duration > 0) {
            Message message = new Message();
            message.what = 8193;
            message.arg1 = duration - 1;
            getWeakHandler().sendMessageDelayed(message, 1000L);
            return;
        }
        if (this.f26915g) {
            m31576e5();
        } else {
            this.f26916h.add(new RunnableC8232b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public Intent m31574f5() {
        return AccountManager.m97946E().m97995S();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f26914f.onTouchEvent(ev2)) {
            ev2.setAction(3);
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: e5 */
    public final void m31576e5() {
        getWeakHandler().removeCallbacksAndMessages(null);
        if (AccountManager.m97946E().m98012c0()) {
            startActivities(new Intent[]{m31575g5(), m31574f5()});
        } else {
            startActivity(m31575g5());
        }
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void handleMessage(Message msg) {
        super.handleMessage(msg);
        if (msg.what != 8193) {
            return;
        }
        m31578i5(msg.arg1);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
        }
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_promotion);
        C8121c.m31110c(this).m31129n(false);
        C8214Ad c8214Ad = (C8214Ad) getIntent().getExtras().getParcelable(f26907l);
        this.f26913e = c8214Ad;
        if (c8214Ad != null && !c8214Ad.getSplashImageList(this).isEmpty()) {
            initView();
            this.f26914f = new GestureDetector(this, this.f26918j);
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            m31576e5();
            NBSAppInstrumentation.activityCreateEndIns();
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
        this.f26915g = false;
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
        this.f26915g = true;
        if (!this.f26916h.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f26916h);
            this.f26916h.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                getWeakHandler().post((Runnable) it.next());
            }
        }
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

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }
}
