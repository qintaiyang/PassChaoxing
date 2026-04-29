package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.input.CInput;
import com.chaoxing.input.CInputEditText;
import com.chaoxing.input.InterfaceC7614c;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.collect.FaceCollectManager;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ReplyResult;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicHistory;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.group.dao.C14150l;
import com.chaoxing.mobile.group.p230ui.SelectedImageAdapter;
import com.chaoxing.mobile.group.widget.AtToInBlueEditText;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import p010a9.C0112b;
import p1063wv.C41240a;
import p1086xh.C41407b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicEditorFragment extends Fragment {

    /* renamed from: J */
    public static final int f54456J = 850;

    /* renamed from: K */
    public static final int f54457K = 65298;

    /* renamed from: L */
    public static final int f54458L = 61946;

    /* renamed from: M */
    public static final int f54459M = 61947;

    /* renamed from: D */
    public File f54463D;

    /* renamed from: F */
    public SelectedImageAdapter f54465F;

    /* renamed from: G */
    public LoaderManager f54466G;

    /* renamed from: H */
    public UUID f54467H;

    /* renamed from: I */
    public boolean f54468I;

    /* renamed from: d */
    public Activity f54469d;

    /* renamed from: f */
    public View f54471f;

    /* renamed from: g */
    public CInputEditText f54472g;

    /* renamed from: h */
    public AtToInBlueEditText f54473h;

    /* renamed from: i */
    public ImageView f54474i;

    /* renamed from: j */
    public TextView f54475j;

    /* renamed from: k */
    public Button f54476k;

    /* renamed from: l */
    public View f54477l;

    /* renamed from: m */
    public RecyclerView f54478m;

    /* renamed from: n */
    public TextView f54479n;

    /* renamed from: o */
    public TextView f54480o;

    /* renamed from: p */
    public View f54481p;

    /* renamed from: q */
    public int f54482q;

    /* renamed from: r */
    public int f54483r;

    /* renamed from: s */
    public Group f54484s;

    /* renamed from: t */
    public String f54485t;

    /* renamed from: u */
    public String f54486u;

    /* renamed from: v */
    public String f54487v;

    /* renamed from: w */
    public C14150l f54488w;

    /* renamed from: x */
    public TopicHistory f54489x;

    /* renamed from: e */
    public Handler f54470e = new Handler();

    /* renamed from: y */
    public AlbumItem f54490y = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_ADD.ordinal());

    /* renamed from: z */
    public AlbumItem f54491z = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_GALLERY.ordinal());

    /* renamed from: A */
    public AlbumItem f54460A = new AlbumItem(AlbumItem.SELECT_TYPE.SELECT_TYPE_TAKE_PHOTO.ordinal());

    /* renamed from: B */
    public int f54461B = 9;

    /* renamed from: C */
    public int f54462C = 9;

    /* renamed from: E */
    public List<AlbumItem> f54464E = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$a */
    public class C15538a implements InterfaceC7614c {
        public C15538a() {
        }

        @Override // com.chaoxing.input.InterfaceC7614c
        /* renamed from: a */
        public void mo28645a(Context context) {
            if (TopicEditorFragment.this.f54472g.isFocused()) {
                CInput.m28631c(context, TopicEditorFragment.this.f54472g);
            } else if (TopicEditorFragment.this.f54473h.isFocused()) {
                CInput.m28631c(context, TopicEditorFragment.this.f54473h);
            }
        }

        @Override // com.chaoxing.input.InterfaceC7614c
        public InputConnection getInputConnection() {
            if (TopicEditorFragment.this.f54472g.isFocused()) {
                return TopicEditorFragment.this.f54472g.getInputConnection();
            }
            if (TopicEditorFragment.this.f54473h.isFocused()) {
                return TopicEditorFragment.this.f54473h.getInputConnection();
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$b */
    public class RunnableC15539b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15539b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ((LinearLayoutManager) TopicEditorFragment.this.f54478m.getLayoutManager()).smoothScrollToPosition(TopicEditorFragment.this.f54478m, null, TopicEditorFragment.this.f54465F.getItemCount());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$c */
    public class C15540c implements C41407b.h {
        public C15540c() {
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: a */
        public void mo42912a(AlbumItem albumItem, String url) {
            if (albumItem == null || TopicEditorFragment.this.f54464E == null || TopicEditorFragment.this.f54464E.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < TopicEditorFragment.this.f54464E.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) TopicEditorFragment.this.f54464E.get(i11)).getMediaPath())) {
                    albumItem.setUploadStatus(3);
                    albumItem.setMediaUrl(url);
                    if (TopicEditorFragment.this.f54465F != null) {
                        TopicEditorFragment.this.f54465F.notifyItemChanged(i11);
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: b */
        public void mo42913b(AlbumItem albumItem) {
            if (albumItem == null || TopicEditorFragment.this.f54464E == null || TopicEditorFragment.this.f54464E.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < TopicEditorFragment.this.f54464E.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) TopicEditorFragment.this.f54464E.get(i11)).getMediaPath())) {
                    albumItem.setUploadStatus(0);
                    albumItem.setProgress(0);
                    if (TopicEditorFragment.this.f54465F != null) {
                        TopicEditorFragment.this.f54465F.notifyItemChanged(i11);
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: c */
        public void mo42914c(AlbumItem albumItem) {
            if (albumItem == null) {
                return;
            }
            TopicEditorFragment.this.f54464E.remove(albumItem);
            if (TopicEditorFragment.this.f54464E.size() < TopicEditorFragment.this.f54462C) {
                TopicEditorFragment.this.f54464E.add(TopicEditorFragment.this.f54490y);
            }
            if (TopicEditorFragment.this.f54465F != null) {
                TopicEditorFragment.this.f54465F.notifyDataSetChanged();
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: d */
        public void mo42915d(AlbumItem albumItem) {
            if (TopicEditorFragment.this.f54464E == null || TopicEditorFragment.this.f54464E.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < TopicEditorFragment.this.f54464E.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) TopicEditorFragment.this.f54464E.get(i11)).getMediaPath())) {
                    albumItem.setUploadStatus(2);
                    if (TopicEditorFragment.this.f54465F != null) {
                        TopicEditorFragment.this.f54465F.notifyItemChanged(i11);
                    }
                }
            }
        }

        @Override // p1086xh.C41407b.h
        /* renamed from: e */
        public void mo42916e(AlbumItem albumItem, long bytes, long total) {
            if (albumItem == null || TopicEditorFragment.this.f54464E == null || TopicEditorFragment.this.f54464E.isEmpty()) {
                return;
            }
            for (int i11 = 0; i11 < TopicEditorFragment.this.f54464E.size(); i11++) {
                if (C26117w.m106852d(albumItem.getMediaPath(), ((AlbumItem) TopicEditorFragment.this.f54464E.get(i11)).getMediaPath())) {
                    int i12 = (int) (((bytes * 1.0d) / total) * 100.0d);
                    if (i12 == albumItem.getProgress()) {
                        return;
                    }
                    albumItem.setProgress(i12);
                    albumItem.setUploadStatus(1);
                    if (TopicEditorFragment.this.f54465F != null) {
                        TopicEditorFragment.this.f54465F.notifyItemChanged(i11);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$d */
    public class ViewOnClickListenerC15541d implements View.OnClickListener {
        public ViewOnClickListenerC15541d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicEditorFragment.this.m60109ia(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$e */
    public class ViewOnFocusChangeListenerC15542e implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC15542e() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (!TopicEditorFragment.this.f54468I) {
                TopicEditorFragment.this.f54468I = true;
            } else if (hasFocus) {
                TopicEditorFragment.this.m60109ia(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$f */
    public class C15543f implements TextWatcher {
        public C15543f() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            TopicEditorFragment.this.m60105ba();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$g */
    public class RunnableC15544g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$fileUrls;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ HashMap val$fieldsMap;
            final /* synthetic */ String val$url;

            public a(final String val$url, final HashMap val$fieldsMap) {
                this.val$url = val$url;
                this.val$fieldsMap = val$fieldsMap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TopicEditorFragment.this.isAdded()) {
                    Bundle bundle = new Bundle();
                    bundle.putString("url", this.val$url);
                    TopicEditorFragment.this.f54466G.initLoader(65298, bundle, TopicEditorFragment.this.new C15547j(this.val$fieldsMap));
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TopicEditorFragment.this.f54469d != null && TopicEditorFragment.this.isAdded()) {
                    TopicEditorFragment.this.m60068S9("抱歉，发表话题失败~~(>_<)~~，请稍后再试");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC15544g(final String val$fileUrls) {
            this.val$fileUrls = val$fileUrls;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM86689G3 = C21883s.m86689G3(TopicEditorFragment.this.m60095M9(), TopicEditorFragment.this.f54484s.getBbsid());
                HashMap map = new HashMap();
                TopicEditorFragment.this.m60104aa(map, this.val$fileUrls);
                TopicEditorFragment.this.f54470e.post(new a(strM86689G3, map));
            } catch (Exception e11) {
                e11.printStackTrace();
                TopicEditorFragment.this.f54470e.post(new b());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$h */
    public class ViewOnClickListenerC15545h implements View.OnClickListener {
        public ViewOnClickListenerC15545h() {
        }

        public /* synthetic */ ViewOnClickListenerC15545h(TopicEditorFragment topicEditorFragment, C15538a c15538a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.rlContainer) {
                TopicEditorFragment.this.m60094L9(0, null);
            } else if (id2 == C8207R.id.btnSelectImage) {
                TopicEditorFragment.this.m60108ha();
            } else if (id2 == C8207R.id.btnSubmit) {
                TopicEditorFragment.this.m60072ea();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$i */
    public final class C15546i implements SelectedImageAdapter.InterfaceC15328h {
        public C15546i() {
        }

        public /* synthetic */ C15546i(TopicEditorFragment topicEditorFragment, C15538a c15538a) {
            this();
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: c */
        public void mo55414c() {
            TopicEditorFragment.this.m60069U9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: d */
        public void mo55415d(SelectedImageAdapter.ImageViewHolder holder) {
            TopicEditorFragment.this.m60093K9(holder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: e */
        public void mo55416e() {
            TopicEditorFragment.this.m60069U9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: f */
        public void mo55417f(SelectedImageAdapter.ImageViewHolder holder) {
            TopicEditorFragment.this.m60070V9(holder.getAdapterPosition());
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: g */
        public void mo55418g(SelectedImageAdapter.ImageViewHolder holder) {
            AlbumItem albumItem = holder.f53623a;
            if (albumItem == null || albumItem.getMediaType() != AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(holder.f53623a);
            TopicEditorFragment.this.m60111ka(arrayList);
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: h */
        public void mo55419h() {
            TopicEditorFragment.this.m60073ga();
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: a */
        public void mo55412a() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.SelectedImageAdapter.InterfaceC15328h
        /* renamed from: b */
        public void mo55413b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicEditorFragment$j */
    public final class C15547j implements LoaderManager.LoaderCallbacks<TData<TopicEditResult>> {

        /* renamed from: a */
        public HashMap<String, String> f54499a;

        public C15547j(HashMap<String, String> fieldsMap) {
            this.f54499a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<TopicEditResult>> loader, TData<TopicEditResult> data) {
            TopicEditorFragment.this.f54481p.setVisibility(8);
            TopicEditorFragment.this.f54466G.destroyLoader(65298);
            if (data.getResult() == 1) {
                TopicEditorFragment.this.m60099T9(data.getMsg(), data.getJson());
                return;
            }
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "抱歉，发表话题失败~~(>_<)~~，请稍后再试";
            }
            TopicEditorFragment.this.m60068S9(errorMsg);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<TopicEditResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65298) {
                args.putSerializable("fieldsMap", this.f54499a);
                return new DepDataLoader(TopicEditorFragment.this.f54469d, args, ReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<TopicEditResult>> loader) {
        }
    }

    /* renamed from: I9 */
    private void m60065I9(List<AlbumItem> selectedImages) {
        if (selectedImages == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (selectedImages.isEmpty()) {
            m60107fa();
            return;
        }
        this.f54464E.clear();
        int size = selectedImages.size();
        int i11 = this.f54461B;
        if (size <= i11) {
            this.f54464E.addAll(selectedImages);
            arrayList.addAll(selectedImages);
        } else {
            this.f54464E.addAll(selectedImages.subList(0, i11));
            arrayList.addAll(selectedImages.subList(0, this.f54461B));
        }
        this.f54464E.add(this.f54490y);
        this.f54465F.notifyDataSetChanged();
        m60109ia(true);
        m60100W9();
        m60111ka(arrayList);
        this.f54470e.postDelayed(new RunnableC15539b(), 200L);
    }

    /* renamed from: Q9 */
    private void m60066Q9() {
        this.f54488w = C14150l.m54459n(this.f54469d);
    }

    /* renamed from: R9 */
    public static TopicEditorFragment m60067R9(Bundle args) {
        TopicEditorFragment topicEditorFragment = new TopicEditorFragment();
        topicEditorFragment.setArguments(args);
        return topicEditorFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m60068S9(String msg) {
        C6518a.m23606k(this.f54469d, msg).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m60069U9() {
        Intent intent = new Intent();
        intent.setClass(this.f54469d, AlbumActivity.class);
        intent.putExtra(C41240a.f149751n, (ArrayList) m60097O9());
        intent.putExtra("imgMaxSize", this.f54462C);
        startActivityForResult(intent, f54458L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m60070V9(int position) {
        Intent intent = new Intent();
        intent.setClass(this.f54469d, AlbumGalleryActivity.class);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m60097O9());
        intent.putExtra(C41240a.f149751n, arrayList);
        intent.putExtra("position", position);
        startActivityForResult(intent, f54458L);
    }

    /* renamed from: ca */
    private void m60071ca() {
        if (this.f54482q == 1) {
            m60109ia(true);
        } else {
            m60109ia(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m60072ea() {
        this.f54481p.setVisibility(0);
        List<AlbumItem> listM60097O9 = m60097O9();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < listM60097O9.size(); i11++) {
            AlbumItem albumItem = listM60097O9.get(i11);
            if (i11 == listM60097O9.size() - 1) {
                sb2.append(albumItem.getMediaUrl());
            } else {
                sb2.append(albumItem.getMediaUrl());
                sb2.append(";");
            }
        }
        m60110ja(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m60073ga() {
        if (ContextCompat.checkSelfPermission(this.f54469d, "android.permission.READ_EXTERNAL_STORAGE") != 0 || ContextCompat.checkSelfPermission(this.f54469d, "android.permission.CAMERA") != 0) {
            ActivityCompat.requestPermissions(this.f54469d, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
            return;
        }
        if (m60096N9() >= this.f54461B) {
            C6518a.m23606k(this.f54469d, "亲，您添加的图片数量已经达到限制了哦~").m23623s();
            return;
        }
        File file = new File(C15916q.m61442h(), System.currentTimeMillis() + C19747o.f72588d);
        this.f54463D = file;
        if (!file.getParentFile().exists()) {
            this.f54463D.getParentFile().mkdirs();
        }
        Uri uriForFile = FileProvider.getUriForFile(getContext(), C0112b.m560a() + ".appFileProvider", this.f54463D);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("orientation", 0);
        intent.putExtra("output", uriForFile);
        startActivityForResult(intent, f54459M);
    }

    private void initView(View view) {
        View viewFindViewById = view.findViewById(C8207R.id.rlContainer);
        this.f54471f = viewFindViewById;
        C15538a c15538a = null;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC15545h(this, c15538a));
        CInputEditText cInputEditText = (CInputEditText) view.findViewById(C8207R.id.etTitle);
        this.f54472g = cInputEditText;
        m60103Z9(cInputEditText);
        this.f54472g.setVisibility(8);
        this.f54473h = (AtToInBlueEditText) view.findViewById(C8207R.id.etContent);
        if (TextUtils.isEmpty(this.f54486u)) {
            this.f54473h.setHint(C8207R.string.topic_content_hint);
        } else {
            this.f54473h.setHint(this.f54486u);
        }
        m60103Z9(this.f54473h);
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f54474i = imageView;
        if (this.f54482q == 2) {
            imageView.setVisibility(8);
        }
        this.f54474i.setOnClickListener(new ViewOnClickListenerC15545h(this, c15538a));
        this.f54475j = (TextView) view.findViewById(C8207R.id.tvImageCount);
        Button button = (Button) view.findViewById(C8207R.id.btnSubmit);
        this.f54476k = button;
        button.setOnClickListener(new ViewOnClickListenerC15545h(this, c15538a));
        this.f54476k.setEnabled(false);
        this.f54477l = view.findViewById(C8207R.id.rlImagePanel);
        this.f54478m = (RecyclerView) view.findViewById(C8207R.id.rvSelectedImage);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f54469d);
        linearLayoutManager.setOrientation(0);
        this.f54478m.setLayoutManager(linearLayoutManager);
        SelectedImageAdapter selectedImageAdapter = new SelectedImageAdapter(this.f54469d, this.f54464E);
        this.f54465F = selectedImageAdapter;
        this.f54478m.setAdapter(selectedImageAdapter);
        this.f54465F.m59183p(new C15546i(this, c15538a));
        TextView textView = (TextView) view.findViewById(C8207R.id.tvSelectedCount);
        this.f54479n = textView;
        textView.setText("0/" + this.f54461B);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.tvSelectTip);
        this.f54480o = textView2;
        textView2.setText("还可以选择图片");
        this.f54481p = view.findViewById(C8207R.id.viewLoading);
        m60107fa();
        m60102Y9(view);
        m60092J9();
    }

    /* renamed from: K9 */
    public final void m60093K9(SelectedImageAdapter.ImageViewHolder holder) {
        this.f54464E.remove(holder.getAdapterPosition());
        this.f54465F.notifyItemRemoved(holder.getAdapterPosition());
        m60100W9();
        if (this.f54464E.size() <= 1) {
            m60107fa();
        }
    }

    /* renamed from: M9 */
    public final List<NameValuePair> m60095M9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("uuid", this.f54467H.toString()));
        if (!C26117w.m106865q(this.f54484s.getBbsid())) {
            arrayList.add(new BasicNameValuePair("bbsid", this.f54484s.getBbsid()));
        }
        arrayList.add(new BasicNameValuePair("puid", AccountManager.m97946E().m97969F().getPuid()));
        if (this.f54483r > 0) {
            arrayList.add(new BasicNameValuePair("maxW", this.f54483r + ""));
        }
        return arrayList;
    }

    /* renamed from: N9 */
    public int m60096N9() {
        Iterator<AlbumItem> it = this.f54464E.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getSelectType() == AlbumItem.SELECT_TYPE.SELECT_TYPE_IMAGE.ordinal()) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: O9 */
    public List<AlbumItem> m60097O9() {
        ArrayList arrayList = new ArrayList();
        List<AlbumItem> list = this.f54464E;
        if (list != null) {
            for (AlbumItem albumItem : list) {
                if (albumItem.getSelectType() == AlbumItem.SELECT_TYPE.SELECT_TYPE_IMAGE.ordinal()) {
                    arrayList.add(albumItem);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: P9 */
    public void m60098P9() {
        ((InputMethodManager) this.f54469d.getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f54473h.getWindowToken(), 0);
    }

    /* renamed from: T9 */
    public void m60099T9(String msg, String resultJson) {
        if (msg != null) {
            C6518a.m23606k(this.f54469d, msg).m23623s();
        }
        m60107fa();
        m60109ia(false);
        this.f54472g.setText("");
        this.f54473h.setText("");
        m60105ba();
        m60094L9(-1, resultJson);
    }

    /* renamed from: X9 */
    public final void m60101X9() {
        String strTrim = this.f54472g.getText().toString().trim();
        String strTrim2 = this.f54473h.getText().toString().trim();
        List<AlbumItem> listM60097O9 = m60097O9();
        if (C26117w.m106865q(strTrim) && C26117w.m106865q(strTrim2) && listM60097O9.isEmpty()) {
            return;
        }
        String str = "";
        for (int i11 = 0; i11 < listM60097O9.size(); i11++) {
            String mediaPath = listM60097O9.get(i11).getMediaPath();
            str = i11 == listM60097O9.size() - 1 ? str + mediaPath : str + mediaPath + ";";
        }
        TopicHistory topicHistory = new TopicHistory();
        topicHistory.setUid(AccountManager.m97946E().m97969F().getUid());
        topicHistory.setUuid(this.f54467H.toString());
        topicHistory.setSelectImg(str);
        topicHistory.setTitle(strTrim);
        topicHistory.setContent(strTrim2);
        Group group = this.f54484s;
        if (group != null) {
            topicHistory.setGroupId(group.getId());
            topicHistory.setGroupBBSId(this.f54484s.getBbsid());
        }
        topicHistory.setIsRtf(0);
        topicHistory.setIsNormalSave(0);
        this.f54488w.m54461B(topicHistory);
    }

    /* renamed from: Z9 */
    public final void m60103Z9(EditText editor) {
        editor.setOnClickListener(new ViewOnClickListenerC15541d());
        editor.setOnFocusChangeListener(new ViewOnFocusChangeListenerC15542e());
        editor.addTextChangedListener(new C15543f());
    }

    /* renamed from: aa */
    public final void m60104aa(HashMap<String, String> fieldsMap, String fileUrls) throws Exception {
        fieldsMap.put(C14138b0.f48525g, this.f54472g.getText().toString().trim());
        fieldsMap.put(C14138b0.f48526h, this.f54473h.getText().toString().trim());
        if (!C26117w.m106865q(this.f54485t)) {
            fieldsMap.put("flagInfo", this.f54485t);
        }
        if (C33960f.m137137m(fileUrls)) {
            fieldsMap.put("files_url", fileUrls);
        }
        if (C26117w.m106867s(this.f54487v)) {
            return;
        }
        fieldsMap.put("attachment", this.f54487v);
    }

    /* renamed from: da */
    public void m60106da() {
        ((InputMethodManager) this.f54469d.getApplicationContext().getSystemService("input_method")).showSoftInput(this.f54473h, 2);
    }

    /* renamed from: fa */
    public final void m60107fa() {
        this.f54464E.clear();
        this.f54464E.add(this.f54491z);
        this.f54464E.add(this.f54460A);
        this.f54465F.notifyDataSetChanged();
        m60100W9();
    }

    /* renamed from: ha */
    public final void m60108ha() {
        if (this.f54477l.getVisibility() == 0) {
            this.f54477l.setVisibility(8);
        } else {
            this.f54477l.setVisibility(0);
            m60098P9();
        }
    }

    /* renamed from: ia */
    public final void m60109ia(boolean flag) {
        if (flag) {
            this.f54477l.setVisibility(0);
            m60098P9();
        } else {
            this.f54477l.setVisibility(8);
            m60106da();
        }
    }

    /* renamed from: ja */
    public final void m60110ja(String fileUrls) {
        this.f54466G.destroyLoader(65298);
        new Thread(new RunnableC15544g(fileUrls)).start();
    }

    /* renamed from: H9 */
    private void m60064H9(AlbumItem selectedImage) {
        int iM60096N9 = m60096N9();
        ArrayList arrayList = new ArrayList();
        if (iM60096N9 > 0) {
            this.f54464E.add(r0.size() - 1, selectedImage);
            this.f54465F.notifyItemInserted(this.f54464E.size() - 1);
        } else {
            this.f54464E.clear();
            this.f54464E.add(selectedImage);
            this.f54464E.add(this.f54490y);
            this.f54465F.notifyDataSetChanged();
        }
        arrayList.add(selectedImage);
        m60111ka(arrayList);
        m60100W9();
    }

    /* renamed from: J9 */
    public final void m60092J9() {
        boolean zM46929a0 = FaceCollectManager.m46881Z().m46929a0();
        if (CInput.m28638k() && zM46929a0) {
            CInput.m28632d((AppCompatActivity) getActivity(), new C15538a());
        }
    }

    /* renamed from: L9 */
    public void m60094L9(int status, String resultJson) {
        Bundle bundle;
        m60098P9();
        m60101X9();
        Bundle bundle2 = null;
        if (resultJson != null) {
            try {
                bundle = new Bundle();
            } catch (Exception e11) {
                e = e11;
            }
            try {
                bundle.putString("NewTopicJson", resultJson);
                bundle2 = bundle;
            } catch (Exception e12) {
                e = e12;
                bundle2 = bundle;
                e.printStackTrace();
                Intent intent = new Intent();
                intent.putExtra("args", bundle2);
                getActivity().setResult(status, intent);
                getActivity().finish();
            }
        }
        Intent intent2 = new Intent();
        intent2.putExtra("args", bundle2);
        getActivity().setResult(status, intent2);
        getActivity().finish();
    }

    /* renamed from: W9 */
    public final void m60100W9() {
        int iM60096N9 = m60096N9();
        if (iM60096N9 == 0) {
            this.f54475j.setVisibility(8);
            this.f54475j.setText("");
        } else {
            this.f54475j.setText(iM60096N9 + "");
            this.f54475j.setVisibility(0);
        }
        this.f54479n.setText(iM60096N9 + "/" + this.f54461B);
        if (iM60096N9 < this.f54461B) {
            this.f54480o.setText("还可以选择图片");
        } else {
            this.f54480o.setText("不能再选择图片了");
        }
        m60105ba();
    }

    /* renamed from: Y9 */
    public final void m60102Y9(View view) {
        boolean z11;
        boolean zM46929a0 = FaceCollectManager.m46881Z().m46929a0();
        RimeInputLayout rimeInputLayout = (RimeInputLayout) view.findViewById(C8207R.id.input_layout);
        if (zM46929a0 && CInput.m28638k()) {
            z11 = true;
        } else {
            z11 = false;
        }
        rimeInputLayout.setEnableCustomKeyboard(z11);
    }

    /* renamed from: ba */
    public void m60105ba() {
        int iM60096N9 = m60096N9();
        if (this.f54472g.getText().toString().trim().length() <= 0 && this.f54473h.getText().toString().trim().length() <= 0 && iM60096N9 <= 0) {
            this.f54476k.setEnabled(false);
        } else {
            this.f54476k.setEnabled(true);
        }
    }

    /* renamed from: ka */
    public final void m60111ka(List<AlbumItem> unUpload_imgs) {
        C41407b.m167696l().m167706s(unUpload_imgs, new C15540c());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        File file;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 61946 && resultCode == -1 && data != null) {
            m60065I9((ArrayList) data.getSerializableExtra(C41240a.f149751n));
            return;
        }
        if (requestCode == 61947 && (file = this.f54463D) != null && file.exists()) {
            String string = this.f54463D.toString();
            AlbumItem albumItem = new AlbumItem();
            albumItem.setMediaPath(string);
            m60064H9(albumItem);
            this.f54463D = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f54469d = getActivity();
        this.f54466G = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_editor, container, false);
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        if (this.f54467H == null) {
            this.f54467H = UUID.randomUUID();
        }
        Bundle arguments = getArguments();
        this.f54482q = arguments.getInt(RemoteMessageConst.INPUT_TYPE);
        this.f54483r = arguments.getInt("maxW");
        this.f54484s = (Group) arguments.getParcelable("group");
        this.f54485t = arguments.getString("flagInfo");
        this.f54486u = arguments.getString("hintText", "");
        this.f54487v = arguments.getString("attachment", "");
        Group group = this.f54484s;
        if (group != null && (!C26117w.m106865q(group.getId()) || !C26117w.m106865q(this.f54484s.getBbsid()))) {
            initView(viewInflate);
            m60066Q9();
            m60071ca();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return viewInflate;
        }
        getActivity().finish();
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
    @NBSInstrumented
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
}
