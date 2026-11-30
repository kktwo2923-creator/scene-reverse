package a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q00 {
    public static final /* synthetic */ q00[] c = {new q00("TEMPERATURE", 0), new q00("LOAD", 1), new q00("CAPACITY", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    q00 EF5;

    public static q00 valueOf(String str) {
        return (q00) Enum.valueOf(q00.class, str);
    }

    public static q00[] values() {
        return (q00[]) c.clone();
    }
}
