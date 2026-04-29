package com.chaoxing.mobile.chat.util;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import ax.C2815a;
import com.chaoxing.mobile.group.AtToInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1063wv.C41243d;
import p514df.C32539a0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10031p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.p$a */
    public class a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ int f33548a;

        public a(final int val$color) {
            this.f33548a = val$color;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            int i11 = this.f33548a;
            if (i11 == 0) {
                ds2.setColor(-16750900);
            } else {
                ds2.setColor(i11);
            }
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            EventBus.getDefault().post(new C32539a0());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.p$b */
    public class b extends C2815a<ArrayList<AtToInfo>> {
    }

    /* renamed from: a */
    public static Spannable m38314a(Spannable ss2, String atToListInfo, int color) {
        ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(atToListInfo, new b().m2969g());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ss2);
        m38315b(spannableStringBuilder, arrayList, color);
        return spannableStringBuilder;
    }

    /* renamed from: b */
    public static void m38315b(SpannableStringBuilder ssb, List<AtToInfo> atToLists, final int color) {
        ArrayList<AtToInfo> arrayList = new ArrayList();
        if (atToLists != null) {
            for (AtToInfo atToInfo : atToLists) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (atToInfo.getName().equals(((AtToInfo) it.next()).getName())) {
                            break;
                        }
                    } else {
                        arrayList.add(atToInfo);
                        break;
                    }
                }
            }
        }
        for (AtToInfo atToInfo2 : arrayList) {
            String[] displayNames = atToInfo2.getDisplayNames();
            for (int i11 = 1; i11 < displayNames.length; i11++) {
                String str = displayNames[i11];
                int i12 = 0;
                while (true) {
                    if (i12 >= ssb.length()) {
                        break;
                    }
                    int iIndexOf = ssb.toString().indexOf(str, i12);
                    if (iIndexOf < 0) {
                        i12++;
                    } else {
                        String str2 = i11 == 1 ? "@" + atToInfo2.getName() + "：" : str;
                        ssb.replace(iIndexOf, str.length() + iIndexOf, (CharSequence) str2);
                        ssb.setSpan(new a(color), iIndexOf, str2.length() + iIndexOf, 33);
                    }
                }
            }
        }
    }
}
