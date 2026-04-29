package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.TitleBarView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.InterfaceC29903o;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import java.util.Calendar;
import java.util.List;
import org.threeten.p836bp.LocalDate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByDateFragment extends BaseFragment implements InterfaceC29903o {

    /* renamed from: e */
    public TitleBarView f29847e;

    /* renamed from: f */
    public MaterialCalendarView f29848f;

    /* renamed from: g */
    public TextView f29849g;

    /* renamed from: h */
    public int f29850h;

    /* renamed from: i */
    public EMConversation f29851i;

    /* renamed from: j9 */
    private void m34651j9(View view) {
        this.f29847e = (TitleBarView) view.findViewById(C8207R.id.viewTitleBar);
        this.f29848f = (MaterialCalendarView) view.findViewById(C8207R.id.calendarView);
        this.f29849g = (TextView) view.findViewById(C8207R.id.tvNoData);
    }

    /* renamed from: k9 */
    public final void m34653k9() throws Resources.NotFoundException {
        int allMsgCount = this.f29851i.getAllMsgCount();
        boolean z11 = allMsgCount == 0;
        if (allMsgCount == 1 && C10041z.m38348c(this.f29851i.getLastMessage())) {
            z11 = true;
        }
        if (z11) {
            this.f29849g.setVisibility(0);
            this.f29848f.setVisibility(8);
            return;
        }
        List<EMMessage> listSearchMsgFromDB = this.f29851i.searchMsgFromDB(1L, 2, EMConversation.EMSearchDirection.DOWN);
        EMMessage eMMessage = listSearchMsgFromDB.get(0);
        if (C10041z.m38348c(eMMessage) && listSearchMsgFromDB.size() > 1) {
            eMMessage = listSearchMsgFromDB.get(1);
        }
        long msgTime = eMMessage.getMsgTime();
        long msgTime2 = this.f29851i.getLastMessage().getMsgTime();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(msgTime);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(msgTime2);
        this.f29848f.setSelectedDate(LocalDate.ofYearDay(calendar2.get(1), calendar2.get(6)));
        this.f29848f.m120860V().m120884g().m120898n(LocalDate.ofYearDay(calendar.get(1), calendar.get(6))).m120896l(LocalDate.ofYearDay(calendar2.get(1), calendar2.get(6))).m120891g();
    }

    /* renamed from: l9 */
    public final void m34654l9(long startTime) {
        Intent intent = this.f29850h == C10883e.f36873p ? new Intent(getContext(), (Class<?>) CourseChatForSearchActivity.class) : new Intent(getContext(), (Class<?>) ChattingForSearchActivity.class);
        intent.putExtras(getArguments());
        intent.putExtra(C10883e.f36843a, C10883e.f36829M);
        if (this.f29851i.isGroup()) {
            intent.putExtra("imGroupName", this.f29851i.conversationId());
        } else {
            intent.putExtra("imUsername", this.f29851i.conversationId());
        }
        intent.putExtra("firstMsgTime", startTime);
        startActivity(intent);
    }

    @Override // com.prolificinteractive.materialcalendarview.InterfaceC29903o
    /* renamed from: a2 */
    public void mo34652a2(@NonNull MaterialCalendarView materialCalendarView, @NonNull CalendarDay calendarDay, boolean b11) {
        int i11;
        LocalDate date = calendarDay.getDate();
        Calendar calendar = Calendar.getInstance();
        int monthValue = date.getMonthValue() - 1;
        if (monthValue < 0) {
            i11 = 0;
        } else {
            i11 = monthValue;
        }
        calendar.set(date.getYear(), i11, date.getDayOfMonth(), 0, 0, 0);
        m34654l9(calendar.getTimeInMillis());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        String string = arguments.getString("conversationId");
        if (!TextUtils.isEmpty(string)) {
            this.f29851i = EMClient.getInstance().chatManager().getConversation(string);
        }
        if (this.f29851i == null) {
            getActivity().finish();
            return;
        }
        this.f29847e.f36796a.setVisibility(0);
        this.f29847e.f36798c.setText(C8207R.string.search_by_date);
        this.f29848f.setOnDateChangedListener(this);
        this.f29850h = arguments.getInt(C10883e.f36843a);
        m34653k9();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_chat_record_search_by_date, (ViewGroup) null);
        m34651j9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
