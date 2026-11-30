package a;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class fm extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f157a = 1;
    public final Object b;

    public fm(dt dtVar) {
        this.b = dtVar;
    }

    public /* synthetic */ fm(dt dtVar, int i) {
        this(dtVar);
    }

    public fm(Drawable.ConstantState constantState) {
        this.b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        switch (this.f157a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((Drawable.ConstantState) this.b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f157a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((Drawable.ConstantState) this.b).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        int i = this.f157a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                gm gmVar = new gm(null);
                Drawable newDrawable = ((Drawable.ConstantState) obj).newDrawable();
                gmVar.c = newDrawable;
                newDrawable.setCallback(gmVar.h);
                return gmVar;
            default:
                return (dt) obj;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f157a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                gm gmVar = new gm(null);
                Drawable newDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources);
                gmVar.c = newDrawable;
                newDrawable.setCallback(gmVar.h);
                return gmVar;
            default:
                return super.newDrawable(resources);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f157a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                gm gmVar = new gm(null);
                Drawable newDrawable = ((Drawable.ConstantState) this.b).newDrawable(resources, theme);
                gmVar.c = newDrawable;
                newDrawable.setCallback(gmVar.h);
                return gmVar;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
