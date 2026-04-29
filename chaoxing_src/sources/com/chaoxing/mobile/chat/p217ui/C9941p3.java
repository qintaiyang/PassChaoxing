package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.fanzhou.p295ui.AbstractC26085a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.p3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9941p3 extends AbstractC26085a<ConversationFolder> {

    /* renamed from: d */
    public int f33233d;

    /* renamed from: e */
    public String f33234e;

    /* renamed from: f */
    public Context f33235f;

    /* renamed from: g */
    public b f33236g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.p3$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationFolder f33237a;

        public a(final ConversationFolder val$folder) {
            this.f33237a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C9941p3.this.f33236g != null) {
                C9941p3.this.f33236g.mo37423K1(this.f33237a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.p3$b */
    public interface b {
        /* renamed from: K1 */
        void mo37423K1(ConversationFolder folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.p3$c */
    public class c {

        /* renamed from: a */
        public ImageView f33239a;

        /* renamed from: b */
        public TextView f33240b;

        /* renamed from: c */
        public Button f33241c;

        /* renamed from: d */
        public ImageView f33242d;

        public c() {
        }
    }

    /* renamed from: c */
    public int m38037c() {
        return this.f33233d;
    }

    /* renamed from: d */
    public void m38038d(String curFolderId) {
        this.f33234e = curFolderId;
    }

    /* renamed from: e */
    public void m38039e(b itemLisenter) {
        this.f33236g = itemLisenter;
    }

    /* renamed from: f */
    public final void m38040f(c viewHolder) {
        int i11 = viewHolder.f33242d.getVisibility() == 0 ? 17 : 0;
        viewHolder.f33240b.setPadding(0, 0, (int) C6514d.m23592a(this.f33235f, i11 + 3), 0);
        ((ViewGroup.MarginLayoutParams) viewHolder.f33242d.getLayoutParams()).leftMargin = (int) (-C6514d.m23592a(this.f33235f, i11));
    }

    /* renamed from: g */
    public void m38041g(int selectedItem) {
        this.f33233d = selectedItem;
    }

    @Override // com.fanzhou.p295ui.AbstractC26085a, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        c cVar;
        if (convertView == null) {
            convertView = this.f100183c.inflate(C8207R.layout.move_conversation_folder_item_layout, (ViewGroup) null);
            cVar = new c();
            cVar.f33239a = (ImageView) convertView.findViewById(C8207R.id.iv_icon);
            cVar.f33240b = (TextView) convertView.findViewById(C8207R.id.tvName);
            cVar.f33241c = (Button) convertView.findViewById(C8207R.id.btnNext);
            cVar.f33242d = (ImageView) convertView.findViewById(C8207R.id.ivSilence);
            cVar.f33241c.setVisibility(8);
            convertView.setTag(cVar);
        } else {
            cVar = (c) convertView.getTag();
        }
        if (position == 0) {
            cVar.f33239a.setVisibility(8);
        } else {
            cVar.f33239a.setVisibility(0);
        }
        ConversationFolder conversationFolder = (ConversationFolder) this.f100182b.get(position);
        cVar.f33240b.setText(conversationFolder.getName());
        if (m38036b(this.f33234e, conversationFolder.getId())) {
            cVar.f33240b.setTextColor(this.f33235f.getResources().getColor(C8207R.color.gray_999999));
        } else {
            cVar.f33240b.setTextColor(this.f33235f.getResources().getColor(C8207R.color.color_333333));
        }
        if (conversationFolder.getIgnored() == 1) {
            cVar.f33242d.setVisibility(0);
        } else {
            cVar.f33242d.setVisibility(8);
        }
        m38040f(cVar);
        cVar.f33241c.setOnClickListener(new a(conversationFolder));
        return convertView;
    }

    public C9941p3(Context context, List<ConversationFolder> dataList) {
        super(context, dataList);
        this.f33234e = null;
        this.f33235f = context;
    }

    /* renamed from: b */
    public final boolean m38036b(String str1, String str2) {
        if ((TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) || TextUtils.equals(str1, str2)) {
            return true;
        }
        return false;
    }
}
