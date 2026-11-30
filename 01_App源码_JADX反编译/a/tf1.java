package a;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class tf1 implements bg1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f584a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tf1(int i, Object obj) {
        this.f584a = i;
        this.b = obj;
    }

    @Override // a.bg1
    public final Bundle a() {
        int i = this.f584a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return uf1.a((uf1) obj);
            case 1:
                return uf1.a((uf1) obj);
            default:
                return ComponentActivity.d((ComponentActivity) obj);
        }
    }
}
