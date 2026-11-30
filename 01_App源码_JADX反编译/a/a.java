package a;

import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;

/* loaded from: classes.dex */
public final class a implements dv1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f8a = false;
    public int b;
    public final /* synthetic */ ActionBarContextView c;

    public a(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
    }

    @Override // a.dv1
    public final void a() {
        if (this.f8a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.c;
        actionBarContextView.h = null;
        super/*android.view.View*/.setVisibility(this.b);
    }

    @Override // a.dv1
    public final void b(View view) {
        this.f8a = true;
    }

    @Override // a.dv1
    public final void c() {
        super/*android.view.View*/.setVisibility(0);
        this.f8a = false;
    }
}
