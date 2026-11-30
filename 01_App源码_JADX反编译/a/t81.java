package a;

import android.content.Context;
import android.view.View;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class t81 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f576a;
    public final o21 b;
    public final g31 c;
    public s81 d;

    public t81(Context context, View view, int i) {
        this.f576a = context;
        o21 o21Var = new o21(context);
        this.b = o21Var;
        o21Var.u(new ux0(7, this));
        g31 g31Var = new g31(R.attr.popupMenuStyle, 0, context, view, o21Var, false);
        this.c = g31Var;
        g31Var.g = i;
        g31Var.k = new e31(1, this);
    }

    public final void a(int i) {
        new mm1(this.f576a).inflate(i, this.b);
    }

    public final void b() {
        g31 g31Var = this.c;
        if (g31Var.b()) {
            return;
        }
        if (g31Var.f == null) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
        g31Var.d(0, 0, false, false);
    }
}
