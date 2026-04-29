package com.chaoxing.mobile.opencourse.p241ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.opencourse.OpenCourseRecommendInfo;
import com.chaoxing.mobile.util.C22797u0;
import com.chaoxing.mobile.widget.ForbidenScrollListView;
import com.chaoxing.mobile.widget.GestureViewFlipper;
import com.chaoxing.mobile.widget.ScrollableTextView;
import com.chaoxing.mobile.widget.SelectBar4OpenCourse;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.opencourse.ui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC20274b extends BaseAdapter implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnTouchListener {

    /* renamed from: j */
    public static final String f74746j = "b";

    /* renamed from: k */
    public static final int f74747k = 0;

    /* renamed from: l */
    public static final int f74748l = 1;

    /* renamed from: b */
    public Context f74750b;

    /* renamed from: c */
    public LayoutInflater f74751c;

    /* renamed from: f */
    public ForbidenScrollListView f74754f;

    /* renamed from: a */
    public List<OpenCourseRecommendInfo> f74749a = new ArrayList();

    /* renamed from: d */
    public List<Boolean> f74752d = new ArrayList();

    /* renamed from: e */
    public List<Integer> f74753e = new ArrayList();

    /* renamed from: g */
    public C25836a f74755g = C25836a.m105597h();

    /* renamed from: h */
    public View.OnClickListener f74756h = new d();

    /* renamed from: i */
    public GestureViewFlipper.HandlerC23382a f74757i = new e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ OpenCourseRecommendInfo val$erYaInfo;

        public a(final OpenCourseRecommendInfo val$erYaInfo) {
            this.val$erYaInfo = val$erYaInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewOnClickListenerC20274b.this.f74749a.add(this.val$erYaInfo);
            ViewOnClickListenerC20274b.this.f74752d.add(Boolean.FALSE);
            ViewOnClickListenerC20274b.this.f74753e.add(0);
            ViewOnClickListenerC20274b.this.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$b */
    public class b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f74758a;

        public b(final String val$path) {
            this.f74758a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f74758a);
                ViewOnClickListenerC20274b.this.m80275l();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Integer val$position;
        final /* synthetic */ l val$viewHolder;

        public c(final l val$viewHolder, final Integer val$position) {
            this.val$viewHolder = val$viewHolder;
            this.val$position = val$position;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$viewHolder.f74769c.setCurItem(this.val$position.intValue());
            this.val$viewHolder.f74770d.m93762c(this.val$position.intValue(), false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ViewOnClickListenerC20274b.this.m80273j(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$e */
    public class e extends GestureViewFlipper.HandlerC23382a {
        public e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        return;
                    }
                    ViewOnClickListenerC20274b.this.f74754f.setForbidenScroll(false);
                    return;
                }
                ViewOnClickListenerC20274b.this.f74754f.setForbidenScroll(false);
                return;
            }
            ViewOnClickListenerC20274b.this.f74754f.setForbidenScroll(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$f */
    public class f implements C22797u0.a {
        public f() {
        }

        @Override // com.chaoxing.mobile.util.C22797u0.a
        /* renamed from: a */
        public void mo80278a(int bottomMargin) {
            ViewOnClickListenerC20274b.this.f74754f.setSelectionFromTop(ViewOnClickListenerC20274b.this.f74754f.getFirstVisiblePosition() + 1, bottomMargin);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewOnClickListenerC20274b.this.f74749a.clear();
            ViewOnClickListenerC20274b.this.f74752d.clear();
            ViewOnClickListenerC20274b.this.f74753e.clear();
            ViewOnClickListenerC20274b.this.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ViewOnClickListenerC20274b.this.notifyDataSetChanged();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$i */
    public class i implements GestureViewFlipper.InterfaceC23384c {

        /* renamed from: a */
        public l f74762a;

        public i(l viewHolder) {
            this.f74762a = viewHolder;
        }

        @Override // com.chaoxing.mobile.widget.GestureViewFlipper.InterfaceC23384c
        public void onPageSelected(int itemPosition) {
            this.f74762a.f74769c.m93814e(itemPosition);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$j */
    public class j implements SelectBar4OpenCourse.InterfaceC23395c {

        /* renamed from: a */
        public l f74764a;

        public j(l viewHolder) {
            this.f74764a = viewHolder;
        }

        @Override // com.chaoxing.mobile.widget.SelectBar4OpenCourse.InterfaceC23395c
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f74764a.f74770d.m93762c(((Integer) view.getTag()).intValue(), true);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.mobile.widget.SelectBar4OpenCourse.InterfaceC23395c
        public void moveAnimationOver() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$k */
    public class k extends C26058b {
        public k() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ViewOnClickListenerC20274b.this.m80275l();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.b$l */
    public class l {

        /* renamed from: a */
        public RelativeLayout f74767a;

        /* renamed from: b */
        public ImageView f74768b;

        /* renamed from: c */
        public SelectBar4OpenCourse f74769c;

        /* renamed from: d */
        public GestureViewFlipper f74770d;

        /* renamed from: e */
        public LinearLayout f74771e;

        /* renamed from: f */
        public ImageView f74772f;

        /* renamed from: g */
        public ImageView f74773g;

        /* renamed from: h */
        public TextView f74774h;

        /* renamed from: i */
        public TextView f74775i;

        /* renamed from: j */
        public TextView f74776j;

        /* renamed from: k */
        public TextView f74777k;

        /* renamed from: l */
        public ScrollableTextView f74778l;

        /* renamed from: m */
        public ScrollableTextView f74779m;

        /* renamed from: n */
        public int f74780n;

        public l() {
        }
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View viewInflate;
        l lVar;
        Bitmap bitmapM105612q;
        if (convertView == null) {
            lVar = new l();
            viewInflate = this.f74751c.inflate(C8207R.layout.item_opencourse_video, parent, false);
            lVar.f74772f = (ImageView) viewInflate.findViewById(C8207R.id.ivCover);
            lVar.f74767a = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlCover);
            lVar.f74768b = (ImageView) viewInflate.findViewById(C8207R.id.ivCoverTop);
            lVar.f74773g = (ImageView) viewInflate.findViewById(C8207R.id.ivShowFooter);
            lVar.f74774h = (TextView) viewInflate.findViewById(C8207R.id.tvTitle);
            lVar.f74775i = (TextView) viewInflate.findViewById(C8207R.id.tvPeriod);
            lVar.f74776j = (TextView) viewInflate.findViewById(C8207R.id.tvLecturer);
            lVar.f74777k = (TextView) viewInflate.findViewById(C8207R.id.tvCollege);
            lVar.f74771e = (LinearLayout) viewInflate.findViewById(C8207R.id.itemFooter);
            lVar.f74769c = (SelectBar4OpenCourse) viewInflate.findViewById(C8207R.id.selectBar);
            lVar.f74770d = (GestureViewFlipper) viewInflate.findViewById(C8207R.id.vfDetailInfos);
            lVar.f74772f.setTag(lVar);
            m80270g(lVar);
            m80271h(lVar);
            viewInflate.setTag(lVar);
            lVar.f74773g.setTag(lVar);
            lVar.f74772f.setTag(lVar);
        } else {
            viewInflate = convertView;
            lVar = (l) convertView.getTag();
        }
        lVar.f74780n = position;
        lVar.f74772f.setOnClickListener(this.f74756h);
        OpenCourseRecommendInfo openCourseRecommendInfo = this.f74749a.get(position);
        if (openCourseRecommendInfo.getVideocover() != null) {
            String strM4697f = C3030c.m4697f(openCourseRecommendInfo.getVideocover());
            bitmapM105612q = this.f74755g.m105612q(strM4697f);
            if (bitmapM105612q == null) {
                this.f74755g.m105607l(openCourseRecommendInfo.getVideocover(), new b(strM4697f));
            }
        } else {
            bitmapM105612q = null;
        }
        if (bitmapM105612q == null) {
            lVar.f74767a.setBackgroundResource(0);
        } else {
            lVar.f74767a.setBackgroundResource(C8207R.drawable.storke_one_pix);
        }
        lVar.f74772f.setImageBitmap(bitmapM105612q);
        lVar.f74775i.setText("课时：" + openCourseRecommendInfo.getPeriod());
        lVar.f74776j.setText("讲师：" + openCourseRecommendInfo.getLecturer());
        lVar.f74773g.setOnClickListener(this);
        lVar.f74777k.setText("学校：" + openCourseRecommendInfo.getCollege());
        lVar.f74774h.setText(openCourseRecommendInfo.getVideoname());
        lVar.f74779m.setText(openCourseRecommendInfo.getSummary());
        lVar.f74778l.setText(openCourseRecommendInfo.getInstructors());
        if (this.f74752d.get(position).booleanValue()) {
            ((LinearLayout.LayoutParams) lVar.f74771e.getLayoutParams()).bottomMargin = 0;
            lVar.f74771e.setVisibility(0);
        } else {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) lVar.f74771e.getLayoutParams();
            lVar.f74771e.measure(View.MeasureSpec.makeMeasureSpec(C6515e.m23597b(C6515e.m23600e(this.f74750b)).getWidth(), 1073741824), 0);
            layoutParams.bottomMargin = -lVar.f74771e.getMeasuredHeight();
            lVar.f74771e.setVisibility(8);
        }
        m80276m(lVar);
        return viewInflate;
    }

    /* renamed from: f */
    public void m80269f(final OpenCourseRecommendInfo erYaInfo) {
        this.f74754f.post(new a(erYaInfo));
    }

    /* renamed from: g */
    public final void m80270g(final l viewHolder) {
        View viewInflate = this.f74751c.inflate(C8207R.layout.item_opencourse_video_footer_teacher, (ViewGroup) viewHolder.f74770d, false);
        ScrollableTextView scrollableTextView = (ScrollableTextView) viewInflate.findViewById(C8207R.id.tvInfo);
        viewHolder.f74779m = scrollableTextView;
        scrollableTextView.setGestureHandler(this.f74757i);
        viewHolder.f74770d.addView(viewInflate);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f74749a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f74749a.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.f74749a.get(position).getVideoid();
    }

    /* renamed from: h */
    public final void m80271h(final l viewHolder) {
        View viewInflate = this.f74751c.inflate(C8207R.layout.item_opencourse_video_footer_teacher, (ViewGroup) viewHolder.f74770d, false);
        ScrollableTextView scrollableTextView = (ScrollableTextView) viewInflate.findViewById(C8207R.id.tvInfo);
        viewHolder.f74778l = scrollableTextView;
        scrollableTextView.setGestureHandler(this.f74757i);
        viewHolder.f74770d.addView(viewInflate);
    }

    /* renamed from: i */
    public void m80272i() {
        this.f74754f.post(new g());
    }

    /* renamed from: l */
    public void m80275l() {
        this.f74754f.post(new h());
    }

    /* renamed from: m */
    public final void m80276m(final l viewHolder) {
        boolean zBooleanValue = this.f74752d.get(viewHolder.f74780n).booleanValue();
        viewHolder.f74773g.setImageResource(zBooleanValue ? C8207R.drawable.indicator_up_roundbg : C8207R.drawable.indicator_down_roundbg);
        viewHolder.f74770d.setGestureHandler(zBooleanValue ? this.f74757i : null);
        viewHolder.f74769c.setSelectedViewOnClickListener(zBooleanValue ? new j(viewHolder) : null);
        viewHolder.f74770d.setPageChangeListener(zBooleanValue ? new i(viewHolder) : null);
        if (zBooleanValue) {
            viewHolder.f74770d.post(new c(viewHolder, this.f74753e.get(viewHolder.f74780n)));
        }
    }

    /* renamed from: n */
    public final void m80277n(final l viewHolder, Boolean isOpened, C22797u0 animation) {
        if (this.f74754f.getLastVisiblePosition() != viewHolder.f74780n || isOpened.booleanValue()) {
            return;
        }
        if (getCount() - 1 == viewHolder.f74780n) {
            animation.m91483c(new f());
        } else {
            ForbidenScrollListView forbidenScrollListView = this.f74754f;
            forbidenScrollListView.setSelectionFromTop(forbidenScrollListView.getFirstVisiblePosition(), -viewHolder.f74771e.getMeasuredHeight());
        }
    }

    public ViewOnClickListenerC20274b(Context context, ListView listView) {
        this.f74750b = context;
        this.f74751c = LayoutInflater.from(context);
        ForbidenScrollListView forbidenScrollListView = (ForbidenScrollListView) listView;
        this.f74754f = forbidenScrollListView;
        forbidenScrollListView.setOnItemClickListener(this);
    }

    /* renamed from: j */
    public final void m80273j(View v11) {
        OpenCourseRecommendInfo openCourseRecommendInfo = this.f74749a.get(((l) v11.getTag()).f74780n);
        VideoSeriesInfo videoSeriesInfo = new VideoSeriesInfo();
        videoSeriesInfo.setSerid("" + openCourseRecommendInfo.getVideoid());
        videoSeriesInfo.setTitle(openCourseRecommendInfo.getVideoname());
        Intent intent = new Intent(this.f74750b, (Class<?>) SsvideoPlayerActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("SeriesInfo", videoSeriesInfo);
        bundle.putInt("videoType", 1);
        bundle.putBoolean("canTraceAfter", true);
        bundle.putString("from", "opencource");
        bundle.putInt("moduleId", 1);
        bundle.putString("videoListUrl", String.format(C8510b0.f27859A0, Integer.valueOf(openCourseRecommendInfo.getVideoid())));
        intent.putExtras(bundle);
        v11.getContext().startActivity(intent);
    }

    /* renamed from: k */
    public final void m80274k(int position, Boolean isOpened) {
        boolean zBooleanValue;
        if (!isOpened.booleanValue()) {
            for (int i11 = 0; i11 < this.f74752d.size(); i11++) {
                if (i11 != position && (zBooleanValue = this.f74752d.get(i11).booleanValue())) {
                    this.f74752d.set(i11, Boolean.valueOf(!zBooleanValue));
                    C6335d.m22919d().mo22909i(f74746j, "onClick otherIsOpened " + i11);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= this.f74754f.getChildCount()) {
                            break;
                        }
                        View childAt = this.f74754f.getChildAt(i12);
                        if (childAt != null) {
                            l lVar = (l) childAt.getTag();
                            if (lVar.f74780n == i11) {
                                lVar.f74771e.startAnimation(new C22797u0(lVar.f74771e, zBooleanValue));
                                m80276m(lVar);
                                break;
                            }
                        }
                        i12++;
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        l lVar = (l) view.getTag();
        int i11 = lVar.f74780n;
        Boolean bool = this.f74752d.get(i11);
        this.f74752d.set(i11, Boolean.valueOf(!bool.booleanValue()));
        C6335d.m22919d().mo22909i(f74746j, "onClick isOpened " + i11);
        m80274k(i11, bool);
        m80276m(lVar);
        C22797u0 c22797u0 = new C22797u0(lVar.f74771e, bool.booleanValue());
        lVar.f74771e.startAnimation(c22797u0);
        m80277n(lVar, bool, c22797u0);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position == this.f74749a.size()) {
            NBSActionInstrumentation.onItemClickExit();
        } else {
            m80273j(view);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        int action = event.getAction();
        l lVar = (l) v11.getTag();
        if (action == 0) {
            lVar.f74768b.setVisibility(0);
        } else if (action == 1 || action == 3) {
            lVar.f74768b.setVisibility(8);
        }
        return false;
    }
}
