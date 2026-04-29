package com.vivo.push;

import android.content.Intent;
import com.vivo.push.p486f.AbstractC31673aa;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface IPushClientFactory {
    AbstractC31673aa createReceiveTask(AbstractC31808v abstractC31808v);

    AbstractC31808v createReceiverCommand(Intent intent);

    AbstractRunnableC31762s createTask(AbstractC31808v abstractC31808v);
}
