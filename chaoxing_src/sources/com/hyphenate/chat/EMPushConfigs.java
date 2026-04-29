package com.hyphenate.chat;

import com.hyphenate.chat.EMPushManager;
import com.hyphenate.chat.adapter.EMAPushConfigs;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMPushConfigs extends EMBase<EMAPushConfigs> {
    /* JADX WARN: Multi-variable type inference failed */
    public String getDisplayNickname() {
        return ((EMAPushConfigs) this.emaObject).getDisplayNickname();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public int getSilentModeEnd() {
        return ((EMAPushConfigs) this.emaObject).getNoDisturbEndHour();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public int getSilentModeStart() {
        return ((EMAPushConfigs) this.emaObject).getNoDisturbStartHour();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public boolean silentModeEnabled() {
        return ((EMAPushConfigs) this.emaObject).isNoDisturbOn();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMPushConfigs(EMAPushConfigs eMAPushConfigs) {
        this.emaObject = eMAPushConfigs;
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EMPushManager.DisplayStyle getDisplayStyle() {
        return EMPushManager.DisplayStyle.values()[((EMAPushConfigs) this.emaObject).getDisplayStyle()];
    }

    @Deprecated
    public int getNoDisturbEndHour() {
        return getSilentModeEnd();
    }

    @Deprecated
    public int getNoDisturbStartHour() {
        return getSilentModeStart();
    }

    @Override // com.hyphenate.chat.EMBase
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Deprecated
    public boolean isNoDisturbOn() {
        return silentModeEnabled();
    }
}
