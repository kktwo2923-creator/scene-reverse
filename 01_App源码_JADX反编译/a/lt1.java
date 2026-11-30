package a;

import android.view.View;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public abstract class lt1 {
    public static CharSequence a(View view) {
        return view.getStateDescription();
    }

    public static rx1 b(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new rx1(windowInsetsController);
        }
        return null;
    }

    public static void c(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
