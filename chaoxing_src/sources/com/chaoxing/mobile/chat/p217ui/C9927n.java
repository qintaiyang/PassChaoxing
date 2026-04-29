package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.bean.MsgMarkInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.widget.ChatRecordItemView;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9927n extends BaseAdapter {

    /* renamed from: k */
    public static final String f33172k = "ChatRecordAdapter";

    /* renamed from: a */
    public List<C8559a> f33173a;

    /* renamed from: b */
    public String f33174b;

    /* renamed from: c */
    public InterfaceC8612c f33175c;

    /* renamed from: d */
    public boolean f33176d;

    /* renamed from: e */
    public Activity f33177e;

    /* renamed from: g */
    public MsgMarkInfo f33179g;

    /* renamed from: i */
    public long f33181i;

    /* renamed from: f */
    public Map<String, ContactPersonInfo> f33178f = new HashMap();

    /* renamed from: h */
    public boolean f33180h = false;

    /* renamed from: j */
    public ConcurrentHashMap<String, String> f33182j = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.n$a */
    public class a implements ChatRecordItemView.InterfaceC10072i0 {
        public a() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ChatRecordItemView.InterfaceC10072i0
        /* renamed from: a */
        public boolean mo38020a(String magId) {
            return C9927n.this.f33182j.get(magId) != null;
        }

        @Override // com.chaoxing.mobile.chat.widget.ChatRecordItemView.InterfaceC10072i0
        /* renamed from: b */
        public void mo38021b(String magId) {
            C9927n.this.f33182j.put(magId, magId);
            C9927n.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.n$b */
    public class b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f33184a;

        /* renamed from: b */
        public final /* synthetic */ ContactPersonInfo f33185b;

        public b(final EMMessage val$emMessage, final ContactPersonInfo val$contactPersonInfo) {
            this.f33184a = val$emMessage;
            this.f33185b = val$contactPersonInfo;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (!"course_user_id".equals(this.f33184a.getFrom())) {
                C9927n.this.f33175c.mo32475P4(this.f33185b);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public EMMessage getItem(int position) {
        return this.f33173a.get(position).f28056a;
    }

    /* renamed from: c */
    public void m38012c(InterfaceC8612c chatRecordCallback) {
        this.f33175c = chatRecordCallback;
    }

    /* renamed from: d */
    public void m38013d(boolean choiceModel) {
        this.f33176d = choiceModel;
    }

    /* renamed from: e */
    public void m38014e(boolean fromChatRoom) {
        this.f33180h = fromChatRoom;
    }

    /* renamed from: f */
    public void m38015f(MsgMarkInfo msgMarkInfo) {
        this.f33179g = msgMarkInfo;
    }

    /* renamed from: g */
    public void m38016g(String selfIcon) {
        this.f33174b = selfIcon;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<C8559a> list = this.f33173a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        m38018i("start", position);
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_chat_his, (ViewGroup) null);
        }
        ChatRecordItemView chatRecordItemView = (ChatRecordItemView) convertView;
        chatRecordItemView.setChatRecordCallback(this.f33175c);
        C8559a c8559a = this.f33173a.get(position);
        EMMessage eMMessage = c8559a.f28056a;
        chatRecordItemView.setChoiceModel(this.f33176d);
        chatRecordItemView.setMsgMarkInfo(this.f33179g);
        chatRecordItemView.setFromChatRoom(this.f33180h);
        chatRecordItemView.setOpenJieLongObserver(new a());
        if (chatRecordItemView.m38459f0(c8559a)) {
            m38018i("end", position);
            return convertView;
        }
        if (eMMessage.direct() == EMMessage.Direct.RECEIVE) {
            this.f33175c.mo32470B5(eMMessage.getMsgId());
            if (eMMessage.getMsgId().equals(this.f33175c.mo32486e3())) {
                this.f33175c.mo32478R4();
            }
            ContactPersonInfo contactPersonInfoM98629e = this.f33178f.get(eMMessage.getFrom());
            if (contactPersonInfoM98629e == null) {
                InterfaceC8612c interfaceC8612c = this.f33175c;
                contactPersonInfoM98629e = (interfaceC8612c == null || interfaceC8612c.mo32492o5() == null) ? C24201q.m98625c().m98629e(eMMessage.getFrom()) : this.f33175c.mo32492o5().m32635D0(eMMessage.getFrom());
                if (contactPersonInfoM98629e != null) {
                    this.f33178f.put(eMMessage.getFrom(), contactPersonInfoM98629e);
                }
            }
            if (contactPersonInfoM98629e != null) {
                if (eMMessage.getChatType() != EMMessage.ChatType.Chat) {
                    chatRecordItemView.setUserName(C8768q1.m33759m0(contactPersonInfoM98629e));
                }
                chatRecordItemView.setPicUrl(contactPersonInfoM98629e.getPic());
                if (!this.f33176d) {
                    chatRecordItemView.f33677o.setOnLongClickListener(new b(eMMessage, contactPersonInfoM98629e));
                }
            } else {
                chatRecordItemView.setPicUrl(null);
                if (eMMessage.getChatType() != EMMessage.ChatType.Chat) {
                    C6335d.m22919d().m23008u().mo22909i(f33172k, "user null = " + eMMessage.getFrom());
                    chatRecordItemView.setUserName(eMMessage.getFrom());
                }
            }
        } else {
            chatRecordItemView.setPicUrl(this.f33174b);
        }
        if (this.f33176d) {
            chatRecordItemView.f33677o.setLongClickable(false);
            chatRecordItemView.f33677o.setClickable(false);
        }
        m38018i("end", position);
        return convertView;
    }

    /* renamed from: h */
    public void m38017h(long time) {
        this.f33181i = time;
    }

    /* renamed from: j */
    public void m38019j(ContactPersonInfo personInfo) {
        if (personInfo == null || TextUtils.isEmpty(personInfo.getUid()) || !this.f33178f.containsKey(personInfo.getUid())) {
            return;
        }
        this.f33178f.put(personInfo.getUid(), personInfo);
    }

    public C9927n(Activity activity, List<C8559a> list_message) {
        this.f33173a = list_message;
        this.f33177e = activity;
    }

    /* renamed from: i */
    public final void m38018i(String tag, int position) {
        if (position == getCount() - 1) {
            C6335d.m22919d().m23008u().mo22909i(f33172k, position + " =" + tag + " getView..nowTime." + (System.currentTimeMillis() - this.f33181i));
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }
}
