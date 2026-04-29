package cn.com.chinatelecom.account.api.external.manager;

import android.net.Network;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public interface SwitchCalllBackExternal {
    void onSwitchError(long j11);

    void onSwitchSuccess(Network network, long j11);

    void onSwitchTimeout();
}
