package p692jr;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.lib_calculator.C7649b;
import com.chaoxing.mobile.attachment.bean.AttImage;
import com.chaoxing.mobile.attachment.bean.RemindBean;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.reminder.C23932R;
import com.chaoxing.reminder.activity.GroupEditActivity;
import com.chaoxing.reminder.activity.RemindDetailActivity;
import com.chaoxing.reminder.bean.Attachment;
import com.daimajia.swipe.SwipeLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import kr.C37255b;
import lv.AbstractC37565b;
import mr.C37805b;
import nr.C37999d;
import nr.C38001f;
import nr.C38002g;
import nr.C38003h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jr.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35186e extends AbstractC37565b {

    /* renamed from: b */
    public Context f132850b;

    /* renamed from: c */
    public List<RemindBean> f132851c;

    /* renamed from: d */
    public int f132852d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jr.e$a */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132853a;

        public a(int i11) {
            this.f132853a = i11;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C35186e.this.m139794p(this.f132853a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132855a;

        public b(int i11) {
            this.f132855a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C35186e.this.mo104105m().get(0).intValue() != -1) {
                C35186e.this.mo104103j();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(C35186e.this.f132850b, (Class<?>) RemindDetailActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("remind", (Parcelable) C35186e.this.f132851c.get(this.f132855a));
            intent.putExtras(bundle);
            view.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$c */
    public class c implements View.OnLongClickListener {
        public c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            C35186e.this.m139796r();
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132858a;

        public d(int i11) {
            this.f132858a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C35186e.this.m139799u(this.f132858a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132860a;

        public e(int i11) {
            this.f132860a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C35186e.this.m139795q(this.f132860a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132862a;

        public f(int i11) {
            this.f132862a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155476b(C35186e.this.f132850b, ((RemindBean) C35186e.this.f132851c.get(this.f132862a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$g */
    public class g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132864a;

        public g(int i11) {
            this.f132864a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155476b(C35186e.this.f132850b, ((RemindBean) C35186e.this.f132851c.get(this.f132864a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132866a;

        public h(int i11) {
            this.f132866a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155476b(C35186e.this.f132850b, ((RemindBean) C35186e.this.f132851c.get(this.f132866a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: jr.e$i */
    public class i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f132868a;

        public i(int i11) {
            this.f132868a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C37805b.m155475a().m155477c(C35186e.this.f132850b, ((RemindBean) C35186e.this.f132851c.get(this.f132868a)).getNoteJsonString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jr.e$j */
    public class j implements DialogInterface.OnClickListener {
        public j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    @Override // lv.AbstractC37565b
    /* renamed from: c */
    public void mo139792c(int i11, View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C23932R.id.item_box_header);
        TextView textView = (TextView) view.findViewById(C23932R.id.item_box_date);
        TextView textView2 = (TextView) view.findViewById(C23932R.id.item_box_red_icon);
        ImageView imageView = (ImageView) view.findViewById(C23932R.id.item_box_clock_icon);
        TextView textView3 = (TextView) view.findViewById(C23932R.id.item_box_time);
        TextView textView4 = (TextView) view.findViewById(C23932R.id.item_remind_content);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(C23932R.id.item_box_img_container);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(C23932R.id.item_box_att_container);
        SwipeLayout swipeLayout = (SwipeLayout) view.findViewById(C23932R.id.item_sl);
        swipeLayout.setShowMode(SwipeLayout.ShowMode.PullOut);
        swipeLayout.m104069m(SwipeLayout.DragEdge.Right, view.findViewById(C23932R.id.bottom_wrapper));
        swipeLayout.setClickToClose(true);
        swipeLayout.getSurfaceView().setOnClickListener(new b(i11));
        swipeLayout.getSurfaceView().setOnLongClickListener(new c());
        swipeLayout.findViewById(C23932R.id.item_delete).setOnClickListener(new d(i11));
        swipeLayout.findViewById(C23932R.id.item_flag_done).setVisibility(this.f132852d == 0 ? 0 : 8);
        swipeLayout.findViewById(C23932R.id.item_flag_done).setOnClickListener(new e(i11));
        if (this.f132851c.get(i11).getNeedNoti() == 0) {
            textView3.setBackgroundResource(0);
            textView3.setTextColor(this.f132850b.getResources().getColor(C23932R.color.timeGrey));
            imageView.setVisibility(8);
        } else {
            textView3.setBackgroundResource(this.f132851c.get(i11).getHappenTime().longValue() < System.currentTimeMillis() ? C23932R.drawable.shape_item_time_past_bg : C23932R.drawable.shape_item_time_unhappen_bg);
            imageView.setImageResource(this.f132851c.get(i11).getHappenTime().longValue() < System.currentTimeMillis() ? C23932R.mipmap.reminder_icon_clock_grey : C23932R.mipmap.reminder_icon_clock_blue);
            textView3.setTextColor(this.f132850b.getResources().getColor(C23932R.color.timeWhite));
            imageView.setVisibility(0);
        }
        textView2.setVisibility(new C38003h(this.f132850b).m156537f(this.f132851c.get(i11).getId()) == 0 ? 8 : 0);
        if (i11 == 0) {
            linearLayout.setVisibility(0);
            textView.setText(C37999d.m156513a(this.f132851c.get(i11).getHappenTime()));
            textView3.setText(new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(this.f132851c.get(i11).getHappenTime().longValue())));
            textView4.setVisibility(TextUtils.isEmpty(this.f132851c.get(i11).getRemindContent()) ? 8 : 0);
            textView4.setText(this.f132851c.get(i11).getRemindContent());
        } else {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
            if (simpleDateFormat.format(new Date(this.f132851c.get(i11).getHappenTime().longValue())).equals(simpleDateFormat.format(new Date(this.f132851c.get(i11 - 1).getHappenTime().longValue())))) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                textView.setText(C37999d.m156513a(this.f132851c.get(i11).getHappenTime()));
            }
            textView3.setText(new SimpleDateFormat(DateUtils.dateFormat_HHmm).format(new Date(this.f132851c.get(i11).getHappenTime().longValue())));
            textView4.setVisibility(TextUtils.isEmpty(this.f132851c.get(i11).getRemindContent()) ? 8 : 0);
            textView4.setText(this.f132851c.get(i11).getRemindContent());
        }
        List<AttImage> listM153210e = new C37255b(this.f132850b).m153210e(this.f132851c.get(i11).getId());
        ViewGroup viewGroup = null;
        if (listM153210e == null || listM153210e.size() <= 0) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.removeAllViews();
            linearLayout2.setVisibility(0);
            int iM23592a = (int) (textView4.getVisibility() == 8 ? C6514d.m23592a(this.f132850b, 0.0f) : C6514d.m23592a(this.f132850b, 9.0f));
            int size = listM153210e.size() <= 3 ? listM153210e.size() : 3;
            int i12 = 0;
            while (i12 < size) {
                View viewInflate = LayoutInflater.from(this.f132850b).inflate(C23932R.layout.layout_item_img, viewGroup);
                C38001f.m156516a(this.f132850b, (ImageView) viewInflate.findViewById(C23932R.id.item_box_img), listM153210e.get(i12).getLocalUrl());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(0, iM23592a, 0, 0);
                linearLayout2.addView(viewInflate, layoutParams);
                i12++;
                viewGroup = null;
            }
        }
        if (TextUtils.isEmpty(this.f132851c.get(i11).getNoteJsonString())) {
            linearLayout3.setVisibility(8);
            return;
        }
        linearLayout3.removeAllViews();
        linearLayout3.setVisibility(0);
        int iM23592a2 = (int) ((linearLayout2.getVisibility() == 0 || textView4.getVisibility() == 0) ? C6514d.m23592a(this.f132850b, 9.0f) : C6514d.m23592a(this.f132850b, 0.0f));
        Attachment attachmentFromJson = Attachment.getAttachmentFromJson(this.f132851c.get(i11).getNoteJsonString());
        if (attachmentFromJson.getAttachmentType() == 1) {
            String title = attachmentFromJson.getAtt_topic().getTitle();
            String content = attachmentFromJson.getAtt_topic().getContent();
            List<String> images = attachmentFromJson.getAtt_topic().getImages();
            View viewInflate2 = LayoutInflater.from(this.f132850b).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
            TextView textView5 = (TextView) viewInflate2.findViewById(C23932R.id.att_title_tv);
            TextView textView6 = (TextView) viewInflate2.findViewById(C23932R.id.att_content_tv);
            TextView textView7 = (TextView) viewInflate2.findViewById(C23932R.id.att_from_tv);
            ImageView imageView2 = (ImageView) viewInflate2.findViewById(C23932R.id.att_img_iv);
            viewInflate2.findViewById(C23932R.id.att_delete_iv).setVisibility(8);
            if (images == null || images.size() <= 0 || TextUtils.isEmpty(images.get(0))) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                C38001f.m156516a(this.f132850b, imageView2, images.get(0));
            }
            if (TextUtils.isEmpty(title)) {
                title = "话题";
            }
            textView5.setText(title);
            textView6.setText(content);
            textView7.setText("来自-" + attachmentFromJson.getAtt_topic().getAtt_group().getName() + "-小组");
            swipeLayout.getSurfaceView().findViewById(C23932R.id.item_box_att_container).setOnClickListener(new f(i11));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins(0, iM23592a2, 0, 0);
            linearLayout3.addView(viewInflate2, layoutParams2);
            return;
        }
        if (attachmentFromJson.getAttachmentType() == 2) {
            String title2 = attachmentFromJson.getAtt_note().getTitle();
            String contentTxt = attachmentFromJson.getAtt_note().getContentTxt();
            List<String> images2 = attachmentFromJson.getAtt_note().getImages();
            View viewInflate3 = LayoutInflater.from(this.f132850b).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
            TextView textView8 = (TextView) viewInflate3.findViewById(C23932R.id.att_title_tv);
            TextView textView9 = (TextView) viewInflate3.findViewById(C23932R.id.att_content_tv);
            TextView textView10 = (TextView) viewInflate3.findViewById(C23932R.id.att_from_tv);
            ImageView imageView3 = (ImageView) viewInflate3.findViewById(C23932R.id.att_img_iv);
            viewInflate3.findViewById(C23932R.id.att_delete_iv).setVisibility(8);
            if (images2 == null || images2.size() <= 0 || TextUtils.isEmpty(images2.get(0))) {
                imageView3.setVisibility(8);
            } else {
                imageView3.setVisibility(0);
                C38001f.m156516a(this.f132850b, imageView3, images2.get(0));
            }
            if (TextUtils.isEmpty(title2)) {
                title2 = "笔记";
            }
            textView8.setText(title2);
            textView9.setText(contentTxt);
            textView10.setText("来自-" + attachmentFromJson.getAtt_note().getCreatorName() + "-的笔记");
            swipeLayout.getSurfaceView().findViewById(C23932R.id.item_box_att_container).setOnClickListener(new g(i11));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.setMargins(0, iM23592a2, 0, 0);
            linearLayout3.addView(viewInflate3, layoutParams3);
            return;
        }
        if (attachmentFromJson.getAttachmentType() != 8) {
            if (attachmentFromJson.getAttachmentType() == 66) {
                String userName = attachmentFromJson.getAtt_live().getUserName();
                View viewInflate4 = LayoutInflater.from(this.f132850b).inflate(C23932R.layout.layout_att_live, (ViewGroup) null);
                ((TextView) viewInflate4.findViewById(C23932R.id.att_live_anchor)).setText(userName);
                swipeLayout.getSurfaceView().findViewById(C23932R.id.item_box_att_container).setOnClickListener(new i(i11));
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.setMargins(0, iM23592a2, 0, 0);
                linearLayout3.addView(viewInflate4, layoutParams4);
                return;
            }
            return;
        }
        String title3 = attachmentFromJson.getAtt_notice().getTitle();
        String content2 = attachmentFromJson.getAtt_notice().getContent();
        View viewInflate5 = LayoutInflater.from(this.f132850b).inflate(C23932R.layout.layout_att_note, (ViewGroup) null);
        TextView textView11 = (TextView) viewInflate5.findViewById(C23932R.id.att_title_tv);
        TextView textView12 = (TextView) viewInflate5.findViewById(C23932R.id.att_content_tv);
        TextView textView13 = (TextView) viewInflate5.findViewById(C23932R.id.att_from_tv);
        ImageView imageView4 = (ImageView) viewInflate5.findViewById(C23932R.id.att_img_iv);
        viewInflate5.findViewById(C23932R.id.att_delete_iv).setVisibility(8);
        if (TextUtils.isEmpty(title3)) {
            title3 = "通知";
        }
        textView11.setText(title3);
        textView12.setText(content2);
        textView13.setText("来自通知");
        imageView4.setVisibility(8);
        swipeLayout.getSurfaceView().findViewById(C23932R.id.item_box_att_container).setOnClickListener(new h(i11));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMargins(0, iM23592a2, 0, 0);
        linearLayout3.addView(viewInflate5, layoutParams5);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // lv.AbstractC37565b
    /* renamed from: g */
    public View mo139793g(int i11, ViewGroup viewGroup) {
        return View.inflate(this.f132850b, C23932R.layout.item_box_list, null);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RemindBean> list = this.f132851c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        List<RemindBean> list = this.f132851c;
        if (list == null) {
            return null;
        }
        return list.get(i11);
    }

    @Override // lv.AbstractC37565b, p792nv.InterfaceC38020a
    /* renamed from: h */
    public int mo66760h(int i11) {
        return C23932R.id.item_sl;
    }

    /* renamed from: p */
    public void m139794p(int i11) {
        new C38002g(this.f132850b).m156520d(this.f132851c.get(i11));
        this.f132851c.remove(i11);
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m139795q(int i11) {
        C38002g c38002g = new C38002g(this.f132850b);
        if (this.f132851c.get(i11).getRemindTime().longValue() > 0) {
            c38002g.m156529m(new RemindBean(0, Long.valueOf(System.currentTimeMillis()), Long.valueOf(this.f132851c.get(i11).getHappenTime().longValue() + this.f132851c.get(i11).getRemindTime().longValue()), this.f132851c.get(i11).getRemindTime(), this.f132851c.get(i11).getRemindContent(), 0));
        }
        c38002g.m156522f(this.f132851c.get(i11), 1);
        this.f132851c.remove(i11);
        notifyDataSetChanged();
        mo104103j();
    }

    /* renamed from: r */
    public void m139796r() {
        Intent intent = new Intent(this.f132850b, (Class<?>) GroupEditActivity.class);
        intent.putExtra("happenFlag", this.f132852d);
        if (!Activity.class.isInstance(this.f132850b)) {
            intent.addFlags(268435456);
        }
        this.f132850b.startActivity(intent);
    }

    /* renamed from: s */
    public void m139797s(int i11) {
        this.f132852d = i11;
    }

    /* renamed from: t */
    public void m139798t(List<RemindBean> list) {
        this.f132851c = list;
    }

    public C35186e(Context context, List<RemindBean> list) {
        this.f132850b = context;
        this.f132851c = list;
    }

    /* renamed from: u */
    public void m139799u(int i11) {
        mo104103j();
        new AlertDialog.Builder(this.f132850b).setTitle("提示").setMessage("真的要删除该提醒吗？").setPositiveButton(C7649b.f24733I, new a(i11)).setNegativeButton(EditorForHtmlFragment.f41743O1, new j()).show();
    }
}
