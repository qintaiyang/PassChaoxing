package com.chaoxing.mobile.group.topic;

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
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicCreateFolderActivity;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.topic.TopicFolderAdapter;
import com.chaoxing.study.account.AccountManager;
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
public class TopicFolderListFragment extends BaseFragment implements InterfaceC32467c, View.OnClickListener {

    /* renamed from: B */
    public static final int f49706B = 0;

    /* renamed from: C */
    public static final int f49707C = 1;

    /* renamed from: D */
    public static final int f49708D = 2;

    /* renamed from: E */
    public static final String f49709E = "option";

    /* renamed from: F */
    public static final String f49710F = "folder";

    /* renamed from: G */
    public static final String f49711G = "movedFolderList";

    /* renamed from: H */
    public static final String f49712H = "movedTopicList";

    /* renamed from: I */
    public static final int f49713I = 240;

    /* renamed from: e */
    public Topic f49715e;

    /* renamed from: f */
    public Group f49716f;

    /* renamed from: g */
    public TopicFolder f49717g;

    /* renamed from: h */
    public Button f49718h;

    /* renamed from: i */
    public TextView f49719i;

    /* renamed from: j */
    public RecyclerView f49720j;

    /* renamed from: k */
    public View f49721k;

    /* renamed from: l */
    public C14536h f49722l;

    /* renamed from: n */
    public TopicFolderAdapter f49724n;

    /* renamed from: o */
    public TopicFolder f49725o;

    /* renamed from: p */
    public Button f49726p;

    /* renamed from: q */
    public Activity f49727q;

    /* renamed from: r */
    public int f49728r;

    /* renamed from: s */
    public TopicFolder f49729s;

    /* renamed from: t */
    public TextView f49730t;

    /* renamed from: u */
    public CourseGroupClassItem f49731u;

    /* renamed from: v */
    public ArrayList<TopicFolder> f49732v;

    /* renamed from: w */
    public ArrayList<Topic> f49733w;

    /* renamed from: m */
    public List<TopicFolder> f49723m = new ArrayList();

    /* renamed from: x */
    public boolean f49734x = false;

    /* renamed from: y */
    public String f49735y = "";

    /* renamed from: z */
    public C14536h.e f49736z = new C14389a();

    /* renamed from: A */
    public C14536h.f f49714A = new C14390b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderListFragment$a */
    public class C14389a implements C14536h.e {
        public C14389a() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.e
        /* renamed from: b */
        public void mo54618b() {
            TopicFolderListFragment.this.f49721k.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.e
        /* renamed from: c */
        public void mo54619c(TopicFolder folder) {
            if (TopicFolderListFragment.this.isAdded()) {
                TopicFolderListFragment.this.f49721k.setVisibility(8);
                TopicFolderListFragment.this.m55586H9(folder);
                TopicFolderListFragment.this.f49726p.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.e
        /* renamed from: d */
        public void mo54620d(TopicFolder folder, String msg) {
            if (TopicFolderListFragment.this.isAdded()) {
                TopicFolderListFragment.this.f49721k.setVisibility(8);
                C6518a.m23606k(TopicFolderListFragment.this.f49727q, msg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderListFragment$b */
    public class C14390b implements C14536h.f {
        public C14390b() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.f
        /* renamed from: a */
        public void mo54621a(String msg) {
            if (TopicFolderListFragment.this.isAdded()) {
                TopicFolderListFragment.this.f49721k.setVisibility(8);
                C6518a.m23606k(TopicFolderListFragment.this.f49727q, msg).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.f
        /* renamed from: b */
        public void mo54622b(TopicFolder folder, String msg) {
            if (TopicFolderListFragment.this.isAdded()) {
                TopicFolderListFragment.this.f49721k.setVisibility(8);
                C6518a.m23606k(TopicFolderListFragment.this.f49727q, msg).m23623s();
                if (TopicFolderListFragment.this.f49728r == 1) {
                    TopicFolderListFragment.this.f49722l.m56061v(TopicFolderListFragment.this.f49725o, folder, TopicFolderListFragment.this.f49729s);
                    TopicFolderListFragment.this.getActivity().finish();
                } else {
                    TopicFolderListFragment.this.f49722l.m56060u(TopicFolderListFragment.this.f49725o, folder, TopicFolderListFragment.this.f49715e);
                    TopicFolderListFragment.this.getActivity().finish();
                }
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.f
        public void onStart() {
            TopicFolderListFragment.this.f49721k.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderListFragment$c */
    public class C14391c extends ClickableSpan {
        public C14391c() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            TopicFolderListFragment.this.m55583z9();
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
    /* renamed from: com.chaoxing.mobile.group.topic.TopicFolderListFragment$d */
    public class C14392d implements TopicFolderAdapter.InterfaceC14388d {
        public C14392d() {
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: f */
        public boolean mo54628f(TopicFolder folder) {
            if (folder == null) {
                return false;
            }
            if (TopicFolderListFragment.this.f49728r == 1) {
                return TopicFolderListFragment.this.f49729s.getId() == folder.getId();
            }
            if (TopicFolderListFragment.this.m55584C9()) {
                return TopicFolderListFragment.this.m55561D9(folder);
            }
            return false;
        }

        public /* synthetic */ C14392d(TopicFolderListFragment topicFolderListFragment, C14389a c14389a) {
            this();
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: a */
        public void mo54623a(TopicFolder folder) {
            if (TopicFolderListFragment.this.f49728r == 1) {
                TopicFolderListFragment.this.f49722l.m56058r(TopicFolderListFragment.this.f49727q, AccountManager.m97946E().m97969F(), folder, TopicFolderListFragment.this.f49729s, TopicFolderListFragment.this.f49716f, TopicFolderListFragment.this.f49714A);
            } else if (TopicFolderListFragment.this.m55584C9()) {
                TopicFolderListFragment.this.m55564I9(folder);
            } else {
                TopicFolderListFragment.this.f49722l.m56059s(TopicFolderListFragment.this.f49727q, AccountManager.m97946E().m97969F(), folder, TopicFolderListFragment.this.f49715e, TopicFolderListFragment.this.f49714A);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: c */
        public void mo54625c(TopicFolder folder) {
            TopicFolderListFragment.this.m55586H9(folder);
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: d */
        public boolean mo54626d(TopicFolder folder) {
            return TopicFolderListFragment.this.f49725o.getId() == folder.getId();
        }

        @Override // com.chaoxing.mobile.group.topic.TopicFolderAdapter.InterfaceC14388d
        /* renamed from: e */
        public boolean mo54627e(TopicFolder folder) {
            return TopicFolderListFragment.this.f49717g.getId() == folder.getId();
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m55564I9(TopicFolder topicFolder) {
        topicFolder.setParentFolder(null);
        topicFolder.setFolders(null);
        Intent intent = new Intent();
        intent.putExtra("selectFolder", topicFolder);
        this.f49727q.setResult(-1, intent);
        this.f49727q.finish();
    }

    /* renamed from: C9 */
    public final boolean m55584C9() {
        return 2 == this.f49728r;
    }

    /* renamed from: B9 */
    private void m55560B9(View rootView) {
        this.f49718h = (Button) rootView.findViewById(C8207R.id.btnLeft);
        this.f49726p = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f49719i = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f49720j = (RecyclerView) rootView.findViewById(C8207R.id.rvTopicFolderList);
        this.f49721k = rootView.findViewById(C8207R.id.loadView);
        TopicFolderAdapter topicFolderAdapter = new TopicFolderAdapter(this.f49723m);
        this.f49724n = topicFolderAdapter;
        topicFolderAdapter.m55557q(new C14392d(this, null));
        this.f49720j.setLayoutManager(new LinearLayoutManager(this.f49727q));
        this.f49720j.setAdapter(this.f49724n);
        m55566d4(getString(C8207R.string.common_move_to));
        this.f49718h.setOnClickListener(this);
        this.f49726p.setOnClickListener(this);
        this.f49726p.setBackgroundResource(C8207R.drawable.note_create_folder);
        ((RelativeLayout.LayoutParams) this.f49726p.getLayoutParams()).setMargins(0, 0, (int) C6514d.m23592a(getContext(), 15.0f), 0);
        this.f49726p.setVisibility(8);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.tvEmptyTag);
        this.f49730t = textView;
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public boolean m55561D9(TopicFolder folder) {
        Iterator<TopicFolder> it = this.f49732v.iterator();
        while (it.hasNext()) {
            if (folder.getId() == it.next().getId()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F9 */
    private void m55562F9() {
        Topic topic = this.f49715e;
        if (topic != null) {
            this.f49735y = C14531c.m56033f(this.f49731u, topic.getTags());
        }
        this.f49722l.m56057q(this.f49727q.getApplicationContext(), this.f49716f, this.f49735y, this.f49736z);
    }

    /* renamed from: G9 */
    public static TopicFolderListFragment m55563G9(Bundle data) {
        TopicFolderListFragment topicFolderListFragment = new TopicFolderListFragment();
        topicFolderListFragment.setArguments(data);
        return topicFolderListFragment;
    }

    /* renamed from: J9 */
    private void m55565J9() {
        String string = getString(C8207R.string.topiclist_createfolder);
        String string2 = getString(C8207R.string.topiclist_createfolder_tag);
        int iIndexOf = string.indexOf(string2);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new C14391c(), iIndexOf, string2.length() + iIndexOf, 33);
        this.f49730t.setText(spannableString);
        this.f49730t.setMovementMethod(LinkMovementMethod.getInstance());
        this.f49730t.setVisibility(0);
    }

    /* renamed from: d4 */
    private void m55566d4(String title) {
        this.f49719i.setText(title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z9 */
    public void m55583z9() {
        Intent intent = new Intent(getActivity(), (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putInt("from", 61217);
        bundle.putParcelable("courseGroupClassInfo", this.f49731u);
        bundle.putInt("rootFolderId", this.f49717g.getId());
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f49716f);
        bundle.putBoolean("isResFolder", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 240);
    }

    /* renamed from: E9 */
    public final boolean m55585E9(List<Topic> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getTags());
        }
        String str = (String) arrayList.get(0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!((String) it2.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: H9 */
    public final void m55586H9(TopicFolder folder) {
        this.f49717g = folder;
        List<TopicFolder> folders = folder.getFolders();
        if (folders == null) {
            folders = new ArrayList<>();
        }
        this.f49723m.clear();
        if (this.f49717g.getId() != 0) {
            this.f49723m.add(this.f49717g);
        } else if (folders.isEmpty()) {
            this.f49717g.setFolders(folders);
            m55565J9();
        } else {
            this.f49723m.add(this.f49722l.m56052j());
        }
        if (!folders.isEmpty()) {
            this.f49730t.setVisibility(8);
        }
        this.f49723m.addAll(folders);
        this.f49724n.notifyDataSetChanged();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return this.f49717g.getId() == 0;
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
        topicFolder.setCircleId(Integer.parseInt(this.f49716f.getId()));
        topicFolder.setParentFolder(this.f49717g);
        topicFolder.setPid(this.f49717g.getId());
        this.f49717g.getFolders().add(0, topicFolder);
        m55586H9(this.f49717g);
        C14536h.m56046t().m56062w(this.f49717g);
        C14536h.m56046t().m56063x(this.f49717g);
    }

    /* renamed from: A9 */
    private boolean m55559A9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49715e = (Topic) arguments.getParcelable("topic");
        this.f49716f = (Group) arguments.getParcelable("group");
        this.f49725o = (TopicFolder) arguments.getParcelable("mfolder");
        this.f49732v = arguments.getParcelableArrayList("movedFolderList");
        this.f49733w = arguments.getParcelableArrayList(f49712H);
        this.f49731u = (CourseGroupClassItem) arguments.getParcelable("courseGroupClassInfo");
        this.f49729s = (TopicFolder) arguments.getParcelable("folder");
        this.f49728r = arguments.getInt("option", 0);
        ArrayList<Topic> arrayList = this.f49733w;
        if (arrayList != null && arrayList.size() > 0) {
            if (this.f49733w.size() <= 1 || m55585E9(this.f49733w)) {
                this.f49735y = C14531c.m56033f(this.f49731u, this.f49733w.get(0).getTags());
                this.f49734x = false;
            } else {
                this.f49734x = true;
                this.f49735y = C14531c.m56036i(this.f49731u, 3);
            }
        }
        if (this.f49725o == null) {
            this.f49725o = this.f49722l.m56052j();
        }
        if (this.f49716f == null) {
            return false;
        }
        int i11 = this.f49728r;
        if (i11 == 1 && this.f49729s == null) {
            return false;
        }
        if (i11 == 0 && this.f49715e == null) {
            return false;
        }
        if (m55584C9()) {
            if (this.f49725o == null) {
                return false;
            }
            if (this.f49732v == null && this.f49733w == null) {
                return false;
            }
        }
        this.f49717g = this.f49722l.m56052j();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f49727q = activity;
        this.f49722l = C14536h.m56046t();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!hasPrevious()) {
            m55586H9(this.f49717g.getParentFolder());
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
            m55583z9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topicfolder_list, (ViewGroup) null);
        if (!m55559A9()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        m55560B9(viewInflate);
        m55562F9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f49722l.m56051i();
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
