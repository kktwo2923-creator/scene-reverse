// sub_2fb650 at 0x2fb650, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fb650()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fb704:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
    sub_2f9f60(sp + 0x38, x0, 0x40);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_80 = x30;
    stack_8 = x29;
    x1 = sp + 0x38;
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
    *(void*)(x1 + 0x20)[0] = xzr; *(void*)(x1 + 0x20)[1] = xzr;
    *(void*)(x1 + 0x30)[0] = xzr; *(void*)(x1 + 0x30)[1] = xzr;
    x2 = 0x40;
    sub_2f9dc0(x0, x1, x2, x2, xzr);
    if (x1 != 0) {
        x27 += 0xac0;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        __asm("fmov d0, xzr");
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x0 == 0x40) {
            x27 += 0xa80;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            __asm("fmov d0, xzr");
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (/* Above */ flags) {
                sub_36bea0(x0, 0x40);
                goto label_2fb704;
            } else {
                sub_2f9f60(sp + 0x38, x0, 0x40);
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

