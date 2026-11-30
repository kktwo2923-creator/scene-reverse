package a;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class v80 {

    /* renamed from: a, reason: collision with root package name */
    public final u80 f638a;
    public final TextView b;

    public v80(u80 u80Var, TextView textView) {
        this.f638a = u80Var;
        this.b = textView;
    }

    public final void a() {
        try {
            this.b.post(new lx(10, this));
        } catch (Exception unused) {
        }
    }
}
