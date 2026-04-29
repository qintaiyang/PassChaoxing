package com.chaoxing.mobile.forward;

import af.C0138e;
import af.C0139f;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Spannable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bw.C3030c;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentViewLayout;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9861b3;
import com.chaoxing.mobile.chat.p217ui.SmileFragment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.AlbumActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005a4.InterfaceC0070f;
import p1063wv.C41240a;
import p1122yh.C41637d;
import p1144z3.AbstractC41861n;
import p514df.C32547e0;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ShareToChatActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: I */
    public static final int f46109I = 2046;

    /* renamed from: J */
    public static final int f46110J = 65280;

    /* renamed from: K */
    public static final int f46111K = 65282;

    /* renamed from: L */
    public static int f46112L;

    /* renamed from: A */
    public SwitchButton f46113A;

    /* renamed from: B */
    public View f46114B;

    /* renamed from: C */
    public ConversationInfo f46115C;

    /* renamed from: G */
    public ArrayList<ConversationInfo> f46119G;

    /* renamed from: a */
    public TextView f46121a;

    /* renamed from: b */
    public TextView f46122b;

    /* renamed from: c */
    public ImageView f46123c;

    /* renamed from: d */
    public Button f46124d;

    /* renamed from: e */
    public Button f46125e;

    /* renamed from: f */
    public Button f46126f;

    /* renamed from: g */
    public View f46127g;

    /* renamed from: h */
    public View f46128h;

    /* renamed from: i */
    public EditText f46129i;

    /* renamed from: j */
    public AttachmentViewLayout f46130j;

    /* renamed from: k */
    public ImageView f46131k;

    /* renamed from: l */
    public ImageView f46132l;

    /* renamed from: m */
    public ImageView f46133m;

    /* renamed from: n */
    public ImageView f46134n;

    /* renamed from: o */
    public View f46135o;

    /* renamed from: p */
    public RecyclerView f46136p;

    /* renamed from: q */
    public boolean f46137q;

    /* renamed from: r */
    public LinearLayout f46138r;

    /* renamed from: s */
    public LinearLayout f46139s;

    /* renamed from: u */
    public ArrayList<AlbumItem> f46141u;

    /* renamed from: w */
    public View f46143w;

    /* renamed from: x */
    public CircleImageView f46144x;

    /* renamed from: y */
    public List<ForwardPictureInfo> f46145y;

    /* renamed from: z */
    public List<SourceData.ContentInfo> f46146z;

    /* renamed from: t */
    public int f46140t = 9;

    /* renamed from: v */
    public List<Attachment> f46142v = new ArrayList();

    /* renamed from: D */
    public boolean f46116D = false;

    /* renamed from: E */
    public String f46117E = "";

    /* renamed from: F */
    public String f46118F = "";

    /* renamed from: H */
    public String f46120H = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$a */
    public class C13421a implements Observer<C32518b<TData<HashMap<String, Integer>>>> {
        public C13421a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<HashMap<String, Integer>>> tDataApiResponse) {
            TData<HashMap<String, Integer>> tData;
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                ShareToChatActivity.this.m51731q5(tData.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$b */
    public class RunnableC13422b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13422b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShareToChatActivity.this.m51714C5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$c */
    public class C13423c extends C41637d {
        public C13423c() {
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: N3 */
        public void mo29768N3(SmileUtils.C10002a smileData) {
            try {
                if ("[del]".equals(smileData.f33455a)) {
                    ShareToChatActivity.this.f46129i.onKeyDown(67, new KeyEvent(0, 67));
                    return;
                }
                int selectionStart = ShareToChatActivity.this.f46129i.getSelectionStart();
                Spannable smiledText = SmileUtils.getSmiledText(ShareToChatActivity.this, smileData);
                Editable editableText = ShareToChatActivity.this.f46129i.getEditableText();
                if (selectionStart >= 0 && selectionStart < editableText.length()) {
                    editableText.insert(selectionStart, smiledText);
                    return;
                }
                editableText.append((CharSequence) smiledText);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$d */
    public class C13424d extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f46149d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$d$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                C13424d c13424d = C13424d.this;
                ShareToChatActivity.this.m51737x5(c13424d.f46149d);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C13424d(final String val$img_url) {
            this.f46149d = val$img_url;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(ShareToChatActivity.this) || resource == null) {
                return;
            }
            int iM23592a = (int) C6514d.m23592a(ShareToChatActivity.this, 168.0f);
            ShareToChatActivity.this.f46144x.setImageBitmap(C26097c.m106582h(resource, iM23592a, iM23592a));
            ShareToChatActivity.this.f46144x.setVisibility(0);
            ShareToChatActivity.this.f46144x.setOnClickListener(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$e */
    public class ViewOnClickListenerC13425e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f46152a;

        public ViewOnClickListenerC13425e(final String val$imgeUrl) {
            this.f46152a = val$imgeUrl;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareToChatActivity.this.m51738y5(this.f46152a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$f */
    public class ViewOnClickListenerC13426f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ View f46154a;

        /* renamed from: b */
        public final /* synthetic */ AlbumItem f46155b;

        public ViewOnClickListenerC13426f(final View val$view, final AlbumItem val$imageItem) {
            this.f46154a = val$view;
            this.f46155b = val$imageItem;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareToChatActivity.this.f46138r.removeView(this.f46154a);
            ShareToChatActivity.this.f46141u.remove(this.f46155b);
            int size = ShareToChatActivity.this.f46141u.size();
            ShareToChatActivity.f46112L = size;
            if (size <= 0) {
                ShareToChatActivity.this.f46143w.setVisibility(8);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$g */
    public class C13427g implements Observer<C32518b<TData<String>>> {
        public C13427g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            ShareToChatActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.ShareToChatActivity$h */
    public class C13428h implements Observer<C32518b<TData<String>>> {
        public C13428h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            ShareToChatActivity.this.finish();
        }
    }

    /* renamed from: q5 */
    public final void m51731q5(HashMap<String, Integer> map) {
        if (map == null || map.size() == 0) {
            this.f46113A.setChecked(false);
            this.f46116D = false;
        } else if (map.containsValue(0)) {
            this.f46113A.setChecked(false);
            this.f46116D = false;
        } else {
            this.f46113A.setChecked(true);
            this.f46116D = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m51714C5() {
        EditText editText = this.f46129i;
        if (editText != null) {
            editText.setFocusable(true);
            this.f46129i.setFocusableInTouchMode(true);
            this.f46129i.requestFocus();
            C8162a.m31305e(this.f46129i);
            this.f46129i.setOnClickListener(this);
        }
    }

    private void initView() {
        this.f46121a = (TextView) findViewById(C8207R.id.tvTitle);
        View viewFindViewById = findViewById(C8207R.id.ll_switch);
        this.f46114B = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwitchButton switchButton = (SwitchButton) findViewById(C8207R.id.switch_button);
        this.f46113A = switchButton;
        switchButton.setChecked(false);
        this.f46130j = (AttachmentViewLayout) findViewById(C8207R.id.viewAtt);
        this.f46131k = (ImageView) findViewById(C8207R.id.ivMore);
        this.f46144x = (CircleImageView) findViewById(C8207R.id.circleView);
        this.f46132l = (ImageView) findViewById(C8207R.id.ivMoreImg);
        this.f46122b = (TextView) findViewById(C8207R.id.tv_text_context);
        this.f46123c = (ImageView) findViewById(C8207R.id.ivMoreText);
        this.f46124d = (Button) findViewById(C8207R.id.btnCancel);
        this.f46125e = (Button) findViewById(C8207R.id.btnOk);
        this.f46126f = (Button) findViewById(C8207R.id.btnNeutral);
        this.f46127g = findViewById(C8207R.id.vDividerLine);
        this.f46128h = findViewById(C8207R.id.vDividerLine1);
        this.f46129i = (EditText) findViewById(C8207R.id.etText);
        this.f46133m = (ImageView) findViewById(C8207R.id.ivAddImg);
        this.f46138r = (LinearLayout) findViewById(C8207R.id.llimgs);
        View viewFindViewById2 = findViewById(C8207R.id.hsvImg);
        this.f46143w = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f46141u = new ArrayList<>();
        this.f46124d.setOnClickListener(this);
        this.f46125e.setOnClickListener(this);
        this.f46133m.setOnClickListener(this);
        this.f46144x.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f46129i.postDelayed(new RunnableC13422b(), 150L);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivFace);
        this.f46134n = imageView;
        imageView.setOnClickListener(this);
        this.f46135o = findViewById(C8207R.id.faceContainer);
        this.f46136p = (RecyclerView) findViewById(C8207R.id.rv_chat);
        SmileFragment smileFragment = new SmileFragment();
        smileFragment.m37896q9(new C13423c());
        getSupportFragmentManager().beginTransaction().add(C8207R.id.faceContainer, smileFragment).commitAllowingStateLoss();
    }

    /* renamed from: n5 */
    private void m51727n5() {
        Intent intent = new Intent();
        intent.setClass(this, AlbumActivity.class);
        intent.putExtra(C41240a.f149751n, this.f46141u);
        intent.putExtra(C41240a.f149738a, 1);
        intent.putExtra("imgMaxSize", this.f46140t);
        startActivityForResult(intent, f46109I);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        C8162a.m31301a(this.f46129i);
        super.finish();
    }

    /* renamed from: j5 */
    public final void m51729j5() {
        if (this.f46113A.isChecked()) {
            C18593k.m73105b(this, AccountManager.m97946E().m97969F().getPuid(), "", this.f46117E, this.f46120H, new C13427g());
        } else {
            C18593k.m73111h(this, AccountManager.m97946E().m97969F().getPuid(), "", this.f46117E, this.f46120H, new C13428h());
        }
    }

    /* renamed from: s5 */
    public final String m51732s5(List<Attachment> attachmentList) {
        StringBuilder sb2 = new StringBuilder();
        JSONArray jSONArray = new JSONArray();
        ConversationInfo conversationInfo = this.f46115C;
        if (conversationInfo != null && conversationInfo.getType() != 2) {
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this).m139874Q(this.f46115C.getId());
            if (contactPersonInfoM139874Q != null && !C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), contactPersonInfoM139874Q.getUid())) {
                this.f46117E = contactPersonInfoM139874Q.getPuid();
                for (Attachment attachment : attachmentList) {
                    if (attachment == null || attachment.getAtt_note() == null || (!C26117w.m106852d(attachment.getAtt_note().getCreatorId(), AccountManager.m97946E().m97969F().getUid()) && !C26117w.m106852d(attachment.getAtt_note().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()))) {
                        if (attachment == null || attachment.getAtt_notebook() == null || attachment.getAtt_notebook().getCategory() != 5 || !C26117w.m106852d(attachment.getAtt_notebook().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                            this.f46120H = "";
                            sb2.delete(0, sb2.length());
                            break;
                        }
                        sb2.append(attachment.getAtt_notebook().getCid());
                        sb2.append(",");
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("cid", attachment.getAtt_notebook().getCid());
                            jSONObject.put("resourceType", 3);
                            jSONArray.put(jSONObject);
                        } catch (JSONException e11) {
                            e11.printStackTrace();
                        }
                    } else {
                        sb2.append(attachment.getAtt_note().getCid());
                        sb2.append(",");
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("cid", attachment.getAtt_note().getCid());
                            jSONObject2.put("resourceType", 0);
                            jSONArray.put(jSONObject2);
                        } catch (JSONException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            }
        }
        this.f46120H = jSONArray.toString();
        return sb2.toString();
    }

    /* renamed from: u5 */
    public final void m51734u5() {
        this.f46136p.setLayoutManager(new GridLayoutManager(this, 5));
        this.f46136p.setAdapter(new SelectChatImageAdapter(this, this.f46119G));
    }

    /* renamed from: v5 */
    public final void m51735v5() {
        this.f46139s = (LinearLayout) findViewById(C8207R.id.ll_chat);
        ArrayList<ConversationInfo> arrayList = this.f46119G;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f46136p.setVisibility(8);
            this.f46139s.setVisibility(8);
        } else if (this.f46119G.size() == 1) {
            this.f46139s.setVisibility(0);
            this.f46136p.setVisibility(8);
            m51736w5();
        } else {
            this.f46139s.setVisibility(8);
            this.f46136p.setVisibility(0);
            m51734u5();
        }
    }

    /* renamed from: w5 */
    public final void m51736w5() {
        EMConversation conversation;
        ConversationInfo conversationInfo = this.f46119G.get(0);
        ConversationAvatar2 conversationAvatar2 = (ConversationAvatar2) findViewById(C8207R.id.iv_icon);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_icon2);
        C6784m.m24777m((TextView) findViewById(C8207R.id.tvName), conversationInfo.getTitle());
        C8768q1 c8768q1M33732N0 = C8768q1.m33732N0();
        conversationAvatar2.setVisibility(0);
        imageView.setVisibility(8);
        C0138e emConversation = conversationInfo.getEmConversation();
        if (emConversation == null && (conversation = EMClient.getInstance().chatManager().getConversation(conversationInfo.getId())) != null) {
            emConversation = new C0138e(conversation);
        }
        if (emConversation == null) {
            conversationAvatar2.setImage(conversationInfo.getPic());
            return;
        }
        if (!emConversation.m687g()) {
            conversationAvatar2.setImage(conversationInfo.getPic());
            return;
        }
        C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
        if (c0139fM33295m0 == null) {
            return;
        }
        if (conversationInfo.isGroupGroup()) {
            conversationAvatar2.setImageResource(C8207R.drawable.icon_chat_group_group);
            return;
        }
        if (conversationInfo.getType() != 11) {
            if (conversationInfo.getType() == 2) {
                conversationAvatar2.setImage(c8768q1M33732N0.m33813I0(c0139fM33295m0, new ArrayList()));
                if (C22002o.m87784a().m87790f(this)) {
                    conversationAvatar2.setCoverResource(C25727R.drawable.bg_conversation_head_round_night);
                    return;
                } else {
                    conversationAvatar2.setCoverResource(C8207R.drawable.bg_conversation_head_round_new);
                    return;
                }
            }
            return;
        }
        if (C8768q1.m33755k1(c0139fM33295m0)) {
            conversationAvatar2.setImageResource(C8207R.drawable.icon_class_chat);
            return;
        }
        String title = conversationInfo.getTitle();
        if (!C26117w.m106867s(title) && title.length() > 4) {
            title = title.substring(0, 4);
        }
        conversationAvatar2.setImageDrawable(new C9861b3(this, title));
    }

    /* renamed from: x5 */
    public final void m51737x5(String url) {
        TopicImage topicImage = new TopicImage();
        topicImage.setImgUrl(url);
        PreviewConfig previewConfig = new PreviewConfig();
        previewConfig.setEdit(1);
        topicImage.setConfig(previewConfig);
        TopicImageViewerActivity.m60131A5(this, topicImage, false, 65280);
    }

    /* renamed from: y5 */
    public final void m51738y5(String url) {
        TopicImage topicImage = new TopicImage();
        topicImage.setImgUrl(url);
        PreviewConfig previewConfig = new PreviewConfig();
        previewConfig.setEdit(1);
        topicImage.setConfig(previewConfig);
        TopicImageViewerActivity.m60131A5(this, topicImage, false, 65282);
    }

    /* renamed from: z5 */
    public final void m51739z5() {
        this.f46138r.removeAllViews();
        if (f46112L > 0) {
            this.f46143w.setVisibility(0);
            for (int i11 = 0; i11 < f46112L; i11++) {
                View viewInflate = getLayoutInflater().inflate(C8207R.layout.share_to_chat_add_dialog_item, (ViewGroup) null);
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.ivImg);
                ImageView imageView2 = (ImageView) viewInflate.findViewById(C8207R.id.ivDel);
                AlbumItem albumItem = this.f46141u.get(i11);
                String strM51733t5 = m51733t5(albumItem);
                C26119y.m106940p(this, strM51733t5, imageView);
                imageView.setOnClickListener(new ViewOnClickListenerC13425e(strM51733t5));
                imageView.setBackgroundResource(C8207R.drawable.ic_topic_image_border);
                imageView2.setOnClickListener(new ViewOnClickListenerC13426f(viewInflate, albumItem));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) C6514d.m23592a(this, 70.0f), (int) C6514d.m23592a(this, 70.0f));
                if (i11 != f46112L - 1) {
                    layoutParams.rightMargin = (int) C6514d.m23592a(this, 10.0f);
                } else {
                    layoutParams.rightMargin = 0;
                }
                this.f46138r.addView(viewInflate, layoutParams);
            }
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m51715T4(ShareToChatActivity shareToChatActivity) {
        shareToChatActivity.getClass();
        EventBus.getDefault().post(new C32547e0());
        shareToChatActivity.f46135o.setVisibility(0);
    }

    private void initData() throws Resources.NotFoundException {
        this.f46121a.setText(getIntent().getStringExtra("title"));
        this.f46121a.setVisibility(0);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("attachment");
        this.f46145y = getIntent().getParcelableArrayListExtra("pictureList");
        this.f46119G = getIntent().getParcelableArrayListExtra("listSelected");
        this.f46115C = (ConversationInfo) getIntent().getParcelableExtra("conversationInfo");
        List<ForwardPictureInfo> list = this.f46145y;
        if (list != null && !list.isEmpty()) {
            m51728A5(this.f46145y.get(0).getLocalPath());
            if (this.f46145y.size() > 1) {
                this.f46132l.setVisibility(0);
            }
        } else if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
            this.f46142v.add(parcelableArrayListExtra.get(0));
            this.f46130j.setAttachmentList(this.f46142v);
            this.f46130j.setVisibility(0);
            if (parcelableArrayListExtra.size() > 1) {
                this.f46131k.setVisibility(0);
            } else {
                this.f46131k.setVisibility(8);
            }
            String strM51732s5 = m51732s5(parcelableArrayListExtra);
            if (C26117w.m106867s(strM51732s5)) {
                this.f46114B.setVisibility(8);
            } else {
                this.f46114B.setVisibility(0);
                m51730l5(strM51732s5, this.f46117E);
            }
        }
        ArrayList parcelableArrayListExtra2 = getIntent().getParcelableArrayListExtra("textContent");
        this.f46146z = parcelableArrayListExtra2;
        if (parcelableArrayListExtra2 != null && parcelableArrayListExtra2.size() > 0) {
            SourceData.ContentInfo contentInfo = this.f46146z.get(0);
            if (contentInfo != null && contentInfo.getTextContent() != null) {
                this.f46122b.setText(SmileUtils.getSmiledText(this, contentInfo.getTextContent(), 0));
            }
            this.f46122b.setVisibility(0);
            if (this.f46146z.size() > 1) {
                this.f46123c.setVisibility(0);
            }
        }
        m51735v5();
        this.f46125e.setVisibility(0);
        this.f46125e.setText(C8207R.string.comment_sure);
        this.f46124d.setVisibility(0);
        this.f46127g.setVisibility(0);
        this.f46124d.setText(C8207R.string.comment_cancle);
    }

    /* renamed from: A5 */
    public final void m51728A5(final String img_url) {
        if (!C26115u.m106829l(img_url)) {
            File file = new File(img_url);
            if (file.isFile()) {
                ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17506c(file).m17544j1(new C13424d(img_url));
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m51730l5(String cids, String puid) {
        if (C26117w.m106867s(cids) && C26117w.m106867s(puid)) {
            return;
        }
        this.f46118F = cids;
        C18593k.m73107d(this, puid, this.f46120H, new C13421a());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<AlbumItem> arrayList;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2046) {
            if (resultCode == -1) {
                ArrayList<AlbumItem> arrayList2 = (ArrayList) data.getSerializableExtra(C41240a.f149751n);
                this.f46141u = arrayList2;
                f46112L = arrayList2.size();
                m51739z5();
                return;
            }
            return;
        }
        if (requestCode == 65280) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("filePath");
                List<ForwardPictureInfo> list = this.f46145y;
                if (list != null && !list.isEmpty()) {
                    this.f46145y.get(0).setLocalPath(stringExtra);
                }
                m51728A5(stringExtra);
                return;
            }
            return;
        }
        if (requestCode == 65282 && resultCode == -1 && data != null && (arrayList = this.f46141u) != null && !arrayList.isEmpty()) {
            String stringExtra2 = data.getStringExtra("originalUrl");
            String stringExtra3 = data.getStringExtra("filePath");
            Iterator<AlbumItem> it = this.f46141u.iterator();
            while (it.hasNext()) {
                AlbumItem next = it.next();
                if (C26117w.m106852d(m51733t5(next), stringExtra2)) {
                    next.setFromServer(false);
                    next.setMediaPath(stringExtra3);
                    m51739z5();
                    return;
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11.equals(this.f46125e)) {
            Intent intent = new Intent();
            if (this.f46146z == null) {
                this.f46146z = new ArrayList();
            }
            String strTrim = this.f46129i.getText().toString().trim();
            if (!C26117w.m106867s(strTrim)) {
                this.f46146z.add(new SourceData.ContentInfo(strTrim));
            }
            intent.putParcelableArrayListExtra("content", new ArrayList<>(this.f46146z));
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            List<ForwardPictureInfo> list = this.f46145y;
            if (list != null) {
                for (ForwardPictureInfo forwardPictureInfo : list) {
                    AlbumItem albumItem = new AlbumItem();
                    albumItem.setMediaPath(forwardPictureInfo.getLocalPath());
                    albumItem.setMediaUrl(forwardPictureInfo.getImgUrl());
                    arrayList.add(albumItem);
                }
            }
            ArrayList<AlbumItem> arrayList2 = this.f46141u;
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            intent.putParcelableArrayListExtra(C41240a.f149751n, arrayList);
            intent.putExtra("conversationInfo", this.f46115C);
            setResult(-1, intent);
            if (this.f46114B.getVisibility() == 0 && !C26117w.m106867s(this.f46117E) && !C26117w.m106867s(this.f46118F) && this.f46116D != this.f46113A.isChecked()) {
                m51729j5();
            } else {
                finish();
            }
        } else if (v11.equals(this.f46124d)) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f46129i.getContext().getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.toggleSoftInput(0, 2);
            }
            finish();
        } else if (v11.equals(this.f46133m)) {
            m51727n5();
        } else if (v11.equals(this.f46134n)) {
            if (this.f46137q) {
                this.f46134n.setImageResource(C8207R.drawable.ic_share_chat_face);
                this.f46135o.setVisibility(8);
                this.f46135o.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.forward.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8162a.m31305e(this.f46251a.f46129i);
                    }
                }, 300L);
                this.f46137q = false;
            } else {
                this.f46134n.setImageResource(C8207R.drawable.ic_share_chat_keyboard);
                C8162a.m31301a(this.f46129i);
                this.f46135o.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.forward.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        ShareToChatActivity.m51715T4(this.f46252a);
                    }
                }, 300L);
                this.f46137q = true;
            }
        } else if (v11.equals(this.f46129i)) {
            this.f46134n.setImageResource(C8207R.drawable.ic_share_chat_face);
            this.f46135o.setVisibility(8);
            this.f46135o.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.forward.u
                @Override // java.lang.Runnable
                public final void run() {
                    C8162a.m31305e(this.f46253a.f46129i);
                }
            }, 300L);
            this.f46137q = false;
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.share_to_chat_add_dialog);
        C8121c.m31110c(this).m31129n(false);
        initView();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    /* renamed from: t5 */
    public final String m51733t5(AlbumItem imageItem) {
        if (imageItem.isFromServer()) {
            String strM4697f = C3030c.m4697f(imageItem.getMediaPath());
            if (!C26115u.m106829l(strM4697f)) {
                if (!new File(strM4697f).exists()) {
                    return imageItem.getMediaPath();
                }
                return "file://" + strM4697f;
            }
            return strM4697f;
        }
        String thumbPath = imageItem.getThumbPath();
        if (C26115u.m106829l(thumbPath) || !new File(thumbPath).exists()) {
            thumbPath = imageItem.getMediaPath();
        }
        return "file://" + thumbPath;
    }
}
