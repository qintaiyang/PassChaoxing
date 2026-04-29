package com.fanzhou.bookstore.p292ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.DefaultFragment;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.AbstractC25732a;
import com.fanzhou.bookstore.document.BookInfo;
import com.fanzhou.bookstore.document.C25733b;
import com.fanzhou.bookstore.view.NewBookView;
import com.fanzhou.bookstore.view.TitleHorizonScrollView;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.task.C26058b;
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
import tv.C40358a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HotBookFragment extends DefaultFragment implements NewBookView.InterfaceC25804b, TitleHorizonScrollView.InterfaceC25805a {

    /* renamed from: g */
    public List<C25733b> f98514g;

    /* renamed from: h */
    public C40358a f98515h;

    /* renamed from: i */
    public LinearLayout f98516i;

    /* renamed from: j */
    public LayoutInflater f98517j;

    /* renamed from: k */
    public C25836a f98518k = C25836a.m105597h();

    /* renamed from: l */
    public InterfaceC25748d f98519l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.HotBookFragment$a */
    public class C25745a extends C26058b {
        public C25745a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (HotBookFragment.this.f98519l != null) {
                HotBookFragment.this.f98519l.mo105181v3();
            }
            if (HotBookFragment.this.f98516i.getChildAt(HotBookFragment.this.f98516i.getChildCount() - 1) instanceof ImageView) {
                HotBookFragment.this.f98516i.removeViewAt(HotBookFragment.this.f98516i.getChildCount() - 1);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            HotBookFragment.this.f98514g.clear();
            HotBookFragment.this.f98516i.removeAllViews();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            C25733b c25733b = (C25733b) obj;
            HotBookFragment.this.m105199z9(c25733b);
            HotBookFragment.this.f98514g.add(c25733b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.HotBookFragment$b */
    public class C25746b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ NewBookView f98521a;

        public C25746b(final NewBookView val$bookView) {
            this.f98521a = val$bookView;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                this.f98521a.getCoverView().setImageBitmap(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.HotBookFragment$c */
    public class C25747c extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f98523a;

        /* renamed from: b */
        public final /* synthetic */ TitleHorizonScrollView f98524b;

        public C25747c(final String val$path, final TitleHorizonScrollView val$hListView) {
            this.f98523a = val$path;
            this.f98524b = val$hListView;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, Bitmap loadedImage) {
            if (loadedImage != null) {
                C26119y.m106935m0(loadedImage, this.f98523a);
                this.f98524b.getBook_icon().setImageBitmap(loadedImage);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.HotBookFragment$d */
    public interface InterfaceC25748d {
        /* renamed from: Q0 */
        void mo105172Q0(AbstractC25732a bookInfo);

        /* renamed from: c1 */
        void mo105179c1(C25733b hotBookInfo);

        /* renamed from: v3 */
        void mo105181v3();
    }

    /* renamed from: B9 */
    public static HotBookFragment m105191B9() {
        HotBookFragment hotBookFragment = new HotBookFragment();
        Bundle arguments = hotBookFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        hotBookFragment.setArguments(arguments);
        return hotBookFragment;
    }

    /* renamed from: A9 */
    public void m105196A9() {
        C40358a c40358a = new C40358a(new C25745a());
        this.f98515h = c40358a;
        c40358a.m106456f(new Void[0]);
    }

    @Override // com.fanzhou.bookstore.view.NewBookView.InterfaceC25804b
    /* renamed from: Q0 */
    public void mo105197Q0(AbstractC25732a bookInfo) {
        InterfaceC25748d interfaceC25748d = this.f98519l;
        if (interfaceC25748d == null || bookInfo == null) {
            return;
        }
        interfaceC25748d.mo105172Q0((BookInfo) bookInfo);
    }

    @Override // com.fanzhou.bookstore.view.TitleHorizonScrollView.InterfaceC25805a
    /* renamed from: c1 */
    public void mo105198c1(C25733b hotBookInfo) {
        InterfaceC25748d interfaceC25748d = this.f98519l;
        if (interfaceC25748d == null || hotBookInfo == null) {
            return;
        }
        interfaceC25748d.mo105179c1(hotBookInfo);
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C40358a c40358a = this.f98515h;
        if (c40358a != null && !c40358a.m106461l()) {
            this.f98515h.m106455d(true);
        }
        super.onDestroy();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f98514g = new ArrayList();
        m105196A9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f98519l = (InterfaceC25748d) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_hotbook_list, (ViewGroup) null);
        this.f98517j = inflater;
        this.f98516i = (LinearLayout) viewInflate.findViewById(C25727R.id.nContainer);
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

    /* renamed from: z9 */
    public final void m105199z9(final C25733b hotBooks) {
        LayoutInflater layoutInflater;
        if (getActivity() != null && (layoutInflater = this.f98517j) != null) {
            TitleHorizonScrollView titleHorizonScrollView = (TitleHorizonScrollView) layoutInflater.inflate(C25727R.layout.book_store_listview, (ViewGroup) null);
            titleHorizonScrollView.getTvTitle().setText(hotBooks.f98434b);
            if (this.f98514g.size() == 0) {
                titleHorizonScrollView.getLineDivider().setBackgroundColor(getResources().getColor(C25727R.color.yellow_ed9f2f));
            } else if (this.f98514g.size() == 1) {
                titleHorizonScrollView.getLineDivider().setBackgroundColor(getResources().getColor(C25727R.color.green_8dc033));
            }
            titleHorizonScrollView.setHotBookInfo(hotBooks);
            titleHorizonScrollView.setListener(this);
            for (AbstractC25732a abstractC25732a : hotBooks.f98436d) {
                if (getActivity() != null) {
                    NewBookView newBookView = (NewBookView) this.f98517j.inflate(C25727R.layout.book_store_hot_book_item, (ViewGroup) null);
                    titleHorizonScrollView.getLlcontainer().addView(newBookView);
                    newBookView.setOnBookViewClickListener(this);
                    newBookView.setBookInfo(abstractC25732a);
                    String strM4699h = C3030c.m4699h(String.valueOf(C26104j.m106658d(abstractC25732a.getBookCover())));
                    if (!C26117w.m106865q(strM4699h) && !new File(strM4699h).exists()) {
                        this.f98518k.m105607l(abstractC25732a.getBookCover(), new C25746b(newBookView));
                    }
                }
            }
            if (C26113s.m106797a(hotBooks.f98437e)) {
                String strM4694c = C3030c.m4694c(hotBooks.f98437e);
                Bitmap bitmapM105612q = this.f98518k.m105612q(strM4694c);
                if (bitmapM105612q != null) {
                    titleHorizonScrollView.getBook_icon().setImageBitmap(bitmapM105612q);
                } else {
                    this.f98518k.m105607l(hotBooks.f98437e, new C25747c(strM4694c, titleHorizonScrollView));
                }
            }
            this.f98516i.addView(titleHorizonScrollView);
            View imageView = new ImageView(getActivity());
            imageView.setBackgroundResource(C25727R.color.gray_b2b2b2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
            layoutParams.setMargins((int) C6514d.m23592a(getActivity(), 12.0f), 0, (int) C6514d.m23592a(getActivity(), 12.0f), 0);
            imageView.setLayoutParams(layoutParams);
            this.f98516i.addView(imageView);
        }
    }
}
