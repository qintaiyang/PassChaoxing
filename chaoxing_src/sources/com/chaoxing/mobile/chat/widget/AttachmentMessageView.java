package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.mobile.attachment.view.AttachmentViewNote;
import com.chaoxing.mobile.attachment.view.AttachmentViewRedPacket;
import com.chaoxing.mobile.attachment.view.AttachmentViewUnsupportedType;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.HashMap;
import ne.C37915k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentMessageView extends RelativeLayout {

    /* renamed from: a */
    public AttachmentView f33612a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.AttachmentMessageView$a */
    public class C10050a implements Observer<C32518b<TData<HashMap<String, Integer>>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f33613a;

        public C10050a(final boolean val$isCreator) {
            this.f33613a = val$isCreator;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<HashMap<String, Integer>>> apiResponse) {
            if (apiResponse.m132376g()) {
                TData<HashMap<String, Integer>> tData = apiResponse.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    AttachmentMessageView.this.m38389g(false, this.f33613a);
                    return;
                }
                HashMap<String, Integer> data = tData.getData();
                if (data == null || !data.containsValue(1)) {
                    AttachmentMessageView.this.m38389g(false, this.f33613a);
                    return;
                } else {
                    AttachmentMessageView.this.m38389g(true, this.f33613a);
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                AttachmentMessageView.this.m38389g(false, this.f33613a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.AttachmentMessageView$b */
    public class ViewOnLongClickListenerC10051b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ View.OnLongClickListener f33615a;

        public ViewOnLongClickListenerC10051b(final View.OnLongClickListener val$l) {
            this.f33615a = val$l;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            this.f33615a.onLongClick(AttachmentMessageView.this.f33612a);
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    public AttachmentMessageView(Context context) {
        super(context);
        m38386d();
    }

    /* renamed from: c */
    public final void m38385c(EMMessage emMessage, Attachment attachment) {
        AttNote att_note;
        String puid;
        if (emMessage == null || attachment == null || emMessage.getChatType() != EMMessage.ChatType.Chat || attachment.getAttachmentType() != 2 || (att_note = attachment.getAtt_note()) == null) {
            return;
        }
        boolean zM106852d = C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), att_note.getCreatorId());
        if (zM106852d) {
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(getContext()).m139874Q(emMessage.direct() == EMMessage.Direct.RECEIVE ? emMessage.getFrom() : emMessage.getTo());
            puid = contactPersonInfoM139874Q != null ? contactPersonInfoM139874Q.getPuid() : null;
        } else {
            puid = AccountManager.m97946E().m97969F().getPuid();
        }
        if (C26117w.m106867s(puid)) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        if (attachment.getAtt_note() != null && (C26117w.m106852d(attachment.getAtt_note().getCreatorId(), AccountManager.m97946E().m97969F().getUid()) || C26117w.m106852d(attachment.getAtt_note().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()))) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("cid", attachment.getAtt_note().getCid());
                jSONObject.put("resourceType", 0);
                jSONArray.put(jSONObject);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        String string = jSONArray.toString();
        if (C26117w.m106867s(string)) {
            return;
        }
        C18593k.m73107d((LifecycleOwner) getContext(), puid, string, new C10050a(zM106852d));
    }

    /* renamed from: g */
    public final void m38389g(boolean editable, boolean isCreator) {
        AttachmentView attachmentView = this.f33612a;
        if (attachmentView instanceof AttachmentViewNote) {
            ((AttachmentViewNote) attachmentView).m31972j(editable, isCreator);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        AttachmentView attachmentView = this.f33612a;
        if (attachmentView != null) {
            attachmentView.setClickable(clickable);
        }
        super.setClickable(clickable);
    }

    @Override // android.view.View
    public void setLongClickable(boolean longClickable) {
        AttachmentView attachmentView = this.f33612a;
        if (attachmentView != null) {
            attachmentView.setLongClickable(longClickable);
        }
        super.setLongClickable(longClickable);
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l11) {
        AttachmentView attachmentView = this.f33612a;
        if (attachmentView != null) {
            attachmentView.setOnClickListener(l11);
        }
        super.setOnClickListener(l11);
    }

    public AttachmentMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m38386d();
    }

    /* renamed from: e */
    public final void m38387e(Attachment attachment) {
        AttachmentView attachmentViewM156012a = C37915k.m156012a(getContext(), attachment);
        this.f33612a = attachmentViewM156012a;
        if (attachmentViewM156012a.getChildCount() > 0) {
            this.f33612a.getChildAt(0).setBackgroundColor(0);
        }
        this.f33612a.setStyle(1);
        this.f33612a.setAttachment(attachment);
        this.f33612a.mo31886h();
    }

    /* renamed from: f */
    public void m38388f(Attachment attachment, EMMessage emMessage) {
        C6514d.m23592a(getContext(), 5.0f);
        this.f33612a = null;
        removeAllViews();
        if (attachment == null) {
            this.f33612a = new AttachmentViewUnsupportedType(getContext());
            return;
        }
        C10006b0.b bVarM38169e = C10006b0.m38164f().m38169e(attachment);
        if (bVarM38169e != null) {
            View viewM38179h = bVarM38169e.m38179h();
            if (viewM38179h != null && viewM38179h.getParent() == null) {
                AttachmentView attachmentView = (AttachmentView) viewM38179h;
                this.f33612a = attachmentView;
                if (attachmentView instanceof AttachmentViewRedPacket) {
                    ((AttachmentViewRedPacket) attachmentView).m31986m();
                }
            } else {
                m38387e(attachment);
                bVarM38169e.m38181j(this.f33612a);
            }
        } else {
            m38387e(attachment);
        }
        this.f33612a.setBackgroundColor(0);
        this.f33612a.setAttBackground(null);
        addView(this.f33612a, new RelativeLayout.LayoutParams(-1, -1));
        View childAt = this.f33612a.getChildAt(0);
        if (bVarM38169e != null) {
            if (bVarM38169e.m38178g() == null) {
                bVarM38169e.m38180i(new int[]{childAt.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), childAt.getPaddingBottom()});
            }
            bVarM38169e.m38178g();
        } else {
            childAt.getPaddingLeft();
            childAt.getPaddingTop();
            childAt.getPaddingRight();
            childAt.getPaddingBottom();
        }
        if (emMessage.direct() == EMMessage.Direct.RECEIVE) {
            setBackgroundResource(C8207R.drawable.chat_im_attchment_from_bg_normal);
            setPadding(20, 5, 5, 5);
        } else {
            setBackgroundResource(C8207R.drawable.chat_im_attachment_to_bg_normal);
            setPadding(5, 5, 20, 5);
        }
        m38385c(emMessage, attachment);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int width = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 124.0f));
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (getResources().getConfiguration().orientation == 1) {
            layoutParams.width = width;
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(final View.OnLongClickListener l11) {
        super.setOnLongClickListener(l11);
        if (l11 == null) {
            this.f33612a.setOnLongClickListener(null);
        } else {
            this.f33612a.setOnLongClickListener(new ViewOnLongClickListenerC10051b(l11));
        }
    }

    /* renamed from: d */
    public final void m38386d() {
    }
}
