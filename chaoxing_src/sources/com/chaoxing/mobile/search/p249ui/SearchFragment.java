package com.chaoxing.mobile.search.p249ui;

import am.C0163c;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bm.C2993a;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.widget.WordWrapView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: g */
    public WordWrapView f80859g;

    /* renamed from: h */
    public ImageView f80860h;

    /* renamed from: i */
    public C2993a f80861i;

    /* renamed from: j */
    public List<C0163c> f80862j;

    /* renamed from: k */
    public List<C0163c> f80863k;

    /* renamed from: l */
    public InterfaceC21897b f80864l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.search.ui.SearchFragment$a */
    public class ViewOnClickListenerC21896a implements View.OnClickListener {
        public ViewOnClickListenerC21896a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SearchFragment.this.m87436d(((TextView) v11).getText().toString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.search.ui.SearchFragment$b */
    public interface InterfaceC21897b {
        /* renamed from: d */
        void m87437d(String kw2);
    }

    /* renamed from: v9 */
    private View m87430v9(String keyword) {
        TextView textView = new TextView(getActivity());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, (int) C6514d.m23592a(getActivity(), 34.0f)));
        textView.setTextColor(getResources().getColor(C25727R.color.normal_gray));
        textView.setTextSize(16.0f);
        textView.setGravity(17);
        textView.setBackgroundResource(C25727R.drawable.mark_bg);
        textView.setText(keyword);
        textView.setOnClickListener(new ViewOnClickListenerC21896a());
        return textView;
    }

    /* renamed from: x9 */
    private void m87432x9(List<C0163c> searchHistoryList) {
        List<C0163c> listM4523d = this.f80861i.m4523d();
        this.f80863k = listM4523d;
        if (listM4523d != null) {
            if (listM4523d.size() > 10) {
                searchHistoryList.addAll(this.f80863k.subList(0, 10));
            } else {
                searchHistoryList.addAll(this.f80863k);
            }
        }
    }

    /* renamed from: y9 */
    public static SearchFragment m87433y9(int type) {
        SearchFragment searchFragment = new SearchFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", type);
        searchFragment.setArguments(bundle);
        return searchFragment;
    }

    /* renamed from: z9 */
    private void m87434z9() {
        List<C0163c> list = this.f80862j;
        if (list == null) {
            this.f80862j = new ArrayList();
        } else {
            list.clear();
        }
        List<C0163c> list2 = this.f80863k;
        if (list2 == null) {
            this.f80863k = new ArrayList();
        } else {
            list2.clear();
        }
        Bundle arguments = getArguments();
        this.f80861i = new C2993a(getActivity(), arguments != null ? arguments.getInt("type") : 0);
        m87432x9(this.f80862j);
        this.f80859g.removeAllViews();
        for (int i11 = 0; i11 < this.f80862j.size(); i11++) {
            this.f80859g.addView(m87430v9(this.f80862j.get(i11).m916b()));
        }
    }

    /* renamed from: M7 */
    public void m87435M7(String keyWord) {
        int iM87431w9 = m87431w9(keyWord, this.f80863k);
        if (iM87431w9 <= -1 || iM87431w9 >= this.f80863k.size()) {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(keyWord);
            c0163c.m924j(2);
            this.f80861i.m4527h(c0163c);
        } else {
            C0163c c0163c2 = this.f80863k.get(iM87431w9);
            if (c0163c2 != null) {
                c0163c2.m920f(c0163c2.m915a() + 1);
                c0163c2.m923i(System.currentTimeMillis());
                this.f80861i.m4528i(c0163c2);
            }
        }
        m87434z9();
    }

    /* renamed from: d */
    public void m87436d(String keyWord) {
        InterfaceC21897b interfaceC21897b = this.f80864l;
        if (interfaceC21897b != null) {
            interfaceC21897b.m87437d(keyWord);
        }
    }

    /* renamed from: w9 */
    private static int m87431w9(String keyword, List<C0163c> searchHistoryList) {
        Iterator<C0163c> it = searchHistoryList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().m916b().equals(keyword)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m87434z9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof InterfaceC21897b) {
            this.f80864l = (InterfaceC21897b) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.iv_delete) {
            this.f80859g.removeAllViews();
            this.f80863k.clear();
            this.f80862j.clear();
            this.f80861i.m4520a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.search_group, (ViewGroup) null);
        this.f80859g = (WordWrapView) viewInflate.findViewById(C25727R.id.view_wordwrap);
        ImageView imageView = (ImageView) viewInflate.findViewById(C25727R.id.iv_delete);
        this.f80860h = imageView;
        imageView.setOnClickListener(this);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
}
