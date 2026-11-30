package a;

import android.view.View;
import android.view.ViewTreeObserver;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class lu implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lu(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pu puVar = (pu) obj;
                if (puVar.b()) {
                    ArrayList arrayList = puVar.k;
                    if (arrayList.size() > 0 && !((ou) arrayList.get(0)).f446a.A) {
                        View view = puVar.r;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((ou) it.next()).f446a.f();
                            }
                            break;
                        } else {
                            puVar.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                tl1 tl1Var = (tl1) obj;
                if (tl1Var.b()) {
                    l31 l31Var = tl1Var.k;
                    if (!l31Var.A) {
                        View view2 = tl1Var.p;
                        if (view2 != null && view2.isShown()) {
                            l31Var.f();
                            break;
                        } else {
                            tl1Var.dismiss();
                            break;
                        }
                    }
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                no noVar = (no) obj;
                if (!noVar.getInternalPopup().b()) {
                    noVar.h.e(fo.b(noVar), fo.a(noVar));
                }
                ViewTreeObserver viewTreeObserver = noVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    eo.a(viewTreeObserver, this);
                    break;
                }
                break;
            default:
                ko koVar = (ko) obj;
                no noVar2 = koVar.I;
                WeakHashMap weakHashMap = qt1.f501a;
                if (!bt1.b(noVar2) || !noVar2.getGlobalVisibleRect(koVar.G)) {
                    koVar.dismiss();
                    break;
                } else {
                    koVar.s();
                    koVar.f();
                    break;
                }
                break;
        }
    }
}
