package a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class mp extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ pp e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mp(pp ppVar, int i) {
        super(0);
        this.d = i;
        this.e = ppVar;
    }

    public final Drawable a() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Context context = this.e.E;
                Object obj = gz.f201a;
                return ez.b(context, R.drawable.process_android);
            case 1:
                return q30.V(this.e.E, R.drawable.icon_lock);
            default:
                return q30.V(this.e.E, R.drawable.ic_wx_mp);
        }
    }

    @Override // a.lr0
    public final /* bridge */ /* synthetic */ Object b() {
        switch (this.d) {
        }
        return a();
    }
}
