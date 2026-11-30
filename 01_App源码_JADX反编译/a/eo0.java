package a;

import android.view.View;
import android.view.ViewGroup;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class eo0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ androidx.fragment.app.a d;
    public final /* synthetic */ Object e;

    public eo0(fo0 fo0Var, androidx.fragment.app.a aVar) {
        this.e = fo0Var;
        this.d = aVar;
    }

    public eo0(androidx.fragment.app.a aVar, View view) {
        this.d = aVar;
        this.e = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                androidx.fragment.app.a aVar = this.d;
                tm0 tm0Var = aVar.c;
                aVar.k();
                ll1.f((ViewGroup) tm0Var.H.getParent(), ((fo0) obj).c.A()).e();
                break;
            default:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = qt1.f501a;
                ct1.c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
