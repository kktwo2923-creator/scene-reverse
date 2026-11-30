package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ls extends tx0 implements lr0 {
    public static final ls e = new ls(0);
    public static final ls f = new ls(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ls(int i) {
        super(0);
        this.d = i;
    }

    @Override // a.lr0
    public final Object b() {
        int i = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i) {
                }
            default:
                switch (i) {
                }
        }
        return Integer.valueOf(jt0.c() / 8);
    }
}
