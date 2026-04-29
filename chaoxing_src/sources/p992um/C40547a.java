package p992um;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import i80.AbstractC33877a;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: um.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40547a extends AbstractC33877a {

    /* renamed from: b */
    public List<ChannelItem> f147919b = new ArrayList();

    /* renamed from: c */
    public b f147920c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: um.a$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f147921a;

        /* renamed from: b */
        public final /* synthetic */ ChannelItem f147922b;

        public a(final int val$index, final ChannelItem val$item) {
            this.f147921a = val$index;
            this.f147922b = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C40547a.this.f147920c != null) {
                C40547a.this.f147920c.mo88862a(this.f147921a, this.f147922b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: um.a$b */
    public interface b {
        /* renamed from: a */
        void mo88862a(int index, ChannelItem item);
    }

    @Override // i80.AbstractC33877a
    /* renamed from: b */
    public InterfaceC33879c mo21813b(Context context) {
        return null;
    }

    @Override // i80.AbstractC33877a
    /* renamed from: a */
    public int mo21812a() {
        List<ChannelItem> list = this.f147919b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // i80.AbstractC33877a
    /* renamed from: c */
    public InterfaceC33880d mo21814c(Context context, int index) {
        SimplePagerTitleView simplePagerTitleView = new SimplePagerTitleView(context);
        simplePagerTitleView.setTextSize(13.0f);
        simplePagerTitleView.setNormalColor(Color.parseColor("#333333"));
        simplePagerTitleView.setSelectedColor(Color.parseColor("#0099ff"));
        ChannelItem channelItem = this.f147919b.get(index);
        simplePagerTitleView.setText(channelItem.getChannel());
        int iM23592a = (int) C6514d.m23592a(context, 12.0f);
        int iM23592a2 = (int) C6514d.m23592a(context, 14.0f);
        int iM23592a3 = (int) C6514d.m23592a(context, 4.0f);
        simplePagerTitleView.setPadding(iM23592a, iM23592a3, iM23592a2, iM23592a3);
        simplePagerTitleView.setOnClickListener(new a(index, channelItem));
        return simplePagerTitleView;
    }

    /* renamed from: j */
    public List<ChannelItem> m164954j() {
        return this.f147919b;
    }

    /* renamed from: k */
    public ChannelItem m164955k(int position) {
        List<ChannelItem> list = this.f147919b;
        if (list == null || list.isEmpty() || position >= this.f147919b.size()) {
            return null;
        }
        return this.f147919b.get(position);
    }

    /* renamed from: l */
    public void m164956l(b itemListener) {
        this.f147920c = itemListener;
    }

    /* renamed from: m */
    public void m164957m(List<ChannelItem> items) {
        this.f147919b.clear();
        if (items != null) {
            this.f147919b.addAll(items);
        }
        m136930e();
    }
}
