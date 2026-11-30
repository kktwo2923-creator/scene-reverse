package a;

import android.graphics.drawable.Drawable;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class kb0 implements Drawable.Callback {
    public final /* synthetic */ int c = 1;
    public final Object d;

    public kb0(gm gmVar) {
        this.d = gmVar;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                ((gm) this.d).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Drawable.Callback callback = (Drawable.Callback) this.d;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                    break;
                }
                break;
            default:
                ((gm) this.d).scheduleSelf(runnable, j);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Drawable.Callback callback = (Drawable.Callback) this.d;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            default:
                ((gm) this.d).unscheduleSelf(runnable);
                break;
        }
    }
}
