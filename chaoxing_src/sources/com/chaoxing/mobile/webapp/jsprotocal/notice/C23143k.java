package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.p217ui.ChatRoomFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CHATROOM")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23143k extends AbstractC22898a {

    /* renamed from: k */
    public FrameLayout f85368k;

    /* renamed from: l */
    public ChatRoomFragment f85369l;

    /* renamed from: m */
    public String f85370m;

    /* renamed from: G */
    private void m92703G(String value) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("topPadding", 0);
            String strOptString = jSONObject.optString("chatRoomid");
            if (jSONObject.optInt("enable", 0) != 1) {
                this.f85368k.setVisibility(8);
                return;
            }
            if (this.f85369l == null) {
                this.f85369l = ChatRoomFragment.m34838Ya(strOptString, null);
                this.f85370m = strOptString;
            } else if (!Objects.equals(this.f85370m, strOptString)) {
                this.f84531b.getChildFragmentManager().beginTransaction().remove(this.f85369l);
                this.f85369l = ChatRoomFragment.m34838Ya(strOptString, null);
                this.f85370m = strOptString;
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(this.f85368k.getLayoutParams());
            WebViewerParams webViewerParams = this.f84535f;
            if (webViewerParams != null) {
                if (webViewerParams.getUseClientTool() == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C6514d.m23592a(this.f84530a, iOptInt);
                } else {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C6514d.m23592a(this.f84530a, iOptInt + 48);
                }
            }
            this.f85368k.setLayoutParams(layoutParams);
            ChatRoomFragment chatRoomFragment = this.f85369l;
            if (chatRoomFragment == null || !chatRoomFragment.isAdded()) {
                this.f84531b.getChildFragmentManager().beginTransaction().add(C8207R.id.web_view_fragment_chat_room, this.f85369l).commitAllowingStateLoss();
                this.f85368k.setVisibility(0);
            } else {
                this.f85368k.setVisibility(0);
            }
            this.f84530a.getWindow().setSoftInputMode(18);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23143k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92703G(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: y */
    public void mo91920y(View rootView) {
        super.mo91920y(rootView);
        FrameLayout frameLayout = (FrameLayout) rootView.findViewById(C8207R.id.web_view_fragment_chat_room);
        this.f85368k = frameLayout;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(rootView.getContext());
            this.f85368k = frameLayout2;
            frameLayout2.setId(C8207R.id.web_view_fragment_chat_room);
            this.f85368k.setClickable(false);
            ((ViewGroup) rootView.findViewById(C8207R.id.web_view_fragment)).addView(this.f85368k, -1, -1);
        }
        this.f85368k.setClickable(true);
    }
}
