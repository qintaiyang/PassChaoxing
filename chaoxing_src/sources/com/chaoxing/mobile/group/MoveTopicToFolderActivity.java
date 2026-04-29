package com.chaoxing.mobile.group;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicCreateFolderActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MoveTopicToFolderActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: p */
    public static final int f46552p = 0;

    /* renamed from: q */
    public static final int f46553q = 0;

    /* renamed from: a */
    public TextView f46554a;

    /* renamed from: b */
    public Button f46555b;

    /* renamed from: c */
    public Button f46556c;

    /* renamed from: d */
    public ListView f46557d;

    /* renamed from: e */
    public ArrayList<TopicFolder> f46558e;

    /* renamed from: f */
    public Topic f46559f;

    /* renamed from: g */
    public LoaderManager f46560g;

    /* renamed from: h */
    public Group f46561h;

    /* renamed from: i */
    public C13552d f46562i;

    /* renamed from: k */
    public View f46564k;

    /* renamed from: m */
    public TopicFolder f46566m;

    /* renamed from: o */
    public TopicFolder f46568o;

    /* renamed from: j */
    public int f46563j = 0;

    /* renamed from: l */
    public int f46565l = 0;

    /* renamed from: n */
    public ArrayList<Topic> f46567n = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.MoveTopicToFolderActivity$a */
    public class ViewOnClickListenerC13549a implements View.OnClickListener {
        public ViewOnClickListenerC13549a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MoveTopicToFolderActivity.this.m52194e5(null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.MoveTopicToFolderActivity$b */
    public class C13550b implements AdapterView.OnItemClickListener {
        public C13550b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MoveTopicToFolderActivity moveTopicToFolderActivity = MoveTopicToFolderActivity.this;
            moveTopicToFolderActivity.m52194e5((TopicFolder) moveTopicToFolderActivity.f46558e.get(position - 1));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.MoveTopicToFolderActivity$c */
    public class C13551c implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C13551c() {
        }

        public /* synthetic */ C13551c(MoveTopicToFolderActivity moveTopicToFolderActivity, ViewOnClickListenerC13549a viewOnClickListenerC13549a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            MoveTopicToFolderActivity.this.f46564k.setVisibility(8);
            if (data.getResult() != 1) {
                C6518a.m23606k(MoveTopicToFolderActivity.this, data.getErrorMsg()).m23623s();
                return;
            }
            C6518a.m23606k(MoveTopicToFolderActivity.this, data.getMsg()).m23623s();
            C14108f0.m54197h().m54224w();
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putInt("isNeedFush", MoveTopicToFolderActivity.this.f46563j);
            bundle.putParcelable("needFulsh", MoveTopicToFolderActivity.this.f46559f);
            bundle.putParcelableArrayList("folderList", MoveTopicToFolderActivity.this.f46558e);
            intent.putExtras(bundle);
            MoveTopicToFolderActivity.this.setResult(-1, intent);
            MoveTopicToFolderActivity.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            return new DepDataLoader(MoveTopicToFolderActivity.this, args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.MoveTopicToFolderActivity$d */
    public class C13552d extends BaseAdapter {
        public C13552d() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ C13552d(MoveTopicToFolderActivity moveTopicToFolderActivity, ViewOnClickListenerC13549a viewOnClickListenerC13549a) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (MoveTopicToFolderActivity.this.f46558e == null) {
                return 0;
            }
            return MoveTopicToFolderActivity.this.f46558e.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return MoveTopicToFolderActivity.this.f46558e.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = View.inflate(MoveTopicToFolderActivity.this, C8207R.layout.item_topicfolder_move, null);
            }
            ((TextView) convertView.findViewById(C8207R.id.tv_name)).setText(((TopicFolder) MoveTopicToFolderActivity.this.f46558e.get(position)).getName());
            return convertView;
        }
    }

    /* renamed from: b5 */
    public final void m52193b5(boolean isCreate) {
        this.f46563j = 1;
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f46561h);
        intent.putExtras(bundle);
        startActivityForResult(intent, 0);
    }

    /* renamed from: c5 */
    private void m52192c5() {
        this.f46555b.setOnClickListener(this);
        this.f46557d.setOnItemClickListener(new C13550b());
    }

    private void initData() {
        this.f46554a.setVisibility(0);
        this.f46554a.setText(getString(C8207R.string.sub_moveToFolder));
        this.f46556c.setVisibility(0);
        this.f46556c.setBackgroundResource(C8207R.drawable.note_create_folder);
        this.f46556c.setOnClickListener(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f46558e = extras.getParcelableArrayList("folder");
            this.f46559f = (Topic) extras.getParcelable("topic");
            this.f46561h = (Group) extras.getParcelable("group");
            this.f46568o = (TopicFolder) extras.getParcelable("mfolder");
        }
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.item_topicfolder_root, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C8207R.id.root)).setText(getString(C8207R.string.comment_root_folder));
        viewInflate.setOnClickListener(new ViewOnClickListenerC13549a());
        this.f46557d.addHeaderView(viewInflate);
        C13552d c13552d = new C13552d(this, null);
        this.f46562i = c13552d;
        this.f46557d.setAdapter((ListAdapter) c13552d);
        this.f46560g = getSupportLoaderManager();
    }

    private void initView() {
        this.f46554a = (TextView) findViewById(C8207R.id.tvTitle);
        this.f46555b = (Button) findViewById(C8207R.id.btnLeft);
        this.f46556c = (Button) findViewById(C8207R.id.btnRight);
        this.f46557d = (ListView) findViewById(C8207R.id.listview);
        this.f46564k = findViewById(C8207R.id.viewLoading);
    }

    /* renamed from: e5 */
    public final void m52194e5(TopicFolder folder) {
        String strM87116ja;
        if (folder == null) {
            if (this.f46559f.getFolderId() == 0) {
                C6518a.m23606k(this, "已在该目录下").m23623s();
                return;
            }
        } else if (folder.getId() == this.f46559f.getFolderId()) {
            C6518a.m23606k(this, "已在该目录下").m23623s();
            return;
        }
        this.f46560g.destroyLoader(0);
        Bundle bundle = new Bundle();
        this.f46564k.setVisibility(0);
        if (folder == null) {
            strM87116ja = C21883s.m87116ja(AccountManager.m97946E().m97969F().getPuid(), this.f46559f.getUuid() + "", "0", "", this.f46559f.getBbsid());
            this.f46563j = 1;
        } else {
            this.f46563j = 0;
            strM87116ja = C21883s.m87116ja(AccountManager.m97946E().m97969F().getPuid(), this.f46559f.getUuid() + "", folder.getId() + "", folder.getFolder_uuid(), this.f46559f.getBbsid());
        }
        bundle.putString("url", strM87116ja);
        this.f46560g.initLoader(0, bundle, new C13551c(this, null));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicFolder topicFolder;
        if (requestCode != 0 || data == null) {
            return;
        }
        Bundle extras = data.getExtras();
        if (extras.getInt("folderType") != 1 || (topicFolder = (TopicFolder) extras.getParcelable("topicFolder")) == null) {
            return;
        }
        topicFolder.setCircleId(Integer.parseInt(this.f46561h.getId()));
        this.f46566m = topicFolder;
        this.f46558e.add(0, topicFolder);
        this.f46565l = 1;
        this.f46562i.notifyDataSetChanged();
        C14108f0.m54197h().m54224w();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putInt("isNeedFush", 1);
        bundle.putParcelableArrayList("folderList", this.f46558e);
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (id2 == C8207R.id.btnRight) {
            m52193b5(true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_movetopic2folder);
        initView();
        initData();
        m52192c5();
        NBSAppInstrumentation.activityCreateEndIns();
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
}
