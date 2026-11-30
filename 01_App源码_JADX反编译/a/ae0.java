package a;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public abstract class ae0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f21a;
    public final zd0 b;
    public final Context c;
    public final CheckableImageButton d;

    public ae0(zd0 zd0Var) {
        this.f21a = zd0Var.c;
        this.b = zd0Var;
        this.c = zd0Var.getContext();
        this.d = zd0Var.i;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public z h() {
        return null;
    }

    public boolean i(int i) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof cc0;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(i0 i0Var) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z) {
    }

    public final void q() {
        this.b.e(false);
    }

    public abstract void r();

    public void s() {
    }
}
