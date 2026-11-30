package a;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class dm extends Animatable2.AnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x11 f109a;

    public dm(x11 x11Var) {
        this.f109a = x11Var;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f109a.b.q;
        if (colorStateList != null) {
            ib0.h(drawable, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        z11 z11Var = this.f109a.b;
        ColorStateList colorStateList = z11Var.q;
        if (colorStateList != null) {
            ib0.g(drawable, colorStateList.getColorForState(z11Var.u, colorStateList.getDefaultColor()));
        }
    }
}
