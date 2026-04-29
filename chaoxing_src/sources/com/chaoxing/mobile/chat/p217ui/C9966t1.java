package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9966t1 extends ConversationAdapter {

    /* renamed from: p */
    public ArrayList<ConversationInfo> f33326p;

    /* renamed from: q */
    public boolean f33327q;

    /* renamed from: r */
    public c f33328r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.t1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f33329a;

        public a(final ConversationInfo val$conversationInfo) {
            this.f33329a = val$conversationInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C9966t1.this.f30860c.mo35766A5(this.f33329a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.t1$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f33331a;

        public b(final ConversationInfo val$conversationInfo) {
            this.f33331a = val$conversationInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C9966t1.this.f33328r != null) {
                C9966t1.this.f33328r.m38094a(this.f33331a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.t1$c */
    public interface c {
        /* renamed from: a */
        void m38094a(ConversationInfo conversationInfo);
    }

    /* renamed from: r */
    public final boolean m38090r(ConversationInfo conversationInfo) {
        ArrayList<ConversationInfo> arrayList = this.f33326p;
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
    public void m38091s(boolean chooseMode) {
        this.f33327q = chooseMode;
    }

    /* renamed from: t */
    public void m38092t(ArrayList<ConversationInfo> listSelected) {
        this.f33326p = listSelected;
    }

    /* renamed from: u */
    public void m38093u(c mItemCheckBoxListener) {
        this.f33328r = mItemCheckBoxListener;
    }

    public C9966t1(Context context, List<ConversationInfo> list_conversation) {
        super(context, list_conversation);
        this.f33327q = true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws IOException {
        String str;
        ConversationInfo conversationInfo = (ConversationInfo) getItem(position);
        conversationInfo.setUnReadCount(0);
        View view = super.getView(position, convertView, parent);
        ConversationAdapter.C9214h c9214h = (ConversationAdapter.C9214h) view.getTag();
        if (conversationInfo.getTop() < 0) {
            c9214h.f30950x.setVisibility(8);
        } else {
            c9214h.f30950x.setVisibility(0);
        }
        c9214h.m35814s(0, false, false, false);
        if (this.f33327q) {
            c9214h.f30929c.setVisibility(0);
            c9214h.f30947u.setVisibility(0);
        } else {
            c9214h.f30929c.setVisibility(8);
            c9214h.f30947u.setVisibility(8);
        }
        c9214h.f30933g.setVisibility(8);
        c9214h.f30934h.setVisibility(8);
        CharSequence text = c9214h.f30932f.getText();
        if (conversationInfo.getType() == 2) {
            str = "（群聊）";
        } else if (conversationInfo.getType() == 11) {
            str = "（课程）";
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            if (text instanceof Appendable) {
                try {
                    ((Appendable) text).append(str);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } else {
                text = text.toString() + str;
            }
            c9214h.f30932f.setText(text);
        }
        if (m38090r(conversationInfo)) {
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
}
