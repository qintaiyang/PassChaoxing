package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.chaoxing.mobile.chat.p217ui.AnswerAdapter;
import com.hyphenate.chat.EMMessage;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TextListMessageView extends TextMessageView {

    /* renamed from: l */
    public SwipeRecyclerView f34288l;

    /* renamed from: m */
    public AnswerAdapter f34289m;

    public TextListMessageView(Context context) {
        super(context);
    }

    /* renamed from: k */
    public static boolean m38853k(EMMessage emMessage) {
        return emMessage != null && emMessage.getChatType() == EMMessage.ChatType.GroupChat;
    }

    public TextListMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: l */
    private void m38854l() {
        this.f34289m = new AnswerAdapter(getContext(), this.f34300k - ((int) C6514d.m23592a(getContext(), 12.0f)));
        this.f34288l.setOnItemClickListener(new InterfaceC37621c() { // from class: com.chaoxing.mobile.chat.widget.b1
            @Override // m30.InterfaceC37621c
            /* renamed from: a */
            public final void mo20919a(View view, int i11) {
                TextListMessageView.m38852j(this.f34463a, view, i11);
            }
        });
        this.f34288l.setAdapter(this.f34289m);
    }

    /* renamed from: j */
    public static /* synthetic */ void m38852j(TextListMessageView textListMessageView, View view, int i11) {
        textListMessageView.getClass();
        C6335d.m22919d().mo22935D("MENU onItemClick = " + i11);
        boolean zM38853k = m38853k(textListMessageView.getEMMessage());
        if (!textListMessageView.m38860f() && zM38853k) {
            C6335d.m22919d().mo22935D("!isFromUserInGroupNow;该用户当前不在群聊中");
            return;
        }
        try {
            if (textListMessageView.getChatRecordCallback() != null) {
                textListMessageView.getChatRecordCallback().mo32495t7(textListMessageView.getEMMessage(), textListMessageView.f34289m.m34449n().get(i11));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.TextMessageView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_answer);
        this.f34288l = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        m38854l();
    }

    public void setData(List<AnswerInfoBean.AnswerItemBean> items) {
        this.f34289m.m34450o(items, m38860f(), m38853k(getEMMessage()));
    }
}
