package com.chaoxing.mobile.group.forward;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.C14123t;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicCreateFolderActivity;
import com.chaoxing.mobile.group.topic.C14531c;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.topic.TopicFolderAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FowordTopicFolderListFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: A */
    public static final int f48680A = 240;

    /* renamed from: u */
    public static final int f48681u = 0;

    /* renamed from: v */
    public static final int f48682v = 1;

    /* renamed from: w */
    public static final int f48683w = 2;

    /* renamed from: x */
    public static final String f48684x = "option";

    /* renamed from: y */
    public static final String f48685y = "folder";

    /* renamed from: z */
    public static final String f48686z = "movedFolderList";

    /* renamed from: e */
    public Group f48687e;

    /* renamed from: f */
    public TopicFolder f48688f;

    /* renamed from: g */
    public Button f48689g;

    /* renamed from: h */
    public TextView f48690h;

    /* renamed from: i */
    public RecyclerView f48691i;

    /* renamed from: j */
    public View f48692j;

    /* renamed from: k */
    public C14536h f48693k;

    /* renamed from: m */
    public TopicFolderAdapter f48695m;

    /* renamed from: n */
    public Button f48696n;

    /* renamed from: o */
    public Activity f48697o;

    /* renamed from: p */
    public TextView f48698p;

    /* renamed from: q */
    public CourseGroupClassItem f48699q;

    /* renamed from: r */
    public ArrayList<TopicFolder> f48700r;

    /* renamed from: l */
    public List<TopicFolder> f48694l = new ArrayList();

    /* renamed from: s */
    public C14536h.e f48701s = new C14169a();

    /* renamed from: t */
    public C14536h.f f48702t = new C14170b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.forward.FowordTopicFolderListFragment$a */
    public class C14169a implements C14536h.e {
        public C14169a() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.e
        /* renamed from: b */
        public void mo54618b() {
            FowordTopicFolderListFragment.this.f48692j.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.e
        /* renamed from: c */
        public void mo54619c(TopicFolder folder) {
            if (FowordTopicFolderListFragment.this.isAdded()) {
                FowordTopicFolderListFragment.this.f48692j.setVisibility(8);
                FowordTopicFolderListFragment.this.m54617x9(folder);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.e
        /* renamed from: d */
        public void mo54620d(TopicFolder folder, String msg) {
            if (FowordTopicFolderListFragment.this.isAdded()) {
                FowordTopicFolderListFragment.this.f48692j.setVisibility(8);
                C6518a.m23606k(FowordTopicFolderListFragment.this.f48697o, msg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.forward.FowordTopicFolderListFragment$b */
    public class C14170b implements C14536h.f {
        public C14170b() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.f
        /* renamed from: a */
        public void mo54621a(String msg) {
            if (FowordTopicFolderListFragment.this.isAdded()) {
                FowordTopicFolderListFragment.this.f48692j.setVisibility(8);
                C6518a.m23606k(FowordTopicFolderListFragment.this.f48697o, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.f
        /* renamed from: b */
        public void mo54622b(TopicFolder folder, String msg) {
            if (FowordTopicFolderListFragment.this.isAdded()) {
                FowordTopicFolderListFragment.this.f48692j.setVisibility(8);
                C6518a.m23606k(FowordTopicFolderListFragment.this.f48697o, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.f
        public void onStart() {
            FowordTopicFolderListFragment.this.f48692j.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.forward.FowordTopicFolderListFragment$c */
    public class C14171c extends ClickableSpan {
        public C14171c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            FowordTopicFolderListFragment.this.m54609p9();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(Color.parseColor("#0099ff"));
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.forward.FowordTopicFolderListFragment$d */
    public class C14172d implements TopicFolderAdapter.InterfaceC14388d {
        public C14172d() {
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: d */
        public boolean mo54626d(TopicFolder folder) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: f */
        public boolean mo54628f(TopicFolder folder) {
            return false;
        }

        public /* synthetic */ C14172d(FowordTopicFolderListFragment fowordTopicFolderListFragment, C14169a c14169a) {
            this();
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: c */
        public void mo54625c(TopicFolder folder) {
            FowordTopicFolderListFragment.this.m54617x9(folder);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: e */
        public boolean mo54627e(TopicFolder folder) {
            return FowordTopicFolderListFragment.this.f48688f.getId() == folder.getId();
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: a */
        public void mo54623a(TopicFolder folder) {
            C14123t.m54263b().m54273e().mo51417a(FowordTopicFolderListFragment.this.f48687e, folder);
            FowordTopicFolderListFragment.this.getActivity().finish();
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: b */
        public boolean mo54624b(TopicFolder folder) {
            if (folder.getFolders() != null && !folder.getFolders().isEmpty()) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: v9 */
    public final void m54615v9(TopicFolder topicFolder) {
        topicFolder.setParentFolder(null);
        topicFolder.setFolders(null);
        Intent intent = new Intent();
        intent.putExtra("selectFolder", topicFolder);
        this.f48697o.setResult(-1, intent);
        this.f48697o.finish();
    }

    /* renamed from: d4 */
    private void m54602d4(String title) {
        this.f48690h.setText(title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p9 */
    public void m54609p9() {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putInt("from", 61217);
        bundle.putParcelable("courseGroupClassInfo", this.f48699q);
        bundle.putInt("rootFolderId", this.f48688f.getId());
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f48687e);
        bundle.putBoolean("isResFolder", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 240);
    }

    /* renamed from: r9 */
    private void m54611r9(View rootView) {
        this.f48689g = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f48696n = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f48690h = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f48691i = (RecyclerView) rootView.findViewById(C8207R.id.rvTopicFolderList);
        this.f48692j = rootView.findViewById(C8207R.id.loadView);
        TopicFolderAdapter topicFolderAdapter = new TopicFolderAdapter(this.f48694l);
        this.f48695m = topicFolderAdapter;
        topicFolderAdapter.m55557q(new C14172d(this, null));
        this.f48691i.setLayoutManager(new LinearLayoutManager(this.f48697o));
        this.f48691i.setAdapter(this.f48695m);
        m54602d4(getString(C8207R.string.menu_group_list_transfer_to));
        this.f48689g.setOnClickListener(this);
        this.f48696n.setOnClickListener(this);
        this.f48696n.setBackgroundResource(C8207R.drawable.note_create_folder);
        ((RelativeLayout.LayoutParams) this.f48696n.getLayoutParams()).setMargins(0, 0, (int) C6514d.m23592a(getContext(), 15.0f), 0);
        this.f48696n.setVisibility(8);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvEmptyTag);
        this.f48698p = textView;
        textView.setVisibility(8);
    }

    /* renamed from: u9 */
    public static FowordTopicFolderListFragment m54612u9(Bundle data) {
        FowordTopicFolderListFragment fowordTopicFolderListFragment = new FowordTopicFolderListFragment();
        fowordTopicFolderListFragment.setArguments(data);
        return fowordTopicFolderListFragment;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f48688f.getId() == 0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicFolder topicFolder;
        if (requestCode != 240 || data == null) {
            return;
        }
        Bundle extras = data.getExtras();
        if (extras.getInt("folderType") != 1 || (topicFolder = (TopicFolder) extras.getParcelable("topicFolder")) == null) {
            return;
        }
        topicFolder.setCircleId(Integer.parseInt(this.f48687e.getId()));
        topicFolder.setParentFolder(this.f48688f);
        topicFolder.setPid(this.f48688f.getId());
        this.f48688f.getFolders().add(0, topicFolder);
        m54617x9(this.f48688f);
        C14536h.m56046t().m56062w(this.f48688f);
        C14536h.m56046t().m56063x(this.f48688f);
    }

    /* renamed from: s9 */
    public final boolean m54613s9(TopicFolder folder) {
        Iterator<TopicFolder> it = this.f48700r.iterator();
        while (it.hasNext()) {
            if (folder.getId() == it.next().getId()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t9 */
    public final void m54614t9() {
        this.f48693k.m56057q(this.f48697o.getApplicationContext(), this.f48687e, C14531c.m56036i(this.f48699q, 1), this.f48701s);
    }

    /* renamed from: w9 */
    public final void m54616w9() {
        String string = getString(C8207R.string.topiclist_createfolder);
        String string2 = getString(C8207R.string.topiclist_createfolder_tag);
        int iIndexOf = string.indexOf(string2);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C14171c(), iIndexOf, string2.length() + iIndexOf, 33);
        this.f48698p.setText(spannableString);
        this.f48698p.setMovementMethod(LinkMovementMethod.getInstance());
        this.f48698p.setVisibility(0);
    }

    /* renamed from: x9 */
    public final void m54617x9(TopicFolder folder) {
        this.f48688f = folder;
        List<TopicFolder> folders = folder.getFolders();
        if (folders == null) {
            folders = new ArrayList<>();
        }
        this.f48694l.clear();
        if (this.f48688f.getId() == 0) {
            this.f48694l.add(this.f48693k.m56052j());
            if (folders.isEmpty()) {
                this.f48688f.setFolders(folders);
            }
        } else {
            this.f48694l.add(this.f48688f);
        }
        if (!folders.isEmpty()) {
            this.f48698p.setVisibility(8);
        }
        this.f48694l.addAll(folders);
        this.f48695m.notifyDataSetChanged();
    }

    /* renamed from: q9 */
    private boolean m54610q9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f48687e = (Group) arguments.getParcelable("group");
        this.f48700r = arguments.getParcelableArrayList("movedFolderList");
        if (this.f48687e == null) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f48697o = activity;
        this.f48693k = C14536h.m56046t();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!hasPrevious()) {
            m54617x9(this.f48688f.getParentFolder());
            return true;
        }
        getActivity().finish();
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m54609p9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topicfolder_list, (ViewGroup) null);
        if (!m54610q9()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        m54611r9(viewInflate);
        m54614t9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f48693k.m56051i();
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
