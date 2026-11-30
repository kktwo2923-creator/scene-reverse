package a;

import android.view.ViewTreeObserver;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class r80 implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditText f504a;
    public final /* synthetic */ Runnable b;

    public r80(EditText editText, lx lxVar) {
        this.f504a = editText;
        this.b = lxVar;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            EditText editText = this.f504a;
            editText.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
            editText.post(this.b);
        }
    }
}
