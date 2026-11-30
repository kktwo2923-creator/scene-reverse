// sub_31e470 at 0x31e470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31e554:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
label_31e50c:
    x0 = stack_38;
    x1 = *(void*)(x0 + 0x810);
    x27 = *(void*)(x1);
    x1 += 0x18;
    x2 = stack_20;
    *(void*)(x1) = x2;
    *(void*)(x0 + 0x810) = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = w1;
    *(void*)(x0 + 0x808) = xzr;
    x3 = *(void*)(x0 + 0x810);
    if (x3 == 0) {
        x0 = sub_31ea60(0x400);
        x1 = stack_38;
        *(void*)(x1 + 0x810) = x0;
        x2 = x1 + 0x818;
        *(void*)(x2) = x0;
        x0 = x1;
        w1 = stack_40;
    }
    x3 = *(void*)(x0 + 0x810);
    x0 = sub_31e570(x0, x3, x1);
    if (((w0 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = stack_38;
        x1 = *(void*)(x1 + 0x810);
        w1 = *(void*)(x1 + 0x28);
        x1 += x1;
        x2 = 0x20000;
        __asm("csel x0, x2, x1, hi");
        x0 = sub_31ea60();
        stack_20 = x0;
        x0 = sub_31e570(stack_38, x0, stack_40);
        if (((w0 >> 0) & 1) == 0) {
            sub_365130("", 0x2e);
            goto label_31e554;
        } else {
            goto label_31e50c;
        }
    }
}

