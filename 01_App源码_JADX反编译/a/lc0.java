package a;

import android.view.inputmethod.EditorInfo;

/* loaded from: classes.dex */
public abstract class lc0 {
    public static void a(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }
}
