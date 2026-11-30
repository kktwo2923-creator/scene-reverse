// sub_310b90 at 0x310b90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_310b90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_310c20:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_310bd0:
    sub_310920(x0, x1, x2, x3);
    sub_34def0(stack_38);
    w1 = *(uint64_t*)0x6d8ea0;
    x2 = stack_20;
    *(void*)(x2) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    w2 = *(uint64_t*)0x6d8ea0;
    x3 = x0 + 0x8f0;
    w4 = *(void*)(x3);
    if (w4 == w2) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 -= 2;
        if (w4 != w2) {
            sub_365130("", 12);
            goto label_310c20;
        } else {
            goto label_310bd0;
        }
    }
}

