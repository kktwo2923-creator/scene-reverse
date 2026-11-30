package a;

import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
public abstract class pz0 {
    public static int a(PopupWindow popupWindow, View view, int i, boolean z) {
        return popupWindow.getMaxAvailableHeight(view, i, z);
    }
}
