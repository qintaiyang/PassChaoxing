package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.C8623i;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.ChatAppBean;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8754n2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.ChatRoomFragment;
import com.chaoxing.mobile.chat.p217ui.VoiceInputFragment;
import com.chaoxing.mobile.chat.util.C10004a0;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.viewmodel.ChattingViewModel;
import com.chaoxing.mobile.chat.widget.C10207e;
import com.chaoxing.mobile.chat.widget.ChatFooterEditText;
import com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10196a;
import com.chaoxing.mobile.chat.widget.textview.C10245a;
import com.chaoxing.mobile.chat.widget.textview.SelectTextEvent;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24192k;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import de.C32518b;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p20.C38876c;
import p514df.C32547e0;
import p540e9.C32778a;
import p578fh.C33065c;
import p693js.C35189c;
import p740le.C37443h;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatFooterFragment extends BaseFragment implements View.OnClickListener, TextWatcher {

    /* renamed from: C0 */
    public static final String f29696C0 = "ChatFooterFragment";

    /* renamed from: P0 */
    public static final int f29697P0 = 0;

    /* renamed from: V0 */
    public static final int f29698V0 = 1;

    /* renamed from: W0 */
    public static final int f29699W0 = 2;

    /* renamed from: X0 */
    public static final int f29700X0 = 3;

    /* renamed from: Y0 */
    public static final int f29701Y0 = 0;

    /* renamed from: Z0 */
    public static final int f29702Z0 = 1;

    /* renamed from: a1 */
    public static final int f29703a1 = 1;

    /* renamed from: A */
    public InterfaceC9915k3 f29704A;

    /* renamed from: B */
    public ChatRoomFragment.InterfaceC8926m1 f29705B;

    /* renamed from: C */
    public ExpressionFragment f29706C;

    /* renamed from: D */
    public FragmentActivity f29707D;

    /* renamed from: E */
    public InterfaceC8843n f29708E;

    /* renamed from: F */
    public Observer<TData<File>> f29709F;

    /* renamed from: G */
    public View f29710G;

    /* renamed from: H */
    public VoiceInputFragment f29711H;

    /* renamed from: I */
    public boolean f29712I;

    /* renamed from: J */
    public boolean f29713J;

    /* renamed from: K */
    public C8754n2 f29714K;

    /* renamed from: L */
    public boolean f29715L;

    /* renamed from: M */
    public boolean f29716M;

    /* renamed from: N */
    public List<String> f29717N;

    /* renamed from: P */
    public ViewOnClickListenerC10196a f29719P;

    /* renamed from: Q */
    public int f29720Q;

    /* renamed from: R */
    public boolean f29721R;

    /* renamed from: S */
    public EMGroup f29722S;

    /* renamed from: V */
    public ChattingViewModel f29725V;

    /* renamed from: W */
    public C10207e f29726W;

    /* renamed from: X */
    public boolean f29727X;

    /* renamed from: Y */
    public boolean f29728Y;

    /* renamed from: Z */
    public boolean f29729Z;

    /* renamed from: a0 */
    public Editable f29730a0;

    /* renamed from: b0 */
    public boolean f29731b0;

    /* renamed from: e */
    public ViewGroup f29733e;

    /* renamed from: f */
    public ViewGroup f29734f;

    /* renamed from: g */
    public ViewGroup f29735g;

    /* renamed from: h */
    public ViewGroup f29736h;

    /* renamed from: i */
    public TextView f29737i;

    /* renamed from: j */
    public ChatFooterEditText f29738j;

    /* renamed from: k */
    public LinearLayout f29739k;

    /* renamed from: l */
    public View f29740l;

    /* renamed from: m */
    public View f29741m;

    /* renamed from: n */
    public LinearLayout f29742n;

    /* renamed from: o */
    public LinearLayout f29743o;

    /* renamed from: p */
    public TextView f29744p;

    /* renamed from: q */
    public TextView f29745q;

    /* renamed from: r */
    public TextView f29746r;

    /* renamed from: s */
    public TextView f29747s;

    /* renamed from: t */
    public TextView f29748t;

    /* renamed from: u */
    public TextView f29749u;

    /* renamed from: v */
    public View f29750v;

    /* renamed from: w */
    public ChatOperationFragment f29751w;

    /* renamed from: x */
    public int f29752x = 0;

    /* renamed from: y */
    public int f29753y = 0;

    /* renamed from: z */
    public boolean f29754z = false;

    /* renamed from: O */
    public List<ContactPersonInfo> f29718O = Collections.synchronizedList(new ArrayList());

    /* renamed from: T */
    public List<C8623i> f29723T = new ArrayList();

    /* renamed from: U */
    public List<ChatAppBean> f29724U = new ArrayList();

    /* renamed from: c0 */
    public VoiceInputFragment.InterfaceC9849g f29732c0 = new C8834e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$a */
    public class C8830a implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ Context f29755a;

        /* renamed from: b */
        public final /* synthetic */ EMGroup f29756b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$a$a */
        public class a implements Observer<List<ContactPersonInfo>> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$a$a$a, reason: collision with other inner class name */
            public class C42073a implements InterfaceC40498c<Void> {
                public C42073a() {
                }

                /* renamed from: a */
                public Void m34554a() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C8830a c8830a = C8830a.this;
                    ChatFooterFragment.this.m34514Na(c8830a.f29755a, c8830a.f29756b);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }

                @Override // p985ud.InterfaceC40498c
                public /* bridge */ /* synthetic */ Void doInBackground() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    Void voidM34554a = m34554a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return voidM34554a;
                }
            }

            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable List<ContactPersonInfo> list) {
                if (C26119y.m106919e0(ChatFooterFragment.this.getContext())) {
                    return;
                }
                C40496a.m164887c().mo31222a(new C42073a()).execute();
            }
        }

        public C8830a(final Context val$context, final EMGroup val$imGroup) {
            this.f29755a = val$context;
            this.f29756b = val$imGroup;
        }

        /* renamed from: a */
        public Void m34552a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChatFooterFragment.this.f29717N = C8768q1.m33733O0(this.f29755a).m33821K0(this.f29756b, null);
            C24192k.m98527i(this.f29755a).m98533n("ChatFooterFragment", ChatFooterFragment.this.m34514Na(this.f29755a, this.f29756b)).observeForever(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34552a = m34552a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34552a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$b */
    public class C8831b implements InterfaceC40499d<Object> {
        public C8831b() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            ChatFooterFragment chatFooterFragment = ChatFooterFragment.this;
            boolean z11 = (chatFooterFragment.f29730a0 == null || chatFooterFragment.f29719P == null || !ChatFooterFragment.this.f29719P.isShowing()) ? false : true;
            C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "updateGroup onPostExecute = " + z11);
            if (z11) {
                ChatFooterFragment chatFooterFragment2 = ChatFooterFragment.this;
                chatFooterFragment2.afterTextChanged(chatFooterFragment2.f29730a0);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22908e("ChatFooterFragment", "updateGroup tr = ", tr2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$c */
    public class C8832c implements PopupWindow.OnDismissListener {
        public C8832c() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ChatFooterFragment.this.f29742n.setVisibility(0);
            ChatFooterFragment.this.m34508L9();
            if (ChatFooterFragment.this.f29708E != null) {
                ChatFooterFragment.this.f29708E.mo34571O8(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$d */
    public class C8833d implements ViewOnClickListenerC10196a.c {

        /* renamed from: a */
        public final /* synthetic */ String f29762a;

        /* renamed from: b */
        public final /* synthetic */ int f29763b;

        public C8833d(final String val$key, final int val$index) {
            this.f29762a = val$key;
            this.f29763b = val$index;
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10196a.c
        /* renamed from: a */
        public void mo34555a(ContactPersonInfo info, boolean add) {
            ChatFooterFragment.this.f29721R = true;
            String string = ChatFooterFragment.this.f29738j.getText().toString();
            C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "onClickItem.text " + string + " key " + this.f29762a);
            if (add) {
                if (!TextUtils.isEmpty(this.f29762a) && string.endsWith(this.f29762a)) {
                    int selectionStart = ChatFooterFragment.this.f29738j.getSelectionStart();
                    C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "onClickItem.text  index  " + this.f29763b + "  afterSelectionIndex " + selectionStart);
                    ChatFooterEditText chatFooterEditText = ChatFooterFragment.this.f29738j;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string.substring(0, this.f29763b));
                    sb2.append(string.substring(selectionStart));
                    chatFooterEditText.setText(sb2.toString());
                    ChatFooterFragment.this.f29738j.setSelection(this.f29763b);
                }
                ChatFooterFragment.this.m34517P4(info);
            } else {
                String str = "@" + info.getName() + "：";
                int iLastIndexOf = string.lastIndexOf(str);
                if (iLastIndexOf >= 0) {
                    ChatFooterFragment.this.f29738j.setText(string.substring(0, iLastIndexOf) + string.substring(iLastIndexOf + str.length()));
                    ChatFooterEditText chatFooterEditText2 = ChatFooterFragment.this.f29738j;
                    chatFooterEditText2.setSelection(chatFooterEditText2.getText().toString().length());
                }
            }
            ChatFooterFragment.this.f29721R = false;
            ChatFooterFragment.this.f29719P.m38952p(ChatFooterFragment.this.f29740l, ChatFooterFragment.this.f29720Q + ChatFooterFragment.this.f29710G.getMeasuredHeight());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$e */
    public class C8834e implements VoiceInputFragment.InterfaceC9849g {
        public C8834e() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: B */
        public void mo34557B() {
            ChatFooterFragment.this.f29712I = true;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: G0 */
        public void mo34559G0() {
            ChatFooterFragment.this.m34531ca();
            if (!ChatFooterFragment.this.f29712I || ChatFooterFragment.this.f29713J) {
                return;
            }
            EventBus.getDefault().post(new C33065c(true));
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: I */
        public void mo34560I(boolean show) {
            ChatFooterFragment.this.m34500Ea(!show);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S1 */
        public void mo34564S1(int recordMode, File recordFile, String result, long soundLength) {
            ChatFooterFragment.this.f29712I = false;
            ChatFooterFragment.this.f29713J = true;
            ChatFooterFragment.this.m34529aa();
            ChatFooterFragment.this.m34509La();
            if (ChatFooterFragment.this.f29708E != null) {
                ChatFooterFragment.this.f29708E.mo34572d2(recordMode, recordFile, result, soundLength);
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Y */
        public void mo34565Y() {
            ChatFooterFragment.this.f29712I = false;
            ChatFooterFragment.this.f29713J = false;
            ChatFooterFragment.this.m34529aa();
            ChatFooterFragment.this.m34509La();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: j1 */
        public void mo34566j1() {
            ChatFooterFragment.this.f29712I = false;
            ChatFooterFragment.this.m34529aa();
            ChatFooterFragment.this.m34509La();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Q1 */
        public void mo34561Q1(boolean remove) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: A */
        public void mo34556A() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: C */
        public void mo34558C() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S0 */
        public void mo34563S0() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: v */
        public void mo34567v() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: R1 */
        public void mo34562R1(Attachment attachment, String recognizeResult) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$f */
    public class C8835f implements Observer<C32518b<TDataList<ChatAppBean>>> {
        public C8835f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ChatAppBean>> response) {
            TDataList<ChatAppBean> tDataList;
            TList<ChatAppBean> data;
            List<ChatAppBean> list = ChatFooterFragment.this.f29724U;
            if (list != null) {
                list.clear();
            }
            if (response != null && (tDataList = response.f125855c) != null && (data = tDataList.getData()) != null) {
                List<ChatAppBean> list2 = data.getList();
                List<ChatAppBean> list3 = ChatFooterFragment.this.f29724U;
                if (list3 != null && list2 != null) {
                    list3.addAll(list2);
                }
            }
            ChatFooterFragment.this.m34551za();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$g */
    public class ViewOnClickListenerC8836g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f29767a;

        /* renamed from: b */
        public final /* synthetic */ Object f29768b;

        public ViewOnClickListenerC8836g(final int val$finalOperation, final Object val$o) {
            this.f29767a = val$finalOperation;
            this.f29768b = val$o;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatFooterFragment.this.f29708E != null) {
                ChatFooterFragment.this.f29708E.mo34570O6(this.f29767a, this.f29768b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$h */
    public class ViewOnTouchListenerC8837h implements View.OnTouchListener {
        public ViewOnTouchListenerC8837h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                ChatFooterFragment.this.m34534ia();
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$i */
    public class ViewOnKeyListenerC8838i implements View.OnKeyListener {
        public ViewOnKeyListenerC8838i() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if (keyCode != 67 || event.getAction() != 0) {
                return false;
            }
            EditText editText = (EditText) v11;
            if (editText.getSelectionStart() != 0 || editText.getSelectionEnd() != 0) {
                return ChatFooterFragment.this.m34513N9();
            }
            ChatFooterFragment.this.m34519Q9();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$j */
    public class RunnableC8839j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8839j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                CharSequence charSequenceM133248f = C32778a.m133243c(ChatFooterFragment.this.f29707D).m133248f();
                if (charSequenceM133248f != null && charSequenceM133248f.length() > 100000 && charSequenceM133248f.subSequence(0, 50).toString().contains("LExif")) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        C32778a.m133243c(ChatFooterFragment.this.f29707D).m133245b();
                    } else {
                        C32778a.m133243c(ChatFooterFragment.this.f29707D).m133252j("");
                    }
                }
            } catch (Exception e11) {
                C6335d.m22919d().mo22955z("ChatFooterFragment", e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$k */
    public class ViewOnClickListenerC8840k implements View.OnClickListener {
        public ViewOnClickListenerC8840k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatFooterFragment.this.f29708E != null) {
                ChatFooterFragment.this.f29708E.mo32477R1(((ChatMsgReply) v11.getTag()).getMessageId());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$l */
    public class C8841l implements InterfaceC40499d<ContactPersonInfo> {

        /* renamed from: a */
        public final /* synthetic */ String f29773a;

        /* renamed from: b */
        public final /* synthetic */ Editable f29774b;

        /* renamed from: c */
        public final /* synthetic */ int f29775c;

        /* renamed from: d */
        public final /* synthetic */ int f29776d;

        /* renamed from: e */
        public final /* synthetic */ CharSequence f29777e;

        public C8841l(final String val$name, final Editable val$text, final int val$start, final int val$end, final CharSequence val$content) {
            this.f29773a = val$name;
            this.f29774b = val$text;
            this.f29775c = val$start;
            this.f29776d = val$end;
            this.f29777e = val$content;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ContactPersonInfo contactPersonInfo) {
            if ("所有人".equals(this.f29773a) || "全体成员".equals(this.f29773a) || "all".equals(this.f29773a) || contactPersonInfo != null) {
                try {
                    CharSequence charSequenceSubSequence = this.f29774b.subSequence(this.f29775c, this.f29776d);
                    ChatFooterFragment.this.f29721R = true;
                    this.f29774b.delete(this.f29775c, this.f29777e.length() - 1);
                    if (this.f29774b.length() <= 0) {
                        ChatFooterFragment.this.m34530ba();
                    } else if (ChatFooterFragment.this.f29719P != null && ChatFooterFragment.this.f29719P.isShowing()) {
                        ChatFooterFragment.this.f29719P.m38947k(charSequenceSubSequence.toString().substring(1));
                        ChatFooterFragment.this.m34530ba();
                    }
                } catch (Exception e11) {
                    EMLog.m113211e("ChatFooterFragment", "subSequence error = " + e11.toString());
                    EMLog.m113212i("ChatFooterFragment", "subSequence text = " + ((Object) this.f29774b) + ",start = " + this.f29775c + ",end = " + this.f29776d);
                }
                ChatFooterFragment.this.f29721R = false;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$m */
    public class C8842m implements InterfaceC24110v {
        public C8842m() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            ChatFooterFragment.this.m34519Q9();
            ChatFooterFragment.this.f29738j.setText("");
            ChatFooterFragment.this.m34515O9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatFooterFragment$n */
    public interface InterfaceC8843n {
        /* renamed from: O6 */
        void mo34570O6(int operation, Object o11);

        /* renamed from: O8 */
        void mo34571O8(int status);

        /* renamed from: R1 */
        void mo32477R1(String msgId);

        /* renamed from: d2 */
        void mo34572d2(int recordMode, File recordFile, String result, long soundLength);

        /* renamed from: l2 */
        void mo34573l2();
    }

    /* renamed from: K */
    private void m34475K() {
        this.f29754z = true;
        this.f29745q.setBackgroundResource(C8207R.drawable.voice_rcd_btn_talk_pressed);
        this.f29745q.setText(C8207R.string.button_loosen_end);
        InterfaceC9915k3 interfaceC9915k3 = this.f29704A;
        if (interfaceC9915k3 != null) {
            interfaceC9915k3.mo29763K();
        }
    }

    /* renamed from: Ka */
    public void m34507Ka(Context context, EMGroup imGroup, boolean isMyGroup) {
        this.f29715L = true;
        m34505Ja(context, imGroup, isMyGroup);
    }

    /* renamed from: Na */
    public final synchronized List<String> m34514Na(Context context, EMGroup imGroup) {
        ArrayList arrayList;
        try {
            C35189c c35189cM139842N = C35189c.m139842N(context);
            ArrayList<String> arrayList2 = new ArrayList(imGroup.getAdminList());
            arrayList2.addAll(imGroup.getMembers());
            String owner = imGroup.getOwner();
            arrayList2.remove(owner);
            arrayList2.add(0, owner);
            this.f29718O.clear();
            arrayList = new ArrayList();
            for (String str : arrayList2) {
                ContactPersonInfo contactPersonInfoM139874Q = c35189cM139842N.m139874Q(str);
                if (!this.f29718O.contains(contactPersonInfoM139874Q)) {
                    Iterator<ContactPersonInfo> it = this.f29718O.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ContactPersonInfo next = it.next();
                            if (next == null || !TextUtils.equals(next.getUid(), str)) {
                            }
                        } else if (contactPersonInfoM139874Q != null) {
                            if (C8717g0.m33269d1(imGroup, str)) {
                                contactPersonInfoM139874Q.setMute(1);
                            } else {
                                contactPersonInfoM139874Q.setMute(0);
                            }
                            if (str.equals(imGroup.getOwner())) {
                                contactPersonInfoM139874Q.setManager(5);
                            } else if (C8717g0.m33261Z0(imGroup, str)) {
                                contactPersonInfoM139874Q.setManager(1);
                            } else if (contactPersonInfoM139874Q.isSmartService()) {
                                contactPersonInfoM139874Q.setManager(3);
                                this.f29718O.add(0, contactPersonInfoM139874Q);
                            } else {
                                contactPersonInfoM139874Q.setManager(0);
                            }
                            this.f29718O.add(contactPersonInfoM139874Q);
                        } else {
                            arrayList.add(str);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* renamed from: U9 */
    public void m34523U9() {
        this.f29754z = false;
        this.f29745q.setBackgroundResource(C8207R.drawable.voice_rcd_btn_talk_nor);
        this.f29745q.setText(C8207R.string.voice_input_hold_speaking);
    }

    /* renamed from: ka */
    public void m34536ka() {
        this.f29731b0 = true;
        m34538ma(null, null, this.f29748t);
    }

    /* renamed from: da */
    private void m34476da() {
        this.f29737i.setOnClickListener(this);
        this.f29738j.setOnClickListener(this);
        this.f29746r.setOnClickListener(this);
        this.f29747s.setOnClickListener(this);
        this.f29748t.setOnClickListener(this);
        this.f29749u.setOnClickListener(this);
        this.f29738j.addTextChangedListener(this);
        this.f29745q.setOnTouchListener(new ViewOnTouchListenerC8837h());
        this.f29738j.setOnKeyListener(new ViewOnKeyListenerC8838i());
        this.f29738j.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.chat.ui.h
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ChatFooterFragment.m34485p9(this.f33099a, view, motionEvent);
            }
        });
        this.f29744p.setOnClickListener(new ViewOnClickListenerC8840k());
    }

    /* renamed from: ga */
    private void m34478ga() {
        new C38876c(getActivity()).m158743q("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.chat.ui.j
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ChatFooterFragment.m34484o9(this.f33115a, (Boolean) obj);
            }
        });
    }

    /* renamed from: k9 */
    public static /* synthetic */ boolean m34480k9(ChatFooterFragment chatFooterFragment, Activity activity, boolean z11, int i11) {
        chatFooterFragment.f29720Q = i11;
        ViewOnClickListenerC10196a viewOnClickListenerC10196a = chatFooterFragment.f29719P;
        if (viewOnClickListenerC10196a == null || !viewOnClickListenerC10196a.isShowing()) {
            return false;
        }
        chatFooterFragment.f29719P.m38952p(chatFooterFragment.f29740l, chatFooterFragment.f29720Q + chatFooterFragment.f29710G.getMeasuredHeight());
        return false;
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m34481l9(ChatFooterFragment chatFooterFragment) {
        chatFooterFragment.f29743o.requestFocus();
        C10207e c10207e = new C10207e(chatFooterFragment.getContext());
        chatFooterFragment.f29726W = c10207e;
        c10207e.m38964b(chatFooterFragment.f29743o);
    }

    /* renamed from: Ba */
    public final void m34497Ba(List<ContactPersonInfo> list, String key, int index) {
        this.f29742n.setVisibility(8);
        m34508L9();
        InterfaceC8843n interfaceC8843n = this.f29708E;
        if (interfaceC8843n != null) {
            interfaceC8843n.mo34571O8(1);
        }
        if (this.f29719P == null) {
            ViewOnClickListenerC10196a viewOnClickListenerC10196a = new ViewOnClickListenerC10196a(getContext(), this.f29722S, this.f29717N);
            this.f29719P = viewOnClickListenerC10196a;
            viewOnClickListenerC10196a.setOnDismissListener(new C8832c());
        }
        this.f29719P.m38949m(new C8833d(key, index));
        this.f29719P.m38951o(list);
        if (!this.f29719P.isShowing()) {
            this.f29719P.m38948l();
            this.f29719P.showAsDropDown(this.f29740l, 0, 0, 80);
        }
        this.f29719P.m38952p(this.f29740l, this.f29720Q + this.f29710G.getMeasuredHeight());
    }

    /* renamed from: Ca */
    public void m34498Ca(boolean show) {
        this.f29727X = show;
        C6784m.m24779o(this.f29743o, show);
        C6784m.m24775k(this.f29743o, new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChatFooterFragment.m34483n9(this.f33107a, view);
            }
        });
    }

    /* renamed from: Ea */
    public void m34500Ea(boolean z11) {
        this.f29742n.setVisibility(z11 ? 0 : 8);
        m34508L9();
        this.f29710G.setVisibility(z11 ? 0 : 8);
        InterfaceC8843n interfaceC8843n = this.f29708E;
        if (interfaceC8843n != null) {
            interfaceC8843n.mo34571O8(!z11 ? 1 : 0);
        }
    }

    /* renamed from: Fa */
    public void m34501Fa() {
        C37443h.m153811b(this.f29738j);
    }

    /* renamed from: Ga */
    public void m34502Ga() {
        this.f29751w.setCurrentItem(0);
        this.f29750v.setVisibility(0);
    }

    /* renamed from: Ia */
    public final void m34504Ia() {
        if (C8768q1.m33737Y1(this.f29722S)) {
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.d
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return ChatFooterFragment.m34479j9(this.f33016a);
                }
            }).mo31205b(new C8831b());
        }
        ChatRoomFragment.InterfaceC8926m1 interfaceC8926m1 = this.f29705B;
        if (interfaceC8926m1 != null) {
            interfaceC8926m1.mo34944a();
        }
    }

    /* renamed from: Ja */
    public void m34505Ja(Context context, EMGroup imGroup, boolean isMyGroup) {
        this.f29722S = imGroup;
        this.f29716M = isMyGroup;
        C40496a.m164887c().mo31222a(new C8830a(context, imGroup)).execute();
    }

    /* renamed from: L9 */
    public final void m34508L9() {
        C6784m.m24779o(this.f29743o, this.f29727X && this.f29742n.getVisibility() == 0);
    }

    /* renamed from: La */
    public void m34509La() {
        m34511Ma(this.f29738j.getText().toString());
    }

    /* renamed from: M9 */
    public void m34510M9() {
        ViewOnClickListenerC10196a viewOnClickListenerC10196a;
        boolean z11 = (this.f29730a0 == null || (viewOnClickListenerC10196a = this.f29719P) == null || !viewOnClickListenerC10196a.isShowing()) ? false : true;
        C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "notifyATPop = " + z11);
        if (z11) {
            afterTextChanged(this.f29730a0);
        }
    }

    /* renamed from: Ma */
    public void m34511Ma(String inputValue) {
        if (this.f29731b0) {
            if (!C8683a.m32907b()) {
                m34538ma(null, null, this.f29748t);
                return;
            } else if (TextUtils.isEmpty(inputValue) || inputValue.trim().isEmpty()) {
                m34538ma(null, null, this.f29747s);
                return;
            } else {
                m34538ma(null, null, this.f29748t);
                return;
            }
        }
        if (TextUtils.isEmpty(inputValue) || inputValue.trim().isEmpty()) {
            int i11 = this.f29752x;
            if (i11 == 0) {
                m34538ma(this.f29737i, this.f29746r, this.f29747s);
                return;
            } else if (i11 == 1) {
                m34538ma(this.f29737i, this.f29749u, this.f29747s);
                return;
            } else {
                if (i11 == 2) {
                    m34538ma(this.f29737i, this.f29746r, this.f29749u);
                    return;
                }
                return;
            }
        }
        int i12 = this.f29752x;
        if (i12 == 0) {
            m34538ma(this.f29737i, this.f29746r, this.f29748t);
        } else if (i12 == 1) {
            m34538ma(this.f29737i, this.f29749u, this.f29748t);
        } else if (i12 == 2) {
            m34538ma(this.f29737i, this.f29746r, this.f29748t);
        }
    }

    /* renamed from: N3 */
    public void m34512N3(SmileUtils.C10002a smileData) {
        try {
            if ("[del]".equals(smileData.f33455a)) {
                this.f29738j.onKeyDown(67, new KeyEvent(0, 67));
                return;
            }
            int selectionStart = this.f29738j.getSelectionStart();
            Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(this.f29707D, smileData, 20);
            Editable editableText = this.f29738j.getEditableText();
            if (selectionStart >= 0 && selectionStart < editableText.length()) {
                editableText.insert(selectionStart, smiledTextByIconSize);
                return;
            }
            editableText.append((CharSequence) smiledTextByIconSize);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N9 */
    public final boolean m34513N9() {
        SparseIntArray sparseIntArrayM106687g;
        int iKeyAt;
        int i11;
        if (this.f29714K == null) {
            return false;
        }
        Editable editableText = this.f29738j.getEditableText();
        int selectionStart = this.f29738j.getSelectionStart();
        int selectionEnd = this.f29738j.getSelectionEnd();
        CharSequence charSequenceSubSequence = editableText.subSequence(0, selectionStart);
        if (selectionStart >= selectionEnd && charSequenceSubSequence.length() > 0) {
            int i12 = selectionStart - 1;
            if ((charSequenceSubSequence.charAt(i12) == "：".charAt(0) || charSequenceSubSequence.charAt(i12) == Constants.COLON_SEPARATOR.charAt(0)) && (sparseIntArrayM106687g = C26109o.m106687g(charSequenceSubSequence)) != null && sparseIntArrayM106687g.size() > 0 && (i11 = sparseIntArrayM106687g.get((iKeyAt = sparseIntArrayM106687g.keyAt(sparseIntArrayM106687g.size() - 1)))) == i12) {
                final String string = editableText.subSequence(iKeyAt + 1, i11).toString();
                C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.f
                    @Override // p985ud.InterfaceC40498c
                    public final Object doInBackground() {
                        return this.f33041a.f29714K.m33700d(string);
                    }
                }).mo31205b(new C8841l(string, editableText, iKeyAt, i11, charSequenceSubSequence));
            }
        }
        return false;
    }

    /* renamed from: O9 */
    public void m34515O9() {
        m34511Ma(this.f29738j.getText().toString());
    }

    /* renamed from: Oa */
    public void m34516Oa(ChatMsgReply chatMsgReply, boolean isGroupChat) {
        StringBuilder sb2 = new StringBuilder();
        if (isGroupChat) {
            sb2.append(chatMsgReply.getName());
            sb2.append(": ");
            sb2.append(chatMsgReply.getBody().getContent());
        } else {
            sb2.append(chatMsgReply.getBody().getContent());
        }
        this.f29744p.setText(sb2.toString());
        this.f29744p.setTag(chatMsgReply);
        this.f29744p.setVisibility(0);
        if (isGroupChat && !TextUtils.equals(chatMsgReply.getUid(), AccountManager.m97946E().m97969F().getUid())) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(chatMsgReply.getName());
            m34517P4(contactPersonInfo);
        }
        m34529aa();
        m34545ta(0);
        m34515O9();
        m34501Fa();
    }

    /* renamed from: P4 */
    public void m34517P4(ContactPersonInfo personInfo) {
        int selectionStart = this.f29738j.getSelectionStart();
        Editable editableText = this.f29738j.getEditableText();
        String str = "@" + personInfo.getName() + "：";
        if (selectionStart < 0 || selectionStart >= editableText.length()) {
            editableText.append((CharSequence) str);
        } else {
            editableText.insert(selectionStart, str);
        }
        if (this.f29753y != 0) {
            m34545ta(0);
        }
        m34501Fa();
    }

    /* renamed from: P9 */
    public void m34518P9() {
        this.f29738j.setText("");
        this.f29738j.setHint("");
        m34519Q9();
    }

    /* renamed from: Q9 */
    public final void m34519Q9() {
        this.f29744p.setText("");
        this.f29744p.setTag(null);
        this.f29744p.setVisibility(8);
    }

    /* renamed from: R9 */
    public void m34520R9() {
        if (this.f29712I) {
            return;
        }
        m34529aa();
        m34531ca();
        m34545ta(0);
        m34515O9();
        m34530ba();
    }

    /* renamed from: S9 */
    public void m34521S9(boolean disable) {
        if (disable) {
            this.f29748t.setBackgroundResource(C8207R.drawable.chat_send_btn_disable);
            m34525W9(false);
        } else {
            this.f29748t.setBackgroundResource(C8207R.drawable.chat_send_btn);
            m34525W9(true);
        }
    }

    /* renamed from: T9 */
    public final void m34522T9() {
        C10207e c10207e = this.f29726W;
        if (c10207e == null || !c10207e.isShowing()) {
            return;
        }
        this.f29726W.dismiss();
    }

    /* renamed from: W9 */
    public void m34525W9(boolean focus) {
        this.f29738j.setFocusable(focus);
        this.f29738j.setFocusableInTouchMode(focus);
    }

    /* renamed from: X9 */
    public void m34526X9() {
        if (this.f29722S == null) {
            return;
        }
        if (this.f29725V == null) {
            this.f29729Z = true;
        } else {
            C6335d.m22919d().m23008u().mo22935D("getChatApp");
            this.f29725V.m38352c(this.f29722S.getGroupId()).observe(getViewLifecycleOwner(), new C8835f());
        }
    }

    /* renamed from: Y9 */
    public String m34527Y9() {
        ChatFooterEditText chatFooterEditText = this.f29738j;
        return chatFooterEditText == null ? "" : chatFooterEditText.getText().toString();
    }

    /* renamed from: Z9 */
    public ChatMsgReply m34528Z9() {
        TextView textView = this.f29744p;
        if (textView == null) {
            return null;
        }
        Object tag = textView.getTag();
        if (tag instanceof ChatMsgReply) {
            return (ChatMsgReply) tag;
        }
        return null;
    }

    /* renamed from: aa */
    public void m34529aa() {
        this.f29747s.setImportantForAccessibility(1);
        ChatOperationFragment chatOperationFragment = this.f29751w;
        if (chatOperationFragment != null) {
            chatOperationFragment.setCurrentItem(0);
        }
        this.f29750v.setVisibility(8);
        this.f29752x = 0;
        ViewOnClickListenerC10196a viewOnClickListenerC10196a = this.f29719P;
        if (viewOnClickListenerC10196a == null || !viewOnClickListenerC10196a.isShowing()) {
            m34500Ea(true);
        }
    }

    /* renamed from: ba */
    public final void m34530ba() {
        ViewOnClickListenerC10196a viewOnClickListenerC10196a = this.f29719P;
        if (viewOnClickListenerC10196a != null && viewOnClickListenerC10196a.isShowing()) {
            this.f29719P.dismiss();
        }
        this.f29742n.setVisibility(0);
        m34508L9();
    }

    /* renamed from: ca */
    public void m34531ca() {
        C37443h.m153810a(this.f29738j);
    }

    /* renamed from: fa */
    public boolean m34532fa() {
        return this.f29754z;
    }

    /* renamed from: ha */
    public void m34533ha() {
        if (this.f29712I) {
            C23913a.m97492h0().m97520D0();
            this.f29712I = false;
        }
        m34529aa();
        m34509La();
    }

    /* renamed from: ja */
    public final List<ContactPersonInfo> m34535ja(String kw2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(kw2)) {
            C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "searchGroupMembers.if.");
            if (this.f29716M || C8717g0.m33261Z0(this.f29722S, AccountManager.m97946E().m97969F().getUid())) {
                ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                contactPersonInfo.setUid("-1");
                contactPersonInfo.setPuid("-1");
                contactPersonInfo.setName("全体成员");
                arrayList.add(contactPersonInfo);
            }
            arrayList.addAll(this.f29718O);
        } else {
            C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "searchGroupMembers.else.");
            for (int i11 = 0; i11 < this.f29718O.size(); i11++) {
                ContactPersonInfo contactPersonInfo2 = this.f29718O.get(i11);
                ContactPersonInfo contactPersonInfoM98786J = C24207u.m98746M(getContext()).m98786J(contactPersonInfo2.getUid());
                if (contactPersonInfoM98786J != null) {
                    contactPersonInfo2.setAlias(contactPersonInfoM98786J.getAlias());
                }
                if (contactPersonInfo2.isSearchResult(kw2)) {
                    arrayList.add(contactPersonInfo2);
                }
            }
        }
        C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "searchGroupMembers.." + arrayList.size());
        return arrayList;
    }

    /* renamed from: la */
    public final void m34537la(ViewGroup viewGroup, TextView btn) {
        if (btn == null) {
            return;
        }
        if (viewGroup.getChildCount() > 0) {
            if (viewGroup.getChildAt(0) == btn) {
                return;
            } else {
                viewGroup.removeAllViews();
            }
        }
        ViewGroup viewGroup2 = (ViewGroup) btn.getParent();
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        viewGroup.addView(btn);
    }

    /* renamed from: na */
    public void m34539na(ChatRoomFragment.InterfaceC8926m1 itemClickListener) {
        this.f29705B = itemClickListener;
    }

    /* renamed from: oa */
    public void m34540oa(InterfaceC8843n clickLisenter) {
        this.f29708E = clickLisenter;
    }

    /* renamed from: qa */
    public void m34542qa(String hint) {
        this.f29738j.setHint(hint);
    }

    /* renamed from: ra */
    public void m34543ra(C8754n2 groupUserManager) {
        this.f29714K = groupUserManager;
    }

    /* renamed from: sa */
    public void m34544sa(Observer<TData<File>> observer) {
        this.f29709F = observer;
    }

    /* renamed from: ta */
    public void m34545ta(int inputMessgeType) {
        this.f29753y = inputMessgeType;
        if (inputMessgeType == 0) {
            this.f29739k.setVisibility(0);
            this.f29745q.setVisibility(8);
            m34509La();
        } else if (inputMessgeType == 1) {
            m34531ca();
            m34538ma(this.f29749u, this.f29746r, this.f29747s);
            this.f29739k.setVisibility(8);
            this.f29745q.setVisibility(0);
        }
    }

    /* renamed from: ua */
    public void m34546ua(InterfaceC9915k3 itemClickListener) {
        this.f29704A = itemClickListener;
        m34547va();
    }

    /* renamed from: va */
    public final void m34547va() {
        ChatOperationFragment chatOperationFragment = this.f29751w;
        if (chatOperationFragment != null) {
            chatOperationFragment.m34617p9(this.f29704A);
        }
        ExpressionFragment expressionFragment = this.f29706C;
        if (expressionFragment != null) {
            expressionFragment.m37130j9(this.f29704A);
        }
    }

    /* renamed from: wa */
    public void m34548wa(List<ContactPersonInfo> data) {
        if (this.f29718O == null || data == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "setListAllPerson..data = " + data.size());
        this.f29718O.clear();
        this.f29718O.addAll(data);
    }

    /* renamed from: xa */
    public void m34549xa(boolean updatePerson) {
        this.f29715L = updatePerson;
    }

    /* renamed from: ya */
    public void m34550ya(List<C8623i> items) {
        this.f29723T.clear();
        if (items != null) {
            this.f29723T.addAll(0, items);
        }
        m34551za();
    }

    /* renamed from: za */
    public final void m34551za() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f29723T);
        arrayList.addAll(this.f29724U);
        m34496Aa(arrayList);
    }

    /* renamed from: ea */
    private void m34477ea(View view) {
        C6335d.m22919d().mo22935D("injectViews");
        this.f29734f = (ViewGroup) view.findViewById(C8207R.id.rootView);
        if (getContext() instanceof ChattingActivity) {
            this.f29734f.setBackgroundColor(Color.parseColor("#f4f4f6"));
        }
        this.f29733e = (ViewGroup) view.findViewById(C8207R.id.vg_btn1);
        this.f29735g = (ViewGroup) view.findViewById(C8207R.id.vg_btn2);
        this.f29736h = (ViewGroup) view.findViewById(C8207R.id.vg_btn3);
        TextView textView = (TextView) view.findViewById(C8207R.id.btn_voice);
        this.f29737i = textView;
        textView.setContentDescription("语音按钮");
        this.f29738j = (ChatFooterEditText) view.findViewById(C8207R.id.et_message);
        this.f29745q = (TextView) view.findViewById(C8207R.id.btn_voice_record);
        TextView textView2 = (TextView) view.findViewById(C8207R.id.btn_smilies);
        this.f29746r = textView2;
        textView2.setContentDescription("发送表情包");
        TextView textView3 = (TextView) view.findViewById(C8207R.id.btn_operation);
        this.f29747s = textView3;
        textView3.setContentDescription("发送其他更多消息");
        this.f29748t = (TextView) view.findViewById(C8207R.id.chatting_send_btn);
        TextView textView4 = (TextView) view.findViewById(C8207R.id.btn_keybord);
        this.f29749u = textView4;
        textView4.setContentDescription("键盘按钮");
        this.f29750v = view.findViewById(C8207R.id.fl_footer_panel);
        this.f29739k = (LinearLayout) view.findViewById(C8207R.id.ll_input);
        this.f29740l = view.findViewById(C8207R.id.top_divider);
        this.f29741m = view.findViewById(C8207R.id.bottom_divider);
        this.f29744p = (TextView) view.findViewById(C8207R.id.tv_msg_reply);
        this.f29710G = view.findViewById(C8207R.id.vg_input);
        this.f29733e.removeAllViews();
        this.f29742n = (LinearLayout) view.findViewById(C8207R.id.vg_course);
        this.f29743o = (LinearLayout) view.findViewById(C8207R.id.ll_feedback);
    }

    /* renamed from: j9 */
    public static /* synthetic */ Object m34479j9(ChatFooterFragment chatFooterFragment) {
        chatFooterFragment.getClass();
        C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "updateGroup doInBackground");
        try {
            EMGroup eMGroupM33303p0 = C8717g0.m33303p0(chatFooterFragment.f29722S.getGroupId(), true);
            if (eMGroupM33303p0 != null) {
                chatFooterFragment.m34505Ja(chatFooterFragment.getContext(), eMGroupM33303p0, eMGroupM33303p0.getOwner().equals(AccountManager.m97946E().m97969F().getUid()));
                chatFooterFragment.f29714K.m33703g(eMGroupM33303p0);
                return null;
            }
            return null;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e("ChatFooterFragment", "updateGroup e = ", e11);
            return null;
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m34483n9(ChatFooterFragment chatFooterFragment, View view) {
        chatFooterFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        LessonOnlineManager.m41729V3().m42018Y4(chatFooterFragment.getActivity(), false);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m34484o9(ChatFooterFragment chatFooterFragment, Boolean bool) {
        chatFooterFragment.getClass();
        if (bool.booleanValue()) {
            chatFooterFragment.m34530ba();
            chatFooterFragment.m34529aa();
            chatFooterFragment.m34545ta(1);
            return;
        }
        C6518a.m23605j(chatFooterFragment.getContext(), C25727R.string.public_permission_record_audio).m23623s();
    }

    /* renamed from: p9 */
    public static /* synthetic */ boolean m34485p9(ChatFooterFragment chatFooterFragment, View view, MotionEvent motionEvent) {
        chatFooterFragment.getClass();
        if (motionEvent.getAction() == 0) {
            C6335d.m22919d().mo22935D("et_message input ACTION_DOWN ");
            C10245a.m39087b().m39088a(new SelectTextEvent("dismissAllIns"));
            chatFooterFragment.f29738j.postDelayed(chatFooterFragment.new RunnableC8839j(), 50L);
            return false;
        }
        return false;
    }

    /* renamed from: Aa */
    public final void m34496Aa(List items) {
        int iM32543b;
        C6335d.m22919d().mo22935D("setupCourseButtonFinish");
        if (!isAdded()) {
            this.f29728Y = true;
            C6335d.m22919d().mo22952m("isAdded !!!");
            return;
        }
        if (items != null && !items.isEmpty()) {
            LinearLayout linearLayout = this.f29742n;
            if (linearLayout == null) {
                C6335d.m22919d().mo22954v("vgCourse == null");
                this.f29728Y = true;
                return;
            }
            linearLayout.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f29707D);
            for (Object obj : items) {
                View viewInflate = layoutInflaterFrom.inflate(C8207R.layout.item_course_chat_button, (ViewGroup) null);
                ImageView imageView = (ImageView) viewInflate.findViewById(C8207R.id.iv_icon);
                TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_label);
                if (obj instanceof C8623i) {
                    C8623i c8623i = (C8623i) obj;
                    imageView.setImageResource(c8623i.m32542a());
                    textView.setText(c8623i.m32543b());
                    iM32543b = c8623i.m32543b();
                } else {
                    if (obj instanceof ChatAppBean) {
                        ChatAppBean chatAppBean = (ChatAppBean) obj;
                        C26119y.m106940p(getContext(), chatAppBean.getAppIcon(), imageView);
                        textView.setText(chatAppBean.getAppName());
                    }
                    iM32543b = -1;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = (int) C6514d.m23592a(this.f29707D, 8.0f);
                layoutParams.leftMargin = (int) C6514d.m23592a(this.f29707D, 10.0f);
                layoutParams.bottomMargin = (int) C6514d.m23592a(this.f29707D, 8.0f);
                int iM23592a = (int) C6514d.m23592a(this.f29707D, 5.0f);
                viewInflate.setPadding((int) C6514d.m23592a(this.f29707D, 10.0f), iM23592a, (int) C6514d.m23592a(this.f29707D, 10.0f), iM23592a);
                viewInflate.setOnClickListener(new ViewOnClickListenerC8836g(iM32543b, obj));
                this.f29742n.addView(viewInflate, layoutParams);
            }
            this.f29741m.setVisibility(8);
        }
    }

    /* renamed from: Da */
    public void m34499Da() {
        if (C22775j0.m91364c(getContext(), LessonOnlineManager.f37126J2, 0) > 0) {
            return;
        }
        m34530ba();
        m34531ca();
        m34529aa();
        C22775j0.m91369h(getContext(), LessonOnlineManager.f37126J2, 1);
        new Handler().postDelayed(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.g
            @Override // java.lang.Runnable
            public final void run() {
                ChatFooterFragment.m34481l9(this.f33091a);
            }
        }, 200L);
    }

    /* renamed from: Ha */
    public void m34503Ha() {
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_footer_panel, this.f29711H).commitAllowingStateLoss();
        this.f29752x = 3;
    }

    /* renamed from: K9 */
    public void m34506K9(String text) {
        if (!TextUtils.isEmpty(text) && this.f29738j != null) {
            Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(this.f29707D, ((Object) this.f29738j.getText()) + text, 20);
            this.f29738j.setText(smiledTextByIconSize);
            this.f29738j.setSelection(smiledTextByIconSize.length());
        }
    }

    /* renamed from: V9 */
    public final boolean m34524V9(CharSequence text, CharSequence suffix) {
        if (text.length() < suffix.length()) {
            return false;
        }
        int length = text.length() - suffix.length();
        int length2 = suffix.length();
        int i11 = 0;
        while (true) {
            length2--;
            if (length2 >= 0) {
                int i12 = length + 1;
                int i13 = i11 + 1;
                if (text.charAt(length) != suffix.charAt(i11)) {
                    return false;
                }
                length = i12;
                i11 = i13;
            } else {
                return true;
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s11) {
        m34511Ma(s11.toString());
        if (this.f29715L && !this.f29721R) {
            C6335d.m22919d().mo22909i("ChatFooterFragment", "afterTextChanged--------------------------");
            int selectionStart = this.f29738j.getSelectionStart();
            int iLastIndexOf = s11.toString().substring(0, selectionStart).lastIndexOf("@");
            if (iLastIndexOf >= 0) {
                this.f29730a0 = s11;
                List<ContactPersonInfo> listM34535ja = m34535ja(s11.toString().substring(iLastIndexOf + 1, selectionStart));
                if (!listM34535ja.isEmpty()) {
                    m34497Ba(listM34535ja, s11.toString().substring(iLastIndexOf), iLastIndexOf);
                } else {
                    m34530ba();
                }
                m34504Ia();
                return;
            }
            m34530ba();
        }
    }

    /* renamed from: ia */
    public final void m34534ia() {
        if (VoiceCallManager.m32820i0()) {
            C6518a.m23605j(this.f29707D, C8207R.string.on_voice_call).m23623s();
            return;
        }
        if (!C10004a0.m38162a()) {
            C6518a.m23606k(this.f29707D, "麦克风正在使用中，请稍后再试").m23623s();
            return;
        }
        if (C16621d3.m64609c()) {
            C6518a.m23606k(this.f29707D, "正在直播请稍后再试").m23623s();
            return;
        }
        m34475K();
        InterfaceC8843n interfaceC8843n = this.f29708E;
        if (interfaceC8843n != null) {
            interfaceC8843n.mo34573l2();
        }
    }

    /* renamed from: ma */
    public final void m34538ma(TextView btn1, TextView btn2, TextView btn3) {
        if (C26119y.m106919e0(getContext())) {
            return;
        }
        m34537la(this.f29733e, btn1);
        m34537la(this.f29735g, btn2);
        m34537la(this.f29736h, btn3);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f29736h.getLayoutParams();
        if (btn3 == this.f29748t) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        } else {
            marginLayoutParams.leftMargin = (int) C6514d.m23592a(getContext(), 7.0f);
            marginLayoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 5.0f);
        }
        this.f29736h.setLayoutParams(marginLayoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m34476da();
        KeyEventDispatcher.Component component = this.f29707D;
        if (component instanceof InterfaceC9915k3) {
            this.f29704A = (InterfaceC9915k3) component;
        }
        this.f29706C = new ExpressionFragment();
        this.f29751w = new ChatOperationFragment();
        m34547va();
        this.f29738j.setImageInputObserver(this.f29709F);
        this.f29711H = new VoiceInputFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", 0);
        this.f29711H.setArguments(bundle);
        this.f29711H.m37936E9(this.f29732c0);
        m34511Ma(null);
        C8162a.m31304d(this.f29707D, new C8162a.d() { // from class: com.chaoxing.mobile.chat.ui.e
            @Override // com.chaoxing.library.helper.C8162a.d
            /* renamed from: Y0 */
            public final boolean mo31060Y0(Activity activity, boolean z11, int i11) {
                return ChatFooterFragment.m34480k9(this.f33028a, activity, z11, i11);
            }
        });
        this.f29725V = (ChattingViewModel) new ViewModelProvider(this).get(ChattingViewModel.class);
        if (this.f29729Z) {
            m34526X9();
        } else if (this.f29728Y) {
            m34551za();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f29707D = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        PageType pageType;
        ChatCourseInfo chatCourseInfo;
        boolean z11;
        NBSActionInstrumentation.onClickEventEnter(v11);
        m34522T9();
        if (v11 == this.f29746r) {
            m34530ba();
            m34531ca();
            m34545ta(0);
            getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_footer_panel, this.f29706C).commitAllowingStateLoss();
            EventBus.getDefault().post(new C32547e0());
            this.f29752x = 1;
            m34515O9();
            m34502Ga();
        } else {
            ChatMsgReply chatMsgReply = null;
            if (v11 == this.f29747s) {
                m34545ta(0);
                if (this.f29752x == 2) {
                    this.f29752x = 0;
                    m34529aa();
                    m34501Fa();
                } else {
                    this.f29747s.setImportantForAccessibility(2);
                    m34531ca();
                    if (this.f29751w != null) {
                        boolean zM33757l1 = C8768q1.m33757l1(this.f29722S);
                        boolean zM33775t1 = C8768q1.m33775t1(this.f29722S);
                        PageType pageType2 = PageType.DEFAULT;
                        InterfaceC9915k3 interfaceC9915k3 = this.f29704A;
                        if (interfaceC9915k3 != null && interfaceC9915k3.mo29751D4() != null) {
                            C9922m c9922mMo29751D4 = this.f29704A.mo29751D4();
                            PageType pageType3 = c9922mMo29751D4.f33158a;
                            chatCourseInfo = c9922mMo29751D4.f33159b;
                            pageType = pageType3;
                        } else {
                            pageType = pageType2;
                            chatCourseInfo = null;
                        }
                        ChatOperationFragment chatOperationFragment = this.f29751w;
                        if (this.f29722S != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        chatOperationFragment.m34618q9(pageType, z11, zM33757l1, chatCourseInfo, zM33775t1);
                    }
                    getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_footer_panel, this.f29751w).commitAllowingStateLoss();
                    this.f29752x = 2;
                    m34502Ga();
                }
                m34515O9();
                InterfaceC9915k3 interfaceC9915k32 = this.f29704A;
                if (interfaceC9915k32 != null) {
                    interfaceC9915k32.mo29754F1(-1);
                }
            } else if (v11 == this.f29737i) {
                m34478ga();
            } else if (v11 == this.f29749u) {
                m34529aa();
                m34545ta(0);
                m34515O9();
                m34501Fa();
            } else if (v11 == this.f29748t) {
                if (this.f29704A != null) {
                    Object tag = this.f29744p.getTag();
                    if (tag instanceof ChatMsgReply) {
                        chatMsgReply = (ChatMsgReply) tag;
                    }
                    this.f29704A.mo29781f6(this.f29738j.getText(), chatMsgReply, new C8842m());
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m34519Q9();
                this.f29738j.setText("");
                m34515O9();
            } else if (v11 == this.f29738j) {
                m34529aa();
                m34545ta(0);
                m34515O9();
                m34501Fa();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fra_chat_footer, (ViewGroup) null);
        m34477ea(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m34520R9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        m34530ba();
    }

    /* renamed from: pa */
    public void m34541pa(String text, ChatMsgReply chatMsgReply, boolean isGroupChat) {
        C6335d.m22919d().m23008u().mo22909i("ChatFooterFragment", "setCurMessage..." + text);
        if (!TextUtils.isEmpty(text)) {
            Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(this.f29707D, text, 20);
            this.f29738j.setText(smiledTextByIconSize);
            this.f29738j.setSelection(smiledTextByIconSize.length());
        }
        if (chatMsgReply != null) {
            StringBuilder sb2 = new StringBuilder();
            if (isGroupChat) {
                sb2.append(chatMsgReply.getName());
                sb2.append(": ");
                sb2.append(chatMsgReply.getBody().getContent());
            } else {
                sb2.append(chatMsgReply.getBody().getContent());
            }
            this.f29744p.setText(sb2.toString());
            this.f29744p.setTag(chatMsgReply);
            this.f29744p.setVisibility(0);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s11, int start, int before, int count) {
    }
}
