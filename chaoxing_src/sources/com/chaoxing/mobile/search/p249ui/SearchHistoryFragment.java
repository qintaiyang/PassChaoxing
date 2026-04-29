package com.chaoxing.mobile.search.p249ui;

import am.C0163c;
import am.C0164d;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bm.C2994b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.widget.WordWrapView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchHistoryFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public WordWrapView f80866e;

    /* renamed from: f */
    public ImageView f80867f;

    /* renamed from: g */
    public TextView f80868g;

    /* renamed from: h */
    public C2994b f80869h;

    /* renamed from: j */
    public InterfaceC21900c f80871j;

    /* renamed from: k */
    public int f80872k;

    /* renamed from: i */
    public List<C0163c> f80870i = new ArrayList();

    /* renamed from: l */
    public boolean f80873l = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.search.ui.SearchHistoryFragment$a */
    public class ViewOnClickListenerC21898a implements View.OnClickListener {
        public ViewOnClickListenerC21898a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SearchHistoryFragment.this.m87445d(((TextView) v11).getText().toString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.search.ui.SearchHistoryFragment$b */
    public class DialogInterfaceOnClickListenerC21899b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21899b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SearchHistoryFragment.this.m87439k9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.search.ui.SearchHistoryFragment$c */
    public interface InterfaceC21900c {
        /* renamed from: d */
        void mo66009d(String kw2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k9 */
    public void m87439k9() {
        this.f80866e.removeAllViews();
        this.f80870i.clear();
        this.f80869h.m4530g(this.f80872k);
        m87447p9();
    }

    /* renamed from: n9 */
    private void m87441n9(List<C0163c> searchHistoryList) {
        List<C0163c> listM4534k = this.f80869h.m4534k(this.f80872k);
        if (listM4534k != null) {
            if (listM4534k.size() == 0) {
                m87447p9();
            }
            if (searchHistoryList.size() > 10) {
                List<C0163c> listSubList = listM4534k.subList(0, 10);
                searchHistoryList.addAll(listSubList);
                listSubList.clear();
            } else {
                searchHistoryList.addAll(listM4534k);
            }
            listM4534k.clear();
        }
    }

    /* renamed from: t9 */
    private void m87444t9() {
        if (this.f80870i.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C25727R.string.comment_delete_all));
        customerDialog.m24864I(getString(C25727R.string.comment_cancle), null);
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC21899b());
        customerDialog.show();
    }

    /* renamed from: d */
    public void m87445d(String keyWord) {
        InterfaceC21900c interfaceC21900c = this.f80871j;
        if (interfaceC21900c != null) {
            interfaceC21900c.mo66009d(keyWord);
        }
    }

    /* renamed from: m9 */
    public int m87446m9() {
        return C25727R.layout.search_group;
    }

    /* renamed from: p9 */
    public void m87447p9() {
        this.f80868g.setText(getString(C25727R.string.public_search_no_search_history));
    }

    /* renamed from: q9 */
    public void m87448q9(InterfaceC21900c ondoSearchListener) {
        this.f80871j = ondoSearchListener;
    }

    /* renamed from: r9 */
    public void m87449r9(boolean showDeleteDialog) {
        this.f80873l = showDeleteDialog;
    }

    /* renamed from: u9 */
    public void m87450u9() {
        this.f80870i.clear();
        this.f80866e.removeAllViews();
        m87441n9(this.f80870i);
        if (isAdded()) {
            for (int i11 = 0; i11 < this.f80870i.size(); i11++) {
                View viewM87440l9 = m87440l9(this.f80870i.get(i11).m916b());
                if (viewM87440l9 != null) {
                    this.f80866e.addView(viewM87440l9);
                }
            }
        }
    }

    /* renamed from: l9 */
    private View m87440l9(String keyword) {
        FragmentActivity activity;
        if (isAdded()) {
            try {
                activity = getActivity();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            activity = null;
        }
        if (activity == null) {
            return null;
        }
        TextView textView = new TextView(getActivity());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setTextColor(getResources().getColor(C25727R.color.normal_gray));
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setBackgroundResource(C25727R.drawable.group_search_input_bg);
        textView.setText(keyword);
        textView.setOnClickListener(new ViewOnClickListenerC21898a());
        return textView;
    }

    /* renamed from: o9 */
    private void m87442o9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    /* renamed from: s9 */
    private void m87443s9() {
        m87450u9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m87443s9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f80872k = arguments.getInt(C0164d.f693a);
        }
        this.f80869h = C2994b.m4529l(getActivity());
        if (activity instanceof InterfaceC21900c) {
            this.f80871j = (InterfaceC21900c) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C25727R.id.iv_delete) {
            m87444t9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(m87446m9(), (ViewGroup) null);
        this.f80866e = (WordWrapView) viewInflate.findViewById(C25727R.id.view_wordwrap);
        this.f80868g = (TextView) viewInflate.findViewById(C25727R.id.tv_nosearch);
        ImageView imageView = (ImageView) viewInflate.findViewById(C25727R.id.iv_delete);
        this.f80867f = imageView;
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
