package a;

import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class k1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ ActionBarOverlayLayout d;

    public /* synthetic */ k1(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.c = i;
        this.d = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.y = actionBarOverlayLayout.f.animate().translationY(0.0f).setListener(actionBarOverlayLayout.z);
                break;
            default:
                actionBarOverlayLayout.h();
                actionBarOverlayLayout.y = actionBarOverlayLayout.f.animate().translationY(-actionBarOverlayLayout.f.getHeight()).setListener(actionBarOverlayLayout.z);
                break;
        }
    }
}
