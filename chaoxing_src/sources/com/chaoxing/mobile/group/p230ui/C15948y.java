package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.mine.C24702w;
import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.CXIMMessage;
import com.ndk.cxim.messageBody.CXIMMessageBody;
import com.ndk.cxim.messageBody.CXIMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.TimeZone;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15948y extends BaseAdapter {

    /* renamed from: a */
    public Context f56763a;

    /* renamed from: b */
    public List<CXIMMessage> f56764b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.y$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public ContactPersonInfo f56765a;

        public a(ContactPersonInfo contactPersonInfo) {
            this.f56765a = contactPersonInfo;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            Intent intentM101055b = C24702w.m101055b(view.getContext(), this.f56765a.getPuid(), this.f56765a.getUid());
            intentM101055b.putExtra("showUnit", TextUtils.equals("source", "zhuanti") ? 1 : 0);
            if (!Activity.class.isInstance(C15948y.this.f56763a)) {
                intentM101055b.addFlags(268435456);
            }
            view.getContext().startActivity(intentM101055b);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-8342800);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.y$b */
    public class b {

        /* renamed from: a */
        public TextView f56767a;

        /* renamed from: b */
        public TextView f56768b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.y$b$a */
        public class a implements C24197p.h {

            /* renamed from: a */
            public final /* synthetic */ CXIMMessage f56770a;

            /* renamed from: b */
            public final /* synthetic */ CXIMTextMessageBody f56771b;

            public a(final CXIMMessage val$item, final CXIMTextMessageBody val$cximTextMessageBody) {
                this.f56770a = val$item;
                this.f56771b = val$cximTextMessageBody;
            }

            @Override // com.chaoxing.study.contacts.manager.C24197p.h
            /* renamed from: b */
            public void mo40634b(final ContactPersonInfo personInfo) {
                String name = personInfo.getName();
                if (TextUtils.isEmpty(name)) {
                    name = this.f56770a.getSendUid();
                }
                Spannable smiledText = SmileUtils.getSmiledText(C15948y.this.f56763a, this.f56771b.getTextContent());
                Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(name + "：");
                spannableNewSpannable.setSpan(new ForegroundColorSpan(-8342800), 0, (name + "：").length(), 33);
                spannableNewSpannable.setSpan(C15948y.this.new a(personInfo), 0, name.length(), 33);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                b bVar = b.this;
                bVar.f56768b.setHighlightColor(C15948y.this.f56763a.getResources().getColor(R.color.transparent));
                spannableStringBuilder.append((CharSequence) spannableNewSpannable).append((CharSequence) smiledText);
                b.this.f56768b.setText(spannableStringBuilder);
                b.this.f56768b.setMovementMethod(LinkMovementMethod.getInstance());
            }

            @Override // com.chaoxing.study.contacts.manager.C24197p.h
            /* renamed from: a */
            public void mo40633a() {
            }
        }

        public b(View root) {
            this.f56767a = (TextView) root.findViewById(C8207R.id.item_time);
            this.f56768b = (TextView) root.findViewById(C8207R.id.item_tv_content);
        }

        /* renamed from: a */
        public void m61581a(final CXIMMessage item) {
            if (item.getMessageType() == CXIMDefines.CXMessagetype.MT_Chat) {
                CXIMMessageBody[] messageBodys = item.getMessageBodys();
                if (messageBodys != null) {
                    CXIMTextMessageBody cXIMTextMessageBody = (CXIMTextMessageBody) messageBodys[0];
                    Spannable smiledText = SmileUtils.getSmiledText(C15948y.this.f56763a, cXIMTextMessageBody.getTextContent());
                    Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(item.getSendUid() + "：");
                    spannableNewSpannable.setSpan(new ForegroundColorSpan(-8342800), 0, (item.getSendUid() + "：").length(), 33);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) spannableNewSpannable).append((CharSequence) smiledText);
                    this.f56768b.setText(spannableStringBuilder);
                    C24197p.m98584k(C15948y.this.f56763a).m98588m(InterfaceC24198n.f91164s, item.getSendUid(), new a(item, cXIMTextMessageBody));
                    return;
                }
                this.f56768b.setText("");
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.y$c */
    public static class c {

        /* renamed from: a */
        public static final int f56773a = 86400;

        /* renamed from: b */
        public static final long f56774b = 86400000;

        /* renamed from: c */
        public static boolean m61584c(final long ms1, final long ms2) {
            return ms1 - ms2 < 300000;
        }

        /* renamed from: a */
        public static String m61582a(long millis) {
            return new SimpleDateFormat(C37317b.f137893b).format(Long.valueOf(millis));
        }

        /* renamed from: b */
        public static boolean m61583b(final long ms1, final long ms2) {
            long j11 = ms1 - ms2;
            return j11 < 86400000 && j11 > -86400000 && m61585d(ms1) == m61585d(ms2);
        }

        /* renamed from: d */
        public static long m61585d(long millis) {
            return (millis + TimeZone.getDefault().getOffset(millis)) / 86400000;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        b bVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f56763a).inflate(C8207R.layout.item_group_chatroom_text, parent, false);
            bVar = new b(convertView);
            convertView.setTag(bVar);
        } else {
            bVar = (b) convertView.getTag();
        }
        bVar.f56767a.setText(C10025l.m38269b(this.f56764b.get(position).getMessageTimestamp(), false));
        if (position >= 1) {
            bVar.f56767a.setVisibility(c.m61584c(this.f56764b.get(position).getMessageTimestamp(), this.f56764b.get(position + (-1)).getMessageTimestamp()) ? 8 : 0);
        } else {
            bVar.f56767a.setVisibility(0);
        }
        CXIMMessage cXIMMessage = (CXIMMessage) getItem(position);
        if (cXIMMessage != null) {
            bVar.m61581a(cXIMMessage);
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    /* renamed from: b */
    public void m61580b(List<CXIMMessage> mDatas) {
        this.f56764b = mDatas;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<CXIMMessage> list = this.f56764b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        List<CXIMMessage> list = this.f56764b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (this.f56764b.get(position).getMessageBodys() == null || this.f56764b.get(position).getMessageBodys().length <= 0) {
            return 0;
        }
        return this.f56764b.get(position).getMessageBodys()[0].GetMessageBodyType();
    }

    public C15948y(Context context, List<CXIMMessage> datas) {
        this.f56763a = context;
        this.f56764b = datas;
    }
}
