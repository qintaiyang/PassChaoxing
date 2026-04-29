package com.chaoxing.mobile.fragment.abstractFragment;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fragment.LoadSateCallback;
import com.chaoxing.mobile.fragment.LoadStateFragment;
import com.chaoxing.mobile.util.InterfaceC22805y0;
import com.chaoxing.mobile.widget.MyPagerIndicators;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41783j;
import p694jt.C35200b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractImageScrollFragment<T> extends Fragment implements InterfaceC26057a, ViewPager.OnPageChangeListener, View.OnTouchListener, LoadStateFragment.InterfaceC13458a {

    /* renamed from: r */
    public static final String f46275r = "AbstractImageScrollFragment";

    /* renamed from: d */
    public ViewPager f46276d;

    /* renamed from: e */
    public AbstractImageScrollFragment<T>.C13464f f46277e;

    /* renamed from: f */
    public TextView f46278f;

    /* renamed from: g */
    public MyPagerIndicators f46279g;

    /* renamed from: i */
    public InterfaceC13463e f46281i;

    /* renamed from: j */
    public InterfaceC22805y0 f46282j;

    /* renamed from: l */
    public LoadSateCallback f46284l;

    /* renamed from: o */
    public boolean f46287o;

    /* renamed from: h */
    public int f46280h = 0;

    /* renamed from: k */
    public boolean f46283k = true;

    /* renamed from: m */
    public C25836a f46285m = C25836a.m105597h();

    /* renamed from: n */
    public Handler f46286n = new HandlerC13461c();

    /* renamed from: p */
    public float f46288p = 0.0f;

    /* renamed from: q */
    public float f46289q = 0.0f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$a */
    public class C13459a implements MyPagerIndicators.InterfaceC23389a {
        @Override // com.chaoxing.mobile.widget.MyPagerIndicators.InterfaceC23389a
        /* renamed from: c */
        public int mo51909c() {
            return 4;
        }

        public C13459a() {
        }

        @Override // com.chaoxing.mobile.widget.MyPagerIndicators.InterfaceC23389a
        /* renamed from: a */
        public void mo51907a(int page) {
        }

        @Override // com.chaoxing.mobile.widget.MyPagerIndicators.InterfaceC23389a
        /* renamed from: b */
        public void mo51908b(int page) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$b */
    public class C13460b extends Thread {
        public C13460b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            while (AbstractImageScrollFragment.this.f46283k) {
                try {
                    Thread.sleep(6000L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                AbstractImageScrollFragment abstractImageScrollFragment = AbstractImageScrollFragment.this;
                if (abstractImageScrollFragment.f46283k) {
                    abstractImageScrollFragment.f46286n.sendEmptyMessage(1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$c */
    public class HandlerC13461c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC13461c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws Resources.NotFoundException {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractImageScrollFragment abstractImageScrollFragment = AbstractImageScrollFragment.this;
            if (!abstractImageScrollFragment.f46283k) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (msg.what == 1) {
                int currentItem = abstractImageScrollFragment.f46276d.getCurrentItem() + 1;
                if (currentItem == AbstractImageScrollFragment.this.f46277e.getCount()) {
                    currentItem = 0;
                }
                AbstractImageScrollFragment.this.f46276d.setCurrentItem(currentItem, true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$d */
    public class RunnableC13462d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Object val$infor;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$d$a */
        public class a extends C41783j {

            /* renamed from: a */
            public final /* synthetic */ String f46291a;

            public a(final String val$path) {
                this.f46291a = val$path;
            }

            @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
            public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                if (loadedImage != null) {
                    C26119y.m106935m0(loadedImage, this.f46291a);
                    AbstractImageScrollFragment.this.f46277e.notifyDataSetChanged();
                }
            }
        }

        public RunnableC13462d(final Object val$infor) {
            this.val$infor = val$infor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractImageScrollFragment.this.f46277e.m51911c(this.val$infor);
            AbstractImageScrollFragment.this.f46279g.m93779b(AbstractImageScrollFragment.this.f46280h);
            AbstractImageScrollFragment.m51897m9(AbstractImageScrollFragment.this);
            String strMo51901p9 = AbstractImageScrollFragment.this.mo51901p9(this.val$infor);
            String strM4697f = C3030c.m4697f(strMo51901p9);
            if (!C26117w.m106865q(strM4697f) && !new File(strM4697f).exists()) {
                AbstractImageScrollFragment.this.f46285m.m105607l(strMo51901p9, new a(strM4697f));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$e */
    public interface InterfaceC13463e {
        /* renamed from: a */
        void m51910a(boolean isForbidden);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fragment.abstractFragment.AbstractImageScrollFragment$f */
    public class C13464f extends FragmentStatePagerAdapter {

        /* renamed from: a */
        public List<T> f46293a;

        public C13464f(FragmentManager fm2) {
            super(fm2);
            this.f46293a = new ArrayList();
        }

        /* renamed from: c */
        public void m51911c(final T pictureNewsInfo) {
            this.f46293a.add(pictureNewsInfo);
            notifyDataSetChanged();
        }

        /* renamed from: d */
        public void m51912d() {
            this.f46293a.clear();
        }

        /* renamed from: e */
        public T m51913e(int position) {
            return this.f46293a.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.f46293a.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(final int position) {
            return AbstractImageScrollFragment.this.mo51902q9(this.f46293a.get(position), position);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f46283k = false;
        this.f46281i = null;
        this.f46282j = null;
        super.onDestroyView();
    }

    /* renamed from: p9 */
    public abstract String mo51901p9(final T recommendInfo);

    /* renamed from: q9 */
    public abstract Fragment mo51902q9(T videoInfo, int position);

    /* renamed from: r9 */
    public abstract int mo51903r9();

    /* renamed from: s9 */
    public abstract String mo51904s9(T pictureNewsInfo);

    /* renamed from: u9 */
    public abstract void mo51905u9();

    /* renamed from: m9 */
    public static /* synthetic */ int m51897m9(AbstractImageScrollFragment abstractImageScrollFragment) {
        int i11 = abstractImageScrollFragment.f46280h;
        abstractImageScrollFragment.f46280h = i11 + 1;
        return i11;
    }

    /* renamed from: t9 */
    private void m51900t9() throws Resources.NotFoundException {
        AbstractImageScrollFragment<T>.C13464f c13464f = new C13464f(getActivity().getSupportFragmentManager());
        this.f46277e = c13464f;
        this.f46276d.setAdapter(c13464f);
        this.f46276d.setOnPageChangeListener(this);
        this.f46279g.setPagerIndicatorsListener(new C13459a());
        this.f46276d.setOnTouchListener(this);
    }

    @Override // com.chaoxing.mobile.fragment.LoadStateFragment.InterfaceC13458a
    /* renamed from: l8 */
    public void mo51892l8() {
        this.f46284l.loading(null, 0);
        mo51905u9();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.f46278f.setText(mo51904s9(this.f46277e.m51913e(position)));
        this.f46279g.setSelectedIndicator(position);
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        C35200b c35200b = (C35200b) obj;
        if (c35200b == null || c35200b.m139992d() < 1) {
            this.f46284l.loadFailed(null, 0);
            return;
        }
        C6335d.m22919d().mo22909i(f46275r, "onPostExecute success");
        if (c35200b.m139989a() == 0) {
            C6518a.m23605j(getActivity(), C8207R.string.message_no_data).m23623s();
            this.f46284l.loadFailed("获取数据为空，点击重试", 0);
            return;
        }
        this.f46284l.loadSuccess(getChildFragmentManager());
        InterfaceC22805y0 interfaceC22805y0 = this.f46282j;
        if (interfaceC22805y0 != null) {
            interfaceC22805y0.m91570a();
        }
        if (this.f46277e.getCount() > 0) {
            this.f46278f.setText(mo51904s9(this.f46277e.m51913e(0)));
            this.f46279g.setSelectedIndicator(0);
        }
        this.f46284l.loadSuccess(getChildFragmentManager());
        m51906v9();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f46277e.m51912d();
    }

    /* renamed from: v9 */
    public final void m51906v9() {
        new C13460b().start();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        m51900t9();
        this.f46284l = (LoadSateCallback) LoadStateFragment.m51889i9(this, getChildFragmentManager(), C8207R.id.loadStateContainer);
        mo51905u9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof InterfaceC13463e) {
            this.f46281i = (InterfaceC13463e) activity;
        }
        if (activity instanceof InterfaceC22805y0) {
            this.f46282j = (InterfaceC22805y0) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(mo51903r9(), container, false);
        this.f46276d = (ViewPager) viewInflate.findViewById(C8207R.id.vpImages);
        this.f46278f = (TextView) viewInflate.findViewById(C8207R.id.tvPictureNewsTitle);
        this.f46279g = (MyPagerIndicators) viewInflate.findViewById(C8207R.id.pagerIndicators);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View arg0, MotionEvent arg1) {
        InterfaceC13463e interfaceC13463e;
        float x11 = arg1.getX();
        float y11 = arg1.getY();
        int action = arg1.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (interfaceC13463e = this.f46281i) != null) {
                        interfaceC13463e.m51910a(false);
                    }
                } else {
                    float fAbs = Math.abs(x11 - this.f46288p);
                    float fAbs2 = Math.abs(y11 - this.f46289q);
                    C6335d.m22919d().mo22909i(f46275r, "ACTION_MOVE movedX:" + fAbs + ", movedY:" + fAbs2);
                    if (fAbs > 50.0f || fAbs2 > 50.0f) {
                        this.f46287o = true;
                    }
                }
            } else {
                InterfaceC13463e interfaceC13463e2 = this.f46281i;
                if (interfaceC13463e2 != null) {
                    interfaceC13463e2.m51910a(false);
                }
                C6335d.m22919d().mo22909i(f46275r, "ACTION_MOVE x:" + x11 + ", y:" + y11);
            }
        } else {
            C6335d.m22919d().mo22909i(f46275r, "ACTION_DOWN x:" + x11 + ", y:" + y11);
            InterfaceC13463e interfaceC13463e3 = this.f46281i;
            if (interfaceC13463e3 != null) {
                interfaceC13463e3.m51910a(true);
            }
            this.f46288p = x11;
            this.f46289q = y11;
            this.f46287o = false;
        }
        return false;
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
        getActivity().runOnUiThread(new RunnableC13462d(obj));
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }
}
