package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.e4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9880e4 extends ConversationAdapter {

    /* renamed from: p */
    public ArrayList<ConversationInfo> f33034p;

    /* renamed from: q */
    public boolean f33035q;

    /* renamed from: r */
    public c f33036r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.e4$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f33037a;

        public a(final ConversationInfo val$conversationInfo) {
            this.f33037a = val$conversationInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C9880e4.this.f30860c.mo35766A5(this.f33037a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.e4$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f33039a;

        public b(final ConversationInfo val$conversationInfo) {
            this.f33039a = val$conversationInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C9880e4.this.f33036r != null) {
                C9880e4.this.f33036r.m37969a(this.f33039a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.e4$c */
    public interface c {
        /* renamed from: a */
        void m37969a(ConversationInfo conversationInfo);
    }

    /* renamed from: r */
    private boolean m37965r(ConversationInfo conversationInfo) {
        ArrayList<ConversationInfo> arrayList = this.f33034p;
        if (arrayList == null) {
            return false;
        }
        Iterator<ConversationInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            if (conversationInfo.getId().equals(it.next().getId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public void m37966s(boolean chooseMode) {
        this.f33035q = chooseMode;
    }

    /* renamed from: t */
    public void m37967t(ArrayList<ConversationInfo> listSelected) {
        this.f33034p = listSelected;
    }

    /* renamed from: u */
    public void m37968u(c mItemCheckBoxListener) {
        this.f33036r = mItemCheckBoxListener;
    }

    public C9880e4(Context context, List<ConversationInfo> list_conversation) {
        super(context, list_conversation);
        this.f33035q = true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws IOException {
        String string;
        ConversationInfo conversationInfo = (ConversationInfo) getItem(position);
        conversationInfo.setUnReadCount(0);
        View view = super.getView(position, convertView, parent);
        ConversationAdapter.C9214h c9214h = (ConversationAdapter.C9214h) view.getTag();
        c9214h.m35814s(0, false, false, false);
        if (this.f33035q && conversationInfo.getType() != 21) {
            c9214h.f30929c.setVisibility(0);
            c9214h.f30947u.setVisibility(0);
        } else {
            c9214h.f30929c.setVisibility(8);
            c9214h.f30947u.setVisibility(8);
        }
        c9214h.f30933g.setVisibility(8);
        CharSequence text = c9214h.f30932f.getText();
        if (conversationInfo.getType() == 2) {
            c9214h.f30934h.setVisibility(8);
            string = this.f30858a.getString(C8207R.string.message_chat_tag);
        } else if (conversationInfo.getType() == 11) {
            String string2 = this.f30858a.getString(C8207R.string.message_course_tag);
            if (!TextUtils.isEmpty(conversationInfo.getContent())) {
                c9214h.f30934h.setVisibility(0);
                c9214h.f30934h.setText(conversationInfo.getContent());
            } else {
                c9214h.f30934h.setVisibility(8);
            }
            string = string2;
        } else {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            if (text instanceof Appendable) {
                try {
                    ((Appendable) text).append(string);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } else {
                text = text.toString() + string;
            }
            c9214h.f30932f.setText(text);
        }
        if (m37965r(conversationInfo)) {
            c9214h.f30929c.setChecked(true);
        } else {
            c9214h.f30929c.setChecked(false);
        }
        if (this.f30860c != null) {
            c9214h.f30947u.setOnClickListener(new a(conversationInfo));
        }
        c9214h.f30929c.setOnClickListener(new b(conversationInfo));
        return view;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter
    /* renamed from: h */
    public boolean mo35755h(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 1 || conversationInfo.getType() == 17 || conversationInfo.getType() == 16 || conversationInfo.getType() == 27 || conversationInfo.getType() == 28 || conversationInfo.getType() == 29 || conversationInfo.getType() == 8) {
            return true;
        }
        return false;
    }
}
