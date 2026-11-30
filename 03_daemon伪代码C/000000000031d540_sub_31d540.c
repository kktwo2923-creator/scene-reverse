// sub_31d540 at 0x31d540, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31d540()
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
    stack_50 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xd0);
    x27 = *(void*)(x2);
    x3 = 0x1258;
    x1 = x2 + x3;
    x0 = sub_31ded0(x0, x1);
    if (((w0 >> 0) & 1) == 0) {
        x0 = sub_363970(stack_58, xzr, xzr);
        if (x0 != 0) {
            sub_31d5d0(x0, xzr, xzr, x1, stack_40, x2);
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

