package com.chaoxing.mobile.chat.p217ui;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.ConversationAvatar2;
import com.chaoxing.mobile.util.C22796u;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9937p extends BaseAdapter {

    /* renamed from: a */
    public List<ConversationInfo> f33220a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.p$a */
    public class a {

        /* renamed from: a */
        public View f33221a;

        /* renamed from: b */
        public ConversationAvatar2 f33222b;

        /* renamed from: c */
        public TextView f33223c;

        /* renamed from: d */
        public TextView f33224d;

        /* renamed from: e */
        public TextView f33225e;

        public a(View view) {
            this.f33221a = view;
            this.f33222b = (ConversationAvatar2) view.findViewById(C8207R.id.iv_icon);
            this.f33223c = (TextView) view.findViewById(C8207R.id.tvTime);
            this.f33224d = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f33225e = (TextView) view.findViewById(C8207R.id.tvContent);
            view.setTag(this);
        }

        /* renamed from: a */
        public void m38034a(ConversationInfo conversationInfo) {
            this.f33222b.setImage(conversationInfo.getPic());
            String strM38285r = C10025l.m38285r(conversationInfo.getLastMsgTime());
            if (TextUtils.isEmpty(strM38285r)) {
                this.f33223c.setVisibility(8);
            } else {
                this.f33223c.setText(strM38285r);
                this.f33223c.setVisibility(0);
            }
            this.f33224d.setText(conversationInfo.getTitle());
            C22796u.m91479f(this.f33225e, SmileUtils.getSmiledText(this.f33225e.getContext(), (CharSequence) conversationInfo.getContent(), true));
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ConversationInfo> list = this.f33220a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33220a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_chat_record_search_result, (ViewGroup) null);
            aVar = new a(convertView);
        } else {
            aVar = (a) convertView.getTag();
        }
        aVar.m38034a(this.f33220a.get(position));
        return convertView;
    }

    public C9937p(List<ConversationInfo> listResult) {
        this.f33220a = listResult;
    }
}
