package a;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class kw1 extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f333a;
    public final /* synthetic */ mw1 b;

    public /* synthetic */ kw1(mw1 mw1Var, int i) {
        this.f333a = i;
        this.b = mw1Var;
    }

    @Override // a.dv1
    public final void a() {
        View view;
        int i = this.f333a;
        mw1 mw1Var = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (mw1Var.o && (view = mw1Var.g) != null) {
                    view.setTranslationY(0.0f);
                    mw1Var.d.setTranslationY(0.0f);
                }
                mw1Var.d.setVisibility(8);
                mw1Var.d.setTransitioning(false);
                mw1Var.s = null;
                p2 p2Var = mw1Var.k;
                if (p2Var != null) {
                    p2Var.b(mw1Var.j);
                    mw1Var.j = null;
                    mw1Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = mw1Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    ct1.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                mw1Var.s = null;
                mw1Var.d.requestLayout();
                break;
        }
    }
}
