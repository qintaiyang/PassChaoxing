package cn.fly.verify;

import android.view.View;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.util.List;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CustomUIRegister implements PublicMemberKeeper {
    public static void addCustomizedUi(List<View> list, CustomViewClickListener customViewClickListener) {
        C3585k.m8878a().m8883a(list, customViewClickListener);
    }

    public static void addTitleBarCustomizedUi(List<View> list, CustomViewClickListener customViewClickListener) {
        C3585k.m8878a().m8886b(list, customViewClickListener);
    }

    public static void setCustomizeLoadingView(View view) {
        C3585k.m8878a().m8879a(view);
    }

    public static void setLoadingViewHidden(boolean z11) {
        C3585k.m8878a().m8884a(z11);
    }
}
