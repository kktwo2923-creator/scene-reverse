package a;

import android.os.Handler;
import android.widget.AbsListView;

/* loaded from: classes.dex */
public final class sz0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ uz0 f567a;

    public sz0(uz0 uz0Var) {
        this.f567a = uz0Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            uz0 uz0Var = this.f567a;
            if (uz0Var.B.getInputMethodMode() == 2 || uz0Var.B.getContentView() == null) {
                return;
            }
            Handler handler = uz0Var.x;
            nz0 nz0Var = uz0Var.t;
            handler.removeCallbacks(nz0Var);
            nz0Var.run();
        }
    }
}
