package p692jr;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.bean.Attachment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kr.C37255b;
import mr.C37805b;
import nr.C37999d;
import nr.C38001f;
import nr.C38003h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jr.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35184c extends BaseAdapter {

    /* renamed from: a */
    public Context f132826a;

    /* renamed from: b */
    public List<RemindBean> f132827b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.c$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132828a;

        public a(int i11) {
            this.f132828a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155476b(C35184c.this.f132826a, ((RemindBean) C35184c.this.f132827b.get(this.f132828a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.c$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132830a;

        public b(int i11) {
            this.f132830a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155476b(C35184c.this.f132826a, ((RemindBean) C35184c.this.f132827b.get(this.f132830a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.c$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132832a;

        public c(int i11) {
            this.f132832a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155476b(C35184c.this.f132826a, ((RemindBean) C35184c.this.f132827b.get(this.f132832a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.c$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132834a;

        public d(int i11) {
            this.f132834a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155477c(C35184c.this.f132826a, ((RemindBean) C35184c.this.f132827b.get(this.f132834a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jr.c$e */
    public class e {

        /* renamed from: a */
        public LinearLayout f132836a;

        /* renamed from: b */
        public TextView f132837b;

        /* renamed from: c */
        public TextView f132838c;

        /* renamed from: d */
        public TextView f132839d;

        /* renamed from: e */
        public ImageView f132840e;

        /* renamed from: f */
        public TextView f132841f;

        /* renamed from: g */
        public LinearLayout f132842g;

        /* renamed from: h */
        public LinearLayout f132843h;

        public e() {
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        e eVar;
        View viewInflate;
        ViewGroup viewGroup2 = null;
        if (view == null) {
            viewInflate = View.inflate(this.f132826a, C23932R.layout.item_search_list, null);
            eVar = new e();
            eVar.f132836a = (LinearLayout) viewInflate.findViewById(C23932R.id.item_box_header);
            eVar.f132837b = (TextView) viewInflate.findViewById(C23932R.id.item_box_date);
            eVar.f132841f = (TextView) viewInflate.findViewById(C23932R.id.item_box_red_icon);
            eVar.f132840e = (ImageView) viewInflate.findViewById(C23932R.id.item_box_clock_icon);
            eVar.f132838c = (TextView) viewInflate.findViewById(C23932R.id.item_box_time);
            eVar.f132839d = (TextView) viewInflate.findViewById(C23932R.id.item_remind_content);
            eVar.f132842g = (LinearLayout) viewInflate.findViewById(C23932R.id.item_box_img_container);
            eVar.f132843h = (LinearLayout) viewInflate.findViewById(C23932R.id.item_box_att_container);
            viewInflate.setTag(eVar);
        } else {
            eVar = (e) view.getTag();
            viewInflate = view;
        }
        if (this.f132827b.get(i11).getNeedNoti() == 0) {
            eVar.f132838c.setBackgroundResource(0);
            eVar.f132838c.setTextColor(this.f132826a.getResources().getColor(C23932R.color.timeGrey));
            eVar.f132840e.setVisibility(8);
        } else {
            eVar.f132838c.setBackgroundResource(this.f132827b.get(i11).getHappenTime().longValue() < System.currentTimeMillis() ? C23932R.drawable.shape_item_time_past_bg : C23932R.drawable.shape_item_time_unhappen_bg);
            eVar.f132840e.setImageResource(this.f132827b.get(i11).getHappenTime().longValue() < System.currentTimeMillis() ? C23932R.mipmap.reminder_icon_clock_grey : C23932R.mipmap.reminder_icon_clock_blue);
            eVar.f132838c.setTextColor(this.f132826a.getResources().getColor(C23932R.color.timeWhite));
            eVar.f132840e.setVisibility(0);
        }
        eVar.f132841f.setVisibility(new C38003h(this.f132826a).m156537f(this.f132827b.get(i11).getId()) == 0 ? 8 : 0);
        if (i11 == 0) {
            eVar.f132836a.setVisibility(0);
            eVar.f132837b.setText(C37999d.m156513a(this.f132827b.get(i11).getHappenTime()));
            eVar.f132838c.setText(new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(this.f132827b.get(i11).getHappenTime().longValue())));
            eVar.f132839d.setVisibility(TextUtils.isEmpty(this.f132827b.get(i11).getRemindContent()) ? 8 : 0);
            eVar.f132839d.setText(this.f132827b.get(i11).getRemindContent());
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
            if (simpleDateFormat.format(new Date(this.f132827b.get(i11).getHappenTime().longValue())).equals(simpleDateFormat.format(new Date(this.f132827b.get(i11 - 1).getHappenTime().longValue())))) {
                eVar.f132836a.setVisibility(8);
            } else {
                eVar.f132836a.setVisibility(0);
                eVar.f132837b.setText(C37999d.m156513a(this.f132827b.get(i11).getHappenTime()));
            }
            eVar.f132838c.setText(new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(this.f132827b.get(i11).getHappenTime().longValue())));
            eVar.f132839d.setVisibility(TextUtils.isEmpty(this.f132827b.get(i11).getRemindContent()) ? 8 : 0);
            eVar.f132839d.setText(this.f132827b.get(i11).getRemindContent());
        }
        List<AttImage> listM153210e = new C37255b(this.f132826a).m153210e(this.f132827b.get(i11).getId());
        if (listM153210e == null || listM153210e.size() <= 0) {
            eVar.f132842g.setVisibility(8);
        } else {
            eVar.f132842g.removeAllViews();
            eVar.f132842g.setVisibility(0);
            int iM23592a = (int) (eVar.f132839d.getVisibility() == 8 ? C6514d.m23592a(this.f132826a, 0.0f) : C6514d.m23592a(this.f132826a, 9.0f));
            int size = listM153210e.size() <= 3 ? listM153210e.size() : 3;
            int i12 = 0;
            while (i12 < size) {
                View viewInflate2 = LayoutInflater.from(this.f132826a).inflate(C23932R.layout.layout_item_img, viewGroup2);
                C38001f.m156516a(this.f132826a, (ImageView) viewInflate2.findViewById(C23932R.id.item_box_img), listM153210e.get(i12).getLocalUrl());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, iM23592a, 0, 0);
                eVar.f132842g.addView(viewInflate2, layoutParams);
                i12++;
                viewGroup2 = null;
            }
        }
        if (TextUtils.isEmpty(this.f132827b.get(i11).getNoteJsonString())) {
            View view2 = viewInflate;
            eVar.f132843h.setVisibility(8);
            return view2;
        }
        eVar.f132843h.removeAllViews();
        eVar.f132843h.setVisibility(0);
        int iM23592a2 = (int) ((eVar.f132842g.getVisibility() == 0 || eVar.f132839d.getVisibility() == 0) ? C6514d.m23592a(this.f132826a, 9.0f) : C6514d.m23592a(this.f132826a, 0.0f));
        Attachment attachmentFromJson = Attachment.getAttachmentFromJson(this.f132827b.get(i11).getNoteJsonString());
        if (attachmentFromJson.getAttachmentType() == 1) {
            String title = attachmentFromJson.getAtt_topic().getTitle();
            String content = attachmentFromJson.getAtt_topic().getContent();
            List<String> images = attachmentFromJson.getAtt_topic().getImages();
            View viewInflate3 = LayoutInflater.from(this.f132826a).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
            TextView textView = (TextView) viewInflate3.findViewById(C23932R.id.att_title_tv);
            TextView textView2 = (TextView) viewInflate3.findViewById(C23932R.id.att_content_tv);
            TextView textView3 = (TextView) viewInflate3.findViewById(C23932R.id.att_from_tv);
            ImageView imageView = (ImageView) viewInflate3.findViewById(C23932R.id.att_img_iv);
            View view3 = viewInflate;
            viewInflate3.findViewById(C23932R.id.att_delete_iv).setVisibility(8);
            if (images == null || images.size() <= 0 || TextUtils.isEmpty(images.get(0))) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                C38001f.m156516a(this.f132826a, imageView, images.get(0));
            }
            if (TextUtils.isEmpty(title)) {
                title = "话题";
            }
            textView.setText(title);
            textView2.setText(content);
            textView3.setText("来自-" + attachmentFromJson.getAtt_topic().getAtt_group().getName() + "-小组");
            viewInflate3.setOnClickListener(new a(i11));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, iM23592a2, 0, 0);
            eVar.f132843h.addView(viewInflate3, layoutParams2);
            return view3;
        }
        View view4 = viewInflate;
        if (attachmentFromJson.getAttachmentType() == 2) {
            String title2 = attachmentFromJson.getAtt_note().getTitle();
            String contentTxt = attachmentFromJson.getAtt_note().getContentTxt();
            List<String> images2 = attachmentFromJson.getAtt_note().getImages();
            View viewInflate4 = LayoutInflater.from(this.f132826a).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
            TextView textView4 = (TextView) viewInflate4.findViewById(C23932R.id.att_title_tv);
            TextView textView5 = (TextView) viewInflate4.findViewById(C23932R.id.att_content_tv);
            TextView textView6 = (TextView) viewInflate4.findViewById(C23932R.id.att_from_tv);
            ImageView imageView2 = (ImageView) viewInflate4.findViewById(C23932R.id.att_img_iv);
            viewInflate4.findViewById(C23932R.id.att_delete_iv).setVisibility(8);
            if (images2 == null || images2.size() <= 0 || TextUtils.isEmpty(images2.get(0))) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                C38001f.m156516a(this.f132826a, imageView2, images2.get(0));
            }
            if (TextUtils.isEmpty(title2)) {
                title2 = "笔记";
            }
            textView4.setText(title2);
            textView5.setText(contentTxt);
            textView6.setText("来自-" + attachmentFromJson.getAtt_note().getCreatorName() + "-的笔记");
            viewInflate4.setOnClickListener(new b(i11));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMargins(0, iM23592a2, 0, 0);
            eVar.f132843h.addView(viewInflate4, layoutParams3);
            return view4;
        }
        if (attachmentFromJson.getAttachmentType() != 8) {
            if (attachmentFromJson.getAttachmentType() == 66) {
                String userName = attachmentFromJson.getAtt_live().getUserName();
                View viewInflate5 = LayoutInflater.from(this.f132826a).inflate(C23932R.layout.layout_att_live, (ViewGroup) null);
                ((TextView) viewInflate5.findViewById(C23932R.id.att_live_anchor)).setText(userName);
                viewInflate5.setOnClickListener(new d(i11));
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.setMargins(0, iM23592a2, 0, 0);
                eVar.f132843h.addView(viewInflate5, layoutParams4);
            }
            return view4;
        }
        String title3 = attachmentFromJson.getAtt_notice().getTitle();
        String content2 = attachmentFromJson.getAtt_notice().getContent();
        View viewInflate6 = LayoutInflater.from(this.f132826a).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
        TextView textView7 = (TextView) viewInflate6.findViewById(C23932R.id.att_title_tv);
        TextView textView8 = (TextView) viewInflate6.findViewById(C23932R.id.att_content_tv);
        TextView textView9 = (TextView) viewInflate6.findViewById(C23932R.id.att_from_tv);
        ImageView imageView3 = (ImageView) viewInflate6.findViewById(C23932R.id.att_img_iv);
        viewInflate6.findViewById(C23932R.id.att_delete_iv).setVisibility(8);
        if (TextUtils.isEmpty(title3)) {
            title3 = "通知";
        }
        textView7.setText(title3);
        textView8.setText(content2);
        textView9.setText("来自通知");
        imageView3.setVisibility(8);
        viewInflate6.setOnClickListener(new c(i11));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMargins(0, iM23592a2, 0, 0);
        eVar.f132843h.addView(viewInflate6, layoutParams5);
        return view4;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    /* renamed from: c */
    public void m139789c(List<RemindBean> list) {
        this.f132827b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RemindBean> list = this.f132827b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        List<RemindBean> list = this.f132827b;
        if (list == null) {
            return null;
        }
        return list.get(i11);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return this.f132827b.get(i11).getIsRead() == 1 ? 1 : 0;
    }

    public C35184c(Context context, List<RemindBean> list) {
        this.f132826a = context;
        this.f132827b = list;
    }
}
