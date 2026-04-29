package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import bf.C2970w;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.resource.bitmap.C5520i0;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8621g;
import com.chaoxing.mobile.chat.bean.TextMixingBean;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1100xv.C41488a;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImageTextAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Activity f32408a;

    /* renamed from: b */
    public List<TextMixingBean> f32409b;

    /* renamed from: c */
    public EMMessage f32410c;

    /* renamed from: d */
    public int f32411d;

    /* renamed from: e */
    public int f32412e;

    /* renamed from: f */
    public int f32413f;

    /* renamed from: g */
    public int f32414g;

    /* renamed from: h */
    public int f32415h;

    /* renamed from: i */
    public InterfaceC9715b f32416i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImageTextAdapter$a */
    public class ViewOnLongClickListenerC9714a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextMixingBean f32417a;

        public ViewOnLongClickListenerC9714a(final TextMixingBean val$bean) {
            this.f32417a = val$bean;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            InterfaceC9715b interfaceC9715b = ImageTextAdapter.this.f32416i;
            if (interfaceC9715b != null) {
                interfaceC9715b.mo37362a(view, this.f32417a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImageTextAdapter$b */
    public interface InterfaceC9715b {
        /* renamed from: a */
        void mo37362a(View v11, TextMixingBean bean);

        /* renamed from: b */
        void mo37363b(View v11, TextMixingBean bean);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImageTextAdapter$c */
    public static class C9716c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f32419a;

        /* renamed from: b */
        public ImageView f32420b;

        public C9716c(View itemView) {
            super(itemView);
            this.f32419a = (TextView) itemView.findViewById(C8207R.id.text);
            this.f32420b = (ImageView) itemView.findViewById(C8207R.id.image);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        IMAGE(0),
        TXT(1);

        public int code;

        Type(int code) {
            this.code = code;
        }

        public static Type getFrom(String code) {
            code.getClass();
            if (!code.equals("text")) {
                if (!code.equals("image")) {
                    return TXT;
                }
                return IMAGE;
            }
            return TXT;
        }
    }

    /* renamed from: o */
    public static /* synthetic */ boolean m37355o(ImageTextAdapter imageTextAdapter, TextMixingBean textMixingBean, View view) {
        InterfaceC9715b interfaceC9715b = imageTextAdapter.f32416i;
        if (interfaceC9715b == null) {
            return true;
        }
        interfaceC9715b.mo37362a(view, textMixingBean);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<TextMixingBean> list = this.f32409b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        TextMixingBean textMixingBean = this.f32409b.get(position);
        return textMixingBean != null ? Type.getFrom(textMixingBean.getType()).code : Type.TXT.code;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int i11;
        int i12;
        NBSActionInstrumentation.setRowTagForList(holder, position);
        final TextMixingBean textMixingBean = this.f32409b.get(position);
        C9716c c9716c = (C9716c) holder;
        if (TextUtils.equals(textMixingBean.getType(), "text")) {
            c9716c.f32419a.setMaxWidth(this.f32411d);
            C22789q0.m91454g(this.f32408a, c9716c.f32419a, SmileUtils.getSmiledText(this.f32408a, textMixingBean.getContent(), 1), null, -16776961);
            C6784m.m24779o(c9716c.f32419a, true);
            C6784m.m24779o(c9716c.f32420b, false);
            c9716c.f32419a.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chaoxing.mobile.chat.ui.g3
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return ImageTextAdapter.m37355o(this.f33096a, textMixingBean, view);
                }
            });
            c9716c.f32419a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.h3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageTextAdapter.m37354n(this.f33104a, textMixingBean, view);
                }
            });
            EMMessage eMMessage = this.f32410c;
            if (eMMessage == null || eMMessage.direct() != EMMessage.Direct.SEND) {
                c9716c.f32419a.setTextColor(this.f32408a.getResources().getColor(C8207R.color.color_333333));
            } else {
                c9716c.f32419a.setTextColor(this.f32408a.getResources().getColor(C8207R.color.white));
            }
        }
        if (TextUtils.equals(textMixingBean.getType(), "image")) {
            try {
                String strM167905e = C41488a.m167905e(textMixingBean.getImage(), "rw", "");
                i11 = !C26117w.m106865q(strM167905e) ? Integer.parseInt(strM167905e) : 0;
                String strM167905e2 = C41488a.m167905e(textMixingBean.getImage(), "rh", "");
                i12 = !C26117w.m106865q(strM167905e2) ? Integer.parseInt(strM167905e2) : 0;
            } catch (Exception unused) {
                i11 = this.f32412e;
                i12 = i11;
            }
            ViewGroup.LayoutParams layoutParams = c9716c.f32420b.getLayoutParams();
            Point pointM37357q = m37357q(new Point(i11, i12));
            layoutParams.width = pointM37357q.x;
            layoutParams.height = pointM37357q.y;
            c9716c.f32420b.setLayoutParams(layoutParams);
            C5576h c5576hMo18284N0 = C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_chat_image_error).mo18334w0(pointM37357q.x, pointM37357q.y).mo18284N0(new C8621g());
            if (Build.VERSION.SDK_INT >= 29) {
                c9716c.f32420b.setForceDarkAllowed(false);
            }
            c9716c.f32420b.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.i3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageTextAdapter.m37356p(this.f33112a, textMixingBean, view);
                }
            });
            c9716c.f32420b.setOnLongClickListener(new ViewOnLongClickListenerC9714a(textMixingBean));
            ComponentCallbacks2C5403c.m17352C(this.f32408a).mo17582U(c5576hMo18284N0).load(textMixingBean.getImage()).mo18284N0(new C5520i0((int) C6514d.m23592a(this.f32408a, 5.0f))).m17547m1(c9716c.f32420b);
            C6784m.m24779o(c9716c.f32420b, true);
            C6784m.m24779o(c9716c.f32419a, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C9716c(LayoutInflater.from(this.f32408a).inflate(C8207R.layout.view_image_text_item, parent, false));
    }

    /* renamed from: q */
    public Point m37357q(Point srcPoint) {
        Point point = new Point(srcPoint);
        try {
            int i11 = srcPoint.x;
            int i12 = srcPoint.y;
            if (i11 >= i12) {
                if (i11 < 80) {
                    int i13 = this.f32413f;
                    point.x = i13;
                    point.y = (i12 * i13) / srcPoint.x;
                    return point;
                }
                if (i12 * 2 < i11) {
                    point.y = this.f32413f;
                    point.x = this.f32412e;
                    return point;
                }
                int i14 = this.f32412e;
                point.x = i14;
                point.y = (i12 * i14) / srcPoint.x;
                return point;
            }
            if (i12 < 80) {
                int i15 = this.f32413f;
                point.y = i15;
                point.x = (i11 * i15) / srcPoint.y;
                return point;
            }
            if (i11 * 2 < i12) {
                int i16 = this.f32413f;
                point.x = i16;
                point.y = Math.min((i16 * i12) / srcPoint.x, this.f32414g);
                return point;
            }
            int i17 = this.f32412e;
            point.y = i17;
            point.x = (i11 * i17) / srcPoint.y;
            return point;
        } catch (Exception e11) {
            e11.printStackTrace();
            return point;
        }
    }

    /* renamed from: r */
    public List<TextMixingBean> m37358r() {
        return this.f32409b;
    }

    /* renamed from: s */
    public final void m37359s(TextMixingBean bean) {
        if (CommonUtils.isFastClick(500L)) {
            return;
        }
        TopicImage topicImage = new TopicImage();
        topicImage.setImgUrl(bean.getImage());
        PreviewConfig previewConfig = new PreviewConfig();
        previewConfig.setEdit(1);
        previewConfig.setShowOpt(1);
        topicImage.setConfig(previewConfig);
        ArrayList arrayList = new ArrayList();
        arrayList.add(topicImage);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(RemoteMessageConst.MSGID, this.f32410c.getMsgId());
            if (this.f32410c.getChatType() == EMMessage.ChatType.GroupChat) {
                jSONObject.put("groupids", this.f32410c.getTo());
            }
            ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f32408a).m139874Q(this.f32410c.getFrom());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("puid", contactPersonInfoM139874Q.getPuid());
            }
            jSONObject.put(C2970w.f3128i, this.f32410c.getFrom());
            jSONObject.put("conversationId", this.f32410c.conversationId());
        } catch (JSONException unused) {
        }
        ChatRecordManager.m32582O1(this.f32408a, 0, arrayList, jSONObject.toString());
    }

    /* renamed from: t */
    public void m37360t(List<TextMixingBean> mData) {
        this.f32409b = mData;
        notifyDataSetChanged();
    }

    /* renamed from: u */
    public void m37361u(InterfaceC9715b onItemLongClickListener) {
        this.f32416i = onItemLongClickListener;
    }

    public ImageTextAdapter(Activity context, int maxWidth, EMMessage emMessage) {
        this.f32412e = 0;
        this.f32413f = 0;
        this.f32414g = 0;
        this.f32415h = 0;
        this.f32408a = context;
        this.f32411d = maxWidth;
        this.f32410c = emMessage;
        this.f32412e = (int) C6514d.m23592a(context, 160.0f);
        this.f32413f = (int) C6514d.m23592a(context, 80.0f);
        this.f32414g = (int) C6514d.m23592a(context, 200.0f);
        this.f32415h = (int) C6514d.m23592a(context, 160.0f);
    }

    /* renamed from: n */
    public static /* synthetic */ void m37354n(ImageTextAdapter imageTextAdapter, TextMixingBean textMixingBean, View view) {
        imageTextAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC9715b interfaceC9715b = imageTextAdapter.f32416i;
        if (interfaceC9715b != null) {
            interfaceC9715b.mo37363b(view, textMixingBean);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public static /* synthetic */ void m37356p(ImageTextAdapter imageTextAdapter, TextMixingBean textMixingBean, View view) {
        imageTextAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        imageTextAdapter.m37359s(textMixingBean);
        NBSActionInstrumentation.onClickEventExit();
    }
}
