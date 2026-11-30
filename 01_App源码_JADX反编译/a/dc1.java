package a;

import android.view.View;
import android.view.ViewGroup;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class dc1 implements ss1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f103a;
    public final /* synthetic */ androidx.recyclerview.widget.a b;

    public /* synthetic */ dc1(androidx.recyclerview.widget.a aVar, int i) {
        this.f103a = i;
        this.b = aVar;
    }

    public final int a(View view) {
        int i = this.f103a;
        androidx.recyclerview.widget.a aVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc1 fc1Var = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.M(view) + ((ViewGroup.MarginLayoutParams) fc1Var).rightMargin;
            default:
                fc1 fc1Var2 = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.J(view) + ((ViewGroup.MarginLayoutParams) fc1Var2).bottomMargin;
        }
    }

    public final int b(View view) {
        int i = this.f103a;
        androidx.recyclerview.widget.a aVar = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc1 fc1Var = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.L(view) - ((ViewGroup.MarginLayoutParams) fc1Var).leftMargin;
            default:
                fc1 fc1Var2 = (fc1) view.getLayoutParams();
                aVar.getClass();
                return androidx.recyclerview.widget.a.N(view) - ((ViewGroup.MarginLayoutParams) fc1Var2).topMargin;
        }
    }
}
