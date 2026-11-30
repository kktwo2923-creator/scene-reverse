package a;

import android.R;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes.dex */
public abstract class nx1 extends fc0 {
    public final Window e;
    public final View f;

    public nx1(Window window, View view) {
        super(5, (Object) null);
        this.e = window;
        this.f = view;
    }

    public final void A(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // a.fc0
    public final void n(int i) {
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    z(4);
                } else if (i2 == 2) {
                    z(2);
                } else if (i2 == 8) {
                    Window window = this.e;
                    ((InputMethodManager) window.getContext().getSystemService("input_method")).hideSoftInputFromWindow(window.getDecorView().getWindowToken(), 0);
                }
            }
        }
    }

    @Override // a.fc0
    public final void x() {
        A(2048);
        z(4096);
    }

    @Override // a.fc0
    public final void y(int i) {
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                Window window = this.e;
                if (i2 == 1) {
                    A(4);
                    window.clearFlags(1024);
                } else if (i2 == 2) {
                    A(2);
                } else if (i2 == 8) {
                    View view = this.f;
                    if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                        view.requestFocus();
                    } else {
                        view = window.getCurrentFocus();
                    }
                    if (view == null) {
                        view = window.findViewById(R.id.content);
                    }
                    if (view != null && view.hasWindowFocus()) {
                        view.post(new mx1(view, 0));
                    }
                }
            }
        }
    }

    public final void z(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }
}
