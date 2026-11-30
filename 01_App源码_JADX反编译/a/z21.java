package a;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class z21 extends FrameLayout implements sw {
    public final CollapsibleActionView c;

    /* JADX WARN: Multi-variable type inference failed */
    public z21(View view) {
        super(view.getContext());
        this.c = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // a.sw
    public final void b() {
        this.c.onActionViewExpanded();
    }

    @Override // a.sw
    public final void c() {
        this.c.onActionViewCollapsed();
    }
}
