package a;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public final class nt1 implements OnReceiveContentListener {

    /* renamed from: a, reason: collision with root package name */
    public final i61 f419a;

    public nt1(i61 i61Var) {
        this.f419a = i61Var;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        zy zyVar = new zy(new ux0(contentInfo));
        zy a2 = ((qo1) this.f419a).a(view, zyVar);
        if (a2 == null) {
            return null;
        }
        if (a2 == zyVar) {
            return contentInfo;
        }
        ContentInfo j = a2.f784a.j();
        Objects.requireNonNull(j);
        return uy.f(j);
    }
}
