package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.MessageItem;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.util.C22796u;
import com.fanzhou.image.loader.C25836a;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.o3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9936o3 extends BaseAdapter {

    /* renamed from: d */
    public static C25836a f33202d = C25836a.m105597h();

    /* renamed from: e */
    public static final int f33203e = 0;

    /* renamed from: a */
    public Context f33204a;

    /* renamed from: b */
    public List<MessageItem> f33205b;

    /* renamed from: c */
    public a f33206c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.o3$a */
    public interface a {
        /* renamed from: a5 */
        void mo37416a5(MessageItem messageItem);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.o3$b */
    public class b {

        /* renamed from: a */
        public ViewGroup f33207a;

        /* renamed from: b */
        public View f33208b;

        /* renamed from: c */
        public GroupAvatar f33209c;

        /* renamed from: d */
        public TextView f33210d;

        /* renamed from: e */
        public TextView f33211e;

        /* renamed from: f */
        public TextView f33212f;

        /* renamed from: g */
        public TextView f33213g;

        /* renamed from: h */
        public TextView f33214h;

        /* renamed from: i */
        public View f33215i;

        /* renamed from: j */
        public LinearLayout f33216j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.o3$b$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageItem f33218a;

            public a(final MessageItem val$messageItem) {
                this.f33218a = val$messageItem;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C9936o3.this.f33206c != null) {
                    C9936o3.this.f33206c.mo37416a5(this.f33218a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public b(View convertView) {
            this.f33207a = (ViewGroup) C6783l.m24761k(convertView, C8207R.id.itemContainer);
            this.f33208b = C6783l.m24761k(convertView, C8207R.id.fl_imageView);
            this.f33209c = (GroupAvatar) C6783l.m24761k(convertView, C8207R.id.iv_icon);
            this.f33210d = (TextView) C6783l.m24761k(convertView, C8207R.id.tvName);
            this.f33211e = (TextView) C6783l.m24761k(convertView, C8207R.id.tvTime);
            this.f33212f = (TextView) C6783l.m24761k(convertView, C8207R.id.tvContent);
            this.f33213g = (TextView) C6783l.m24761k(convertView, C8207R.id.tvDelete);
            this.f33214h = (TextView) C6783l.m24761k(convertView, C8207R.id.tv_unread_count);
            this.f33215i = C6783l.m24761k(convertView, C8207R.id.vNoticeBody);
            this.f33216j = (LinearLayout) C6783l.m24761k(convertView, C8207R.id.vReward);
            if (C22002o.m87784a().m87790f(C9936o3.this.f33204a)) {
                this.f33209c.m57356f(1, 2);
            } else {
                this.f33209c.mo38551e(1);
            }
        }

        /* renamed from: a */
        public void m38032a(final MessageItem messageItem) {
            this.f33216j.setVisibility(8);
            this.f33215i.setVisibility(0);
            if (messageItem.getIsRead() == 0) {
                this.f33214h.setVisibility(0);
                this.f33214h.setText("1");
            } else {
                this.f33214h.setVisibility(8);
            }
            this.f33211e.setText(C10025l.m38270c(messageItem.getTime(), C9936o3.this.f33204a));
            C22796u.m91479f(this.f33210d, messageItem.getTitle());
            this.f33212f.setText(messageItem.getSubtitleStr());
            if (!TextUtils.isEmpty(messageItem.getLogo())) {
                this.f33209c.setImage(messageItem.getLogo());
            }
            this.f33213g.setOnClickListener(new a(messageItem));
            if (TextUtils.isEmpty(messageItem.getDeleteUrl())) {
                m38033b(false);
            } else {
                m38033b(true);
            }
        }

        /* renamed from: b */
        public void m38033b(boolean show) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33207a.getLayoutParams();
            if (show) {
                this.f33213g.setVisibility(0);
            } else {
                this.f33213g.setVisibility(8);
            }
            marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(this.f33207a.getContext(), show ? 81 : 0));
            this.f33207a.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public MessageItem getItem(int position) {
        return this.f33205b.get(position);
    }

    /* renamed from: d */
    public void m38030d(a deleteItemListener) {
        this.f33206c = deleteItemListener;
    }

    /* renamed from: e */
    public void m38031e(List<MessageItem> list) {
        this.f33205b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f33205b.size();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_species_message, (ViewGroup) null);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        bVar.m38032a(getItem(position));
        return convertView;
    }

    public C9936o3(Context context, List<MessageItem> list) {
        this.f33204a = context;
        this.f33205b = list;
    }
}
