package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadspecial.ChapterDecoration;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.branch.TopicList;
import com.chaoxing.mobile.group.dao.C14152n;
import com.chaoxing.mobile.group.p230ui.GroupTopicSettingAdapter;
import com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40753p;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupTopicSettingActivity extends BaseActivity implements DataLoader.OnCompleteListener {

    /* renamed from: r */
    public static final int f52885r = 43690;

    /* renamed from: s */
    public static final int f52886s = 43691;

    /* renamed from: t */
    public static final int f52887t = 1;

    /* renamed from: u */
    public static final int f52888u = 2;

    /* renamed from: v */
    public static final int f52889v = 0;

    /* renamed from: w */
    public static final int f52890w = 1;

    /* renamed from: a */
    public RecyclerView f52891a;

    /* renamed from: b */
    public Button f52892b;

    /* renamed from: c */
    public Button f52893c;

    /* renamed from: d */
    public TextView f52894d;

    /* renamed from: f */
    public LoaderManager f52896f;

    /* renamed from: g */
    public Group f52897g;

    /* renamed from: h */
    public int f52898h;

    /* renamed from: i */
    public GroupTopicSettingAdapter f52899i;

    /* renamed from: j */
    public ChapterDecoration f52900j;

    /* renamed from: k */
    public View f52901k;

    /* renamed from: l */
    public View f52902l;

    /* renamed from: m */
    public TextView f52903m;

    /* renamed from: n */
    public TopicFolder f52904n;

    /* renamed from: e */
    public List<TopicFolder> f52895e = new ArrayList();

    /* renamed from: o */
    public C14536h.g f52905o = new C15153a();

    /* renamed from: p */
    public GroupTopicSettingAdapter.InterfaceC15166g f52906p = new C15154b();

    /* renamed from: q */
    public GroupTopicSettingAdapter.InterfaceC15167h f52907q = new C15155c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$a */
    public class C15153a implements C14536h.g {
        public C15153a() {
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.g
        /* renamed from: a */
        public void mo53922a(TopicFolder currentOpenFolder) {
            if (currentOpenFolder.getId() == (GroupTopicSettingActivity.this.f52904n != null ? GroupTopicSettingActivity.this.f52904n.getId() : 0)) {
                GroupTopicSettingActivity.this.m58615q5();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.C14536h.g
        /* renamed from: b */
        public void mo53923b(TopicFolder beforeFolder, TopicFolder nowFolder, TopicFolder folder) {
            int id2 = GroupTopicSettingActivity.this.f52904n != null ? GroupTopicSettingActivity.this.f52904n.getId() : 0;
            if (beforeFolder.getId() == id2) {
                GroupTopicSettingActivity.this.m58609v5(folder);
                GroupTopicSettingActivity.this.f52899i.notifyDataSetChanged();
            }
            if (nowFolder.getId() == id2) {
                GroupTopicSettingActivity.this.m58615q5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$b */
    public class C15154b implements GroupTopicSettingAdapter.InterfaceC15166g {
        public C15154b() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupTopicSettingAdapter.InterfaceC15166g
        /* renamed from: a */
        public void mo58619a(TopicFolder folder) {
            GroupTopicSettingActivity.this.m58612i5(folder, 0);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupTopicSettingAdapter.InterfaceC15166g
        /* renamed from: b */
        public void mo58620b(TopicFolder folder) {
            GroupTopicSettingActivity groupTopicSettingActivity = GroupTopicSettingActivity.this;
            C14536h.m56037a(groupTopicSettingActivity, folder, groupTopicSettingActivity.f52897g);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupTopicSettingAdapter.InterfaceC15166g
        /* renamed from: c */
        public void mo58621c(TopicFolder folder) {
            GroupTopicSettingActivity groupTopicSettingActivity = GroupTopicSettingActivity.this;
            C14536h.m56045p(groupTopicSettingActivity, groupTopicSettingActivity.f52897g, GroupTopicSettingActivity.this.f52904n, folder, null);
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupTopicSettingAdapter.InterfaceC15166g
        /* renamed from: d */
        public void mo58622d(TopicFolder folder) {
            GroupTopicSettingActivity.this.m58617t5(folder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$c */
    public class C15155c implements GroupTopicSettingAdapter.InterfaceC15167h {
        public C15155c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.GroupTopicSettingAdapter.InterfaceC15167h
        /* renamed from: a */
        public void mo58623a(TopicFolder folder) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("folder", GroupTopicSettingActivity.this.f52904n);
            bundle.putParcelable("group", GroupTopicSettingActivity.this.f52897g);
            BatchEditTopicFolderActivity.m55035B6(GroupTopicSettingActivity.this, bundle);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$d */
    public class DialogInterfaceOnClickListenerC15156d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f52911a;

        public DialogInterfaceOnClickListenerC15156d(final TopicFolder val$folder) {
            this.f52911a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupTopicSettingActivity.this.m58612i5(this.f52911a, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$e */
    public class C15157e extends ClickableSpan {
        public C15157e() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            GroupTopicSettingActivity.this.m58611h5();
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$f */
    public class ViewOnClickListenerC15158f implements View.OnClickListener {
        public ViewOnClickListenerC15158f() {
        }

        public /* synthetic */ ViewOnClickListenerC15158f(GroupTopicSettingActivity groupTopicSettingActivity, C15153a c15153a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                GroupTopicSettingActivity.this.finish();
            } else if (id2 == C8207R.id.btnRight) {
                GroupTopicSettingActivity.this.m58611h5();
            } else if (id2 == C8207R.id.viewReload) {
                GroupTopicSettingActivity.this.m58615q5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupTopicSettingActivity$g */
    public class C15159g implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public TopicFolder f52915a;

        public C15159g() {
        }

        public C15159g(TopicFolder folder) {
            this.f52915a = folder;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupTopicSettingActivity.this, args);
            dataLoader.setOnCompleteListener(GroupTopicSettingActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            GroupTopicSettingActivity.this.f52901k.setVisibility(8);
            GroupTopicSettingActivity.this.f52896f.destroyLoader(id2);
            if (id2 == 1) {
                GroupTopicSettingActivity.this.m58614l5(id2, data);
            } else if (id2 == 2) {
                GroupTopicSettingActivity.this.m58613j5(this.f52915a, data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (loaderId == 1) {
            DataParser.parseObject(context, result, TopicList.class);
        } else if (loaderId == 2) {
            m58618u5(context, result);
        }
    }

    private void initView() {
        this.f52892b = (Button) findViewById(C8207R.id.btnLeft);
        this.f52893c = (Button) findViewById(C8207R.id.btnRight);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f52894d = textView;
        textView.setText("文件夹");
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rvTopicFolder);
        this.f52891a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ChapterDecoration chapterDecoration = new ChapterDecoration();
        this.f52900j = chapterDecoration;
        chapterDecoration.m46537a(getResources().getColor(C8207R.color.gray_color));
        this.f52900j.m46538b(1);
        this.f52899i = new GroupTopicSettingAdapter(this, this.f52895e);
        this.f52891a.addItemDecoration(this.f52900j);
        this.f52899i.m58629r(this.f52906p);
        this.f52899i.m58630s(this.f52907q);
        this.f52891a.setAdapter(this.f52899i);
        this.f52893c.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.note_create_folder, 0, 0, 0);
        this.f52893c.setVisibility(0);
        this.f52901k = findViewById(C8207R.id.viewLoading2);
        this.f52902l = findViewById(C8207R.id.viewReload);
        this.f52903m = (TextView) findViewById(C8207R.id.tvShowNoting);
    }

    /* renamed from: n5 */
    private void m58608n5() {
        C15153a c15153a = null;
        this.f52892b.setOnClickListener(new ViewOnClickListenerC15158f(this, c15153a));
        this.f52893c.setOnClickListener(new ViewOnClickListenerC15158f(this, c15153a));
        this.f52902l.setOnClickListener(new ViewOnClickListenerC15158f(this, c15153a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m58609v5(TopicFolder folder) {
        Iterator<TopicFolder> it = this.f52895e.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (next != null && next.getId() == folder.getId()) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: g5 */
    public final void m58610g5() {
        if (!this.f52895e.isEmpty()) {
            this.f52903m.setVisibility(8);
            return;
        }
        SpannableString spannableString = new SpannableString("亲，请先创建文件夹");
        spannableString.setSpan(new C15157e(), 4, 9, 33);
        this.f52903m.setText(spannableString);
        this.f52903m.setMovementMethod(LinkMovementMethod.getInstance());
        this.f52903m.setVisibility(0);
    }

    /* renamed from: h5 */
    public void m58611h5() {
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putInt("from", 61217);
        TopicFolder topicFolder = this.f52904n;
        bundle.putInt("rootFolderId", topicFolder == null ? 0 : topicFolder.getId());
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f52897g);
        bundle.putBoolean("isResFolder", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 43690);
    }

    /* renamed from: i5 */
    public void m58612i5(TopicFolder folder, int type) {
        if (folder == null) {
            return;
        }
        getLoaderManager().destroyLoader(2);
        String strM86876T3 = C21883s.m86876T3(this.f52897g.getId(), this.f52897g.getBbsid(), folder.getId() + "", folder.getFolder_uuid(), type);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86876T3);
        getSupportLoaderManager().initLoader(2, bundle, new C15159g(folder));
    }

    /* renamed from: q5 */
    public void m58615q5() {
        String str;
        this.f52902l.setVisibility(8);
        this.f52901k.setVisibility(0);
        this.f52896f.destroyLoader(1);
        Bundle bundle = new Bundle();
        if (this.f52904n == null) {
            str = "0";
        } else {
            str = this.f52904n.getId() + "";
        }
        bundle.putString("apiUrl", C21883s.m86668Ec(Integer.parseInt(this.f52897g.getId()), AccountManager.m97946E().m97969F().getUid(), "", this.f52898h, 0, 1, 1, str, ""));
        this.f52896f.initLoader(1, bundle, new C15159g());
    }

    /* renamed from: s5 */
    public final void m58616s5(final TopicFolder folder, String msg) {
        if (folder == null) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.setTitle(C25727R.string.prompt);
        customerDialog.m24858C(msg);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC15156d(folder)).m24862G(C8207R.string.cancel, null);
        customerDialog.show();
    }

    /* renamed from: t5 */
    public final void m58617t5(TopicFolder folder) {
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", false);
        bundle.putInt("from", 61217);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f52897g);
        bundle.putBoolean("isResFolder", false);
        bundle.putParcelable("folder", folder);
        intent.putExtras(bundle);
        startActivityForResult(intent, 43691);
    }

    private void initData() {
        this.f52896f = getSupportLoaderManager();
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        this.f52897g = (Group) extras.getParcelable("group");
        this.f52904n = (TopicFolder) extras.getParcelable("folder");
        if (this.f52897g == null) {
            finish();
        } else {
            this.f52898h = (int) ((C6515e.m23596a(this).getWidth() - C6514d.m23592a(this, 36.0f)) / 3.0f);
            C14536h.m56046t().m56065z(this.f52905o);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public final void m58613j5(TopicFolder folder, Result result) {
        if (result.getStatus() == 1) {
            Iterator<TopicFolder> it = this.f52895e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (folder.getId() == it.next().getId()) {
                    TopicFolder topicFolderM56052j = this.f52904n;
                    if (topicFolderM56052j == null) {
                        topicFolderM56052j = C14536h.m56046t().m56052j();
                    }
                    C14536h.m56046t().m56063x(topicFolderM56052j);
                    it.remove();
                    this.f52899i.notifyDataSetChanged();
                }
            }
            C14152n.m54511k(this, AccountManager.m97946E().m97969F().getUid()).m54520r(folder.getId() + "");
            m58610g5();
            C6518a.m23606k(this, result.getMessage()).m23623s();
            return;
        }
        if (result.getStatus() == 0) {
            C6518a.m23606k(this, result.getMessage()).m23623s();
        } else if (result.getStatus() == -1) {
            m58616s5(folder, result.getMessage());
        }
    }

    /* renamed from: l5 */
    public final void m58614l5(int id2, Result result) {
        if (result.getStatus() == 1) {
            List<TopicFolder> folder_list = ((TopicList) result.getData()).getFolder_list();
            if (folder_list != null) {
                this.f52895e.clear();
                this.f52895e.addAll(folder_list);
                this.f52899i.notifyDataSetChanged();
            }
            m58610g5();
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
        this.f52902l.setVisibility(0);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicFolder topicFolder;
        TopicFolder topicFolder2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 43690) {
            if (resultCode == -1 && data != null && (topicFolder2 = (TopicFolder) data.getParcelableExtra("topicFolder")) != null) {
                this.f52895e.add(0, topicFolder2);
                this.f52899i.notifyDataSetChanged();
                EventBus.getDefault().post(new C40753p());
                m58610g5();
                return;
            }
            return;
        }
        if (requestCode == 43691 && resultCode == -1 && data != null && data.getIntExtra("folderType", 0) == 1 && (topicFolder = (TopicFolder) data.getParcelableExtra("topicFolder")) != null) {
            for (TopicFolder topicFolder3 : this.f52895e) {
                if (topicFolder3.getId() == topicFolder.getId()) {
                    topicFolder3.setName(topicFolder.getName());
                    TopicFolder topicFolderM56052j = this.f52904n;
                    if (topicFolderM56052j == null) {
                        topicFolderM56052j = C14536h.m56046t().m56052j();
                    }
                    C14536h.m56046t().m56063x(topicFolderM56052j);
                    this.f52899i.notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_grouptopic_settting);
        initData();
        initView();
        m58608n5();
        m58615q5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C14536h.m56046t().m56048B(this.f52905o);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: u5 */
    public final void m58618u5(Context context, Result result) {
        Context applicationContext = context.getApplicationContext();
        try {
            SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
            if (simpleData != null) {
                if (simpleData.getResult() == 1) {
                    result.setStatus(1);
                    result.setMessage(simpleData.getMsg());
                } else if (simpleData.getResult() == -1) {
                    result.setStatus(-1);
                    result.setMessage(simpleData.getErrorMsg());
                } else {
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(applicationContext, e11));
        }
    }
}
