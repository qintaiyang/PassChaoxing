package com.chaoxing.mobile.chat.p217ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.chat.bean.MessageFileInfo;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.group.ImageSrc;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import ne.C37905a;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.ui.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C9911k extends BaseAdapter {

    /* renamed from: a */
    public List<MessageFileInfo> f33125a;

    /* renamed from: b */
    public b f33126b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.k$a */
    public class a {

        /* renamed from: a */
        public View f33127a;

        /* renamed from: b */
        public View f33128b;

        /* renamed from: c */
        public CircleImageView f33129c;

        /* renamed from: d */
        public TextView f33130d;

        /* renamed from: e */
        public TextView f33131e;

        /* renamed from: f */
        public TextView f33132f;

        /* renamed from: g */
        public TextView f33133g;

        /* renamed from: h */
        public TextView f33134h;

        /* renamed from: i */
        public TextView f33135i;

        /* renamed from: j */
        public TextView f33136j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.k$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC42074a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageFileInfo f33138a;

            public ViewOnClickListenerC42074a(final MessageFileInfo val$messageFileInfo) {
                this.f33138a = val$messageFileInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C9911k.this.f33126b != null) {
                    C9911k.this.f33126b.mo34605y6(this.f33138a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.k$a$b */
        public class b implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageFileInfo f33140a;

            public b(final MessageFileInfo val$messageFileInfo) {
                this.f33140a = val$messageFileInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C9911k.this.f33126b != null) {
                    C9911k.this.f33126b.mo34596C8(this.f33140a);
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.k$a$c */
        public class c implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ MessageFileInfo f33142a;

            public c(final MessageFileInfo val$messageFileInfo) {
                this.f33142a = val$messageFileInfo;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C9911k.this.f33126b != null) {
                    C9911k.this.f33126b.mo34597V6(this.f33142a.getTuid());
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public a(View view) {
            this.f33127a = view;
            this.f33128b = view.findViewById(C8207R.id.itemContainer);
            this.f33129c = (CircleImageView) view.findViewById(C8207R.id.ivLogo);
            this.f33130d = (TextView) view.findViewById(C8207R.id.tvTitle);
            this.f33131e = (TextView) view.findViewById(C8207R.id.tvFileSize);
            this.f33132f = (TextView) view.findViewById(C8207R.id.tvFromUser);
            this.f33133g = (TextView) view.findViewById(C8207R.id.tvTime);
            this.f33134h = (TextView) view.findViewById(C8207R.id.tvTopTag);
            this.f33135i = (TextView) view.findViewById(C8207R.id.tvDelete);
            this.f33136j = (TextView) view.findViewById(C8207R.id.tvTop);
        }

        /* renamed from: a */
        public void m37994a(MessageFileInfo messageFileInfo) {
            this.f33130d.setText(messageFileInfo.getTitle());
            m37996c(messageFileInfo);
            m37995b(messageFileInfo);
            m37999f(messageFileInfo);
            if (messageFileInfo.getTopTime() > 0) {
                this.f33134h.setVisibility(0);
            } else {
                this.f33134h.setVisibility(8);
            }
            this.f33132f.setText(" " + messageFileInfo.getName());
            m37998e(messageFileInfo);
            m37997d(messageFileInfo);
        }

        /* renamed from: c */
        public final void m37996c(MessageFileInfo messageFileInfo) {
            ImageSrc imageSrcM155909c = C37905a.m155909c(this.f33127a.getContext(), messageFileInfo.getAttachment());
            if (imageSrcM155909c == null) {
                this.f33129c.setImageResource(C25727R.drawable.ic_resource_default);
                return;
            }
            if (!TextUtils.isEmpty(imageSrcM155909c.getUrl())) {
                C26119y.m106942q(this.f33127a.getContext(), imageSrcM155909c.getUrl(), this.f33129c, C25727R.drawable.ic_resource_default);
                return;
            }
            if (imageSrcM155909c.getResouceId() != 0) {
                this.f33129c.setImageResource(imageSrcM155909c.getResouceId());
            } else if (imageSrcM155909c.getImage() != null) {
                this.f33129c.setImageBitmap(imageSrcM155909c.getImage());
            } else {
                this.f33129c.setImageResource(C25727R.drawable.ic_resource_default);
            }
        }

        /* renamed from: d */
        public final void m37997d(MessageFileInfo messageFileInfo) {
            this.f33135i.setOnClickListener(new ViewOnClickListenerC42074a(messageFileInfo));
            this.f33136j.setOnClickListener(new b(messageFileInfo));
            this.f33132f.setOnClickListener(new c(messageFileInfo));
        }

        /* renamed from: e */
        public final void m37998e(MessageFileInfo messageFileInfo) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f33128b.getLayoutParams();
            Context context = this.f33128b.getContext();
            if (messageFileInfo.getTopTime() == 0) {
                this.f33136j.getLayoutParams().width = (int) C6514d.m23592a(context, 56.0f);
                this.f33136j.setText(C8207R.string.common_stick);
            } else {
                this.f33136j.getLayoutParams().width = (int) C6514d.m23592a(context, 86.0f);
                this.f33136j.setText(C8207R.string.common_cancel_stick);
                marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(this.f33128b.getContext(), InterfaceC32369r.f125250w0)) - 1.0f);
                this.f33128b.setLayoutParams(marginLayoutParams);
            }
        }

        /* renamed from: b */
        public final void m37995b(MessageFileInfo messageFileInfo) {
            AttCloudDiskFile att_clouddisk = messageFileInfo.getAttachment().getAtt_clouddisk();
            if (att_clouddisk == null) {
                this.f33131e.setVisibility(8);
                return;
            }
            String fileSize = att_clouddisk.getFileSize();
            this.f33131e.setVisibility(0);
            this.f33131e.setText(fileSize);
        }

        /* renamed from: f */
        public final void m37999f(MessageFileInfo messageFileInfo) {
            String strM38274g = C10025l.m38274g(messageFileInfo.getSend_time(), this.f33127a.getContext());
            if (!TextUtils.isEmpty(strM38274g)) {
                this.f33133g.setVisibility(0);
                this.f33133g.setText(strM38274g);
            } else {
                this.f33133g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.k$b */
    public interface b {
        /* renamed from: C8 */
        void mo34596C8(MessageFileInfo messageFileInfo);

        /* renamed from: V6 */
        void mo34597V6(String uid);

        /* renamed from: y6 */
        void mo34605y6(MessageFileInfo messageFileInfo);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: b */
    public void m37993b(b onBtnClickLisenter) {
        this.f33126b = onBtnClickLisenter;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<MessageFileInfo> list = this.f33125a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.f33125a.get(position);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        a aVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.item_chat_history_file, (ViewGroup) null);
            aVar = new a(convertView);
            convertView.setTag(aVar);
        } else {
            aVar = (a) convertView.getTag();
        }
        aVar.m37994a(this.f33125a.get(position));
        return convertView;
    }

    public C9911k(List<MessageFileInfo> list) {
        this.f33125a = list;
    }
}
