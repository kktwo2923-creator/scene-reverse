package a;

import android.graphics.Rect;
import android.transition.Transition;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class vp0 extends Transition.EpicenterCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f656a;
    public final /* synthetic */ Rect b;

    public /* synthetic */ vp0(Rect rect, int i) {
        this.f656a = i;
        this.b = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public final Rect onGetEpicenter(Transition transition) {
        int i = this.f656a;
        Rect rect = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                if (rect == null || rect.isEmpty()) {
                }
                break;
        }
        return rect;
    }
}
