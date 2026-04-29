package cn.fly.verify;

import android.app.Activity;
import android.content.Context;
import cn.fly.FlySDK;
import cn.fly.commons.FLYVERIFY;
import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import cn.fly.verify.p088ui.component.LoginAdapter;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FlyVerify implements EverythingKeeper {
    private static final C3586l impl = C3586l.m8895a();

    public static void preVerify(OperationCallback operationCallback) {
        impl.m8901a(operationCallback);
    }

    @Deprecated
    public static void submitPolicyGrantResult(CustomController customController, boolean z11) {
        FlySDK.submitPolicyGrantResult(customController, z11);
    }

    public static void verify(PageCallback pageCallback, GetTokenCallback getTokenCallback) {
        impl.m8902a(pageCallback, getTokenCallback);
    }

    public static void OtherOAuthPageCallBack(OAuthPageEventCallback oAuthPageEventCallback) {
        impl.m8900a(oAuthPageEventCallback);
    }

    public static void autoFinishOAuthPage(boolean z11) {
        impl.m8911a(z11);
    }

    public static void finishOAuthPage() {
        impl.m8912b();
    }

    public static String getVersion() {
        return "13.7.6";
    }

    public static boolean isVerifySupport() {
        return impl.m8916d();
    }

    public static void otherLoginAutoFinishOAuthPage(boolean z11) {
        impl.m8913b(z11);
    }

    public static void preVerify(PreVerifyCallback preVerifyCallback) {
        impl.m8901a(preVerifyCallback);
    }

    public static void refreshOAuthPage() {
        impl.m8914c();
    }

    public static void setAdapterClass(Class<? extends LoginAdapter> cls) {
        impl.m8909a(cls);
    }

    public static void setAdapterFullName(String str) {
        impl.m8910a(str);
    }

    @Deprecated
    public static void setChannel(int i11) {
        try {
            FlySDK.setChannel(new FLYVERIFY(), i11);
        } catch (Throwable unused) {
        }
    }

    public static void setDebugMode(boolean z11) {
        impl.m8915c(z11);
    }

    public static void setLandUiSettings(LandUiSettings landUiSettings) {
        impl.m8906a(landUiSettings);
    }

    public static void setTimeOut(int i11) {
        impl.m8899a(i11);
    }

    public static void setUiSettings(UiSettings uiSettings) {
        impl.m8907a(uiSettings);
    }

    @Deprecated
    public static void submitPolicyGrantResult(boolean z11) {
        FlySDK.submitPolicyGrantResult(z11);
    }

    public static void verify(VerifyCallback verifyCallback) {
        impl.m8904a(verifyCallback);
    }

    public static void closeOrientationDetector(boolean z11) {
        C3583i.m8849a().m8862c(z11);
    }

    public static Activity getAuthPageActivity() {
        return C3583i.m8849a().m8874l();
    }

    @Deprecated
    public static Context getContext() {
        return FlySDK.getContext();
    }

    @Deprecated
    public static void init(Context context, String str, String str2) {
        FlySDK.init(context, str, str2);
    }

    public static void preVerify(ResultCallback<Void> resultCallback) {
        impl.m8903a(resultCallback);
    }

    @Deprecated
    public static void updateCustomController(CustomController customController) {
        FlySDK.updateFlyCustomController(customController);
    }

    public static void verify(VerifyResultCallback verifyResultCallback) {
        impl.m8905a(verifyResultCallback);
    }

    public static void verifyWithId(VerifyCallback verifyCallback, String str) {
        boolean z11;
        if (!FlySDK.isForb()) {
            C3596u c3596u = new C3596u(EnumC3581g.VERIFY);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("cb:");
            if (verifyCallback != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            sb2.append(z11);
            sb2.append(",id:");
            sb2.append(str);
            c3596u.m9010a((String) null, (String) null, "check callback", sb2.toString());
            c3596u.m9013b();
            impl.m8908a(c3596u);
        }
        impl.m8904a(verifyCallback);
    }
}
