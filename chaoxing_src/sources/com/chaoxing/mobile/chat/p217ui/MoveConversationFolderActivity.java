package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9941p3;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MoveConversationFolderActivity extends BaseActivity implements View.OnClickListener, AdapterView.OnItemClickListener, C9941p3.b {

    /* renamed from: j */
    public static final int f32498j = 269;

    /* renamed from: k */
    public static final int f32499k = 101;

    /* renamed from: a */
    public ListView f32500a;

    /* renamed from: b */
    public View f32501b;

    /* renamed from: c */
    public TextView f32502c;

    /* renamed from: d */
    public C9941p3 f32503d;

    /* renamed from: e */
    public List<ConversationFolder> f32504e;

    /* renamed from: f */
    public String f32505f;

    /* renamed from: g */
    public ArrayList<ConversationInfo> f32506g;

    /* renamed from: h */
    public ConversationFolderManager f32507h;

    /* renamed from: i */
    public ConversationFolder f32508i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MoveConversationFolderActivity$a */
    public class C9732a extends C26058b {
        public C9732a() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            MoveConversationFolderActivity.this.f32501b.setVisibility(8);
            TData tData = (TData) obj;
            if (tData != null && tData.getResult() == 1) {
                MoveConversationFolderActivity.this.setResult(-1);
                MoveConversationFolderActivity.this.finish();
                return;
            }
            String string = MoveConversationFolderActivity.this.getString(C8207R.string.message_unknown_error);
            if (tData != null && !TextUtils.isEmpty(tData.getErrorMsg())) {
                string = tData.getErrorMsg();
            }
            C6518a.m23606k(MoveConversationFolderActivity.this, string).m23623s();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            MoveConversationFolderActivity.this.f32501b.setVisibility(0);
        }
    }

    /* renamed from: X4 */
    private void m37422X4() {
        this.f32500a = (ListView) findViewById(C8207R.id.listView);
        this.f32501b = findViewById(C8207R.id.vLoading);
        this.f32502c = (TextView) findViewById(C8207R.id.tvLoading);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivCreateFolder);
        imageView.setVisibility(0);
        imageView.setOnClickListener(this);
        this.f32502c.setText("正在保存，请稍后...");
        findViewById(C8207R.id.btnLeft).setOnClickListener(this);
        this.f32500a.setOnItemClickListener(this);
    }

    private void initData() {
        if (TextUtils.isEmpty(this.f32505f) && !this.f32506g.isEmpty()) {
            this.f32505f = this.f32507h.m32744D(this.f32506g.get(0));
        }
        ConversationFolderManager conversationFolderManager = this.f32507h;
        ConversationFolder conversationFolder = this.f32508i;
        ArrayList arrayList = new ArrayList(conversationFolderManager.m32746G(conversationFolder == null ? null : conversationFolder.getId()));
        this.f32504e = arrayList;
        arrayList.add(0, m37424U4());
        C9941p3 c9941p3 = new C9941p3(this, this.f32504e);
        this.f32503d = c9941p3;
        c9941p3.m38038d(this.f32505f);
        this.f32500a.setAdapter((ListAdapter) this.f32503d);
        this.f32503d.m38039e(this);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9941p3.b
    /* renamed from: K1 */
    public void mo37423K1(ConversationFolder folder) {
        Intent intent = new Intent(this, (Class<?>) MoveConversationFolderActivity.class);
        Bundle bundle = new Bundle(getIntent().getExtras());
        bundle.putParcelable("pFolder", folder);
        intent.putExtras(bundle);
        startActivityForResult(intent, f32498j);
    }

    /* renamed from: U4 */
    public final ConversationFolder m37424U4() {
        ConversationFolder conversationFolder = this.f32508i;
        if (conversationFolder != null) {
            return conversationFolder;
        }
        ConversationFolder conversationFolder2 = new ConversationFolder();
        conversationFolder2.setId("0");
        conversationFolder2.setName(getString(C8207R.string.note_root));
        return conversationFolder2;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 101) {
            initData();
        } else if (requestCode == 269 && resultCode == -1) {
            setResult(-1);
            finish();
        }
    }

    /* renamed from: W4 */
    public final boolean m37425W4(String str1, String str2) {
        if ((TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) || TextUtils.equals(str1, str2)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            onBackPressed();
        } else if (v11.getId() == C8207R.id.ivCreateFolder) {
            startActivityForResult(new Intent(this, (Class<?>) CreateConversationFolderActivity.class), 101);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        this.f32507h = ConversationFolderManager.m32731F(this);
        setContentView(C8207R.layout.move_conversation_folder_layout);
        ArrayList<ConversationInfo> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("listConversation");
        this.f32506g = parcelableArrayListExtra;
        if (parcelableArrayListExtra == null) {
            this.f32506g = new ArrayList<>();
            this.f32506g.add((ConversationInfo) getIntent().getParcelableExtra("conversationInfo"));
        }
        this.f32505f = getIntent().getStringExtra("curFolderId");
        this.f32508i = (ConversationFolder) getIntent().getParcelableExtra("pFolder");
        m37422X4();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ConversationFolder conversationFolder = (ConversationFolder) parent.getItemAtPosition(position);
        if (conversationFolder == null) {
            NBSActionInstrumentation.onItemClickExit();
        } else if (m37425W4(this.f32505f, conversationFolder.getId())) {
            NBSActionInstrumentation.onItemClickExit();
        } else {
            this.f32507h.m32776l(this.f32506g, conversationFolder.getId(), new C9732a());
            NBSActionInstrumentation.onItemClickExit();
        }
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
