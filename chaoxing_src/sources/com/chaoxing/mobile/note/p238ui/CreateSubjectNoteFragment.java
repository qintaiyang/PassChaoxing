package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.widget.ContentView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.UUID;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateSubjectNoteFragment extends BaseFragment2 implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: s */
    public static int f63527s = 636;

    /* renamed from: i */
    public TextView f63528i;

    /* renamed from: j */
    public EditText f63529j;

    /* renamed from: k */
    public ContentView f63530k;

    /* renamed from: l */
    public TextView f63531l;

    /* renamed from: m */
    public View f63532m;

    /* renamed from: o */
    public Activity f63534o;

    /* renamed from: p */
    public LoaderManager f63535p;

    /* renamed from: n */
    public Handler f63533n = new Handler();

    /* renamed from: q */
    public Attachment f63536q = null;

    /* renamed from: r */
    public C17328d f63537r = new C17691c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.CreateSubjectNoteFragment$a */
    public class RunnableC17689a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17689a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateSubjectNoteFragment.this.f63529j.requestFocus();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateSubjectNoteFragment$b */
    public class C17690b implements TextWatcher {
        public C17690b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 != null) {
                String string = s11.toString();
                if (string.length() > 200) {
                    CreateSubjectNoteFragment.this.f63529j.setText(string.substring(0, 200));
                    CreateSubjectNoteFragment.this.f63529j.setSelection(200);
                    C6518a.m23606k(CreateSubjectNoteFragment.this.f63534o, "标题限200字").m23623s();
                }
            }
            CreateSubjectNoteFragment.this.m69054u9();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateSubjectNoteFragment$c */
    public class C17691c extends C17328d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.CreateSubjectNoteFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$position;

            public a(final int val$position) {
                this.val$position = val$position;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!CreateSubjectNoteFragment.this.m31661k9()) {
                    CreateSubjectNoteFragment.this.f63530k.m74107n(this.val$position, false);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17691c() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: j */
        public void mo67091j(NoteText noteText, final int position) {
            CreateSubjectNoteFragment.this.f63533n.postDelayed(new a(position), 100L);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: v */
        public void mo67103v() {
            CreateSubjectNoteFragment.this.m69054u9();
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: a */
        public void mo67082a(final int position) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: k */
        public void mo67092k() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: i */
        public void mo67090i(NoteImage noteImage, int position) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: p */
        public void mo67097p(NoteImage noteImage, int position) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.CreateSubjectNoteFragment$d */
    public final class C17692d implements LoaderManager.LoaderCallbacks<TDataList<String>> {
        public C17692d() {
        }

        public /* synthetic */ C17692d(CreateSubjectNoteFragment createSubjectNoteFragment, RunnableC17689a runnableC17689a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<String>> loader, final TDataList<String> data) {
            CreateSubjectNoteFragment.this.f63535p.destroyLoader(CreateSubjectNoteFragment.f63527s);
            CreateSubjectNoteFragment.this.f63532m.setVisibility(8);
            if (data != null && data.getResult() == 1) {
                C17373o.m67576n(CreateSubjectNoteFragment.this.f63534o).m67592x();
                C17373o.m67576n(CreateSubjectNoteFragment.this.f63534o).m67591w();
                CreateSubjectNoteFragment.this.f63534o.finish();
            } else {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "笔记提交失败！";
                }
                C6518a.m23606k(CreateSubjectNoteFragment.this.f63534o, errorMsg).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == CreateSubjectNoteFragment.f63527s) {
                return new DataListLoader(CreateSubjectNoteFragment.this.f63534o, args, String.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<String>> loader) {
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    private void initView(View view) {
        this.f63528i = (TextView) view.findViewById(C8207R.id.tvNoteTitle);
        this.f63529j = (EditText) view.findViewById(C8207R.id.etTitle);
        ContentView contentView = (ContentView) view.findViewById(C8207R.id.edit_contentView);
        this.f63530k = contentView;
        contentView.setContentItemListener(this.f63537r);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_ok);
        this.f63531l = textView;
        textView.setOnClickListener(this);
        this.f63532m = view.findViewById(C8207R.id.loading_view);
        this.f63530k.setIsEdit(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u9 */
    public void m69054u9() {
        if (!TextUtils.isEmpty(this.f63529j.getText().toString())) {
            m69055v9(true);
        } else if (this.f63530k.getContentItems().isEmpty()) {
            m69055v9(false);
        } else {
            m69055v9(true);
        }
    }

    /* renamed from: v9 */
    private void m69055v9(boolean hasContent) {
        if (hasContent) {
            this.f63531l.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            this.f63531l.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff0099ff_4);
            this.f63531l.setClickable(true);
        } else {
            this.f63531l.setTextColor(getResources().getColor(C8207R.color.gray_999999));
            this.f63531l.setBackgroundResource(C8207R.drawable.bg_circular_bead_ff999999_3);
            this.f63531l.setClickable(false);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        this.f63534o.finish();
        return true;
    }

    /* renamed from: w9 */
    public final void m69056w9() {
        this.f63535p.destroyLoader(f63527s);
        String strM87210q = C21883s.m87210q();
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("cid", UUID.randomUUID().toString());
        map.put("title", this.f63529j.getText().toString());
        ContentItems contentItems = this.f63530k.getContentItems();
        String contentText = !contentItems.isEmpty() ? contentItems.getContentText() : "";
        if (contentText.length() > 20000) {
            C6518a.m23606k(this.f63534o, "正文不能超过20000字！").m23623s();
            return;
        }
        map.put("content", contentText);
        map.put("top", "0");
        map.put("attachment", this.f63536q != null ? new Gson().m107913D(this.f63536q) : "");
        map.put("noteBookType", "1");
        bundle.putString("url", strM87210q);
        bundle.putSerializable("nameValuePairs", map);
        this.f63532m.setVisibility(0);
        this.f63535p.initLoader(f63527s, bundle, new C17692d(this, null));
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f63535p = getLoaderManager();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f63536q = (Attachment) arguments.getParcelable("attachment");
        }
        ContentItems contentItems = new ContentItems(this.f63534o);
        contentItems.setContentText("");
        this.f63530k.setContentItems(contentItems);
        this.f63533n.postDelayed(new RunnableC17689a(), 300L);
        this.f63529j.addTextChangedListener(new C17690b());
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f63534o = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f63531l) {
            m69056w9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.create_subject_note_view, (ViewGroup) null);
        initView(viewInflate);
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
