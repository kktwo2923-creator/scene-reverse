package a;

import android.content.Context;

/* loaded from: classes.dex */
public final class om implements g61 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pm f440a;

    public om(pm pmVar) {
        this.f440a = pmVar;
    }

    @Override // a.g61
    public final void a(Context context) {
        pm pmVar = this.f440a;
        an delegate = pmVar.getDelegate();
        delegate.a();
        pmVar.getSavedStateRegistry().a("androidx:appcompat");
        delegate.d();
    }
}
