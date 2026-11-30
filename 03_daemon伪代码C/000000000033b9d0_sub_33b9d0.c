// sub_33b9d0 at 0x33b9d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33b9d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33ba9c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_33ba08:
    x1 = *(void*)(x0);
    x2 = x0 + 0x80;
    stack_20 = x1;
    x1 = &sub_369940;
    stack_28[0] = x2; stack_28[1] = x1;
    x0 += 0xd80;
    sub_348840();
    x1 = *(uint64_t*)0x6a59e0;
    x2 = sp + 0x20;
    stack_8[0] = x1; stack_8[1] = x2;
    sub_36b920();
    x0 += 0xd80;
    sub_3489a0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x697346;
    if (((w2 >> 0) & 1) == 0) {
        stack_48 = x0;
        x0 += 0xd80;
        sub_348840();
        sub_332370(stack_48);
        x0 += 0xd80;
        sub_3489a0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_20 = xzr;
        stack_28[0] = xzr; stack_28[1] = xzr;
        x2 = *(uint64_t*)0x6a59e0;
        if (x2 == 0) {
            sub_365130("", 0x19);
            goto label_33ba9c;
        } else {
            goto label_33ba08;
        }
    }
}

