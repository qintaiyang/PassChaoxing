package com.networkbench.agent.impl.data.type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SlowStartState {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CallType {
        SYNC(1),
        ASYNC(2);


        /* renamed from: id */
        private final int f110632id;

        public int getValue() {
            return this.f110632id;
        }

        CallType(int i11) {
            this.f110632id = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LifeCycleType {
        OTHER,
        AttachBaseContext,
        AppCreate,
        ActivityCreate,
        ActivityStart,
        ActivityRestart,
        ActivityResume,
        BLANK
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PageLoadingType {
        queueIdle,
        setPageLoadingEndTime,
        timeOut
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SegmentType {
        OTHER(0),
        NETWORK(1),
        JSON(2),
        DATABASE(3),
        BITMAP(4),
        CUSTOM(9);


        /* renamed from: id */
        private final int f110633id;

        public int getValue() {
            return this.f110633id;
        }

        SegmentType(int i11) {
            this.f110633id = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum UEType {
        eventAction(0),
        appstart(1),
        pageLoading(2);


        /* renamed from: id */
        private final int f110634id;

        public int getValue() {
            return this.f110634id;
        }

        UEType(int i11) {
            this.f110634id = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ListenerActionType {
        View(0),
        Clicked(1),
        ItemClicked(2),
        ItemSelected(3),
        MenuItemClick(4),
        OptionsItemSelected(5),
        PageSelected(6),
        CustomAction(7),
        LongClicked(8),
        BackBtnPress(9),
        TabChanged(10);

        public final int order;

        ListenerActionType(int i11) {
            this.order = i11;
        }
    }
}
