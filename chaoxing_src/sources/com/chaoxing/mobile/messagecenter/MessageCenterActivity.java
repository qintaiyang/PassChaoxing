package com.chaoxing.mobile.messagecenter;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MessageCenterActivity extends DefaultFragmentActivity implements View.OnClickListener {

    /* renamed from: t */
    public static final String f61262t = "MessageCenterActivity";

    /* renamed from: a */
    public Handler f61263a;

    /* renamed from: b */
    public C17163b f61264b;

    /* renamed from: c */
    public List<MessageCategory> f61265c;

    /* renamed from: e */
    public List<View> f61267e;

    /* renamed from: f */
    public List<TextView> f61268f;

    /* renamed from: g */
    public List<Integer> f61269g;

    /* renamed from: h */
    public List<Fragment> f61270h;

    /* renamed from: i */
    public View f61271i;

    /* renamed from: j */
    public View f61272j;

    /* renamed from: k */
    public LayoutInflater f61273k;

    /* renamed from: l */
    public HorizontalScrollView f61274l;

    /* renamed from: m */
    public LinearLayout f61275m;

    /* renamed from: n */
    public LinearLayout f61276n;

    /* renamed from: o */
    public ViewPager f61277o;

    /* renamed from: p */
    public ImageView f61278p;

    /* renamed from: q */
    public PopupWindow f61279q;

    /* renamed from: s */
    public String f61281s;

    /* renamed from: d */
    public int f61266d = 0;

    /* renamed from: r */
    public int f61280r = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$a */
    public class ViewOnClickListenerC17146a implements View.OnClickListener {
        public ViewOnClickListenerC17146a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MessageCenterActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$b */
    public class ViewOnClickListenerC17147b implements View.OnClickListener {
        public ViewOnClickListenerC17147b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MessageCenterActivity.this.m66494F5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$c */
    public class RunnableC17148c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17148c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                strM135959g = C33627c.m135959g(C21883s.m87246s5(MessageCenterActivity.this));
            } catch (Exception e11) {
                e11.printStackTrace();
                MessageCenterActivity.this.f61263a.sendEmptyMessage(2);
            }
            if (strM135959g != null && !strM135959g.trim().equals("")) {
                JSONObject jSONObject = new JSONObject(strM135959g);
                if (jSONObject.optInt("result", 0) != 1) {
                    MessageCenterActivity.this.f61263a.obtainMessage(2, jSONObject.optString("errorMsg", MessageCenterActivity.this.getString(C25727R.string.loading_failed))).sendToTarget();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                int iOptInt = jSONObjectOptJSONObject.optInt("page", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("pageSize", 0);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("totalCount", 0);
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("results");
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject2 != null) {
                        MessageCategory messageCategory = new MessageCategory();
                        messageCategory.setPage(iOptInt);
                        messageCategory.setPageSize(iOptInt2);
                        messageCategory.setTotalCount(iOptInt3);
                        messageCategory.setId(jSONObjectOptJSONObject2.optInt("id", 0));
                        messageCategory.setName(jSONObjectOptJSONObject2.optString("name", null));
                        messageCategory.setNeedLogin(jSONObjectOptJSONObject2.optInt("needLogin", 0));
                        messageCategory.setUnitId(MessageCenterActivity.this.f61281s);
                        if (messageCategory.getId() != 0 && messageCategory.getName() != null) {
                            arrayList.add(messageCategory);
                        }
                    }
                }
                MessageCenterActivity.this.f61263a.obtainMessage(1, arrayList).sendToTarget();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            MessageCenterActivity.this.f61263a.obtainMessage(2, MessageCenterActivity.this.getString(C25727R.string.loading_failed)).sendToTarget();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$d */
    public class RunnableC17149d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17149d() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            MessageCenterActivity.this.m66498x5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$e */
    public class ViewOnClickListenerC17150e implements View.OnClickListener {

        /* renamed from: a */
        public int f61284a;

        public ViewOnClickListenerC17150e(int position) {
            this.f61284a = position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MessageCenterActivity.this.f61277o.setCurrentItem(this.f61284a, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$f */
    public class C17151f extends FragmentPagerAdapter {

        /* renamed from: a */
        public List<Fragment> f61286a;

        public C17151f(FragmentManager fm2, List<Fragment> fragmentList) {
            super(fm2);
            this.f61286a = fragmentList;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f61286a.size();
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            return this.f61286a.get(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    @SuppressLint({"HandlerLeak"})
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$g */
    public class HandlerC17152g extends Handler {
        public static final int WHAT_LOAD_CATEGORY_FAILED = 2;
        public static final int WHAT_LOAD_CATEGORY_SUCCESS = 1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC17152g() {
        }

        public /* synthetic */ HandlerC17152g(MessageCenterActivity messageCenterActivity, ViewOnClickListenerC17146a viewOnClickListenerC17146a) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    MessageCenterActivity.this.f61271i.setVisibility(8);
                    if (MessageCenterActivity.this.f61265c == null || MessageCenterActivity.this.f61265c.isEmpty()) {
                        Object obj = msg.obj;
                        if (obj != null) {
                            C6518a.m23606k(MessageCenterActivity.this, (String) obj).m23623s();
                        }
                        MessageCenterActivity.this.f61272j.setVisibility(0);
                    }
                }
            } else {
                synchronized (MessageCenterActivity.this) {
                    try {
                        MessageCenterActivity.this.f61271i.setVisibility(8);
                        List list = (List) msg.obj;
                        if (list != null && !list.isEmpty()) {
                            if (MessageCenterActivity.this.f61265c.isEmpty()) {
                                MessageCenterActivity.this.f61265c.addAll(list);
                                MessageCenterActivity.this.m66491A5();
                                Iterator it = MessageCenterActivity.this.f61265c.iterator();
                                while (it.hasNext()) {
                                    MessageCenterActivity.this.f61264b.m66563k((MessageCategory) it.next());
                                }
                            } else {
                                if (MessageCenterActivity.this.f61265c.size() == list.size()) {
                                    for (int i12 = 0; i12 < MessageCenterActivity.this.f61265c.size(); i12++) {
                                        if (MessageCenterActivity.this.m66497v5((MessageCategory) MessageCenterActivity.this.f61265c.get(i12), (MessageCategory) list.get(i12))) {
                                        }
                                    }
                                }
                                MessageCenterActivity.this.f61264b.m66553a(MessageCenterActivity.this.f61281s);
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    MessageCenterActivity.this.f61264b.m66563k((MessageCategory) it2.next());
                                }
                                for (int i13 = 0; i13 < MessageCenterActivity.this.f61265c.size(); i13++) {
                                    MessageCategory messageCategory = (MessageCategory) MessageCenterActivity.this.f61265c.get(i13);
                                    for (int i14 = 0; i14 < list.size(); i14++) {
                                        if (messageCategory.getId() == ((MessageCategory) list.get(i14)).getId()) {
                                            break;
                                        }
                                    }
                                }
                                MessageCenterActivity.this.f61265c.clear();
                                MessageCenterActivity.this.f61265c.addAll(list);
                                MessageCenterActivity.this.m66491A5();
                            }
                        }
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageCenterActivity$h */
    public class C17153h implements ViewPager.OnPageChangeListener {
        public C17153h() {
        }

        public /* synthetic */ C17153h(MessageCenterActivity messageCenterActivity, ViewOnClickListenerC17146a viewOnClickListenerC17146a) {
            this();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            if (position < 0 || position >= MessageCenterActivity.this.f61267e.size()) {
                return;
            }
            if (MessageCenterActivity.this.f61269g == null || MessageCenterActivity.this.f61269g.isEmpty()) {
                MessageCenterActivity messageCenterActivity = MessageCenterActivity.this;
                messageCenterActivity.f61266d = messageCenterActivity.f61274l.getWidth();
                MessageCenterActivity.this.f61269g = new ArrayList();
                for (int i11 = 0; i11 < MessageCenterActivity.this.f61267e.size(); i11++) {
                    MessageCenterActivity.this.f61269g.add(Integer.valueOf(((View) MessageCenterActivity.this.f61267e.get(i11)).getWidth()));
                }
            }
            if (position > MessageCenterActivity.this.f61280r) {
                int iIntValue = 0;
                for (int i12 = 0; i12 <= position; i12++) {
                    iIntValue += ((Integer) MessageCenterActivity.this.f61269g.get(i12)).intValue();
                }
                if (position < MessageCenterActivity.this.f61267e.size() - 1) {
                    iIntValue += ((Integer) MessageCenterActivity.this.f61269g.get(position + 1)).intValue() / 2;
                }
                if (iIntValue > MessageCenterActivity.this.f61266d) {
                    MessageCenterActivity.this.f61274l.smoothScrollTo(iIntValue - MessageCenterActivity.this.f61266d, 0);
                }
            } else {
                int iIntValue2 = 0;
                for (int i13 = 0; i13 < position; i13++) {
                    iIntValue2 += ((Integer) MessageCenterActivity.this.f61269g.get(i13)).intValue();
                }
                if (position > 0) {
                    iIntValue2 -= ((Integer) MessageCenterActivity.this.f61269g.get(position - 1)).intValue() / 2;
                }
                if (iIntValue2 < MessageCenterActivity.this.f61266d) {
                    MessageCenterActivity.this.f61274l.smoothScrollTo(iIntValue2, 0);
                }
            }
            for (int i14 = 0; i14 < MessageCenterActivity.this.f61267e.size(); i14++) {
                ((View) MessageCenterActivity.this.f61267e.get(i14)).setBackgroundResource(C8207R.drawable.bg_message_center_category_normal);
                ((TextView) MessageCenterActivity.this.f61268f.get(i14)).setTextAppearance(MessageCenterActivity.this, C8207R.style.message_center_indicator_default);
            }
            ((View) MessageCenterActivity.this.f61267e.get(position)).setBackgroundResource(C8207R.drawable.bg_message_center_category_selector);
            ((TextView) MessageCenterActivity.this.f61268f.get(position)).setTextAppearance(MessageCenterActivity.this, C8207R.style.message_center_indicator_selected);
            MessageCenterActivity.this.f61280r = position;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int arg0) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int arg0, float arg1, int arg2) {
        }
    }

    /* renamed from: C5 */
    public final void m66492C5() throws Resources.NotFoundException {
        this.f61280r = 0;
        this.f61270h.clear();
        for (int i11 = 0; i11 < this.f61267e.size(); i11++) {
            MessageListFragment messageListFragment = new MessageListFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("category", this.f61265c.get(i11));
            messageListFragment.setArguments(bundle);
            this.f61270h.add(messageListFragment);
        }
        this.f61277o.setAdapter(new C17151f(getSupportFragmentManager(), this.f61270h));
        this.f61277o.setOnPageChangeListener(new C17153h(this, null));
    }

    private void initView() {
        ((TextView) findViewById(C8207R.id.tvTitle)).setText(C8207R.string.setting_message_center);
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnDone);
        this.f61278p = imageView;
        imageView.setVisibility(8);
        this.f61278p.setOnClickListener(new ViewOnClickListenerC17146a());
        this.f61274l = (HorizontalScrollView) findViewById(C8207R.id.hsvIndicator);
        this.f61275m = (LinearLayout) findViewById(C8207R.id.llIndication);
        this.f61276n = (LinearLayout) findViewById(C8207R.id.llIndication2);
        this.f61271i = findViewById(C8207R.id.pbLoading);
        View viewFindViewById = findViewById(C8207R.id.refresh);
        this.f61272j = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC17147b());
        this.f61277o = (ViewPager) findViewById(C8207R.id.vpMessage);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        button.setVisibility(0);
        button.setOnClickListener(this);
    }

    /* renamed from: w5 */
    private void m66490w5() throws Resources.NotFoundException {
        LinearLayout linearLayout = this.f61275m;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        LinearLayout linearLayout2 = this.f61276n;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        List<View> list = this.f61267e;
        if (list != null) {
            list.clear();
        }
        List<TextView> list2 = this.f61268f;
        if (list2 != null) {
            list2.clear();
        }
        List<Integer> list3 = this.f61269g;
        if (list3 != null) {
            list3.clear();
        }
        List<Fragment> list4 = this.f61270h;
        if (list4 != null) {
            list4.clear();
            ViewPager viewPager = this.f61277o;
            if (viewPager != null) {
                viewPager.setAdapter(new C17151f(getSupportFragmentManager(), this.f61270h));
            }
        }
        this.f61280r = 0;
    }

    /* renamed from: E5 */
    public boolean m66493E5() {
        PopupWindow popupWindow = this.f61279q;
        return popupWindow == null || !popupWindow.isShowing();
    }

    /* renamed from: F5 */
    public final void m66494F5() {
        this.f61272j.setVisibility(8);
        List<MessageCategory> list = this.f61265c;
        if (list == null || list.isEmpty()) {
            this.f61271i.setVisibility(0);
        }
        new Thread(new RunnableC17148c()).start();
    }

    /* renamed from: G5 */
    public final void m66495G5() throws Resources.NotFoundException {
        List<MessageCategory> listM66557e = this.f61264b.m66557e(this.f61281s);
        if (listM66557e == null || listM66557e.isEmpty()) {
            return;
        }
        this.f61265c.clear();
        this.f61265c.addAll(listM66557e);
        m66491A5();
    }

    /* renamed from: H5 */
    public void m66496H5() {
        View viewInflate = this.f61273k.inflate(C25727R.layout.wait_circle_bar_with_text, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C8207R.id.tvLoading)).setText(C25727R.string.loading);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        this.f61279q = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        this.f61279q.setOutsideTouchable(true);
        this.f61279q.showAtLocation(findViewById(C8207R.id.parent), 17, 0, 0);
        C6778g.m24682d().m24684b(this.f61279q);
    }

    /* renamed from: x5 */
    public final void m66498x5() throws Resources.NotFoundException {
        this.f61269g.clear();
        int width = this.f61274l.getWidth();
        this.f61266d = width;
        int iCeil = (int) Math.ceil(width / this.f61267e.size());
        int iMax = 0;
        for (View view : this.f61267e) {
            iMax = Math.max(iMax, view.getWidth());
            this.f61269g.add(Integer.valueOf(view.getWidth()));
        }
        int size = this.f61267e.size() * iMax;
        if (iMax > iCeil || size > this.f61274l.getWidth()) {
            this.f61276n.setVisibility(8);
            this.f61274l.setVisibility(0);
            this.f61274l.invalidate();
        } else {
            this.f61274l.setVisibility(8);
            this.f61276n.setWeightSum(this.f61267e.size());
            m66500z5(this.f61276n);
            for (View view2 : this.f61267e) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view2.getLayoutParams();
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
                view2.setLayoutParams(layoutParams);
            }
            this.f61276n.setVisibility(0);
            this.f61276n.invalidate();
        }
        m66492C5();
    }

    /* renamed from: y5 */
    public void m66499y5() {
        PopupWindow popupWindow = this.f61279q;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f61279q.dismiss();
    }

    /* renamed from: z5 */
    public final void m66500z5(LinearLayout llIndication) {
        this.f61275m.removeAllViews();
        this.f61276n.removeAllViews();
        this.f61267e.clear();
        this.f61268f.clear();
        for (int i11 = 0; i11 < this.f61265c.size(); i11++) {
            MessageCategory messageCategory = this.f61265c.get(i11);
            View viewInflate = this.f61273k.inflate(C8207R.layout.message_center_indicator, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvIndicator);
            if (i11 == 0) {
                viewInflate.setBackgroundResource(C8207R.drawable.bg_message_center_category_selector);
                textView.setTextAppearance(this, C8207R.style.message_center_indicator_selected);
            }
            textView.setText(messageCategory.getName());
            this.f61267e.add(viewInflate);
            this.f61268f.add(textView);
            viewInflate.setOnClickListener(new ViewOnClickListenerC17150e(i11));
            llIndication.addView(viewInflate);
        }
        llIndication.postInvalidate();
    }

    /* renamed from: A5 */
    public final void m66491A5() throws Resources.NotFoundException {
        m66490w5();
        List<MessageCategory> list = this.f61265c;
        if (list != null && !list.isEmpty()) {
            m66500z5(this.f61275m);
            this.f61263a.post(new RunnableC17149d());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnBack) {
            finish();
            overridePendingTransition(C25727R.anim.scale_in_left, C25727R.anim.slide_out_right);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_message_center);
        this.f61263a = new HandlerC17152g(this, null);
        this.f61281s = AccountManager.m97946E().m97969F().getFid();
        this.f61264b = new C17163b(this);
        this.f61273k = LayoutInflater.from(this);
        this.f61265c = new ArrayList();
        this.f61267e = new ArrayList();
        this.f61268f = new ArrayList();
        this.f61269g = new ArrayList();
        this.f61270h = new ArrayList();
        initView();
        m66495G5();
        m66494F5();
        NBSAppInstrumentation.activityCreateEndIns();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: v5 */
    public final boolean m66497v5(MessageCategory category1, MessageCategory category2) {
        if (category1.getId() != category2.getId() || !category1.getName().equals(category2.getName()) || category1.getNeedLogin() != category2.getNeedLogin()) {
            return false;
        }
        return true;
    }
}
