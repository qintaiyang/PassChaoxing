package com.chaoxing.mobile.forward;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.util.C10029n;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13447k;
import com.chaoxing.mobile.forward.ForwardEditorActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicEditResult;
import com.chaoxing.mobile.group.TopicUploadParam;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.redpaper.C20770b;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import p1063wv.C41243d;
import p899qv.C39327a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ForwardToGroupEditorActivity extends ForwardEditorActivity implements ForwardEditorActivity.InterfaceC13380s, C13447k.b {

    /* renamed from: e1 */
    public static final int f46084e1 = 26625;

    /* renamed from: P0 */
    public ForwardParams f46085P0;

    /* renamed from: X0 */
    public C13447k f46088X0;

    /* renamed from: Z0 */
    public String f46090Z0;

    /* renamed from: a1 */
    public String f46091a1;

    /* renamed from: b1 */
    public LinearLayout f46092b1;

    /* renamed from: c1 */
    public CheckBox f46093c1;

    /* renamed from: V0 */
    public ArrayList<Group> f46086V0 = new ArrayList<>();

    /* renamed from: W0 */
    public LinkedHashMap<String, Integer> f46087W0 = new LinkedHashMap<>();

    /* renamed from: Y0 */
    public Map<String, String> f46089Y0 = new HashMap();

    /* renamed from: d1 */
    public DataLoader.OnCompleteListener f46094d1 = new C13416c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ForwardToGroupEditorActivity$a */
    public class ViewOnClickListenerC13414a implements View.OnClickListener {
        public ViewOnClickListenerC13414a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ForwardToGroupEditorActivity.this.m51694G7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardToGroupEditorActivity$b */
    public class DialogInterfaceOnClickListenerC13415b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13415b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C22775j0.m91369h(ForwardToGroupEditorActivity.this, "createTopicRemind", 1);
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardToGroupEditorActivity$c */
    public class C13416c implements DataLoader.OnCompleteListener {
        public C13416c() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (loaderId != 26625) {
                return;
            }
            DataParser.parseObject(context, result, Group.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ForwardToGroupEditorActivity$d */
    public class C13417d implements LoaderManager.LoaderCallbacks<Result> {
        public C13417d() {
        }

        public /* synthetic */ C13417d(ForwardToGroupEditorActivity forwardToGroupEditorActivity, ViewOnClickListenerC13414a viewOnClickListenerC13414a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(ForwardToGroupEditorActivity.this, args);
            dataLoader.setOnCompleteListener(ForwardToGroupEditorActivity.this.f46094d1);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            ForwardToGroupEditorActivity.this.m51515K6();
            ForwardToGroupEditorActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 26625) {
                ForwardToGroupEditorActivity.this.m51698L7(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: N7 */
    public boolean m51700N7(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity.InterfaceC13380s
    /* renamed from: U2 */
    public void mo51572U2() throws Throwable {
        m51534e7(false);
        m51540i7();
        FormParams4Group formParams4Group = new FormParams4Group();
        formParams4Group.setTitle(m51509C6());
        formParams4Group.setContent(m51508B6());
        formParams4Group.setImages(m51560x6());
        SourceInfo sourceInfoM51563z6 = m51563z6(this.f46085P0, 1);
        if (sourceInfoM51563z6 == null) {
            C6518a.m23606k(this, "发表失败").m23623s();
            m51534e7(true);
            AccountManager.m97946E().m97969F();
            m51514H6();
            return;
        }
        formParams4Group.setSourceInfo(sourceInfoM51563z6);
        DestinationInfo4Group destinationInfo4Group = new DestinationInfo4Group();
        destinationInfo4Group.setSource_type(this.f46085P0.getSourceType());
        destinationInfo4Group.setType(1);
        ArrayList arrayList = new ArrayList();
        Iterator<Group> it = this.f46086V0.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next != null) {
                SourceCircle sourceCircle = new SourceCircle();
                sourceCircle.setCircleId(next.getId());
                String string = this.f46089Y0.get(next.getId());
                if (C26117w.m106865q(string)) {
                    string = UUID.randomUUID().toString();
                    this.f46089Y0.put(next.getId(), string);
                }
                sourceCircle.setUuid(string);
                arrayList.add(sourceCircle);
            }
        }
        destinationInfo4Group.setSource_circles(arrayList);
        formParams4Group.setDestinationInfo(destinationInfo4Group);
        if (this.f46093c1.isChecked()) {
            formParams4Group.setRemind(1);
        } else {
            formParams4Group.setRemind(0);
        }
        this.f46088X0.m51806c(formParams4Group);
    }

    @Override // com.chaoxing.mobile.forward.C13447k.b
    /* renamed from: q2 */
    public void mo51706q2() {
        m51534e7(false);
        m51540i7();
    }

    /* renamed from: O7 */
    private void m51692O7() {
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86630C4(null, this.f46091a1, AccountManager.m97946E().m97969F().getPuid(), 256));
        getSupportLoaderManager().destroyLoader(f46084e1);
        m51542j7();
        getSupportLoaderManager().initLoader(f46084e1, bundle, new C13417d(this, null));
    }

    @Override // com.chaoxing.mobile.forward.C13447k.b
    /* renamed from: F2 */
    public void mo51693F2() {
        this.f46089Y0.clear();
        m51534e7(true);
        m51514H6();
    }

    /* renamed from: G7 */
    public final void m51694G7() {
        if (!this.f46093c1.isChecked() && C22775j0.m91364c(this, "createTopicRemind", 0) == 0) {
            m51703R7();
        }
        this.f46093c1.setChecked(!r0.isChecked());
    }

    /* renamed from: I7 */
    public final void m51695I7() {
        SourceData sourceData;
        List<ForwardPictureInfo> pictureInfoList;
        ForwardParams forwardParams = this.f46085P0;
        if (forwardParams == null || forwardParams.getForwardMode() != 2 || (sourceData = this.f46085P0.getSourceData()) == null || (pictureInfoList = sourceData.getPictureInfoList()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ForwardPictureInfo forwardPictureInfo : pictureInfoList) {
            AlbumItem albumItem = new AlbumItem();
            albumItem.setMediaPath(forwardPictureInfo.getLocalPath());
            albumItem.setMediaUrl(forwardPictureInfo.getImgUrl());
            arrayList.add(albumItem);
        }
        m51533e6(arrayList);
    }

    /* renamed from: J7 */
    public void m51696J7(TopicEditResult result) {
        if (this.f46086V0.isEmpty() || !this.f46093c1.isChecked() || result == null) {
            return;
        }
        Group group = this.f46086V0.get(0);
        Topic topicM51699M7 = m51699M7(result, group);
        if (m51700N7(group)) {
            C10029n.m38294e(this, topicM51699M7, group.getBbsid());
        } else {
            if (C26117w.m106867s(group.getGroupChatId())) {
                return;
            }
            C10029n.m38293d(this, group, topicM51699M7);
        }
    }

    /* renamed from: M7 */
    public Topic m51699M7(TopicEditResult result, Group group) {
        Topic topic = new Topic();
        topic.setId(result.getTopicId());
        topic.setShareUrl(result.getShareUrl());
        topic.setContent_imgs(result.getImg_data());
        topic.setCreate_time(result.getCreate_time());
        topic.setCreaterFacility(result.getCreaterFacility());
        topic.setPhoto(result.getPhoto());
        topic.setTitle(m51509C6());
        topic.setContent(m51508B6());
        try {
            topic.setCreaterId(Integer.parseInt(AccountManager.m97946E().m97969F().getUid()));
            topic.setCreaterName(AccountManager.m97946E().m97969F().getName());
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
        }
        topic.setGroup(group);
        return topic;
    }

    /* renamed from: P7 */
    public final void m51701P7(Group groupInfo) {
        if (groupInfo == null) {
            return;
        }
        GroupAuth groupAuth = groupInfo.getGroupAuth();
        if (groupAuth == null) {
            this.f46092b1.setVisibility(8);
        } else if (groupAuth.getAddMem() == 1) {
            this.f46092b1.setVisibility(8);
        } else {
            this.f46092b1.setVisibility(8);
        }
    }

    /* renamed from: Q7 */
    public final TopicUploadParam m51702Q7() {
        TopicUploadParam topicUploadParam = new TopicUploadParam();
        if (!C26117w.m106867s(m51509C6())) {
            topicUploadParam.setTitle(m51509C6());
        }
        if (!C26117w.m106867s(m51508B6())) {
            topicUploadParam.setContent(m51508B6());
        }
        topicUploadParam.setUuid(UUID.randomUUID() + "");
        topicUploadParam.setUid(AccountManager.m97946E().m97969F().getUid());
        topicUploadParam.setAttachment(C41243d.m166798a().m107913D(m51559w6()));
        return topicUploadParam;
    }

    /* renamed from: R7 */
    public void m51703R7() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C("成员将收到红点提醒，且此话题默认置顶");
        customerDialog.m24869N("知道了", new DialogInterfaceOnClickListenerC13415b()).show();
    }

    @Override // com.chaoxing.mobile.forward.C13447k.b
    /* renamed from: W0 */
    public void mo51705W0(Result result) {
        GroupManager.m53092I(this).m53126W();
        if (this.f46086V0.isEmpty() || !m51700N7(this.f46086V0.get(0))) {
            new C15932u().m61536d(this, this.f46086V0);
        } else {
            new C15932u().m61534b(this, this.f46086V0);
        }
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("id") : 0L;
            if (jOptLong != 0) {
                TopicEditResult topicEditResult = (TopicEditResult) C41243d.m166798a().m107935r(jSONObject.optString("data"), TopicEditResult.class);
                topicEditResult.setTopicId(jOptLong);
                m51696J7(topicEditResult);
                Topic topic = new Topic();
                topic.setId(jOptLong);
                topic.setTitle(m51509C6());
                topic.setContent(m51508B6());
                C20770b.m82163e(this.f46086V0, topic, m51560x6(), m51559w6());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = getString(C8207R.string.forward_successful);
        }
        Intent intent = new Intent();
        intent.putExtra("success", message);
        setResult(-1, intent);
        finish();
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: b6 */
    public void mo51529b6() {
        Group group = this.f46086V0.get(0);
        if (C26117w.m106865q(group.getBbsid())) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(String.format(C40267b.f146621k + "testPaper/preAddQuestion?uid=%s&appType=6&notFromGroupCreateActive=false&groupId=%s", AccountManager.m97946E().m97969F().getPuid(), group.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m51507A6());
        Intent intent = new Intent(this, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, ForwardEditorActivity.f45940W);
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: g7 */
    public void mo51537g7(TextView tvTitle) {
        tvTitle.setText("新话题");
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: j6 */
    public void mo51541j6() {
        Intent intent = new Intent(this, (Class<?>) CreateRedPacketFragment.class);
        RedPaperParam redPaperParam = new RedPaperParam();
        redPaperParam.setStype("3");
        intent.putExtra("attachs", redPaperParam);
        intent.putExtra(C10883e.f36843a, C10883e.f36853f);
        Iterator<Group> it = this.f46086V0.iterator();
        int mem_count = 0;
        while (it.hasNext()) {
            mem_count += it.next().getMem_count();
        }
        intent.putExtra("memberCount", mem_count);
        startFragmentForResult(intent, ForwardEditorActivity.f45934Q);
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: k6 */
    public void mo51543k6() {
        WebViewerParams webViewerParams = new WebViewerParams();
        Group group = this.f46086V0.get(0);
        webViewerParams.setUrl(C21883s.m86686G0(this, 6, group.getBbsid(), group.getId()));
        webViewerParams.setUseClientTool(1);
        webViewerParams.setPostFields(m51507A6());
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, ForwardEditorActivity.f45933P);
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: v6 */
    public LinkedHashMap<String, Integer> mo51557v6() {
        if (this.f46087W0.isEmpty()) {
            this.f46087W0.put(getString(C8207R.string.attach_picture), Integer.valueOf(C25727R.drawable.image_icon));
            this.f46087W0.put(getString(C8207R.string.attach_take_pic), Integer.valueOf(C25727R.drawable.photograph_icon));
            this.f46087W0.put(getString(C8207R.string.attach_voice), Integer.valueOf(C25727R.drawable.item_voice));
            this.f46087W0.put(getString(C8207R.string.attach_video), Integer.valueOf(C25727R.drawable.item_chat_video));
            this.f46087W0.put(getString(C8207R.string.attach_yun_pan), Integer.valueOf(C25727R.drawable.item_att_cloud_file));
            this.f46087W0.put(getString(C8207R.string.attach_local_file), Integer.valueOf(C8207R.drawable.item_att_file));
            this.f46087W0.put(getString(C8207R.string.attach_qa), Integer.valueOf(C25727R.drawable.item_chat_qa));
            this.f46087W0.put(getString(C8207R.string.attach_my), Integer.valueOf(C25727R.drawable.item_chat_my));
            if (this.f46086V0.size() == 1) {
                if (C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), this.f46086V0.get(0).getCreaterId())) {
                    this.f46087W0.put(getString(C8207R.string.attach_examination), Integer.valueOf(C25727R.drawable.item_chat_test_mission));
                    this.f46087W0.put(getString(C8207R.string.attach_sign_in), Integer.valueOf(C25727R.drawable.item_chat_sign_in));
                }
            }
            this.f46087W0.put(getString(C8207R.string.attach_grouplist), Integer.valueOf(C25727R.drawable.item_chat_group));
            this.f46087W0.put(getString(C8207R.string.attach_live), Integer.valueOf(C25727R.drawable.item_chat_live));
            if (C39327a.f143003I) {
                this.f46087W0.put(getString(C8207R.string.attach_note), Integer.valueOf(C25727R.drawable.item_chat_note));
            }
            this.f46087W0.put(getString(C8207R.string.attach_location), Integer.valueOf(C25727R.drawable.item_chat_location));
            this.f46087W0.put(getString(C8207R.string.attach_linker), Integer.valueOf(C8207R.drawable.item_chat_linkers));
        }
        return this.f46087W0;
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: y6 */
    public List<Attachment> mo51562y6() {
        List<Attachment> attachmentList = this.f46085P0.getAttachmentList();
        ArrayList arrayList = new ArrayList();
        if (attachmentList != null) {
            arrayList.addAll(attachmentList);
        }
        return attachmentList;
    }

    /* renamed from: L7 */
    public final void m51698L7(Result result) {
        int i11 = 0;
        if (result.getStatus() == 1) {
            Group group = (Group) result.getData();
            if (this.f46086V0 == null) {
                this.f46086V0 = new ArrayList<>();
            }
            while (true) {
                if (i11 < this.f46086V0.size()) {
                    Group group2 = this.f46086V0.get(i11);
                    if (group.getId().equals(group2.getId())) {
                        this.f46086V0.remove(group2);
                        group.setIsCreater(group2.getIsCreater());
                        this.f46086V0.add(i11, group);
                        break;
                    }
                    i11++;
                } else {
                    this.f46086V0.add(group);
                    break;
                }
            }
            ArrayList<Group> arrayList = this.f46086V0;
            if (arrayList != null && arrayList.size() == 1) {
                m51701P7(group);
            }
            m51534e7(true);
            m51695I7();
            return;
        }
        m51534e7(false);
        C6518a.m23606k(this, result.getMessage()).m23623s();
    }

    @Override // com.chaoxing.mobile.forward.C13447k.b
    /* renamed from: V3 */
    public void mo51704V3(Result result) {
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "发表失败";
        }
        C6518a.m23606k(this, message).m23623s();
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: c7 */
    public void mo51531c7(Button btnRight) {
        btnRight.setText(getResources().getString(C8207R.string.topiclist_code_Sure));
        btnRight.setTextColor(Color.parseColor(WheelView.f45509w));
        btnRight.setVisibility(0);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        Group group;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        Bundle extras = getIntent().getExtras();
        this.f46085P0 = (ForwardParams) extras.getParcelable("forwardParams");
        this.f46086V0 = extras.getParcelableArrayList("selectedGroups");
        this.f46090Z0 = extras.getString("bbsid");
        super.onCreate(savedInstanceState);
        C13447k c13447k = new C13447k(this);
        this.f46088X0 = c13447k;
        c13447k.m51808e(this);
        m51527Y6(this);
        this.f46092b1 = (LinearLayout) findViewById(C8207R.id.llShowPushRemind);
        this.f46093c1 = (CheckBox) findViewById(C8207R.id.cbsendMessageToMember);
        this.f46092b1.setVisibility(8);
        this.f46092b1.setOnClickListener(this);
        this.f46092b1.setOnClickListener(new ViewOnClickListenerC13414a());
        if (!C26117w.m106865q(this.f46090Z0)) {
            this.f46091a1 = this.f46090Z0;
            m51692O7();
        } else {
            ArrayList<Group> arrayList = this.f46086V0;
            if (arrayList != null && arrayList.size() == 1 && (group = this.f46086V0.get(0)) != null) {
                m51701P7(group);
                if (!C26117w.m106865q(group.getBbsid())) {
                    this.f46091a1 = group.getBbsid();
                    m51692O7();
                }
            }
        }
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

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    /* renamed from: K7 */
    public final void m51697K7(Map<String, String> param) {
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: f7 */
    public void mo51535f7(EditText etContent) {
    }

    @Override // com.chaoxing.mobile.forward.ForwardEditorActivity
    /* renamed from: h7 */
    public void mo51538h7(EditText etTitle) {
    }
}
