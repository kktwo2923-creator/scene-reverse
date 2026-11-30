// sub_325f40 at 0x325f40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325f40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_325fa4:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x0 += 0x820;
    x0 = sub_30afd0();
    if (x0 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x0 + 16);
        if (x2 == 0) {
            sub_365130("", 16);
            goto label_325fa4;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

