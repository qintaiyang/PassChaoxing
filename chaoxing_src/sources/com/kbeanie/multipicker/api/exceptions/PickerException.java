package com.kbeanie.multipicker.api.exceptions;

import android.content.ActivityNotFoundException;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PickerException extends Exception {
    public PickerException(String str) {
        super(str);
    }

    public PickerException(ActivityNotFoundException activityNotFoundException) {
        super(activityNotFoundException);
    }

    public PickerException(FileNotFoundException fileNotFoundException) {
        super(fileNotFoundException);
    }

    public PickerException(IOException iOException) {
        super(iOException);
    }
}
