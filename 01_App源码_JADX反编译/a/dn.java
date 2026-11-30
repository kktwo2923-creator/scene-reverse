package a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class dn extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f111a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dn(int i, Object obj) {
        this.f111a = i;
        this.b = obj;
    }

    @Override // a.dv1
    public final void a() {
        int i = this.f111a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                bn bnVar = (bn) obj;
                bnVar.d.x.setAlpha(1.0f);
                nn nnVar = bnVar.d;
                nnVar.A.d(null);
                nnVar.A = null;
                break;
            case 1:
                nn nnVar2 = (nn) obj;
                nnVar2.x.setAlpha(1.0f);
                nnVar2.A.d(null);
                nnVar2.A = null;
                break;
            default:
                en enVar = (en) obj;
                enVar.d.x.setVisibility(8);
                nn nnVar3 = enVar.d;
                PopupWindow popupWindow = nnVar3.y;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (nnVar3.x.getParent() instanceof View) {
                    View view = (View) nnVar3.x.getParent();
                    WeakHashMap weakHashMap = qt1.f501a;
                    ct1.c(view);
                }
                nnVar3.x.e();
                nnVar3.A.d(null);
                nnVar3.A = null;
                ViewGroup viewGroup = nnVar3.C;
                WeakHashMap weakHashMap2 = qt1.f501a;
                ct1.c(viewGroup);
                break;
        }
    }

    @Override // a.vt1, a.dv1
    public final void c() {
        int i = this.f111a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((bn) obj).d.x.setVisibility(0);
                break;
            case 1:
                nn nnVar = (nn) obj;
                nnVar.x.setVisibility(0);
                if (nnVar.x.getParent() instanceof View) {
                    View view = (View) nnVar.x.getParent();
                    WeakHashMap weakHashMap = qt1.f501a;
                    ct1.c(view);
                    break;
                }
                break;
        }
    }
}
