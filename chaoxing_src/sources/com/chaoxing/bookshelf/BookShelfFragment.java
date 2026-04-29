package com.chaoxing.bookshelf;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.core.DefaultFragment;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookShelfFragment extends DefaultFragment {

    /* renamed from: h */
    public static final int f20170h = 65504;

    /* renamed from: i */
    public static final int f20171i = 0;

    /* renamed from: j */
    public static final int f20172j = 1;

    /* renamed from: k */
    public static final int f20173k = 0;

    /* renamed from: l */
    public static final int f20174l = 65433;

    /* renamed from: m */
    public static final int f20175m = 991;

    /* renamed from: n */
    public static final int f20176n = 993;

    /* renamed from: o */
    public static final String f20177o = "BORROWMACHINE:";

    /* renamed from: p */
    public static final String f20178p = "GEDE:";

    /* renamed from: g */
    public static final String f20169g = BookShelf.class.getSimpleName();

    /* renamed from: q */
    public static String f20179q = BookAdapter2.f20135g;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return null;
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
