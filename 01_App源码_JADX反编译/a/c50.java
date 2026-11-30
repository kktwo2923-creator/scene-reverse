package a;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class c50 {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f67a;
    public final ka1 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public f50[] g;
    public byte[] h;

    public c50(AssetManager assetManager, gq gqVar, ka1 ka1Var, String str, File file) {
        this.f67a = gqVar;
        this.b = ka1Var;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 33) {
            switch (i) {
                case 26:
                    bArr = q30.x;
                    break;
                case 27:
                    bArr = q30.w;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = q30.v;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = q30.u;
                    break;
            }
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.b.i();
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.f67a.execute(new b50(this, i, serializable, 0));
    }
}
