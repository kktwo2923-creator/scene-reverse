package a;

import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class do1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ TextInputLayout d;

    public /* synthetic */ do1(TextInputLayout textInputLayout, int i) {
        this.c = i;
        this.d = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        TextInputLayout textInputLayout = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                CheckableImageButton checkableImageButton = textInputLayout.e.i;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                break;
            default:
                textInputLayout.f.requestLayout();
                break;
        }
    }
}
