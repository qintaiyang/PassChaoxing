package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.dao.C14144f;
import com.chaoxing.mobile.group.dao.C14145g;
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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SearchGroupFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: g */
    public WordWrapView f53604g;

    /* renamed from: h */
    public ImageView f53605h;

    /* renamed from: i */
    public C14145g f53606i;

    /* renamed from: j */
    public List<C14144f> f53607j;

    /* renamed from: k */
    public List<C14144f> f53608k;

    /* renamed from: l */
    public InterfaceC15320b f53609l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.SearchGroupFragment$a */
    public class ViewOnClickListenerC15319a implements View.OnClickListener {
        public ViewOnClickListenerC15319a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SearchGroupFragment.this.m59179d(((TextView) v11).getText().toString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.SearchGroupFragment$b */
    public interface InterfaceC15320b {
        /* renamed from: d */
        void m59180d(String kw2);
    }

    /* renamed from: v9 */
    private View m59174v9(String keyword) {
        TextView textView = new TextView(getActivity());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, (int) C6514d.m23592a(getActivity(), 34.0f)));
        textView.setTextColor(getResources().getColor(C8207R.color.normal_gray));
        textView.setTextSize(16.0f);
        textView.setGravity(17);
        textView.setBackgroundResource(C25727R.drawable.mark_bg);
        textView.setText(keyword);
        textView.setOnClickListener(new ViewOnClickListenerC15319a());
        return textView;
    }

    /* renamed from: x9 */
    private void m59176x9(List<C14144f> searchHistoryList) {
        List<C14144f> listM54411h = this.f53606i.m54411h();
        this.f53608k = listM54411h;
        if (listM54411h != null) {
            if (searchHistoryList.size() > 10) {
                searchHistoryList.addAll(this.f53608k.subList(0, 10));
            } else {
                searchHistoryList.addAll(this.f53608k);
            }
        }
    }

    /* renamed from: z9 */
    private void m59178z9() {
        this.f53607j = new ArrayList();
        this.f53608k = new ArrayList();
        this.f53606i = C14145g.m54409i(getActivity());
        m59176x9(this.f53607j);
        for (int i11 = 0; i11 < this.f53607j.size(); i11++) {
            this.f53604g.addView(m59174v9(this.f53607j.get(i11).m54404b()));
        }
    }

    /* renamed from: d */
    public void m59179d(String keyWord) {
        InterfaceC15320b interfaceC15320b = this.f53609l;
        if (interfaceC15320b != null) {
            interfaceC15320b.m59180d(keyWord);
        }
    }

    /* renamed from: w9 */
    private static int m59175w9(String keyword, List<C14144f> searchHistoryList) {
        Iterator<C14144f> it = searchHistoryList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().m54404b().equals(keyword)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: y9 */
    private void m59177y9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m59178z9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof InterfaceC15320b) {
            this.f53609l = (InterfaceC15320b) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.iv_delete) {
            this.f53604g.removeAllViews();
            this.f53607j.clear();
            this.f53606i.m54410g();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.search_group, (ViewGroup) null);
        this.f53604g = (WordWrapView) viewInflate.findViewById(C8207R.id.view_wordwrap);
        ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_delete);
        this.f53605h = imageView;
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
