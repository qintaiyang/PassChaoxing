package com.chaoxing.mobile.group.p230ui;

import android.app.LoaderManager;
import android.content.Context;
import android.content.Intent;
import android.content.Loader;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentManager;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForTaskFragment;
import com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.loader.DataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33665n;
import java.util.ArrayList;
import java.util.HashMap;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;
import p514df.C32548f;
import p740le.C37442g;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMissionActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: r */
    public static final int f52027r = 32785;

    /* renamed from: s */
    public static final int f52028s = 32786;

    /* renamed from: t */
    public static final int f52029t = 32787;

    /* renamed from: a */
    public RelativeLayout f52030a;

    /* renamed from: b */
    public View f52031b;

    /* renamed from: c */
    public RadioButton f52032c;

    /* renamed from: d */
    public RadioButton f52033d;

    /* renamed from: e */
    public RadioButton f52034e;

    /* renamed from: f */
    public ImageView f52035f;

    /* renamed from: g */
    public ViewFlipper f52036g;

    /* renamed from: h */
    public Group f52037h;

    /* renamed from: i */
    public MissionOperationFragment f52038i;

    /* renamed from: j */
    public Context f52039j;

    /* renamed from: k */
    public GroupMissionFragment f52040k;

    /* renamed from: l */
    public GroupMissionFragment f52041l;

    /* renamed from: m */
    public GroupMissionFragment f52042m;

    /* renamed from: n */
    public boolean f52043n;

    /* renamed from: o */
    public int f52044o;

    /* renamed from: p */
    public int f52045p = 0;

    /* renamed from: q */
    public C32548f f52046q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionActivity$b */
    public class C14914b implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public boolean f52047a;

        public C14914b(boolean refresh) {
            this.f52047a = refresh;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            GroupMissionActivity.this.getLoaderManager().destroyLoader(loader.getId());
            GroupMissionActivity.this.f52031b.setVisibility(8);
            if (data.getStatus() != 1) {
                C6518a.m23606k(GroupMissionActivity.this.f52039j, data.getMessage()).m23623s();
                return;
            }
            GroupMissionActivity.this.f52030a.setVisibility(0);
            HashMap map = (HashMap) data.getData();
            String str = (String) map.get(0);
            String str2 = (String) map.get(1);
            String str3 = (String) map.get(2);
            if (GroupMissionActivity.this.f52043n) {
                GroupMissionActivity.this.m57794Y5();
                if (C26117w.m106852d("0", str2)) {
                    GroupMissionActivity.this.m57798b6(0);
                    GroupMissionActivity.this.f52032c.setTextColor(GroupMissionActivity.this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
                    GroupMissionActivity.this.f52033d.setTextColor(GroupMissionActivity.this.f52039j.getResources().getColor(C8207R.color.color_808080));
                    GroupMissionActivity.this.f52034e.setTextColor(GroupMissionActivity.this.f52039j.getResources().getColor(C8207R.color.color_808080));
                    GroupMissionActivity.this.f52036g.setDisplayedChild(0);
                } else {
                    GroupMissionActivity.this.m57798b6(1);
                    GroupMissionActivity.this.f52032c.setTextColor(GroupMissionActivity.this.f52039j.getResources().getColor(C8207R.color.color_808080));
                    GroupMissionActivity.this.f52033d.setTextColor(GroupMissionActivity.this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
                    GroupMissionActivity.this.f52034e.setTextColor(GroupMissionActivity.this.f52039j.getResources().getColor(C8207R.color.color_808080));
                    GroupMissionActivity.this.f52036g.setDisplayedChild(1);
                }
                GroupMissionActivity.this.f52043n = false;
            }
            GroupMissionActivity.this.f52032c.setText("未开始(" + str + ")");
            GroupMissionActivity.this.f52033d.setText("进行中(" + str2 + ")");
            GroupMissionActivity.this.f52034e.setText("已结束(" + str3 + ")");
            if (this.f52047a) {
                if (GroupMissionActivity.this.f52045p == 0) {
                    GroupMissionActivity.this.f52040k.m57852V9();
                } else if (GroupMissionActivity.this.f52045p == 1) {
                    GroupMissionActivity.this.f52041l.m57852V9();
                } else {
                    GroupMissionActivity.this.f52042m.m57852V9();
                }
            }
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(GroupMissionActivity.this, args);
            dataLoader.setOnCompleteListener(new C14915c());
            return dataLoader;
        }

        @Override // android.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionActivity$c */
    public class C14915c implements DataLoader.OnCompleteListener {
        public C14915c() {
        }

        @Override // com.fanzhou.loader.DataLoader.OnCompleteListener
        public void onCompleteInBackground(int loaderId, Result result) {
            String rawData = result.getRawData();
            if (C26117w.m106867s(rawData)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                int iOptInt = jSONObject.optInt("status");
                String strOptString = jSONObject.optString("messages");
                if (iOptInt == 1) {
                    HashMap map = new HashMap();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("status");
                        map.put(Integer.valueOf(iOptInt2), jSONObjectOptJSONObject.optString("count"));
                    }
                    result.setData(map);
                    if (map.size() == 0) {
                        iOptInt = -1;
                    }
                }
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupMissionActivity$d */
    public class C14916d implements MissionOperationFragment.InterfaceC12919g {
        public C14916d() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: F1 */
        public void mo48259F1(int operation) {
            if (operation == C8207R.string.attach_take_pic || operation == C8207R.string.attach_picture || operation == C8207R.string.attach_note) {
                return;
            }
            if (operation == C8207R.string.attach_vote_question) {
                GroupMissionActivity.this.m57790V5();
                return;
            }
            if (operation == C8207R.string.attach_my || operation == C8207R.string.attach_qa || operation == C8207R.string.attach_topic) {
                return;
            }
            if (operation == C8207R.string.attach_live) {
                GroupMissionActivity.this.m57781J5();
                return;
            }
            if (operation == C8207R.string.attach_sign_in) {
                GroupMissionActivity.this.m57784P5();
                return;
            }
            if (operation == C8207R.string.attach_preemptive_answer) {
                GroupMissionActivity.this.m57782L5();
                return;
            }
            if (operation == C8207R.string.attach_sel_person) {
                GroupMissionActivity.this.m57783O5();
                return;
            }
            if (operation == C8207R.string.attach_red_packet || operation == C8207R.string.attach_grouplist || operation == C8207R.string.attach_wechat || operation == C8207R.string.attach_yun_pan) {
                return;
            }
            if (operation == C8207R.string.attach_discuss_mission) {
                GroupMissionActivity.this.m57778G5();
                return;
            }
            if (operation == C8207R.string.attach_group_mission) {
                GroupMissionActivity.this.m57780I5();
                return;
            }
            if (operation == C8207R.string.attach_grade) {
                GroupMissionActivity.this.m57779H5();
                return;
            }
            if (operation == C8207R.string.attach_mission_ppt) {
                return;
            }
            if (operation == C8207R.string.attach_thesis) {
                GroupMissionActivity.this.m57789U5();
                return;
            }
            if (operation == C8207R.string.attach_knowledge || operation == C8207R.string.attach_datum) {
                return;
            }
            if (operation == C8207R.string.attach_test_mission) {
                GroupMissionActivity.this.m57787T5();
            } else if (operation == C8207R.string.attach_missions) {
                GroupMissionActivity.this.m57785R5();
            } else if (operation == C8207R.string.attach_notice) {
                GroupMissionActivity.this.m57817K5();
            }
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: b */
        public void mo48261b() {
            GroupMissionActivity.this.getSupportFragmentManager().beginTransaction().remove(GroupMissionActivity.this.f52038i).commitAllowingStateLoss();
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.MissionOperationFragment.InterfaceC12919g
        /* renamed from: a */
        public void mo48260a() {
        }
    }

    /* renamed from: a6 */
    public void m57819a6(int mode) {
        m57818W5(false);
        this.f52040k.m57852V9();
        this.f52041l.m57852V9();
        this.f52042m.m57852V9();
        if (mode == 0) {
            m57798b6(0);
            this.f52032c.setTextColor(this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
            this.f52033d.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52034e.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52036g.setDisplayedChild(0);
            return;
        }
        if (mode == 1) {
            m57798b6(1);
            this.f52032c.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52033d.setTextColor(this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
            this.f52034e.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52036g.setDisplayedChild(1);
            return;
        }
        if (mode == 2) {
            m57798b6(2);
            this.f52032c.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52033d.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52034e.setTextColor(this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
            this.f52036g.setDisplayedChild(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m57794Y5() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f52037h);
        bundle.putInt("status", 0);
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(CreateTopicActivityNew.f51311b1, this.f52037h);
        bundle2.putInt("status", 1);
        Bundle bundle3 = new Bundle();
        bundle3.putParcelable(CreateTopicActivityNew.f51311b1, this.f52037h);
        bundle3.putInt("status", 2);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.f52040k = GroupMissionFragment.m57839S9(bundle);
        this.f52041l = GroupMissionFragment.m57839S9(bundle2);
        this.f52042m = GroupMissionFragment.m57839S9(bundle3);
        supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionLeft, this.f52040k).commitAllowingStateLoss();
        supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionMiddle, this.f52041l).commitAllowingStateLoss();
        supportFragmentManager.beginTransaction().replace(C8207R.id.flMissionRight, this.f52042m).commitAllowingStateLoss();
    }

    /* renamed from: Z5 */
    private void m57795Z5() {
        ((TextView) findViewById(C8207R.id.title)).setText("小组活动");
        TextView textView = (TextView) findViewById(C8207R.id.btn_right);
        textView.setVisibility(8);
        textView.setOnClickListener(this);
        this.f52035f = (ImageView) findViewById(C8207R.id.iv_tab_bottom_img);
        this.f52036g = (ViewFlipper) findViewById(C8207R.id.vfMission);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rl_head);
        this.f52030a = relativeLayout;
        relativeLayout.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f52031b = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f52032c = (RadioButton) findViewById(C8207R.id.rb_tab_left);
        this.f52033d = (RadioButton) findViewById(C8207R.id.rb_tab_middle);
        this.f52034e = (RadioButton) findViewById(C8207R.id.rb_tab_right);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.mission_chat);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(C8207R.id.mission_add);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(C8207R.id.mission_student);
        this.f52032c.setOnClickListener(this);
        this.f52033d.setOnClickListener(this);
        this.f52034e.setOnClickListener(this);
        linearLayout.setVisibility(8);
        linearLayout3.setVisibility(8);
        linearLayout2.setOnClickListener(this);
        linearLayout.setOnClickListener(this);
        linearLayout3.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b6 */
    public void m57798b6(int position) {
        int i11 = this.f52044o;
        TranslateAnimation translateAnimation = new TranslateAnimation(this.f52045p * i11, i11 * position, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(300L);
        this.f52035f.startAnimation(translateAnimation);
        this.f52045p = position;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void addMission(C32548f event) {
        this.f52046q = event;
        m57819a6(event.m132450a());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f52038i.isAdded()) {
            getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f52046q != null) {
            EventBus.getDefault().unregister(this.f52046q);
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m57778G5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m57779H5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164680L0(), this.f52037h.getId(), "", 3));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m57780I5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m57781J5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m86705H4(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), this.f52037h.getId(), 17));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m57782L5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164708S0(), this.f52037h.getId(), 3));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m57783O5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P5 */
    public void m57784P5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164700Q0(), this.f52037h.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), 17));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m57785R5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        Intent intent = new Intent(this, (Class<?>) EditorForTaskFragment.class);
        Bundle bundle = new Bundle();
        bundle.putString("groupId", this.f52037h.getId());
        bundle.putInt("mode", 0);
        bundle.putInt("from", 0);
        intent.putExtras(bundle);
        C37442g.m153805c(this, intent, 32786);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m57787T5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164712T0(), this.f52037h.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m57789U5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl("");
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m57790V5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40492a.m164696P0(), this.f52037h.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: X5 */
    private void m57793X5() {
        this.f52044o = C6515e.m23596a(this).getWidth() / 3;
    }

    /* renamed from: K5 */
    public final void m57817K5() {
        getSupportFragmentManager().beginTransaction().remove(this.f52038i).commitAllowingStateLoss();
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f52037h);
        selPersonInfo.list_group.addAll(arrayList);
        Intent intent = new Intent(this, (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        intent.putExtra("canChangeReceiver", false);
        intent.putExtra(C10883e.f36843a, C10883e.f36833Q);
        intent.putExtra("tag", "circleId" + this.f52037h.getId());
        startActivityForResult(intent, 32787);
    }

    /* renamed from: W5 */
    public void m57818W5(boolean refresh) {
        getLoaderManager().destroyLoader(32785);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", String.format(C40492a.m164684M0(), this.f52037h.getId(), AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid()));
        getLoaderManager().initLoader(32785, bundle, new C14914b(refresh));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 32787 && resultCode == -1) {
            m57819a6(1);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rb_tab_left) {
            m57798b6(0);
            this.f52032c.setTextColor(this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
            this.f52033d.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52034e.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52036g.setDisplayedChild(0);
        } else if (id2 == C8207R.id.rb_tab_middle) {
            m57798b6(1);
            this.f52032c.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52033d.setTextColor(this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
            this.f52034e.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52036g.setDisplayedChild(1);
        } else if (id2 == C8207R.id.rb_tab_right) {
            m57798b6(2);
            this.f52032c.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52033d.setTextColor(this.f52039j.getResources().getColor(C8207R.color.color_808080));
            this.f52034e.setTextColor(this.f52039j.getResources().getColor(C8207R.color.blue_0099ff));
            this.f52036g.setDisplayedChild(2);
        } else if (id2 == C8207R.id.btn_right) {
            Intent intent = new Intent(this.f52039j, (Class<?>) GroupAllMissionActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f52037h);
            intent.putExtras(bundle);
            startActivity(intent);
        } else if (id2 == C8207R.id.mission_add) {
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_operation, this.f52038i).commitAllowingStateLoss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.group_mission_activity);
        this.f52039j = this;
        this.f52043n = true;
        this.f52037h = (Group) getIntent().getParcelableExtra(CreateTopicActivityNew.f51311b1);
        m57795Z5();
        m57793X5();
        m57818W5(false);
        this.f52038i = new MissionOperationFragment();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.putInt("type", 1);
        }
        this.f52038i.setArguments(extras);
        this.f52038i.m49904o9(new C14916d());
        EventBus.getDefault().register(this.f52039j);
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
