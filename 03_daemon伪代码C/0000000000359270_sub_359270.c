// sub_359270 at 0x359270, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_359270()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x2 = x0 + 0x110;
    stack_20 = x2;
    x2 = x0 + 0x88;
    sub_362510(x0, xzr, x2);
    x2 = stack_18;
    *(void*)(x2) = xzr;
    sub_3595b0(stack_20);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

