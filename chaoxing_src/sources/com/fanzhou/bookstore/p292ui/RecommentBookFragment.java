package com.fanzhou.bookstore.p292ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bw.C3030c;
import com.chaoxing.core.DefaultFragment;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.AbstractC25732a;
import com.fanzhou.bookstore.document.C25733b;
import com.fanzhou.bookstore.document.SeriesBookInfo;
import com.fanzhou.bookstore.view.NewBookView;
import com.fanzhou.bookstore.view.TitleHorizonScrollView;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26113s;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1135yv.C41783j;
import p501d1.InterfaceC32369r;
import tv.C40383g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecommentBookFragment extends DefaultFragment implements InterfaceC26057a, NewBookView.InterfaceC25804b {

    /* renamed from: g */
    public List<AbstractC25732a> f98723g;

    /* renamed from: h */
    public C40383g f98724h;

    /* renamed from: i */
    public LinearLayout f98725i;

    /* renamed from: j */
    public LayoutInflater f98726j;

    /* renamed from: k */
    public C25836a f98727k = C25836a.m105597h();

    /* renamed from: l */
    public InterfaceC25795c f98728l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.RecommentBookFragment$a */
    public class C25793a extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ NewBookView f98729a;

        public C25793a(final NewBookView val$bookView) {
            this.f98729a = val$bookView;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                this.f98729a.getCoverView().setImageBitmap(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.RecommentBookFragment$b */
    public class C25794b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ TitleHorizonScrollView f98731a;

        /* renamed from: b */
        public final /* synthetic */ String f98732b;

        public C25794b(final TitleHorizonScrollView val$hListView, final String val$path) {
            this.f98731a = val$hListView;
            this.f98732b = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                this.f98731a.getBook_icon().setImageBitmap(loadedImage);
                C26119y.m106935m0(loadedImage, this.f98732b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.RecommentBookFragment$c */
    public interface InterfaceC25795c {
        /* renamed from: T */
        void mo105174T();

        /* renamed from: w1 */
        void mo105182w1(AbstractC25732a bookInfo);
    }

    /* renamed from: x9 */
    public static RecommentBookFragment m105334x9() {
        RecommentBookFragment recommentBookFragment = new RecommentBookFragment();
        Bundle arguments = recommentBookFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        recommentBookFragment.setArguments(arguments);
        return recommentBookFragment;
    }

    @Override // com.fanzhou.bookstore.view.NewBookView.InterfaceC25804b
    /* renamed from: Q0 */
    public void mo105197Q0(AbstractC25732a bookInfo) {
        InterfaceC25795c interfaceC25795c;
        if (!(bookInfo instanceof SeriesBookInfo) || (interfaceC25795c = this.f98728l) == null) {
            return;
        }
        interfaceC25795c.mo105182w1(bookInfo);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C40383g c40383g = this.f98724h;
        if (c40383g != null && !c40383g.m106461l()) {
            this.f98724h.m106455d(true);
        }
        super.onDestroy();
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPostExecute(Object obj) {
        C25733b c25733b = (C25733b) obj;
        if (c25733b != null) {
            m105333v9(c25733b);
        }
        InterfaceC25795c interfaceC25795c = this.f98728l;
        if (interfaceC25795c != null) {
            interfaceC25795c.mo105174T();
        }
    }

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onPreExecute() {
        this.f98723g.clear();
        this.f98725i.removeAllViews();
    }

    /* renamed from: w9 */
    public void m105335w9() {
        C40383g c40383g = new C40383g(this);
        this.f98724h = c40383g;
        c40383g.m106456f(new Void[0]);
    }

    /* renamed from: v9 */
    private void m105333v9(final C25733b hotBooks) {
        LayoutInflater layoutInflater;
        if (getActivity() != null && (layoutInflater = this.f98726j) != null) {
            TitleHorizonScrollView titleHorizonScrollView = (TitleHorizonScrollView) layoutInflater.inflate(C25727R.layout.book_store_listview, (ViewGroup) null);
            titleHorizonScrollView.getLineDivider().setBackgroundColor(getResources().getColor(C25727R.color.red_eb1a1a));
            titleHorizonScrollView.getTvTitle().setText(hotBooks.f98434b);
            titleHorizonScrollView.getBtnCheckMore().setVisibility(8);
            titleHorizonScrollView.setHotBookInfo(hotBooks);
            for (AbstractC25732a abstractC25732a : hotBooks.f98436d) {
                if (getActivity() != null) {
                    NewBookView newBookView = (NewBookView) this.f98726j.inflate(C25727R.layout.recoment_book_item, (ViewGroup) null);
                    newBookView.m105369b(InterfaceC32369r.f125216k1, 72);
                    titleHorizonScrollView.getLlcontainer().addView(newBookView);
                    newBookView.setBookInfo(abstractC25732a);
                    newBookView.setOnBookViewClickListener(this);
                    String strM4699h = C3030c.m4699h(String.valueOf(C26104j.m106658d(abstractC25732a.getBookCover())));
                    if (!C26117w.m106865q(strM4699h) && !new File(strM4699h).exists()) {
                        this.f98727k.m105607l(abstractC25732a.getBookCover(), new C25793a(newBookView));
                    }
                }
            }
            if (C26113s.m106797a(hotBooks.f98437e)) {
                String strM4694c = C3030c.m4694c(hotBooks.f98437e);
                Bitmap bitmapM105612q = this.f98727k.m105612q(strM4694c);
                if (bitmapM105612q != null) {
                    titleHorizonScrollView.getBook_icon().setImageBitmap(bitmapM105612q);
                } else {
                    this.f98727k.m105607l(hotBooks.f98437e, new C25794b(titleHorizonScrollView, strM4694c));
                }
            }
            this.f98725i.addView(titleHorizonScrollView);
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f98723g = new ArrayList();
        m105335w9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof InterfaceC25795c) {
            this.f98728l = (InterfaceC25795c) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_hotbook_list, (ViewGroup) null);
        this.f98726j = inflater;
        this.f98725i = (LinearLayout) viewInflate.findViewById(C25727R.id.nContainer);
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

    @Override // com.fanzhou.task.InterfaceC26057a
    public void onUpdateProgress(Object obj) {
    }
}
