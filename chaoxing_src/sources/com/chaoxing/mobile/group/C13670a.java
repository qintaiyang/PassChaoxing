package com.chaoxing.mobile.group;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13670a extends ArrayAdapter<AtMe> {

    /* renamed from: d */
    public static int f46864d = C8207R.layout.item_at_me;

    /* renamed from: a */
    public Context f46865a;

    /* renamed from: b */
    public C25836a f46866b;

    /* renamed from: c */
    public LayoutInflater f46867c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f46868a;

        public a(final int val$finalUid1) {
            this.f46868a = val$finalUid1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13670a.this.m52549f(this.f46868a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f46870a;

        public b(final int val$finalUid1) {
            this.f46870a = val$finalUid1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13670a.this.m52549f(this.f46870a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a$c */
    public class c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AtMe f46872a;

        public c(final AtMe val$item) {
            this.f46872a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int atType = this.f46872a.getAtType();
            if (atType == 0) {
                atType = 1;
            }
            if (atType == 1) {
                C14125v.m54296k(C13670a.this.getContext(), this.f46872a.getCircle().getId() + "", null, this.f46872a.getCircle().getName());
            } else if (atType == 2) {
                Intent intent = new Intent(C13670a.this.f46865a, (Class<?>) ShareNoteListActivity.class);
                intent.putExtra("noteBookCid", this.f46872a.getNotebook().getCid());
                intent.putExtra("noteBookName", this.f46872a.getNotebook().getName());
                if (!Activity.class.isInstance(C13670a.this.f46865a)) {
                    intent.addFlags(268435456);
                }
                C13670a.this.f46865a.startActivity(intent);
            } else if (atType == 3) {
                Intent intent2 = new Intent(C13670a.this.f46865a, (Class<?>) NoticeListActivity.class);
                if (!Activity.class.isInstance(C13670a.this.f46865a)) {
                    intent2.addFlags(268435456);
                }
                C13670a.this.f46865a.startActivity(intent2);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a$d */
    public class d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AtMe f46874a;

        public d(final AtMe val$item) {
            this.f46874a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C13670a.this.m52548e(this.f46874a.getImg_data(), 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a$e */
    public class e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AtMe f46876a;

        public e(final AtMe val$item) {
            this.f46876a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C13670a.this.m52548e(this.f46876a.getReply().getImg_data(), 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a$f */
    public class f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ List f46878a;

        public f(final List val$finalImages) {
            this.f46878a = val$finalImages;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            C13670a.this.m52548e(this.f46878a, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.a$g */
    public static class g {

        /* renamed from: a */
        public CircleImageView f46880a;

        /* renamed from: b */
        public TextView f46881b;

        /* renamed from: c */
        public TextView f46882c;

        /* renamed from: d */
        public TextView f46883d;

        /* renamed from: e */
        public RelativeLayout f46884e;

        /* renamed from: f */
        public TextView f46885f;

        /* renamed from: g */
        public RelativeLayout f46886g;

        /* renamed from: h */
        public ImageView f46887h;

        /* renamed from: i */
        public TextView f46888i;

        /* renamed from: j */
        public RelativeLayout f46889j;

        /* renamed from: k */
        public TextView f46890k;

        /* renamed from: l */
        public RelativeLayout f46891l;

        /* renamed from: m */
        public ImageView f46892m;

        /* renamed from: n */
        public TextView f46893n;

        /* renamed from: o */
        public TextView f46894o;

        /* renamed from: p */
        public RelativeLayout f46895p;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        g gVar;
        String creater_name;
        String photo;
        int creater_id;
        if (convertView == null) {
            convertView = this.f46867c.inflate(f46864d, (ViewGroup) null);
            gVar = new g();
            gVar.f46880a = (CircleImageView) convertView.findViewById(C8207R.id.ivAvatar);
            gVar.f46881b = (TextView) convertView.findViewById(C8207R.id.tvAuthor);
            gVar.f46882c = (TextView) convertView.findViewById(C8207R.id.tvPublishTime);
            gVar.f46883d = (TextView) convertView.findViewById(C8207R.id.tvOrganization);
            gVar.f46884e = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtMe);
            gVar.f46885f = (TextView) convertView.findViewById(C8207R.id.tvAtContent);
            gVar.f46886g = (RelativeLayout) convertView.findViewById(C8207R.id.rlAtImage);
            gVar.f46887h = (ImageView) convertView.findViewById(C8207R.id.ivAtImage);
            gVar.f46888i = (TextView) convertView.findViewById(C8207R.id.tvAtUsers);
            gVar.f46889j = (RelativeLayout) convertView.findViewById(C8207R.id.rlReply);
            gVar.f46890k = (TextView) convertView.findViewById(C8207R.id.tvReplyContent);
            gVar.f46891l = (RelativeLayout) convertView.findViewById(C8207R.id.rlReplyImage);
            gVar.f46892m = (ImageView) convertView.findViewById(C8207R.id.ivReplyImage);
            gVar.f46893n = (TextView) convertView.findViewById(C8207R.id.tvReplyImageAuth);
            gVar.f46894o = (TextView) convertView.findViewById(C8207R.id.tvGroup);
            gVar.f46895p = (RelativeLayout) convertView.findViewById(C8207R.id.rlReadStatus);
            convertView.setTag(gVar);
        } else {
            gVar = (g) convertView.getTag();
        }
        AtMe atMe = (AtMe) getItem(position);
        m52552j(gVar, atMe);
        int atType = atMe.getAtType();
        if (atType == 0) {
            atType = 1;
        }
        if (atType == 1 || atType == 2 || atType == 3) {
            creater_id = atMe.getCreater_id();
            photo = atMe.getPhoto();
            creater_name = atMe.getCreater_name();
        } else {
            creater_name = "";
            photo = null;
            creater_id = 0;
        }
        C26119y.m106942q(this.f46865a, photo, gVar.f46880a, C25727R.drawable.icon_user_head_portrait);
        gVar.f46880a.setOnClickListener(new a(creater_id));
        gVar.f46881b.setText(creater_name);
        gVar.f46881b.setOnClickListener(new b(creater_id));
        gVar.f46883d.setText(atMe.getCreaterFacility());
        gVar.f46882c.setText(C26119y.m106916d(atMe.getCreate_time()));
        m52550h(gVar, atMe);
        m52553k(gVar, atMe);
        m52551i(gVar, atMe);
        return convertView;
    }

    public C13670a(Context context, List<AtMe> atMeList) {
        super(context, f46864d, atMeList);
        this.f46866b = C25836a.m105597h();
        this.f46865a = context;
        this.f46867c = LayoutInflater.from(context);
    }

    /* renamed from: g */
    public static List<Integer> m52546g(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m52546g(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* renamed from: d */
    public final SpannableString m52547d(String text, String lightText, SpannableString span) {
        if (text == null) {
            text = "";
        }
        if (!C26117w.m106865q(lightText)) {
            String upperCase = lightText.toUpperCase();
            String upperCase2 = text.toUpperCase();
            ArrayList<Integer> arrayList = new ArrayList();
            m52546g(upperCase2, upperCase, 0, arrayList);
            for (Integer num : arrayList) {
                span.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), num.intValue(), num.intValue() + upperCase.length(), 33);
            }
        }
        return span;
    }

    /* renamed from: e */
    public final void m52548e(List<TopicImage> imageList, int offset) {
        if (imageList == null || imageList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<TopicImage> it = imageList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getImgUrl());
        }
        TopicImageViewerActivity.m60132C5(this.f46865a, arrayList, offset);
    }

    /* renamed from: k */
    public final void m52553k(g viewHolder, final AtMe item) {
        String title;
        String createrName;
        List<TopicImage> content_imgs;
        String creater_name;
        int i11;
        String str;
        if (item.getReply() == null || C26117w.m106867s(item.getReply().getCreater_name())) {
            int atType = item.getAtType();
            if (atType == 0) {
                atType = 1;
            }
            if (atType == 1) {
                title = item.getTopic().getTitle();
                if (C26117w.m106865q(title)) {
                    title = item.getTopic().getContent();
                }
            } else if (atType == 2) {
                title = item.getNote().getTitle();
                if (C26117w.m106865q(title)) {
                    title = item.getNote().getContent();
                }
            } else if (atType == 3) {
                title = item.getNotice().getTitle();
                if (C26117w.m106865q(title)) {
                    title = item.getNotice().getContent();
                }
            } else {
                title = "";
            }
            if (C26117w.m106867s(title)) {
                viewHolder.f46890k.setVisibility(8);
            } else {
                String createrName2 = atType == 1 ? item.getTopic().getCreaterName() : atType == 2 ? item.getNote().getCreater_name() : atType == 3 ? item.getNotice().getCreater_name() : "";
                String str2 = createrName2 == null ? "" : createrName2;
                String str3 = str2 + (": " + title);
                SpannableString spannableString = new SpannableString(str3);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str2.length(), 33);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str2.length(), str3.length(), 33);
                viewHolder.f46890k.setText(spannableString);
                viewHolder.f46890k.setVisibility(0);
            }
            if (atType == 1) {
                content_imgs = item.getTopic().getContent_imgs();
                createrName = item.getTopic().getCreaterName();
            } else {
                createrName = null;
                if (atType == 2) {
                    item.getNote().getCreater_id();
                    creater_name = item.getNote().getCreater_name();
                } else if (atType == 3) {
                    item.getNotice().getCreater_id();
                    creater_name = item.getNotice().getCreater_name();
                } else {
                    content_imgs = null;
                }
                createrName = creater_name;
                content_imgs = null;
            }
            if (content_imgs == null || content_imgs.isEmpty()) {
                i11 = 8;
                viewHolder.f46891l.setVisibility(8);
                if (viewHolder.f46890k.getVisibility() == i11 || viewHolder.f46891l.getVisibility() != i11) {
                    viewHolder.f46889j.setVisibility(0);
                } else {
                    viewHolder.f46889j.setVisibility(i11);
                    return;
                }
            }
            C26119y.m106940p(this.f46865a, content_imgs.get(0).getLitimg(), viewHolder.f46892m);
            str = createrName != null ? createrName : "";
            String str4 = str + "的图片";
            SpannableString spannableString2 = new SpannableString(str4);
            spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str.length(), 33);
            spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str.length(), str4.length(), 33);
            viewHolder.f46893n.setText(spannableString2);
            viewHolder.f46891l.setVisibility(0);
            viewHolder.f46892m.setOnClickListener(new f(content_imgs));
        } else {
            if (C26117w.m106867s(item.getReply().getContent())) {
                viewHolder.f46890k.setVisibility(8);
            } else {
                String creater_name2 = item.getReply().getCreater_name();
                if (creater_name2 == null) {
                    creater_name2 = "";
                }
                String content = item.getReply().getContent();
                if (content == null) {
                    content = "";
                }
                String str5 = creater_name2 + (": " + content);
                SpannableString spannableString3 = new SpannableString(str5);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, creater_name2.length(), 33);
                spannableString3.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), creater_name2.length(), str5.length(), 33);
                viewHolder.f46890k.setText(spannableString3);
                viewHolder.f46890k.setVisibility(0);
            }
            if (item.getReply().getImg_data() == null || item.getReply().getImg_data().isEmpty()) {
                viewHolder.f46891l.setVisibility(8);
            } else {
                C26119y.m106940p(this.f46865a, item.getReply().getImg_data().get(0).getLitimg(), viewHolder.f46892m);
                String creater_name3 = item.getReply().getCreater_name();
                str = creater_name3 != null ? creater_name3 : "";
                String str6 = str + "的图片";
                SpannableString spannableString4 = new SpannableString(str6);
                spannableString4.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 0, str.length(), 33);
                spannableString4.setSpan(new ForegroundColorSpan(Color.parseColor("#FF666666")), str.length(), str6.length(), 33);
                viewHolder.f46893n.setText(spannableString4);
                viewHolder.f46891l.setVisibility(0);
                viewHolder.f46892m.setOnClickListener(new e(item));
            }
        }
        i11 = 8;
        if (viewHolder.f46890k.getVisibility() == i11) {
        }
        viewHolder.f46889j.setVisibility(0);
    }

    /* renamed from: f */
    public final void m52549f(int uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId + "");
        if (!Activity.class.isInstance(this.f46865a)) {
            intentM101055b.addFlags(268435456);
        }
        this.f46865a.startActivity(intentM101055b);
    }

    /* renamed from: h */
    public final void m52550h(g viewHolder, final AtMe item) {
        if (C26117w.m106867s(item.getContent())) {
            viewHolder.f46885f.setText("");
            viewHolder.f46885f.setVisibility(8);
        } else {
            String content = item.getContent();
            if (content == null) {
                content = "";
            }
            SpannableString spannableString = new SpannableString(content);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF333333")), 0, content.length(), 33);
            if (item.getUsers() != null) {
                Iterator<User4AtMe> it = item.getUsers().iterator();
                while (it.hasNext()) {
                    spannableString = m52547d(content, it.next().getName(), spannableString);
                }
            }
            viewHolder.f46885f.setText(spannableString);
            viewHolder.f46885f.setVisibility(0);
        }
        if (item.getImg_data() != null && !item.getImg_data().isEmpty()) {
            C26119y.m106942q(this.f46865a, item.getImg_data().get(0).getLitimg(), viewHolder.f46887h, C8207R.drawable.ic_default_image);
            List<User4AtMe> users = item.getUsers();
            String str = "";
            for (int i11 = 0; users != null && i11 < users.size(); i11++) {
                String name = users.get(i11).getName();
                if (name == null) {
                    name = "";
                }
                str = str + "@" + name + " ";
            }
            if (C26117w.m106865q(item.getContent())) {
                viewHolder.f46888i.setText(str);
            } else {
                viewHolder.f46888i.setText("");
            }
            viewHolder.f46886g.setVisibility(0);
            viewHolder.f46887h.setOnClickListener(new d(item));
            return;
        }
        viewHolder.f46886g.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m52551i(g viewHolder, final AtMe item) {
        String name;
        int atType = item.getAtType();
        if (atType == 0) {
            atType = 1;
        }
        String str = "";
        if (atType == 1) {
            if (item.getCircle() == null) {
                name = "";
            } else {
                name = item.getCircle().getName();
            }
        } else if (atType == 2) {
            if (item.getNotebook() != null) {
                name = item.getNotebook().getName();
            }
        } else if (atType == 3) {
            name = "通知";
        }
        if (name != null) {
            str = name;
        }
        SpannableString spannableString = new SpannableString("来自 " + str);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0066CC")), 3, spannableString.length(), 33);
        viewHolder.f46894o.setText(spannableString);
        viewHolder.f46894o.setOnClickListener(new c(item));
    }

    /* renamed from: j */
    public final void m52552j(g viewHolder, AtMe item) {
        if (item.getIsRead() == 1) {
            viewHolder.f46895p.setVisibility(8);
        } else {
            viewHolder.f46895p.setVisibility(0);
        }
    }
}
