package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import bf.C2961n;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MessageFileInfo;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.p217ui.C9911k;
import com.chaoxing.mobile.common.DataListLoaderFragment2;
import com.chaoxing.mobile.notify.bean.TDataListLastId;
import com.chaoxing.mobile.notify.bean.TListLastId;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ne.C37913i;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p514df.C32540b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatHistoryFileFragment extends DataListLoaderFragment2<MessageFileInfo> implements AdapterView.OnItemClickListener, C9911k.b, View.OnClickListener {

    /* renamed from: B */
    public static final int f29780B = 1;

    /* renamed from: A */
    public boolean f29781A = false;

    /* renamed from: x */
    public String f29782x;

    /* renamed from: y */
    public boolean f29783y;

    /* renamed from: z */
    public boolean f29784z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatHistoryFileFragment$a */
    public class DialogInterfaceOnClickListenerC8844a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MessageFileInfo f29785a;

        public DialogInterfaceOnClickListenerC8844a(final MessageFileInfo val$messageFileInfo) {
            this.f29785a = val$messageFileInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatHistoryFileFragment.this.m34599Z9(this.f29785a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatHistoryFileFragment$b */
    public class C8845b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ int f29787a;

        /* renamed from: b */
        public final /* synthetic */ MessageFileInfo f29788b;

        public C8845b(final int val$top, final MessageFileInfo val$messageFileInfo) {
            this.f29787a = val$top;
            this.f29788b = val$messageFileInfo;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(ChatHistoryFileFragment.this.getContext())) {
                return;
            }
            ChatHistoryFileFragment.this.f36720l.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                if (C26117w.m106867s(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(ChatHistoryFileFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                return;
            }
            if (this.f29787a == 1) {
                ChatHistoryFileFragment.this.f36716h.remove(this.f29788b);
                this.f29788b.setTopTime(System.currentTimeMillis());
                ChatHistoryFileFragment.this.f36716h.add(0, this.f29788b);
                C2961n.m4346m(ChatHistoryFileFragment.this.getContext()).m4364x(this.f29788b);
                ChatHistoryFileFragment.this.f36724p.notifyDataSetChanged();
            } else {
                ChatHistoryFileFragment.this.m41441z9();
            }
            if (ChatHistoryFileFragment.this.f27009e) {
                ChatHistoryFileFragment.this.getActivity().setResult(-1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatHistoryFileFragment$c */
    public class C8846c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ MessageFileInfo f29790a;

        public C8846c(final MessageFileInfo val$messageFileInfo) {
            this.f29790a = val$messageFileInfo;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) throws InterruptedException {
            if (C26119y.m106919e0(ChatHistoryFileFragment.this.getContext())) {
                return;
            }
            ChatHistoryFileFragment.this.f36720l.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                if (C26117w.m106867s(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(ChatHistoryFileFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                return;
            }
            ChatHistoryFileFragment.this.f36716h.remove(this.f29790a);
            C2961n.m4346m(ChatHistoryFileFragment.this.getContext()).m4362v(this.f29790a.getMsgId());
            ChatHistoryFileFragment.this.f36724p.notifyDataSetChanged();
            ChatHistoryFileFragment.this.f36719k.m107075z(true, null);
            if (ChatHistoryFileFragment.this.f27009e) {
                EventBus.getDefault().post(new C32540b(this.f29790a.getMsgId()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatHistoryFileFragment$d */
    public class C8847d extends C26058b {
        public C8847d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(ChatHistoryFileFragment.this.getContext())) {
                return;
            }
            ChatHistoryFileFragment.this.f36720l.setVisibility(8);
            if (obj == null) {
                return;
            }
            TData tData = (TData) obj;
            if (tData.getResult() != 1) {
                if (C26117w.m106867s(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(ChatHistoryFileFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                return;
            }
            ChatHistoryFileFragment.this.f36722n.setVisibility(0);
            ChatHistoryFileFragment.this.f36718j.f36801f.setVisibility(8);
            if (ChatHistoryFileFragment.this.f36725q != null) {
                ChatHistoryFileFragment.this.f36725q.setVisibility(8);
            }
            if (ChatHistoryFileFragment.this.f36716h != null && ChatHistoryFileFragment.this.f36716h.size() > 0) {
                ChatHistoryFileFragment.this.f36716h.clear();
                ChatHistoryFileFragment.this.f36719k.m107074y();
            }
            C2961n.m4346m(ChatHistoryFileFragment.this.getContext()).m4352i();
            ChatHistoryFileFragment.this.f36724p.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatHistoryFileFragment$e */
    public class DialogInterfaceOnClickListenerC8848e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8848e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatHistoryFileFragment.this.m34598Y9();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9911k.b
    /* renamed from: C8 */
    public void mo34596C8(MessageFileInfo messageFileInfo) {
        this.f36719k.m107220N();
        this.f36720l.setVisibility(0);
        int i11 = messageFileInfo.getTopTime() <= 0 ? 1 : 0;
        C8794v2.m34189q(this.f36727s).m34202w(this.f29782x, i11, new C8845b(i11, messageFileInfo), messageFileInfo.getMsgId());
    }

    /* renamed from: Y9 */
    public final void m34598Y9() {
        this.f36719k.m107220N();
        this.f36720l.setVisibility(0);
        C8794v2.m34189q(this.f36727s).m34195o(this.f29782x, new C8847d());
    }

    /* renamed from: Z9 */
    public final void m34599Z9(MessageFileInfo messageFileInfo) {
        this.f36719k.m107220N();
        this.f36720l.setVisibility(0);
        C8794v2.m34189q(this.f36727s).m34196p(this.f29782x, new C8846c(messageFileInfo), messageFileInfo.getMsgId());
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: o9 */
    public BaseAdapter mo34600o9() {
        C9911k c9911k = new C9911k(this.f36716h);
        c9911k.m37993b(this);
        return c9911k;
    }

    @Subscribe
    public void onDeleteHistoryFile(C32540b event) {
        if (this.f27009e) {
            return;
        }
        for (int i11 = 0; i11 < this.f36716h.size(); i11++) {
            if (C26117w.m106852d(event.m132438a(), ((MessageFileInfo) this.f36716h.get(i11)).getMsgId())) {
                this.f36716h.remove(i11);
                this.f29781A = true;
                return;
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: p9 */
    public Class<MessageFileInfo> mo34601p9() {
        return MessageFileInfo.class;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: r9 */
    public HashMap<String, String> mo34602r9() {
        if (C26117w.m106867s(this.f27011g)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("kw", this.f27011g);
        return map;
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: t9 */
    public String mo34603t9(String lastId, int pageSize) {
        return C21883s.m87243s2(this.f29782x, null, lastId, pageSize);
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: x9 */
    public void mo34604x9(List<MessageFileInfo> list) {
        if (this.f36716h.isEmpty()) {
            this.f36718j.f36801f.setVisibility(8);
            View view = this.f36725q;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f29783y) {
            this.f36718j.f36801f.setVisibility(0);
        } else {
            this.f36718j.f36801f.setVisibility(8);
        }
        long send_time = 0;
        for (int size = this.f36716h.size() - 1; size >= 0; size--) {
            send_time = ((MessageFileInfo) this.f36716h.get(size)).getSend_time();
            if (send_time > 0) {
                break;
            }
        }
        this.f36728t = send_time + "";
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9911k.b
    /* renamed from: y6 */
    public void mo34605y6(MessageFileInfo messageFileInfo) {
        new CustomerDialog(this.f36727s).m24883z(C8207R.string.history_file_delete_dialog).m24867L(C25727R.string.delete, new DialogInterfaceOnClickListenerC8844a(messageFileInfo)).m24862G(C8207R.string.cancel, null).show();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9911k.b
    /* renamed from: V6 */
    public void mo34597V6(String uid) {
        startActivity(C24702w.m101055b(getContext(), null, uid));
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        this.f29782x = arguments.getString("chatId");
        this.f29783y = arguments.getBoolean("isOwner", false);
        this.f29784z = arguments.getBoolean("isAdmin", false);
        super.onActivityCreated(savedInstanceState);
        m41434l9();
        this.f36725q.setOnClickListener(this);
        this.f36719k.setOnItemClickListener(this);
        if (this.f29783y || this.f29784z) {
            this.f36719k.m107217F(SwipeListView.f100641V0);
        }
        this.f36718j.f36798c.setText(C8207R.string.history_file);
        this.f36718j.f36801f.setText(C8207R.string.common_clear);
        this.f36718j.f36801f.setVisibility(8);
        this.f36718j.f36801f.setOnClickListener(this);
        if (arguments.getBoolean("isClassGroup")) {
            this.f36718j.f36798c.setText("课堂活动");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == -1) {
            m41441z9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f36725q) {
            Intent intent = new Intent(this.f36727s, (Class<?>) ChatHistoryFileSearchActivity.class);
            intent.putExtras(getArguments());
            startActivityForResult(intent, 1);
        } else if (v11 == this.f36718j.f36801f) {
            new CustomerDialog(this.f36727s).m24883z(C8207R.string.chat_history_file_clear_hint).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.common_clear, new DialogInterfaceOnClickListenerC8848e()).show();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBus.getDefault().unregister(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        MessageFileInfo messageFileInfo = (MessageFileInfo) parent.getItemAtPosition(position);
        if (messageFileInfo != null) {
            C37913i.m155997r(getContext(), messageFileInfo.getAttachment());
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f29781A) {
            BaseAdapter baseAdapter = this.f36724p;
            if (baseAdapter != null) {
                baseAdapter.notifyDataSetChanged();
            }
            this.f29781A = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.mobile.common.DataListLoaderFragment2
    /* renamed from: y9 */
    public void mo34606y9(Result result) throws InterruptedException {
        super.mo34606y9(result);
        List list = null;
        if (result.getStatus() != 1) {
            if (this.f36716h.isEmpty()) {
                List<MessageFileInfo> listM4363w = C2961n.m4346m(getActivity()).m4363w(this.f29782x, this.f27011g);
                if (listM4363w != null && !listM4363w.isEmpty()) {
                    TDataListLastId tDataListLastId = new TDataListLastId();
                    TListLastId tListLastId = new TListLastId();
                    tDataListLastId.setData(tListLastId);
                    tListLastId.setList(listM4363w);
                    tDataListLastId.setResult(1);
                    result.setStatus(1);
                    result.setData(tDataListLastId);
                    return;
                }
                return;
            }
            this.f36719k.setHasMoreData(false);
            this.f36719k.m107075z(true, null);
            return;
        }
        TListLastId data = ((TDataListLastId) result.getData()).getData();
        if (data != null) {
            list = data.getList();
        }
        if (list != null && !list.isEmpty() && C26117w.m106867s(this.f27011g)) {
            if (C26117w.m106867s(this.f36728t)) {
                C2961n.m4346m(getActivity()).m4353j(this.f29782x);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((MessageFileInfo) it.next()).setConversationId(this.f29782x);
            }
            C2961n.m4346m(getActivity()).m4365y(list);
        }
    }
}
