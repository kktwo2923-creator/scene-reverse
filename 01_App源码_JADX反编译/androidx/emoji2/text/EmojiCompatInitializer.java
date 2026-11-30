package androidx.emoji2.text;

import a.ad0;
import a.fl0;
import a.fv0;
import a.fy0;
import a.h40;
import a.ly0;
import a.n1;
import a.qp;
import a.xc0;
import a.yx;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class EmojiCompatInitializer implements fv0 {
    @Override // a.fv0
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // a.fv0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Boolean b(Context context) {
        Object obj;
        fl0 fl0Var = new fl0(new n1(context, 1));
        fl0Var.b = 1;
        if (xc0.j == null) {
            synchronized (xc0.i) {
                try {
                    if (xc0.j == null) {
                        xc0.j = new xc0(fl0Var);
                    }
                } finally {
                }
            }
        }
        qp c = qp.c(context);
        c.getClass();
        synchronized (qp.e) {
            try {
                obj = c.f496a.get(ProcessLifecycleInitializer.class);
                if (obj == null) {
                    obj = c.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } finally {
            }
        }
        final fy0 lifecycle = ((ly0) obj).getLifecycle();
        lifecycle.a(new h40() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // a.h40
            public final void a() {
                EmojiCompatInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? yx.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new ad0(0), 500L);
                lifecycle.b(this);
            }
        });
        return Boolean.TRUE;
    }
}
