package km;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.account.privacy.UserPrivacyView;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: km.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35320a {

    /* renamed from: a */
    public PopupWindow f133354a;

    /* renamed from: b */
    public ImageView f133355b;

    /* renamed from: a */
    public PopupWindow m140661a() {
        return this.f133354a;
    }

    /* renamed from: c */
    public void m140663c(UserPrivacyView anchor) {
        View contentView = this.f133354a.getContentView();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        anchor.getLocationOnScreen(new int[2]);
        layoutParams.leftMargin = (int) ((r3[0] + (anchor.getCheckBoxWidth() / 2)) - C6514d.m23592a(anchor.getContext(), 5.0f));
        this.f133355b.setLayoutParams(layoutParams);
        contentView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f133354a.showAsDropDown(anchor, (anchor.getCheckBoxWidth() - contentView.getMeasuredWidth()) / 2, -(anchor.getHeight() + contentView.getMeasuredHeight()));
    }

    /* renamed from: d */
    public void m140664d(View anchor) {
        this.f133354a.showAsDropDown(anchor);
    }

    /* renamed from: b */
    public C35320a m140662b(Context context, final List<String> items) {
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_toolbar_tips_login, (ViewGroup) null);
        this.f133355b = (ImageView) viewInflate.findViewById(C8207R.id.ivArrow);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        this.f133354a = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f133354a.setOutsideTouchable(true);
        return this;
    }
}
