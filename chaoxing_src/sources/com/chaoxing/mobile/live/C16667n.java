package com.chaoxing.mobile.live;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.chaoxing.mobile.C8207R;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16667n extends BaseAdapter {

    /* renamed from: a */
    public Context f59430a;

    /* renamed from: b */
    public List<LiveChatMessage> f59431b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.n$b */
    public class b {

        /* renamed from: a */
        public LiveChatItemView f59432a;

        public b() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<LiveChatMessage> list = this.f59431b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<LiveChatMessage> list = this.f59431b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f59430a).inflate(C8207R.layout.item_live_cxim, (ViewGroup) null);
            bVar = new b();
            bVar.f59432a = (LiveChatItemView) convertView.findViewById(C8207R.id.item_live_chat_view);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        LiveChatMessage liveChatMessage = (LiveChatMessage) getItem(position);
        bVar.f59432a.m63631n(liveChatMessage);
        bVar.f59432a.m63630m(liveChatMessage);
        return convertView;
    }

    public C16667n(Context context, List<LiveChatMessage> datas) {
        this.f59430a = context;
        this.f59431b = datas;
    }
}
