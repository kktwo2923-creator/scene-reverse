package a;

import com.google.android.material.internal.CheckableImageButton;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class m10 extends ae0 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m10(zd0 zd0Var, int i) {
        super(zd0Var);
        this.e = i;
    }

    @Override // a.ae0
    public final void r() {
        switch (this.e) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                zd0 zd0Var = this.b;
                zd0Var.q = null;
                CheckableImageButton checkableImageButton = zd0Var.i;
                checkableImageButton.setOnLongClickListener(null);
                xk1.s1(checkableImageButton, null);
                break;
        }
    }
}
