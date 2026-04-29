package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.OneKeyOptCreateGroupItem;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.webapp.bean.OneKeyOperationItem;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class OneKeyOperationActivity extends BaseActivity {

    /* renamed from: o */
    public static final int f53341o = 240;

    /* renamed from: p */
    public static final int f53342p = 241;

    /* renamed from: q */
    public static final int f53343q = 242;

    /* renamed from: r */
    public static final int f53344r = 243;

    /* renamed from: s */
    public static final int f53345s = 0;

    /* renamed from: t */
    public static final int f53346t = 1;

    /* renamed from: u */
    public static final int f53347u = 0;

    /* renamed from: v */
    public static final int f53348v = 1;

    /* renamed from: a */
    public Button f53349a;

    /* renamed from: b */
    public TextView f53350b;

    /* renamed from: c */
    public View f53351c;

    /* renamed from: d */
    public View f53352d;

    /* renamed from: e */
    public View f53353e;

    /* renamed from: f */
    public OneKeyOperationItem f53354f;

    /* renamed from: g */
    public View f53355g;

    /* renamed from: j */
    public View f53358j;

    /* renamed from: k */
    public View f53359k;

    /* renamed from: h */
    public List<OneKeyOptCreateGroupItem> f53356h = new ArrayList();

    /* renamed from: i */
    public Bundle f53357i = new Bundle();

    /* renamed from: l */
    public boolean f53360l = false;

    /* renamed from: m */
    public DialogInterface.OnDismissListener f53361m = new DialogInterfaceOnDismissListenerC15268c();

    /* renamed from: n */
    public DataLoader.OnCompleteListener f53362n = new C15269d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OneKeyOperationActivity$a */
    public class DialogInterfaceOnClickListenerC15266a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15266a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            OneKeyOperationActivity.this.f53360l = true;
            OneKeyOperationActivity.this.m58978q5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OneKeyOperationActivity$b */
    public class DialogInterfaceOnClickListenerC15267b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15267b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            OneKeyOperationActivity.this.f53360l = true;
            OneKeyOperationActivity.this.m58977n5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OneKeyOperationActivity$c */
    public class DialogInterfaceOnDismissListenerC15268c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC15268c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            if (OneKeyOperationActivity.this.f53360l) {
                return;
            }
            OneKeyOperationActivity.this.m58976l5(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OneKeyOperationActivity$d */
    public class C15269d implements DataLoader.OnCompleteListener {
        public C15269d() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId == 240) {
                DataParser.parseList(context, result, OneKeyOptCreateGroupItem.class);
                return;
            }
            if (loaderId == 241) {
                DataParser.parseObject(context, result, Group.class);
            } else if (loaderId == 242 || loaderId == 243) {
                DataParser.parseResultStatus(context, result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.OneKeyOperationActivity$e */
    public class ViewOnClickListenerC15270e implements View.OnClickListener {
        public ViewOnClickListenerC15270e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                OneKeyOperationActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.rlCreateGroup) {
                OneKeyOperationActivity.this.m58975K5();
            } else if (id2 == C8207R.id.rlCreateWeChat) {
                OneKeyOperationActivity.this.m58974J5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.OneKeyOperationActivity$f */
    public class C15271f implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f53368a;

        /* renamed from: b */
        public int f53369b;

        /* renamed from: c */
        public int f53370c;

        public C15271f(int type, int mode) {
            this.f53369b = type;
            this.f53370c = mode;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            OneKeyOperationActivity.this.f53355g.setVisibility(8);
            int id2 = loader.getId();
            OneKeyOperationActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 240) {
                OneKeyOperationActivity.this.m58984z5(data, this.f53369b, this.f53370c);
                return;
            }
            if (id2 == 241) {
                OneKeyOperationActivity.this.m58983y5(id2, data);
            } else if (id2 == 242) {
                OneKeyOperationActivity.this.m58982x5(id2, data);
            } else if (id2 == 243) {
                OneKeyOperationActivity.this.m58970A5(id2, data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 240) {
                DataLoader dataLoader = new DataLoader(OneKeyOperationActivity.this, args);
                dataLoader.setOnCompleteListener(OneKeyOperationActivity.this.f53362n);
                return dataLoader;
            }
            if (id2 != 241 && id2 != 242 && id2 != 243) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f53368a);
            DataLoader dataLoader2 = new DataLoader(OneKeyOperationActivity.this, args);
            dataLoader2.setOnCompleteListener(OneKeyOperationActivity.this.f53362n);
            return dataLoader2;
        }

        public C15271f() {
        }

        public C15271f(HashMap<String, String> fieldsMap) {
            this.f53368a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: H5 */
    public final void m58972H5(String url, int type, int mode) {
        if (mode == 1 && C26117w.m106865q(this.f53354f.getMemberUrl())) {
            C6518a.m23606k(this, "参数不能为空").m23623s();
            return;
        }
        getSupportLoaderManager().destroyLoader(240);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", url);
        this.f53355g.setVisibility(0);
        getSupportLoaderManager().initLoader(240, bundle, new C15271f(type, mode));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
    }

    /* renamed from: E5 */
    private void m58952E5() {
        this.f53349a.setOnClickListener(new ViewOnClickListenerC15270e());
        this.f53351c.setOnClickListener(new ViewOnClickListenerC15270e());
        this.f53352d.setOnClickListener(new ViewOnClickListenerC15270e());
    }

    /* renamed from: F5 */
    public static void m58953F5(Activity activity, Bundle data, int questCode) {
        Intent intent = new Intent(activity, (Class<?>) OneKeyOperationActivity.class);
        intent.putExtras(data);
        activity.startActivityForResult(intent, questCode);
        activity.overridePendingTransition(0, 0);
    }

    /* renamed from: G5 */
    public static void m58954G5(Fragment fragment, Bundle data, int questCode) {
        Intent intent = new Intent(fragment.getContext(), (Class<?>) OneKeyOperationActivity.class);
        intent.putExtras(data);
        fragment.startActivityForResult(intent, questCode);
        fragment.getActivity().overridePendingTransition(0, 0);
    }

    private void initData() {
        List<OneKeyOptCreateGroupItem> memeberPaids = this.f53354f.getMemeberPaids();
        if (memeberPaids != null) {
            this.f53356h.addAll(memeberPaids);
        }
    }

    private void initView() {
        this.f53359k = findViewById(C8207R.id.titleBar);
        this.f53349a = (Button) findViewById(C8207R.id.btnLeft);
        this.f53350b = (TextView) findViewById(C8207R.id.tvTitle);
        this.f53351c = findViewById(C8207R.id.rlCreateGroup);
        this.f53352d = findViewById(C8207R.id.rlCreateWeChat);
        this.f53353e = findViewById(C8207R.id.rlInputConcasts);
        View viewFindViewById = findViewById(C8207R.id.pageLoading);
        this.f53355g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f53350b.setText("一键操作");
        this.f53352d.setVisibility(0);
        this.f53353e.setVisibility(8);
        this.f53358j = findViewById(C8207R.id.rlContainer);
        if (this.f53354f.getOpt() == 1) {
            m58971C5();
            m58972H5(this.f53354f.getMemberUrl(), 0, 1);
        } else if (this.f53354f.getOpt() == 2) {
            m58971C5();
            m58972H5(this.f53354f.getMemberUrl(), 1, 1);
        }
    }

    /* renamed from: A5 */
    public final void m58970A5(int loaderId, Result data) {
        try {
            JSONObject jSONObject = new JSONObject(data.getRawData());
            String strOptString = jSONObject.optString("errorMsg");
            String strOptString2 = jSONObject.optString("msg");
            int iOptInt = jSONObject.optInt("result");
            if (iOptInt == 1 || iOptInt == 2) {
                C6518a.m23606k(this, "创建成功!").m23623s();
                m58973I5(this.f53354f.getGroupChatId());
            } else if (iOptInt == 0) {
                C6518a.m23606k(this, strOptString).m23623s();
            } else {
                C6518a.m23606k(this, strOptString2).m23623s();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        m58976l5(loaderId);
    }

    /* renamed from: C5 */
    public final void m58971C5() {
        this.f53359k.setVisibility(8);
        this.f53351c.setVisibility(8);
        this.f53352d.setVisibility(8);
        this.f53353e.setVisibility(8);
        this.f53358j.setBackgroundColor(Color.parseColor("#00FFFFFF"));
    }

    /* renamed from: I5 */
    public final void m58973I5(String groupId) {
        Intent intent = new Intent(this, (Class<?>) ChattingActivity.class);
        intent.putExtra("imGroupName", groupId);
        startActivity(intent);
    }

    /* renamed from: J5 */
    public final void m58974J5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("是否确认创建群聊?");
        customerDialog.m24869N("确认", new DialogInterfaceOnClickListenerC15267b()).m24864I(EditorForHtmlFragment.f41743O1, null);
        customerDialog.setOnDismissListener(this.f53361m);
        customerDialog.show();
    }

    /* renamed from: K5 */
    public final void m58975K5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("是否确认创建小组?");
        customerDialog.m24869N("确认", new DialogInterfaceOnClickListenerC15266a()).m24864I(EditorForHtmlFragment.f41743O1, null);
        customerDialog.setOnDismissListener(this.f53361m);
        customerDialog.show();
    }

    /* renamed from: l5 */
    public final void m58976l5(int loaderId) {
        if (loaderId == 242) {
            Intent intent = new Intent();
            intent.putExtras(this.f53357i);
            setResult(-1, intent);
            finish();
            return;
        }
        if (loaderId == 241) {
            finish();
        } else if (loaderId == 243) {
            finish();
        } else {
            finish();
        }
    }

    /* renamed from: n5 */
    public final void m58977n5() {
        if (this.f53356h.isEmpty()) {
            if (C26117w.m106865q(this.f53354f.getMemberUrl())) {
                C6518a.m23606k(this, "参数不能为空").m23623s();
                return;
            } else {
                m58972H5(this.f53354f.getMemberUrl(), 1, 0);
                return;
            }
        }
        if (C26117w.m106867s(this.f53354f.getGroupChatId())) {
            m58980u5();
        } else {
            m58981w5(this.f53354f.getGroupChatId());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f53354f.getOpt() == 0) {
            Intent intent = new Intent();
            intent.putExtras(this.f53357i);
            setResult(-1, intent);
            super.onBackPressed();
        }
    }

    /* renamed from: q5 */
    public final void m58978q5() {
        if (!this.f53356h.isEmpty()) {
            m58969v5();
        } else if (C26117w.m106865q(this.f53354f.getMemberUrl())) {
            C6518a.m23606k(this, "参数不能为空").m23623s();
        } else {
            m58972H5(this.f53354f.getMemberUrl(), 0, 0);
        }
    }

    /* renamed from: t5 */
    public final String m58979t5() {
        if (this.f53356h.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        List<OneKeyOptCreateGroupItem> list = this.f53356h;
        if (list == null || list.isEmpty()) {
            return null;
        }
        sb2.append(this.f53356h.get(0).getPuid());
        for (int i11 = 1; i11 < this.f53356h.size(); i11++) {
            String puid = this.f53356h.get(i11).getPuid();
            sb2.append(",");
            sb2.append(puid);
        }
        return sb2.toString();
    }

    /* renamed from: x5 */
    public final void m58982x5(int loaderId, Result data) {
        if (data.getStatus() == 1) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(data.getRawData()).optJSONObject("msg");
                String strOptString = jSONObjectOptJSONObject.optString("groupid");
                this.f53354f.setGroupChatId(strOptString);
                this.f53357i.putString("msg", jSONObjectOptJSONObject.toString());
                m58973I5(strOptString);
                C6518a.m23606k(this, "创建成功!").m23623s();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            C6518a.m23606k(this, data.getMessage()).m23623s();
        }
        m58976l5(loaderId);
    }

    /* renamed from: s5 */
    private boolean m58968s5() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            OneKeyOperationItem oneKeyOperationItem = (OneKeyOperationItem) extras.getParcelable("oneKeyOperationItem");
            this.f53354f = oneKeyOperationItem;
            if (oneKeyOperationItem != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v5 */
    private void m58969v5() {
        String strM58979t5 = m58979t5();
        if (C26117w.m106865q(strM58979t5)) {
            return;
        }
        getSupportLoaderManager().destroyLoader(241);
        String strM86599A3 = C21883s.m86599A3();
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("creator_puid", this.f53354f.getCreatorPuid());
        map.put("puids", strM58979t5);
        map.put("bbsid", this.f53354f.getBbsId());
        map.put("name", this.f53354f.getActiveName());
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("apiUrl", strM86599A3);
        this.f53355g.setVisibility(0);
        getSupportLoaderManager().initLoader(241, bundle, new C15271f(map));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_onekeyoperation);
        if (!m58968s5()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            initData();
            m58952E5();
            NBSAppInstrumentation.activityCreateEndIns();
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

    /* renamed from: u5 */
    public final void m58980u5() {
        String strM58979t5 = m58979t5();
        if (C26117w.m106865q(strM58979t5)) {
            return;
        }
        getSupportLoaderManager().destroyLoader(f53343q);
        String strM86677F6 = C21883s.m86677F6();
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("owner", this.f53354f.getCreatorPuid());
        map.put("puids", strM58979t5);
        map.put("utype", "2");
        map.put("groupname", this.f53354f.getActiveName());
        bundle.putString("apiUrl", strM86677F6);
        this.f53355g.setVisibility(0);
        getSupportLoaderManager().initLoader(f53343q, bundle, new C15271f(map));
    }

    /* renamed from: w5 */
    public final void m58981w5(String chatId) {
        String strM58979t5 = m58979t5();
        if (C26117w.m106865q(strM58979t5)) {
            return;
        }
        getSupportLoaderManager().destroyLoader(243);
        String strM86707H6 = C21883s.m86707H6();
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        map.put("chatgroupid", chatId);
        map.put("from", "client");
        map.put("puids", "[" + strM58979t5 + "]");
        bundle.putString("apiUrl", strM86707H6);
        this.f53355g.setVisibility(0);
        getSupportLoaderManager().initLoader(243, bundle, new C15271f(map));
    }

    /* renamed from: y5 */
    public final void m58983y5(int loaderId, Result data) {
        if (data.getStatus() == 1) {
            C14125v.m54295j(this, (Group) data.getData());
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
        m58976l5(loaderId);
    }

    /* renamed from: z5 */
    public final void m58984z5(Result data, int type, int mode) {
        if (data.getStatus() == 1) {
            List list = ((ListData) data.getData()).getList();
            this.f53356h.clear();
            this.f53356h.addAll(list);
            if (mode == 0) {
                if (type != 0) {
                    if (type == 1) {
                        m58977n5();
                        return;
                    }
                    return;
                }
                m58969v5();
                return;
            }
            if (mode == 1) {
                if (type != 0) {
                    if (type == 1) {
                        m58974J5();
                        return;
                    }
                    return;
                }
                m58975K5();
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMessage()).m23623s();
        m58976l5(-1);
    }
}
