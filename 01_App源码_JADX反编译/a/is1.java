package a;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* loaded from: classes.dex */
public final class is1 extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable.ConstantState f258a;

    public is1(Drawable.ConstantState constantState) {
        this.f258a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f258a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f258a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        js1 js1Var = new js1();
        js1Var.c = (VectorDrawable) this.f258a.newDrawable();
        return js1Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        js1 js1Var = new js1();
        js1Var.c = (VectorDrawable) this.f258a.newDrawable(resources);
        return js1Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        js1 js1Var = new js1();
        js1Var.c = (VectorDrawable) this.f258a.newDrawable(resources, theme);
        return js1Var;
    }
}
