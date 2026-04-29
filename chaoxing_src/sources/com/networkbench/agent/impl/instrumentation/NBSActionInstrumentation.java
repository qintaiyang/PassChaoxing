package com.networkbench.agent.impl.instrumentation;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.p395d.C29275b;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSActionInstrumentation {
    private static int COLUMN_POSITION_ID = 214748447;
    private static int ROW_POSITION_ID = 214748446;
    private static final String TAG = "NBSAgent.NBSActionInstrumentation";
    private static boolean isPageSelectedEnterSuccess;

    public static void onKeyDownAction(int i11) {
        if (i11 == 4) {
            try {
                if (C29705p.m119822v().m119886ak()) {
                    C29258h.f110430b = new C29275b(SlowStartState.ListenerActionType.BackBtnPress.name(), "KeyEvent.KEYCODE_BACK", "", -1);
                }
            } catch (Throwable th2) {
                C29245h.m117484k("NBSActionInstrumentation onKeyDownAction() has an error : " + th2);
            }
        }
    }

    public static void onOptionsItemSelectedEnter(Object obj) {
        try {
            C29258h.m117597a(SlowStartState.ListenerActionType.OptionsItemSelected, C29258h.m117591a(obj), true);
        } catch (Throwable th2) {
            Logger.debug(TAG, "onOptionsItemSelectedEnter error", th2);
        }
    }

    public static String getColumn(View view) throws NullPointerException {
        if (view == null || view.getTag(COLUMN_POSITION_ID) == null) {
            return null;
        }
        return view.getTag(COLUMN_POSITION_ID).toString();
    }

    public static String getRow(View view) throws NullPointerException {
        if (view == null || view.getTag(ROW_POSITION_ID) == null) {
            return null;
        }
        return view.getTag(ROW_POSITION_ID).toString();
    }

    public static void onClickEventEnter(View view) {
        try {
            C29258h.m117597a(SlowStartState.ListenerActionType.Clicked, view, true);
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onClickEventEnter()  has an error : " + th2);
        }
    }

    public static void onItemClickEnter(View view, int i11) {
        try {
            C29258h.m117598a(SlowStartState.ListenerActionType.ItemClicked, view, true, i11);
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onItemClickEnter()  has an error : " + th2);
        }
    }

    public static void onItemSelectedEnter(View view, int i11) {
        try {
            C29258h.m117598a(SlowStartState.ListenerActionType.ItemSelected, view, true, i11);
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onItemSelectedEnter()  has an error : " + th2);
        }
    }

    public static void onLongClickEventEnter(View view) {
        try {
            C29258h.m117597a(SlowStartState.ListenerActionType.LongClicked, view, true);
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation onLongClickEventEnter()  has an error : " + th2);
        }
    }

    public static void onMenuItemClickEnter(Object obj) {
        try {
            C29258h.m117597a(SlowStartState.ListenerActionType.MenuItemClick, C29258h.m117591a(obj), true);
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onMenuItemClickEnter()  has an error : " + th2);
        }
    }

    public static void onPageSelectedEnter(int i11) {
        try {
            Logger.debug(TAG, "onPageSelectedEnter paramInt:" + i11);
            C29127q c29127q = C29258h.f110431c;
            if (c29127q == null || c29127q.m116903c()) {
                isPageSelectedEnterSuccess = true;
                C29258h.m117598a(SlowStartState.ListenerActionType.PageSelected, (View) null, true, i11);
            } else {
                Logger.debug(TAG, "NBSEventActionManager.nbsSlowStartEngine:" + C29258h.f110431c.hashCode());
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "NBSActionInstrumentation onPageSelectedEnter()  has an error : ", th2);
        }
    }

    public static void onPageSelectedExit() {
        try {
            Logger.debug(TAG, "onPageSelectedExit :");
            if (isPageSelectedEnterSuccess) {
                isPageSelectedEnterSuccess = false;
                C29258h.m117612e();
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "NBSActionInstrumentation onPageSelectedExit()  has an error : ", th2);
        }
    }

    public static void onTabChangedEnter(String str) {
        try {
            C29258h.m117599a(SlowStartState.ListenerActionType.TabChanged, str, true);
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onClickEventEnter()  has an error : " + th2);
        }
    }

    public static void setColumnTagForList(View view, int i11) {
        try {
            if (!isInstrumentEnabled()) {
                Logger.warning(TAG, "setColumnTagForList isInstrumentEnabled false");
            }
            if (view != null) {
                view.setTag(COLUMN_POSITION_ID, Integer.valueOf(i11));
                Logger.debug(TAG, "setColumnTagForList invoked, columnPosition:" + i11);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error setColumnTagForList", th2);
        }
    }

    public static void setRowTagForList(Object obj, int i11) {
        try {
            if (!isInstrumentEnabled()) {
                Logger.warning(TAG, "setRowTagForList isInstrumentEnabled false");
            }
            if (obj != null) {
                if (obj instanceof View) {
                    ((View) obj).setTag(ROW_POSITION_ID, Integer.valueOf(i11));
                } else if (C29682ag.m119666i("androidx.recyclerview.widget.RecyclerView") && (obj instanceof RecyclerView.ViewHolder) && ((RecyclerView.ViewHolder) obj).itemView != null) {
                    ((RecyclerView.ViewHolder) obj).itemView.setTag(ROW_POSITION_ID, Integer.valueOf(i11));
                }
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error setRowTagForList", th2);
        }
    }

    public static boolean isInstrumentEnabled() {
        return C29705p.m119822v().m119883ah();
    }

    public static void onClickEventExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onClickEventExit()  has an error : " + th2);
        }
    }

    public static void onItemClickExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onItemClickExit()  has an error : " + th2);
        }
    }

    public static void onItemSelectedExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onItemSelectedExit()  has an error : " + th2);
        }
    }

    public static void onLongClickEventExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onLongClickEventExit()  has an error : " + th2);
        }
    }

    public static void onMenuItemClickExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onMenuItemClickExit()  has an error : " + th2);
        }
    }

    public static void onOptionsItemSelectedExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation   onOptionsItemSelectedExit()  has an error : " + th2);
        }
    }

    public static void onTabChangedExit() {
        try {
            C29258h.m117612e();
        } catch (Throwable th2) {
            C29245h.m117484k("NBSActionInstrumentation onTabChangedExit()  has an error : " + th2);
        }
    }

    public static void onTabSelectedExit() {
    }

    public static void onTabSelectedEnter(Object obj, Object obj2) {
    }
}
