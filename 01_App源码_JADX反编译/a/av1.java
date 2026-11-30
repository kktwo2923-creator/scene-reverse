package a;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class av1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f32a;

    public av1(View view) {
        this.f32a = new WeakReference(view);
    }

    public final void a(float f) {
        View view = (View) this.f32a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
    }

    public final void b() {
        View view = (View) this.f32a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j) {
        View view = (View) this.f32a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
    }

    public final void d(dv1 dv1Var) {
        View view = (View) this.f32a.get();
        if (view != null) {
            if (dv1Var != null) {
                view.animate().setListener(new yu1(this, dv1Var, view, 0));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    public final void e(float f) {
        View view = (View) this.f32a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
    }
}
